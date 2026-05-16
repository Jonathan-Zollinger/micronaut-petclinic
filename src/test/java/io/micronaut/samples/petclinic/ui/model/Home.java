package io.micronaut.samples.petclinic.ui.model;

import com.microsoft.playwright.Page;
import io.micronaut.runtime.server.EmbeddedServer;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;

@MicronautTest
public class Home {
    @Inject
    EmbeddedServer embeddedServer;

    private final Page page;

    public Home(Page page, int port) {
        this.page = page;
    }

    public Home navigate() {
        page.navigate("http://localhost:" + embeddedServer.getPort());
        return this;
    }

    public Home changeLanguage(Language language){
        page.locator("#languageDropdown").click();
        page.locator("#languageDropdown").getByText(language.getLabel()).click();
        return this;
    }
}
