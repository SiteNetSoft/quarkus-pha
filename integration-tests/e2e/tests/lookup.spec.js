import { test, expect } from "@playwright/test";

test.describe("Lookup", () => {
  test.beforeEach(async ({ page }) => {
    await page.goto("/components/lookup");
  });

  test("renders a labelled combobox, a hidden key and a Browse link", async ({ page }) => {
    const input = page.locator("#lookup-basic-field");
    await expect(input).toHaveAttribute("role", "combobox");
    await expect(input).toHaveAttribute("aria-controls", "lookup-basic-listbox");
    await expect(input).toHaveAttribute("aria-expanded", "false");
    await expect(page.locator('label[for="lookup-basic-field"]')).toHaveText("Infrastructure item");
    await expect(page.locator("#lookup-basic-value")).toHaveAttribute("type", "hidden");
    await expect(page.locator("#lookup-basic-browse-button")).toHaveAttribute("href", /\/api\/htmx\/lookup\/browse/);
  });

  test("typing shows server suggestions and the keyboard picks one", async ({ page }) => {
    const input = page.locator("#lookup-basic-field");
    await input.pressSequentially("gam", { delay: 40 });
    const listbox = page.locator("#lookup-basic-listbox");
    await expect(listbox.locator('[role="option"]').first()).toContainText("Database Gamma", { timeout: 5000 });
    await expect(input).toHaveAttribute("aria-expanded", "true");
    await input.press("ArrowDown");
    await expect(input).toHaveAttribute("aria-activedescendant", "lookup-basic-option-0");
    await input.press("Enter");
    await expect(input).toHaveValue("Database Gamma");
    await expect(page.locator("#lookup-basic-value")).toHaveValue("ITEM-3");
    await expect(input).toHaveAttribute("aria-expanded", "false");
  });

  test("a click on a suggestion picks it", async ({ page }) => {
    const input = page.locator("#lookup-basic-field");
    await input.pressSequentially("beta", { delay: 40 });
    await page.locator("#lookup-basic-listbox").getByText("Server Beta").click();
    await expect(input).toHaveValue("Server Beta");
    await expect(page.locator("#lookup-basic-value")).toHaveValue("ITEM-2");
  });

  test("no match says so", async ({ page }) => {
    await page.locator("#lookup-basic-field").pressSequentially("zzzz", { delay: 30 });
    await expect(page.locator("#lookup-basic-listbox")).toContainText("No results found", { timeout: 5000 });
  });

  test("Escape closes the menu without picking", async ({ page }) => {
    const input = page.locator("#lookup-basic-field");
    await input.pressSequentially("server", { delay: 40 });
    await expect(input).toHaveAttribute("aria-expanded", "true", { timeout: 5000 });
    await input.press("Escape");
    await expect(input).toHaveAttribute("aria-expanded", "false");
    await expect(page.locator("#lookup-basic-value")).toHaveValue("");
  });

  test("typing after a pick drops the stale key", async ({ page }) => {
    const input = page.locator("#lookup-prefilled-field");
    await expect(input).toHaveValue("Database Gamma");
    await expect(page.locator("#lookup-prefilled-value")).toHaveValue("ITEM-3");
    await input.press("End");
    await input.press("Backspace");
    await expect(page.locator("#lookup-prefilled-value")).toHaveValue("");
  });

  test("the clear button empties text and key", async ({ page }) => {
    await page.locator("#lookup-prefilled").getByRole("button", { name: /Clear/ }).click();
    await expect(page.locator("#lookup-prefilled-field")).toHaveValue("");
    await expect(page.locator("#lookup-prefilled-value")).toHaveValue("");
    await expect(page.locator("#lookup-prefilled-field")).toBeFocused();
  });

  test("Browse opens the full list in a modal and a row picks its value", async ({ page }) => {
    await page.locator("#lookup-basic-browse-button").click();
    const dialog = page.locator("#lookup-basic-browse-backdrop [role=dialog]");
    await expect(dialog).toBeVisible();
    await dialog.getByRole("button", { name: "Pick Cache Delta" }).click({ timeout: 5000 });
    await expect(dialog).toBeHidden();
    await expect(page.locator("#lookup-basic-field")).toHaveValue("Cache Delta");
    await expect(page.locator("#lookup-basic-value")).toHaveValue("ITEM-4");
  });

  test("picking fires pha-lookup-picked with id, key and description", async ({ page }) => {
    const detail = page.evaluate(
      () =>
        new Promise((resolve) => {
          document.getElementById("lookup-basic").addEventListener("pha-lookup-picked", (e) => resolve(e.detail), {
            once: true,
          });
        }),
    );
    const input = page.locator("#lookup-basic-field");
    await input.pressSequentially("vault", { delay: 40 });
    await page.locator("#lookup-basic-listbox").getByText("Vault Pi").click();
    expect(await detail).toEqual({ id: "lookup-basic", key: "ITEM-16", description: "Vault Pi" });
  });
});
