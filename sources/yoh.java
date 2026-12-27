// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class yoh implements Cloneable {
    public final zoh a;
    public zoh b;

    public yoh(zoh zohVar) {
        this.a = zohVar;
        if (zohVar.g()) {
            no6.j("Default instance must be immutable.");
            throw null;
        }
        this.b = (zoh) zohVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zoh a() {
        zoh b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = uqh.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new ju2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final zoh b() {
        boolean g = this.b.g();
        zoh zohVar = this.b;
        if (!g) {
            return zohVar;
        }
        zohVar.getClass();
        uqh.c.a(zohVar.getClass()).a(zohVar);
        zohVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        zoh zohVar = (zoh) this.a.h(4, null);
        uqh.c.a(zohVar.getClass()).d(zohVar, this.b);
        this.b = zohVar;
    }

    public final Object clone() {
        yoh yohVar = (yoh) this.a.h(5, null);
        yohVar.b = b();
        return yohVar;
    }
}
