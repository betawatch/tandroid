// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ykf extends ujf implements Runnable {
    public final Runnable n;

    public ykf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // ujf
    public final String a() {
        return te4.y("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (ujf.f.f(this, null, new njf(e))) {
                ujf.g(this);
            }
            throw e;
        }
    }
}
