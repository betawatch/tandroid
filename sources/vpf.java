// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vpf extends rof implements Runnable {
    public final Runnable n;

    public vpf(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // rof
    public final String a() {
        return wx6.o("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (rof.f.f(this, null, new kof(e))) {
                rof.g(this);
            }
            throw e;
        }
    }
}
