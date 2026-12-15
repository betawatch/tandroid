// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wz4 implements lab {
    public final TaskCompletionSource a;

    public wz4(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // lab
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // lab
    public final boolean b(rb0 rb0Var) {
        int i = rb0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(rb0Var.a);
        return true;
    }
}
