// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w45 implements vjb {
    public final TaskCompletionSource a;

    public w45(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // vjb
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // vjb
    public final boolean b(ad0 ad0Var) {
        int i = ad0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(ad0Var.a);
        return true;
    }
}
