package cof.eggyard.baselineprofile

import androidx.benchmark.macro.junit4.BaselineProfileRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Until
import com.leeluiza.common.TestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class BaselineProfileGenerator {

    @get:Rule
    val rule = BaselineProfileRule()

    @Test
    fun generate() {
        val targetAppId = InstrumentationRegistry.getArguments().getString("targetAppId")
            ?: throw IllegalArgumentException("targetAppId not passed as instrumentation runner arg")

        rule.collect(
            packageName = targetAppId,
            includeInStartupProfile = true
        ) {
            pressHome()
            startActivityAndWait()

            val calendarGrid = device.wait(Until.findObject(By.res(TestTags.CALENDAR_GRID)), 5000)
            requireNotNull(calendarGrid) { "The calendar didn't load" }

            val targetDayTag = "${TestTags.DAY_CELL_PREFIX}15"
            val dayCell = device.wait(Until.findObject(By.res(targetDayTag)), 5000)
            dayCell?.click()

            device.wait(Until.hasObject(By.res(TestTags.DAY_BOARD_SCREEN)), 5000)

            device.pressBack()
            device.wait(Until.hasObject(By.res(TestTags.CALENDAR_GRID)), 5000)
        }
    }
}