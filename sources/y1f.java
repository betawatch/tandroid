// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y1f extends ked {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y1f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // ked
    public final void P(Status status, xv5 xv5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                taf.a(status, xv5Var, this.c);
                break;
        }
    }

    @Override // ked
    public final void f(Status status, j84 j84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                taf.a(status, j84Var, this.c);
                break;
        }
    }

    private final void T(Status status, j84 j84Var) {
    }

    private final void U(Status status, xv5 xv5Var) {
    }
}
