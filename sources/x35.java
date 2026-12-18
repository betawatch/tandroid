// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x35 implements eib {
    public final TaskCompletionSource a;

    public x35(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // eib
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // eib
    public final boolean b(cc0 cc0Var) {
        int i = cc0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(cc0Var.a);
        return true;
    }
}
