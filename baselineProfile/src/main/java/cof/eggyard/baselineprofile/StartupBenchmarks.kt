package cof.eggyard.baselineprofile

import androidx.benchmark.macro.BaselineProfileMode
import androidx.benchmark.macro.CompilationMode
import androidx.benchmark.macro.FrameTimingMetric
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.StartupTimingMetric
import androidx.benchmark.macro.junit4.MacrobenchmarkRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Direction
import androidx.test.uiautomator.Until
import com.leeluiza.common.TestTags
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class StartupBenchmarks {

    @get:Rule
    val rule = MacrobenchmarkRule()

    private val targetAppId = InstrumentationRegistry.getArguments().getString("targetAppId")
        ?: throw IllegalArgumentException("targetAppId not passed as instrumentation runner arg")

    @Test
    fun startupCompilationNone() = benchmarkStartup(CompilationMode.None())

    @Test
    fun startupCompilationBaselineProfiles() = benchmarkStartup(CompilationMode.Partial(BaselineProfileMode.Require))

    @Test
    fun scrollCompilationNone() = benchmarkScroll(CompilationMode.None())

    @Test
    fun scrollCompilationBaselineProfiles() = benchmarkScroll(CompilationMode.Partial(BaselineProfileMode.Require))

    private fun benchmarkStartup(compilationMode: CompilationMode) {
        rule.measureRepeated(
            packageName = targetAppId,
            metrics = listOf(StartupTimingMetric()),
            compilationMode = compilationMode,
            startupMode = StartupMode.COLD,
            iterations = 5,
            setupBlock = { pressHome() },
            measureBlock = {
                startActivityAndWait()
                device.wait(Until.hasObject(By.res(TestTags.CALENDAR_GRID)), 5000)
            }
        )
    }

    private fun benchmarkScroll(compilationMode: CompilationMode) {
        rule.measureRepeated(
            packageName = targetAppId,
            metrics = listOf(FrameTimingMetric()),
            compilationMode = compilationMode,
            startupMode = StartupMode.WARM,
            iterations = 5,
            setupBlock = {
                pressHome()
                startActivityAndWait()
            },
            measureBlock = {
                val calendarGrid = device.wait(Until.findObject(By.res(TestTags.CALENDAR_GRID)), 5000)
                requireNotNull(calendarGrid) { "Calendar grid not found" }

                calendarGrid.setGestureMargin(device.displayWidth / 5)
                calendarGrid.scroll(Direction.DOWN, 1f)
                calendarGrid.scroll(Direction.UP, 1f)
            }
        )
    }
}