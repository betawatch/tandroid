// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class x06 extends j16 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x06() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = cy.a;
        long j = j16.a;
        vi2 vi2Var = (vi2) unsafe.getObjectVolatile(this, j);
        wi2 wi2Var = vi2Var instanceof wi2 ? (wi2) vi2Var : null;
        if (wi2Var != null) {
            j16 j2 = wi2Var.j();
            while (!j2.s()) {
                vi2 vi2Var2 = (vi2) cy.a.getObjectVolatile(j2, j);
                wi2 wi2Var2 = vi2Var2 instanceof wi2 ? (wi2) vi2Var2 : null;
                if (wi2Var2 != null) {
                    j2 = wi2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // j16
    public final boolean s() {
        return this.d;
    }

    @Override // j16
    public final boolean t() {
        return true;
    }
}
