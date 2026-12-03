// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class y64 implements ckb, n39 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public y64(Executor executor) {
        this.c = executor;
    }

    public final void a(el4 el4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(q83.class)) {
                this.a.put(q83.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(q83.class)).put(el4Var, executor);
        }
    }
}
