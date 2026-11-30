// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zve extends j8d {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zve(TaskCompletionSource taskCompletionSource, byte b) {
        super((byte) 13);
        this.b = b;
        this.c = taskCompletionSource;
    }

    @Override // j8d
    public final void P(Status status, tr5 tr5Var) {
        switch (this.b) {
            case 0:
                break;
            default:
                status.getClass();
                n4f.a(status, tr5Var, this.c);
                break;
        }
    }

    @Override // j8d
    public final void f(Status status, y54 y54Var) {
        switch (this.b) {
            case 0:
                status.getClass();
                n4f.a(status, y54Var, this.c);
                break;
        }
    }

    private final void T(Status status, y54 y54Var) {
    }

    private final void U(Status status, tr5 tr5Var) {
    }
}
