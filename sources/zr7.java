// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zr7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ oy2 c;

    public zr7(oy2 oy2Var, fd3 fd3Var, Executor executor) {
        this.c = oy2Var;
        this.a = new WeakReference(fd3Var);
        this.b = executor;
    }
}
