// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class znf implements Cloneable {
    public final aof a;
    public aof b;

    public znf(aof aofVar) {
        this.a = aofVar;
        if (aofVar.g()) {
            wd6.i("Default instance must be immutable.");
            throw null;
        }
        this.b = (aof) aofVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final aof a() {
        aof b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean g = vpf.c.a(b.getClass()).g(b);
                b.h(2, true == g ? b : null);
            }
            throw new jq2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final aof b() {
        boolean g = this.b.g();
        aof aofVar = this.b;
        if (!g) {
            return aofVar;
        }
        aofVar.getClass();
        vpf.c.a(aofVar.getClass()).a(aofVar);
        aofVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        aof aofVar = (aof) this.a.h(4, null);
        vpf.c.a(aofVar.getClass()).c(aofVar, this.b);
        this.b = aofVar;
    }

    public final Object clone() {
        znf znfVar = (znf) this.a.h(5, null);
        znfVar.b = b();
        return znfVar;
    }
}
