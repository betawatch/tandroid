// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ys5 extends m9a {
    public final Map K;
    public vw3 L;

    public ys5(re3 re3Var, dx3 dx3Var, ax3 ax3Var, Map map) {
        super(re3Var, dx3Var, ax3Var);
        this.K = map;
    }

    @Override // m9a
    public final ew4 q(ew4 ew4Var) {
        vw3 vw3Var;
        vw3 vw3Var2 = this.L;
        if (vw3Var2 == null) {
            vw3Var2 = ew4Var.x;
        }
        if (vw3Var2 != null && (vw3Var = (vw3) this.K.get(vw3Var2.c)) != null) {
            vw3Var2 = vw3Var;
        }
        es7 es7Var = ew4Var.m;
        es7 es7Var2 = null;
        if (es7Var != null) {
            cs7[] cs7VarArr = es7Var.a;
            int length = cs7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                cs7 cs7Var = cs7VarArr[i2];
                if ((cs7Var instanceof r29) && "com.apple.streaming.transportStreamTimestamp".equals(((r29) cs7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    cs7[] cs7VarArr2 = new cs7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            cs7VarArr2[i < i2 ? i : i - 1] = cs7VarArr[i];
                        }
                        i++;
                    }
                    es7Var2 = new es7(cs7VarArr2);
                }
            }
            if (vw3Var2 == ew4Var.x || es7Var != ew4Var.m) {
                dw4 a = ew4Var.a();
                a.w = vw3Var2;
                a.l = es7Var;
                ew4Var = new ew4(a);
            }
            return super.q(ew4Var);
        }
        es7Var = es7Var2;
        if (vw3Var2 == ew4Var.x) {
        }
        dw4 a2 = ew4Var.a();
        a2.w = vw3Var2;
        a2.l = es7Var;
        ew4Var = new ew4(a2);
        return super.q(ew4Var);
    }
}
