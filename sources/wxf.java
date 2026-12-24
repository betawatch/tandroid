// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class wxf implements Cloneable {
    public final xxf a;
    public xxf b;

    public wxf(xxf xxfVar) {
        this.a = xxfVar;
        if (xxfVar.g()) {
            vi6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (xxf) xxfVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xxf a() {
        xxf b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = szf.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new is2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final xxf b() {
        boolean g = this.b.g();
        xxf xxfVar = this.b;
        if (!g) {
            return xxfVar;
        }
        xxfVar.getClass();
        szf.c.a(xxfVar.getClass()).a(xxfVar);
        xxfVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        xxf xxfVar = (xxf) this.a.h(4, null);
        szf.c.a(xxfVar.getClass()).c(xxfVar, this.b);
        this.b = xxfVar;
    }

    public final Object clone() {
        wxf wxfVar = (wxf) this.a.h(5, null);
        wxfVar.b = b();
        return wxfVar;
    }
}
