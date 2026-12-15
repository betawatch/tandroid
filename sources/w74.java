// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class w74 implements mob, k79 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public w74(Executor executor) {
        this.c = executor;
    }

    public final void a(lm4 lm4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(m93.class)) {
                this.a.put(m93.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(m93.class)).put(lm4Var, executor);
        }
    }
}
