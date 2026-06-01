package io.micronaut.samples.petclinic.ui.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

/**
 * A base for all Page Objects, containing shared components like the header and footer.
 *
 * <p>This class follows a modular approach by encapsulating component-specific locators
 * and logic into nested static classes ({@link Header}, {@link Footer}). This improves
 * organization and scalability of the Page Object Model.</p>
 */
public abstract class BasePage {

    protected final Page page;
    public final Header header;
    public final Footer footer;

    protected BasePage(Page page) {
        this.page = page;
        this.header = new Header(page);
        this.footer = new Footer(page);
    }

    /**
     * Represents the navigation header component shared across all pages.
     */
    public static class Header {
        private final Locator root;

        public final Locator brandLink;
        public final Locator homeLink;
        public final Locator findOwnersLink;
        public final Locator veterinariansLink;
        public final Locator languageDropdown;
        public final Locator mobileNavToggler;

        public Header(Page page) {
            this.root = page.locator("nav.navbar");

            this.brandLink = root.locator(".navbar-brand");
            this.mobileNavToggler = root.locator(".navbar-toggler");
            this.homeLink = getLinkByIcon("fa-home");
            this.findOwnersLink = getLinkByIcon("fa-search");
            this.veterinariansLink = getLinkByIcon("fa-user-md");
            this.languageDropdown = getLinkByIcon("fa-globe");
        }

        private Locator getLinkByIcon(String iconClass) {
            return root.locator("a:has(i." + iconClass + ")");
        }
    }

    /**
     * Represents the footer component shared across all pages.
     */
    public static class Footer {
        private final Locator root;

        public final Locator homeLink;
        public final Locator findOwnersLink;
        public final Locator veterinariansLink;
        public final Locator micronautLink;
        public final Locator githubLink;

        public Footer(Page page) {
            this.root = page.locator("footer.footer");

            this.homeLink = getQuickLink("/");
            this.findOwnersLink = getQuickLink("/owners/find");
            this.veterinariansLink = getQuickLink("/vets");
            this.micronautLink = getExternalLink("micronaut.io");
            this.githubLink = getExternalLink("github.com");
        }

        private Locator getQuickLink(String pathSuffix) {
            return root.locator(".list-unstyled a[href$='" + pathSuffix + "']");
        }

        private Locator getExternalLink(String domain) {
            return root.locator("a[href*='" + domain + "']");
        }
    }
}
