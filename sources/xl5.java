// default package

import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xl5 extends pz9 {
    public final Map K;
    public kt3 L;

    public xl5(z17 z17Var, st3 st3Var, pt3 pt3Var, Map map) {
        super(z17Var, st3Var, pt3Var);
        this.K = map;
    }

    @Override // pz9
    public final mr4 q(mr4 mr4Var) {
        kt3 kt3Var;
        kt3 kt3Var2 = this.L;
        if (kt3Var2 == null) {
            kt3Var2 = mr4Var.x;
        }
        if (kt3Var2 != null && (kt3Var = (kt3) this.K.get(kt3Var2.c)) != null) {
            kt3Var2 = kt3Var;
        }
        lk7 lk7Var = mr4Var.m;
        lk7 lk7Var2 = null;
        if (lk7Var != null) {
            jk7[] jk7VarArr = lk7Var.a;
            int length = jk7VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                jk7 jk7Var = jk7VarArr[i2];
                if ((jk7Var instanceof pt8) && "com.apple.streaming.transportStreamTimestamp".equals(((pt8) jk7Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    jk7[] jk7VarArr2 = new jk7[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            jk7VarArr2[i < i2 ? i : i - 1] = jk7VarArr[i];
                        }
                        i++;
                    }
                    lk7Var2 = new lk7(jk7VarArr2);
                }
            }
            if (kt3Var2 == mr4Var.x || lk7Var != mr4Var.m) {
                lr4 a = mr4Var.a();
                a.w = kt3Var2;
                a.l = lk7Var;
                mr4Var = new mr4(a);
            }
            return super.q(mr4Var);
        }
        lk7Var = lk7Var2;
        if (kt3Var2 == mr4Var.x) {
        }
        lr4 a2 = mr4Var.a();
        a2.w = kt3Var2;
        a2.l = lk7Var;
        mr4Var = new mr4(a2);
        return super.q(mr4Var);
    }
}
