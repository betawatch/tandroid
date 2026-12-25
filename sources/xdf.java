// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xdf extends oqd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xdf(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // oqd
    public final void P(Status status, a26 a26Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                fnf.a(status, a26Var, this.c);
                break;
        }
    }

    @Override // oqd
    public final void f(Status status, nc4 nc4Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                fnf.a(status, nc4Var, this.c);
                break;
        }
    }

    private final void T(Status status, nc4 nc4Var) {
    }

    private final void U(Status status, a26 a26Var) {
    }
}
