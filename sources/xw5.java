// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class xw5 extends jx5 {
    public final boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw5() {
        super(true);
        boolean z = true;
        y(null);
        Unsafe unsafe = iy.a;
        long j = jx5.a;
        kg2 kg2Var = (kg2) unsafe.getObjectVolatile(this, j);
        lg2 lg2Var = kg2Var instanceof lg2 ? (lg2) kg2Var : null;
        if (lg2Var != null) {
            jx5 j2 = lg2Var.j();
            while (!j2.s()) {
                kg2 kg2Var2 = (kg2) iy.a.getObjectVolatile(j2, j);
                lg2 lg2Var2 = kg2Var2 instanceof lg2 ? (lg2) kg2Var2 : null;
                if (lg2Var2 != null) {
                    j2 = lg2Var2.j();
                }
            }
            this.d = z;
        }
        z = false;
        this.d = z;
    }

    @Override // jx5
    public final boolean s() {
        return this.d;
    }

    @Override // jx5
    public final boolean t() {
        return true;
    }
}
