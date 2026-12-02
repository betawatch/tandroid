// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vo7 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ cx2 c;

    public vo7(cx2 cx2Var, qb3 qb3Var, Executor executor) {
        this.c = cx2Var;
        this.a = new WeakReference(qb3Var);
        this.b = executor;
    }
}
