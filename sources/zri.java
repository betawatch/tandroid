// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class zri implements Cloneable {
    public final asi a;
    public asi b;

    public zri(asi asiVar) {
        this.a = asiVar;
        if (asiVar.g()) {
            qf6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (asi) asiVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final asi a() {
        asi b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = vti.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new gq2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final asi b() {
        boolean g = this.b.g();
        asi asiVar = this.b;
        if (!g) {
            return asiVar;
        }
        asiVar.getClass();
        vti.c.a(asiVar.getClass()).a(asiVar);
        asiVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        asi asiVar = (asi) this.a.h(4, null);
        vti.c.a(asiVar.getClass()).c(asiVar, this.b);
        this.b = asiVar;
    }

    public final Object clone() {
        zri zriVar = (zri) this.a.h(5, null);
        zriVar.b = b();
        return zriVar;
    }
}
