// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zef extends zcf {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zef(aj4 aj4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // zcf
    public final void T(Status status, mu7 mu7Var) {
        switch (this.c) {
            case 0:
                t8h.b(status, mu7Var, this.d);
                break;
            default:
                super.T(status, mu7Var);
                break;
        }
    }

    @Override // zcf
    public final void V(Status status, ou7 ou7Var) {
        switch (this.c) {
            case 1:
                t8h.b(status, ou7Var, this.d);
                break;
            default:
                super.V(status, ou7Var);
                break;
        }
    }
}
