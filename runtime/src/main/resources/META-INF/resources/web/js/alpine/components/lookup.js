/*
 * Lookup — Alpine.js behaviour of components/forms/lookup.html.
 *
 * WAI-ARIA combobox with a listbox popup:
 *   - The server fills the listbox over htmx (components/forms/lookup-options markup);
 *     the menu opens when options arrive and the input still has focus.
 *   - ArrowDown / ArrowUp move the active option (aria-activedescendant, pf-m-focus);
 *     Enter picks it; Escape closes the menu; Tab leaves the field and closes it.
 *   - Picking stores the option's data-key in the hidden input {id}-value, shows its
 *     data-description in the visible input and dispatches pha-lookup-picked
 *     {id, key, description} on the component root.
 *   - Typing after a pick clears the stored key, so a stale key is never submitted
 *     with a changed description.
 *   - Any element on the page with data-pha-lookup-pick="{id}" data-key data-description
 *     (for example a row button inside the browse modal) picks on click and closes the
 *     modal {id}-browse.
 *
 * License: Apache 2.0
 */
phaAlpine("phaLookup", (config = {}) => ({
  open: false,
  activeIndex: -1,
  activeId: null,
  hasText: false,

  init() {
    this.hasText = this.input().value.length > 0;
  },

  input() {
    return this.$root.querySelector(".pf-v6-c-text-input-group__text-input");
  },

  hidden() {
    return this.$root.querySelector("input[type=hidden]");
  },

  options() {
    return Array.from(this.$root.querySelectorAll('[role="listbox"] button[role="option"]'));
  },

  onConfigRequest(event) {
    // the endpoint gets only the typed text, as queryParam (default q), whatever form the field sits in
    event.detail.parameters = { [config.queryParam || "q"]: this.input().value };
  },

  onInput() {
    const text = this.input().value;
    this.hasText = text.length > 0;
    // the description no longer matches a picked key
    this.hidden().value = "";
    if (text.length < (config.minLength || 1)) {
      this.close();
    }
  },

  onOptions() {
    this.setActive(-1);
    const listItems = this.$root.querySelectorAll('[role="listbox"] [role="option"]');
    this.open = listItems.length > 0 && document.activeElement === this.input();
  },

  setActive(index) {
    const options = this.options();
    options.forEach((option, i) => {
      option.classList.toggle("pf-m-focus", i === index);
      option.setAttribute("aria-selected", i === index ? "true" : "false");
    });
    this.activeIndex = index;
    this.activeId = index >= 0 && options[index] ? options[index].id : null;
    if (this.activeId) {
      options[index].scrollIntoView({ block: "nearest" });
    }
  },

  onKeydown(event) {
    const options = this.options();
    switch (event.key) {
      case "ArrowDown":
        if (options.length === 0) return;
        event.preventDefault();
        this.open = true;
        this.setActive((this.activeIndex + 1) % options.length);
        break;
      case "ArrowUp":
        if (options.length === 0) return;
        event.preventDefault();
        this.open = true;
        this.setActive(this.activeIndex <= 0 ? options.length - 1 : this.activeIndex - 1);
        break;
      case "Enter":
        if (this.open && this.activeIndex >= 0) {
          event.preventDefault();
          this.pick(options[this.activeIndex]);
        }
        break;
      case "Escape":
        if (this.open) {
          event.preventDefault();
          event.stopPropagation();
          this.close();
        }
        break;
      case "Tab":
        this.close();
        break;
    }
  },

  onBlur() {
    // a click on an option keeps focus (mousedown is prevented on the list); anything else closes
    this.close();
  },

  pickClicked(event) {
    const option = /** @type {Element} */ (event.target).closest('button[role="option"]');
    if (option) {
      this.pick(option);
    }
  },

  pickFrom(event) {
    if (!event.detail || event.detail.id !== config.id) return;
    this.select(event.detail.key, event.detail.description);
    window.dispatchEvent(new CustomEvent("close-modal", { detail: config.id + "-browse" }));
    this.input().focus();
  },

  pick(option) {
    this.select(option.dataset.key, option.dataset.description);
    this.close();
  },

  select(key, description) {
    this.hidden().value = key;
    this.input().value = description || key;
    this.hasText = true;
    this.$root.dispatchEvent(
      new CustomEvent("pha-lookup-picked", {
        bubbles: true,
        detail: { id: config.id, key: key, description: description },
      }),
    );
  },

  clear() {
    this.hidden().value = "";
    this.input().value = "";
    this.hasText = false;
    this.close();
    this.input().focus();
  },

  close() {
    this.open = false;
    this.setActive(-1);
  },
}));

// A pick button anywhere on the page (the browse modal's result rows): data-pha-lookup-pick="{id}".
document.addEventListener("click", function (event) {
  const button = /** @type {HTMLElement | null} */ (
    /** @type {Element} */ (event.target).closest("[data-pha-lookup-pick]")
  );
  if (!button) return;
  event.preventDefault();
  window.dispatchEvent(
    new CustomEvent("pha-lookup-pick", {
      detail: { id: button.dataset.phaLookupPick, key: button.dataset.key, description: button.dataset.description },
    }),
  );
});
