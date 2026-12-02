// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class zoe {
    public static final Object a(long j, wy2 wy2Var) {
        if (j > 0) {
            vb1 vb1Var = new vb1(1, rwe.a(wy2Var));
            vb1Var.s();
            if (j < Long.MAX_VALUE) {
                b(vb1Var.e).b(j, vb1Var);
            }
            Object q = vb1Var.q();
            if (q == sz2.a) {
                return q;
            }
        }
        return gfc.a;
    }

    public static final vf3 b(jz2 jz2Var) {
        hz2 hz2Var = jz2Var.get(gl2.b);
        vf3 vf3Var = hz2Var instanceof vf3 ? (vf3) hz2Var : null;
        return vf3Var == null ? ad3.a : vf3Var;
    }
}
