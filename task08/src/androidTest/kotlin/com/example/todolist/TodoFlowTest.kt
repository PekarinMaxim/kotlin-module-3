package com.example.todolist

import android.content.Intent
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.BySelector
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiObject2
import androidx.test.uiautomator.Until
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoFlowTest {
    private val instrumentation = InstrumentationRegistry.getInstrumentation()
    private val device = UiDevice.getInstance(instrumentation)

    @Before
    fun openTaskList() {
        val context = instrumentation.targetContext
        val intent = Intent(context, MainActivity::class.java)
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        context.startActivity(intent)
        visible(By.text("Выполнено 1 из 3"))
    }

    @Test
    fun showsAllThreeTasksFromJson() {
        visible(By.text("Купить молоко"))
        visible(By.text("Позвонить маме"))
        visible(By.text("Сделать ДЗ по Android"))
    }

    @Test
    fun checkboxTogglesCompletion() {
        val checkbox = By.res("todo_checkbox_1")
        val control = visible(checkbox)
        assertTrue(control.isCheckable)
        assertFalse(control.isChecked)
        control.click()
        visible(By.text("Выполнено 2 из 3"))
        assertTrue(visible(checkbox).isChecked)
        visible(checkbox).click()
        visible(By.text("Выполнено 1 из 3"))
        assertFalse(visible(checkbox).isChecked)
    }

    @Test
    fun opensDetailsAndReturnsToList() {
        visible(By.text("Купить молоко")).click()
        visible(By.text("2 литра, обезжиренное"))
        visible(By.text("Статус: в работе"))
        visible(By.text("Назад")).click()
        visible(By.text("Список дел"))
        visible(By.text("Купить молоко"))
    }

    private fun visible(selector: BySelector): UiObject2 =
        checkNotNull(device.wait(Until.findObject(selector), 5_000)) {
            "UI element not found: $selector"
        }
}
