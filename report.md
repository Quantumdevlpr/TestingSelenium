# Practical Assignment Report

**API choice:** The assignment handout asks for `getAttribute()`. To avoid the deprecated API shown in Eclipse, this implementation uses `getDomProperty()` for live element properties and `getDomAttribute()` for HTML attributes instead.

## Task 2: Locator choices

| Element | Strategy | Locator | Reason |
|---|---|---|---|
| Heading | id | `By.id("title")` | Unique stable identifier. |
| First name | name | `By.name("fname")` | Describes the form field and is unique here. |
| Last name | name | `By.name("lname")` | Describes the form field and is unique here. |
| First information field | className | `By.className("information")` | Demonstrates the shared class; use `findElements` to collect both. |
| Email | cssSelector | `By.cssSelector("input[type='email']")` | Selects the email control by semantic input type. |
| Female radio | xpath | `By.xpath("//input[@type='radio' and @value='female']")` | Combines type and value attributes to identify the radio option. |
| Country dropdown | id | `By.id("country")` | Unique stable identifier. |
| Terms checkbox | cssSelector | `By.cssSelector("input#terms")` | Selects the checkbox by its input tag and unique id. |
| Documentation link | linkText | `By.linkText("Selenium Official Page")` | The visible link text is exact and distinctive. |
| Documentation link | partialLinkText | `By.partialLinkText("Official Page")` | Demonstrates matching a distinctive portion of visible text. |
| Heading | tagName | `By.tagName("h1")` | The page has one primary heading. |
| Email below last name | relative locator | `RelativeLocator.with(By.tagName("input")).below(lastName)` | Expresses the visual relationship required in the task. |

`findElement` returns the first matching element. `findElements` returns the full list, which allows the test to assert that both `.information` inputs were found.

## Negative-test exception types

The negative tests assert these Selenium exception types:

- `clear()` on the non-editable heading: `InvalidElementStateException`
- `deselectAll()` on the single-select country control: `UnsupportedOperationException`
- Constructing `Select` around the heading: `UnexpectedTagNameException`
- Immediate lookup before the delayed message is added: `NoSuchElementException`

## Task 6: Wait observations

The wait tests print elapsed milliseconds for the delayed message and for the missing `#ghost` lookup with implicit waiting enabled and disabled. Run the suite and record the three measured values here before submission:

- Explicit wait for delayed message: ____ ms
- Missing element with 10-second implicit and explicit waits: ____ ms
- Missing element with implicit wait set to zero: ____ ms

Mixing implicit and explicit waits is discouraged because each element lookup inside an explicit-wait condition can itself block for the implicit timeout. The total duration then depends on both timeouts and polling, so it can exceed the explicit timeout and vary between runs. Use explicit waits for condition-specific synchronization and keep the implicit wait at zero.

## Task 7: Reflection

### (a) Why use `getDomProperty("value")` rather than `getText()` for a text box?

An input element does not contain its current typed content as rendered child text. Selenium’s `getText()` reports visible text content, so it is normally empty for a text input. The current user-entered value is a DOM property, so `getDomProperty("value")` reads the live value precisely. Static markup attributes such as `placeholder` are read with `getDomAttribute()`.

### (b) Why make checkbox actions idempotent?

A checkbox click toggles its state. A helper that checks the current state before clicking can safely be called repeatedly with the same desired value and will leave the checkbox in that state. This avoids accidental unchecking when setup or test steps are retried and makes the action easier to reuse.

### (c) `selectByValue` or `selectByVisibleText`: which is more stable and why?

Neither is universally more stable; it depends on the page contract. A value is usually preferable when the application keeps option values stable while labels may be edited or translated. Visible text can be clearer in a test and is appropriate when the user-facing label itself is what must be selected. Choose the attribute the application treats as stable.

### (d) Why is `submit()` discouraged in Selenium 4?

`submit()` is less representative of how a user completes a form and can behave unexpectedly for controls or pages that rely on click handlers, client-side validation, or JavaScript state. Clicking the actual submit or action button exercises the user-facing path and makes the test’s intent clearer. For this page, registration is triggered by the Register button’s click handler.

## AI-use disclosure

AI assistance was used to interpret the assignment and draft the project structure, test code, and report. I will review and understand each locator, assertion, and wait before submission.
