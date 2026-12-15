// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class waf {
    public static final Object a(Task task, tw5 tw5Var) {
        if (!task.isComplete()) {
            jc1 jc1Var = new jc1(1, t0f.a(tw5Var));
            jc1Var.s();
            task.addOnCompleteListener(kr3.b, new uz8(jc1Var, (byte) 18));
            return jc1Var.q();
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
