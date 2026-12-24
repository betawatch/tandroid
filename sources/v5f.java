// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class v5f extends hid {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v5f(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // hid
    public final void P(Status status, mw5 mw5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                oef.a(status, mw5Var, this.c);
                break;
        }
    }

    @Override // hid
    public final void f(Status status, j84 j84Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                oef.a(status, j84Var, this.c);
                break;
        }
    }

    private final void T(Status status, j84 j84Var) {
    }

    private final void U(Status status, mw5 mw5Var) {
    }
}
