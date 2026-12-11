// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zwd implements Runnable {
    public final i2e a;
    public final n0e b;

    public zwd(i2e i2eVar, n0e n0eVar) {
        this.a = i2eVar;
        this.b = n0eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            n0e n0eVar = this.b;
            if (qxd.h.f(this.a, this, i2e.h(n0eVar))) {
                i2e.j(this.a);
            }
        }
    }
}
