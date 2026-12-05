// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wfd extends wdd {
    public final /* synthetic */ byte c;
    public final /* synthetic */ TaskCompletionSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wfd(sd4 sd4Var, TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 0);
        this.c = b;
        this.d = taskCompletionSource;
    }

    @Override // wdd
    public final void T(Status status, ll7 ll7Var) {
        switch (this.c) {
            case 0:
                i8f.b(status, ll7Var, this.d);
                break;
            default:
                super.T(status, ll7Var);
                break;
        }
    }

    @Override // wdd
    public final void V(Status status, nl7 nl7Var) {
        switch (this.c) {
            case 1:
                i8f.b(status, nl7Var, this.d);
                break;
            default:
                super.V(status, nl7Var);
                break;
        }
    }
}
