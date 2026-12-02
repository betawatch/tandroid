// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
