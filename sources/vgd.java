// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vgd extends ved {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vgd(ae4 ae4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // ved
    public final void T(Status status, xm7 xm7Var) {
        switch (this.c) {
            case 0:
                i9f.b(status, xm7Var, this.d);
                break;
            default:
                super.T(status, xm7Var);
                break;
        }
    }

    @Override // ved
    public final void V(Status status, zm7 zm7Var) {
        switch (this.c) {
            case 1:
                i9f.b(status, zm7Var, this.d);
                break;
            default:
                super.V(status, zm7Var);
                break;
        }
    }
}
