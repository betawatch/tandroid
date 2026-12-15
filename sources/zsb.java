// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zsb {
    public static final zsb e = new zsb(false, new wsb(TLObject.FLAG_31, -2147483647), ctb.U, 0.0f);
    public final boolean a;
    public final wsb b;
    public final osb c;
    public final float d;

    public zsb(boolean z, wsb wsbVar, osb osbVar, float f) {
        this.a = z;
        this.b = wsbVar;
        this.c = osbVar;
        this.d = f;
    }

    public final osb a(boolean z) {
        osb osbVar = ctb.U;
        osb osbVar2 = this.c;
        return osbVar2 != osbVar ? osbVar2 : this.d == 0.0f ? z ? ctb.V : ctb.W : ctb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zsb.class != obj.getClass()) {
            return false;
        }
        zsb zsbVar = (zsb) obj;
        return this.c.equals(zsbVar.c) && this.b.equals(zsbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
