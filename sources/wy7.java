// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wy7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ n03 c;

    public wy7(n03 n03Var, of3 of3Var, Executor executor) {
        this.c = n03Var;
        this.a = new WeakReference(of3Var);
        this.b = executor;
    }
}
