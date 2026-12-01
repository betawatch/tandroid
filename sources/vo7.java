// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
