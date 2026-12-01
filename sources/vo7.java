// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
