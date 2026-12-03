// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zxe extends lad {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zxe(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // lad
    public final void P(Status status, jt5 jt5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                p6f.a(status, jt5Var, this.c);
                break;
        }
    }

    @Override // lad
    public final void f(Status status, o74 o74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                p6f.a(status, o74Var, this.c);
                break;
        }
    }

    private final void T(Status status, o74 o74Var) {
    }

    private final void U(Status status, jt5 jt5Var) {
    }
}
