// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xwg extends o9f {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xwg(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // o9f
    public final void P(Status status, u16 u16Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                h7h.a(status, u16Var, this.c);
                break;
        }
    }

    @Override // o9f
    public final void f(Status status, hc4 hc4Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                h7h.a(status, hc4Var, this.c);
                break;
        }
    }

    private final void T(Status status, hc4 hc4Var) {
    }

    private final void U(Status status, u16 u16Var) {
    }
}
