package util

import model.Flag
import component.HistoryLineDrawable
import model.state.QueryState

internal fun buildCommand(record: HistoryLineDrawable, queryState: QueryState): String {
    var cmd = ""
    if (Flag.MTD_FLAG in queryState.flags || Flag.CP_FLAG in queryState.flags) cmd += "cd ${queryState.cwd} && "
    if (Flag.SU_MODE in queryState.flags || (Flag.CP_FLAG in queryState.flags && !record.didElevate())) {
        if (!cmd.startsWith("sudo ")) cmd += "sudo "
    } else if (Flag.CP_FLAG in queryState.flags && record.didElevate()) {
        cmd += "sudo -v && "
    } else if (Flag.CP_FLAG in queryState.flags && record.wasNeverElevated()) {
        cmd += "sudo -k && "
    }
    return cmd + record.cmd
}