package controller

import kotlin.random.Random
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertTrue
import kotlin.time.Clock
import kotlin.time.Instant
import model.Flag
import component.HistoryLineDrawable
import model.state.QueryState
import setting.Settings
import testUtils.permutations
import util.buildCommand

class BuildCommandTest {

    @BeforeTest
    fun loadSettings() {
        Settings.load("/dev/null")
    }

    @Test
    fun `test flags`() {
        val flagPermutations: List<List<Flag>> = Flag.entries.permutations()
        val r = Random(2077)
        val startEpochMs = Instant.fromEpochMilliseconds(r.nextLong(Clock.System.now().toEpochMilliseconds()))
        val endEpochMs = Instant.fromEpochMilliseconds(
            r.nextLong(
                Instant.fromEpochMilliseconds(
                    r.nextLong(
                        Clock.System.now().toEpochMilliseconds()
                    )
                ).toEpochMilliseconds()
            )
        )

        for (permutation in flagPermutations) {
            val testHistoryLineDrawable = HistoryLineDrawable(
                id = r.nextInt().toString(),
                startEpoch = startEpochMs,
                startDir = "/home/test",
                cmd = "echo \"This is a test :D\"",
                elevatedBefore = r.nextBoolean(),
                elevatedAfter = r.nextBoolean(),
                endDir = "/home/test/subdir",
                exitCode = r.nextInt(100),
                endEpoch = endEpochMs,
                session = r.nextInt(100)
            )

            val testQueryState = QueryState(
                flags = permutation.toSet()
            )

            val result = buildCommand(
                testHistoryLineDrawable,
                testQueryState
            )
            // Test sudo get's prepended
            if (permutation.contains(Flag.SU_MODE)) {
                assertTrue("should start with sudo since SU flag is present, got: $result") {
                    result.contains("sudo ${testHistoryLineDrawable.cmd}")
                }
            }

            // Test cwd changes
            if (permutation.contains(Flag.MTD_FLAG)) {
                assertTrue("should start with cd since MTD flag is present, got: $result") {
                    result.startsWith("cd ${testQueryState.cwd} &&")
                }
            }

            //Test both SU and MTD flags apply
            if (permutation.contains(Flag.CP_FLAG)) {
                assertTrue("Should contain a cd and sudo since CP flag is present, got: $result") {
                    result.startsWith("cd ${testQueryState.cwd} && sudo")
                }
            }
        }
    }
}