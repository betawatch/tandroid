// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xqd implements Runnable {
    public final gwd a;
    public final mud b;

    public xqd(gwd gwdVar, mud mudVar) {
        this.a = gwdVar;
        this.b = mudVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.a == this) {
            mud mudVar = this.b;
            if (ord.h.f(this.a, this, gwd.h(mudVar))) {
                gwd.j(this.a);
            }
        }
    }
}
