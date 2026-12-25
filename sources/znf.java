// default package

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class znf {
    public static final Object a(Task task, y26 y26Var) {
        if (!task.isComplete()) {
            xd1 xd1Var = new xd1(1, fdf.a(y26Var));
            xd1Var.s();
            task.addOnCompleteListener(hv3.b, new r29(xd1Var, (byte) 19));
            return xd1Var.q();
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
