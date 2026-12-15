// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class xfe implements Cloneable {
    public final vhe a;
    public vhe b;

    public xfe(vhe vheVar) {
        this.a = vheVar;
        if (vheVar.m()) {
            hi6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (vhe) vheVar.d(4);
    }

    public final vhe a() {
        boolean m = this.b.m();
        vhe vheVar = this.b;
        if (m) {
            vheVar.getClass();
            bqe.c.a(vheVar.getClass()).zzf(vheVar);
            vheVar.j();
            vheVar = this.b;
        }
        vheVar.getClass();
        if (vhe.c(vheVar, true)) {
            return vheVar;
        }
        throw new nte();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        vhe vheVar = (vhe) this.a.d(4);
        bqe.c.a(vheVar.getClass()).zzg(vheVar, this.b);
        this.b = vheVar;
    }

    public final Object clone() {
        xfe xfeVar = (xfe) this.a.d(5);
        boolean m = this.b.m();
        vhe vheVar = this.b;
        if (m) {
            vheVar.getClass();
            bqe.c.a(vheVar.getClass()).zzf(vheVar);
            vheVar.j();
            vheVar = this.b;
        }
        xfeVar.b = vheVar;
        return xfeVar;
    }
}
