// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zei extends vdi implements Runnable {
    public final Runnable n;

    public zei(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // vdi
    public final String a() {
        return ss6.o("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (vdi.f.f(this, null, new odi(e))) {
                vdi.g(this);
            }
            throw e;
        }
    }
}
