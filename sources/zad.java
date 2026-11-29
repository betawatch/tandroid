// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zad extends z8d {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zad(tb4 tb4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // z8d
    public final void T(Status status, zi7 zi7Var) {
        switch (this.c) {
            case 0:
                g3f.b(status, zi7Var, this.d);
                break;
            default:
                super.T(status, zi7Var);
                break;
        }
    }

    @Override // z8d
    public final void V(Status status, bj7 bj7Var) {
        switch (this.c) {
            case 1:
                g3f.b(status, bj7Var, this.d);
                break;
            default:
                super.V(status, bj7Var);
                break;
        }
    }
}
