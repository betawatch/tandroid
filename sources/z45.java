// default package

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class z45 implements djb {
    public final TaskCompletionSource a;

    public z45(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // djb
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // djb
    public final boolean b(cd0 cd0Var) {
        int i = cd0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(cd0Var.a);
        return true;
    }
}
