// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wlb {
    public static final wlb e = new wlb(false, new tlb(TLObject.FLAG_31, -2147483647), zlb.U, 0.0f);
    public final boolean a;
    public final tlb b;
    public final llb c;
    public final float d;

    public wlb(boolean z, tlb tlbVar, llb llbVar, float f) {
        this.a = z;
        this.b = tlbVar;
        this.c = llbVar;
        this.d = f;
    }

    public final llb a(boolean z) {
        llb llbVar = zlb.U;
        llb llbVar2 = this.c;
        return llbVar2 != llbVar ? llbVar2 : this.d == 0.0f ? z ? zlb.V : zlb.W : zlb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wlb.class != obj.getClass()) {
            return false;
        }
        wlb wlbVar = (wlb) obj;
        return this.c.equals(wlbVar.c) && this.b.equals(wlbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
