// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z2g extends v1g implements Runnable {
    public final Runnable n;

    public z2g(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // v1g
    public final String a() {
        return ny6.m("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (v1g.f.f(this, null, new o1g(e))) {
                v1g.g(this);
            }
            throw e;
        }
    }
}
