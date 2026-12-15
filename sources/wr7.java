// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wr7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ oy2 c;

    public wr7(oy2 oy2Var, fd3 fd3Var, Executor executor) {
        this.c = oy2Var;
        this.a = new WeakReference(fd3Var);
        this.b = executor;
    }
}
