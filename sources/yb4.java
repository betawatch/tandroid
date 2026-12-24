// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yb4 implements nyb, uf9 {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();
    public final Executor c;

    public yb4(Executor executor) {
        this.c = executor;
    }

    public final void a(jr4 jr4Var) {
        Executor executor = this.c;
        synchronized (this) {
            executor.getClass();
            if (!this.a.containsKey(wb3.class)) {
                this.a.put(wb3.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(wb3.class)).put(jr4Var, executor);
        }
    }
}
