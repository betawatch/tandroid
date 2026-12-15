// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class vfe implements Cloneable {
    public final the a;
    public the b;

    public vfe(the theVar) {
        this.a = theVar;
        if (theVar.m()) {
            gi6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (the) theVar.d(4);
    }

    public final the a() {
        boolean m = this.b.m();
        the theVar = this.b;
        if (m) {
            theVar.getClass();
            zpe.c.a(theVar.getClass()).zzf(theVar);
            theVar.j();
            theVar = this.b;
        }
        theVar.getClass();
        if (the.c(theVar, true)) {
            return theVar;
        }
        throw new lte();
    }

    public final void b() {
        if (this.b.m()) {
            return;
        }
        the theVar = (the) this.a.d(4);
        zpe.c.a(theVar.getClass()).zzg(theVar, this.b);
        this.b = theVar;
    }

    public final Object clone() {
        vfe vfeVar = (vfe) this.a.d(5);
        boolean m = this.b.m();
        the theVar = this.b;
        if (m) {
            theVar.getClass();
            zpe.c.a(theVar.getClass()).zzf(theVar);
            theVar.j();
            theVar = this.b;
        }
        vfeVar.b = theVar;
        return vfeVar;
    }
}
