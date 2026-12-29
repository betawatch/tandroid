// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w05 implements kab {
    public final TaskCompletionSource a;

    public w05(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // kab
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // kab
    public final boolean b(kc0 kc0Var) {
        int i = kc0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(kc0Var.a);
        return true;
    }
}
