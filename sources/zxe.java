// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
    public final void P(Status status, lt5 lt5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                p6f.a(status, lt5Var, this.c);
                break;
        }
    }

    @Override // lad
    public final void f(Status status, p74 p74Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                p6f.a(status, p74Var, this.c);
                break;
        }
    }

    private final void T(Status status, p74 p74Var) {
    }

    private final void U(Status status, lt5 lt5Var) {
    }
}
