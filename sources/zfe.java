// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class zfe implements Cloneable {
    public final xhe a;
    public xhe b;

    public zfe(xhe xheVar) {
        this.a = xheVar;
        if (xheVar.m()) {
            ji6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (xhe) xheVar.d(4);
    }

    public final xhe a() {
        boolean m = this.b.m();
        xhe xheVar = this.b;
        if (m) {
            xheVar.getClass();
            dqe.c.a(xheVar.getClass()).zzf(xheVar);
            xheVar.j();
            xheVar = this.b;
        }
        xheVar.getClass();
        if (xhe.c(xheVar, true)) {
            return xheVar;
        }
        throw new pte();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        xhe xheVar = (xhe) this.a.d(4);
        dqe.c.a(xheVar.getClass()).zzg(xheVar, this.b);
        this.b = xheVar;
    }

    public final Object clone() {
        zfe zfeVar = (zfe) this.a.d(5);
        boolean m = this.b.m();
        xhe xheVar = this.b;
        if (m) {
            xheVar.getClass();
            dqe.c.a(xheVar.getClass()).zzf(xheVar);
            xheVar.j();
            xheVar = this.b;
        }
        zfeVar.b = xheVar;
        return zfeVar;
    }
}
