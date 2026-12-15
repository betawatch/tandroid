// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xr7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ oy2 c;

    public xr7(oy2 oy2Var, fd3 fd3Var, Executor executor) {
        this.c = oy2Var;
        this.a = new WeakReference(fd3Var);
        this.b = executor;
    }
}
