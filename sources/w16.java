// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class w16 extends i26 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w16() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = cy.a;
        long j = i26.a;
        hj2 hj2Var = (hj2) unsafe.getObjectVolatile(this, j);
        ij2 ij2Var = hj2Var instanceof ij2 ? (ij2) hj2Var : null;
        if (ij2Var != null) {
            i26 j2 = ij2Var.j();
            while (!j2.s()) {
                hj2 hj2Var2 = (hj2) cy.a.getObjectVolatile(j2, j);
                ij2 ij2Var2 = hj2Var2 instanceof ij2 ? (ij2) hj2Var2 : null;
                if (ij2Var2 != null) {
                    j2 = ij2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // i26
    public final boolean s() {
        return this.d;
    }

    @Override // i26
    public final boolean t() {
        return true;
    }
}
