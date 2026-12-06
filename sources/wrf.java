// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class wrf implements Cloneable {
    public final xrf a;
    public xrf b;

    public wrf(xrf xrfVar) {
        this.a = xrfVar;
        if (xrfVar.g()) {
            eg6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (xrf) xrfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xrf a() {
        xrf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = stf.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new ur2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final xrf b() {
        boolean g = this.b.g();
        xrf xrfVar = this.b;
        if (!g) {
            return xrfVar;
        }
        xrfVar.getClass();
        stf.c.a(xrfVar.getClass()).a(xrfVar);
        xrfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        xrf xrfVar = (xrf) this.a.h(4, null);
        stf.c.a(xrfVar.getClass()).d(xrfVar, this.b);
        this.b = xrfVar;
    }

    public final Object clone() {
        wrf wrfVar = (wrf) this.a.h(5, null);
        wrfVar.b = b();
        return wrfVar;
    }
}
