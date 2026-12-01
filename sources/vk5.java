// default package

import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vk5 extends rx9 {
    public final Map K;
    public ps3 L;

    public vk5(v07 v07Var, xs3 xs3Var, us3 us3Var, Map map) {
        super(v07Var, xs3Var, us3Var);
        this.K = map;
    }

    @Override // rx9
    public final kq4 q(kq4 kq4Var) {
        ps3 ps3Var;
        ps3 ps3Var2 = this.L;
        if (ps3Var2 == null) {
            ps3Var2 = kq4Var.x;
        }
        if (ps3Var2 != null && (ps3Var = (ps3) this.K.get(ps3Var2.c)) != null) {
            ps3Var2 = ps3Var;
        }
        gj7 gj7Var = kq4Var.m;
        gj7 gj7Var2 = null;
        if (gj7Var != null) {
            ej7[] ej7VarArr = gj7Var.a;
            int length = ej7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                ej7 ej7Var = ej7VarArr[i2];
                if ((ej7Var instanceof pr8) && "com.apple.streaming.transportStreamTimestamp".equals(((pr8) ej7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    ej7[] ej7VarArr2 = new ej7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            ej7VarArr2[i < i2 ? i : i - 1] = ej7VarArr[i];
                        }
                        i++;
                    }
                    gj7Var2 = new gj7(ej7VarArr2);
                }
            }
            if (ps3Var2 == kq4Var.x || gj7Var != kq4Var.m) {
                jq4 a = kq4Var.a();
                a.w = ps3Var2;
                a.l = gj7Var;
                kq4Var = new kq4(a);
            }
            return super.q(kq4Var);
        }
        gj7Var = gj7Var2;
        if (ps3Var2 == kq4Var.x) {
        }
        jq4 a2 = kq4Var.a();
        a2.w = ps3Var2;
        a2.l = gj7Var;
        kq4Var = new kq4(a2);
        return super.q(kq4Var);
    }
}
