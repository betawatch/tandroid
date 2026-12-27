// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class w8h {
    public static final Object a(Task task, u26 u26Var) {
        if (!task.isComplete()) {
            td1 td1Var = new td1(1, uxg.a(u26Var));
            td1Var.s();
            task.addOnCompleteListener(dv3.b, new zl8(td1Var, (byte) 26));
            return td1Var.q();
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
