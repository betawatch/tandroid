// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class x5g implements Cloneable {
    public final y5g a;
    public y5g b;

    public x5g(y5g y5gVar) {
        this.a = y5gVar;
        if (y5gVar.g()) {
            to6.k("Default instance must be immutable.");
            throw null;
        }
        this.b = (y5g) y5gVar.h(4, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        if (r2 != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y5g a() {
        y5g b = b();
        byte byteValue = ((Byte) b.h(1, null)).byteValue();
        if (byteValue != 1) {
            if (byteValue != 0) {
                boolean f = t7g.c.a(b.getClass()).f(b);
                b.h(2, true == f ? b : null);
            }
            throw new qu2("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        }
        return b;
    }

    public final y5g b() {
        boolean g = this.b.g();
        y5g y5gVar = this.b;
        if (!g) {
            return y5gVar;
        }
        y5gVar.getClass();
        t7g.c.a(y5gVar.getClass()).a(y5gVar);
        y5gVar.d();
        return this.b;
    }

    public final void c() {
        if (this.b.g()) {
            return;
        }
        y5g y5gVar = (y5g) this.a.h(4, null);
        t7g.c.a(y5gVar.getClass()).c(y5gVar, this.b);
        this.b = y5gVar;
    }

    public final Object clone() {
        x5g x5gVar = (x5g) this.a.h(5, null);
        x5gVar.b = b();
        return x5gVar;
    }
}
