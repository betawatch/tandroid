// default package

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
