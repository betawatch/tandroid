// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class w74 implements kob, i79 {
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
