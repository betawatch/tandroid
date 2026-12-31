// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class zy5 extends lz5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = jy.a;
        long j = lz5.a;
        fh2 fh2Var = (fh2) unsafe.getObjectVolatile(this, j);
        gh2 gh2Var = fh2Var instanceof gh2 ? (gh2) fh2Var : null;
        if (gh2Var != null) {
            lz5 j2 = gh2Var.j();
            while (!j2.s()) {
                fh2 fh2Var2 = (fh2) jy.a.getObjectVolatile(j2, j);
                gh2 gh2Var2 = fh2Var2 instanceof gh2 ? (gh2) fh2Var2 : null;
                if (gh2Var2 != null) {
                    j2 = gh2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // lz5
    public final boolean s() {
        return this.d;
    }

    @Override // lz5
    public final boolean t() {
        return true;
    }
}
