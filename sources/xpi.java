// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xpi extends toi implements Runnable {
    public final Runnable n;

    public xpi(Runnable runnable) {
        runnable.getClass();
        this.n = runnable;
    }

    @Override // toi
    public final String a() {
        return tm6.p("task=[", this.n.toString(), "]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.n.run();
        } catch (Error | RuntimeException e) {
            if (toi.f.f(this, null, new moi(e))) {
                toi.g(this);
            }
            throw e;
        }
    }
}
