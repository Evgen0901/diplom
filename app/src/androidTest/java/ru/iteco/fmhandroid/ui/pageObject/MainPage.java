package ru.iteco.fmhandroid.ui.pageObject;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withContentDescription;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.not;

import android.view.View;

import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.ViewInteraction;

import org.hamcrest.Matcher;

import io.qameta.allure.kotlin.Allure;
import ru.iteco.fmhandroid.R;
import ru.iteco.fmhandroid.ui.data.Helper;

public class MainPage {

    public static ViewInteraction HAMBURGER_MENU_BUTTON = onView(withId(R.id.main_menu_image_button));
    public static ViewInteraction NEWS_BUTTON = onView(withText("News"));
    public static ViewInteraction MAIN_BUTTON = onView(withText("Main"));
    public static ViewInteraction ABOUT_BUTTON = onView(withText("About"));
    public static ViewInteraction ALL_NEWS_TEXT_VIEW = onView(withId(R.id.all_news_text_view));
    public static ViewInteraction EXPAND_MATERIAL_BUTTON = onView(withId(R.id.expand_material_button));
    public static ViewInteraction LOVE_IS_ALL_BUTTON = onView(withId(R.id.our_mission_image_button));

    public void clickOnHamburgerMenu() {
        Allure.step("Нажать гамбургер-меню");
        Helper.pauseExecution(1000);
        try {
            HAMBURGER_MENU_BUTTON.check(matches(isDisplayed())).perform(click());
        } catch (Exception e) {
            try {
                onView(withContentDescription("Назад")).check(matches(isDisplayed())).perform(click());
                Allure.step("Гамбургер-меню было открыто, закрыто через кнопку Назад");
            } catch (Exception ex) {
                Allure.step("Гамбургер-меню не требуется открывать");
            }
        }
    }

    public void clickOnMain() {
        Allure.step("Нажать кнопку Main в гамбургер-меню");
        MAIN_BUTTON.check(matches(isDisplayed())).perform(click());
    }

    public void clickOnNews() {
        Allure.step("Нажать кнопку News в гамбургер-меню");
        NEWS_BUTTON.check(matches(isDisplayed())).perform(click());
    }

    public void clickOnAbout() {
        Allure.step("Нажать кнопку About в гамбургер-меню");
        ABOUT_BUTTON.check(matches(isDisplayed())).perform(click());
    }

    public void openPageWithQuotes() {
        Allure.step("Нажать на иконку бабочки в app bar");
        Helper.pauseExecution(1500);
        try {
            LOVE_IS_ALL_BUTTON.check(matches(isDisplayed())).perform(click());
        } catch (Exception e) {
            Allure.step("Иконка не найдена по ID, пробуем по описанию");
            try {
                onView(withContentDescription("Our Mission")).check(matches(isDisplayed())).perform(click());
            } catch (Exception ex) {
                Allure.step("Иконка не найдена по английскому описанию, пробуем русское");
                onView(withContentDescription("Наша Миссия")).check(matches(isDisplayed())).perform(click());
            }
        }
    }

    public void expandMaterialButton() {
        Allure.step("Аккордеон на основной странице Main");
        Helper.pauseExecution(1000);
        try {
            onView(withId(R.id.expand_material_button)).perform(scrollTo(), click());
        } catch (Exception e) {
            Allure.step("Обычный клик не сработал, пробуем принудительный клик");
            onView(withId(R.id.expand_material_button)).perform(new ViewAction() {
                @Override
                public Matcher<View> getConstraints() {
                    return isDisplayed();
                }
                @Override
                public String getDescription() {
                    return "Force click on expand button";
                }
                @Override
                public void perform(UiController uiController, View view) {
                    float[] coordinates = new float[2];
                    coordinates[0] = view.getX() + view.getWidth() / 2;
                    coordinates[1] = view.getY() + view.getHeight() / 2;
                    uiController.loopMainThreadForAtLeast(100);
                    view.performClick();
                }
            });
        }
    }

    public void allNewsItemNotDisplayed() {
        Allure.step("Проверка отсутствия элемента на основной странице Main");
        ALL_NEWS_TEXT_VIEW.check(matches(not(isDisplayed())));
    }

    public void theAllNewsItemIsDisplayed() {
        Allure.step("Проверка наличия элемента на основной странице Main");
        ALL_NEWS_TEXT_VIEW.check(matches(isDisplayed()));
    }

    public void clickOnAllNews() {
        Allure.step("Нажать на кнопку All News");
        Helper.pauseExecution(1000);
        try {
            onView(withId(R.id.all_news_text_view)).perform(scrollTo(), click());
        } catch (Exception e) {
            Allure.step("Обычный клик не сработал, пробуем принудительный клик");
            onView(withId(R.id.all_news_text_view)).perform(new ViewAction() {
                @Override
                public Matcher<View> getConstraints() {
                    return isDisplayed();
                }
                @Override
                public String getDescription() {
                    return "Force click on All News";
                }
                @Override
                public void perform(UiController uiController, View view) {
                    float[] coordinates = new float[2];
                    coordinates[0] = view.getX() + view.getWidth() / 2;
                    coordinates[1] = view.getY() + view.getHeight() / 2;
                    uiController.loopMainThreadForAtLeast(100);
                    view.performClick();
                }
            });
        }
    }
}