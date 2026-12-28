// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class yzh {
    public static final Object a(Task task, ex5 ex5Var) {
        if (!task.isComplete()) {
            lc1 lc1Var = new lc1(1, dph.a(ex5Var));
            lc1Var.s();
            task.addOnCompleteListener(cs3.b, new afe(lc1Var, (byte) 0));
            return lc1Var.q();
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }
}
