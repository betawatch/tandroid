// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vw4 implements g3b {
    public final TaskCompletionSource a;

    public vw4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // g3b
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // g3b
    public final boolean b(ib0 ib0Var) {
        int i = ib0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(ib0Var.a);
        return true;
    }
}
