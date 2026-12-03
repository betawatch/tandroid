// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class zue {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(bd3 bd3Var, boolean z) {
        int i;
        c38 c38Var = new c38(16);
        boolean z2 = true;
        while (true) {
            c38Var.K(8);
            if (!bd3Var.d(c38Var.a, 0, 8, true)) {
                break;
            }
            long C = c38Var.C();
            int m = c38Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!bd3Var.d(c38Var.a, 8, 8, true)) {
                    break;
                }
                c38Var.M(16);
                C = c38Var.G();
                i = 16;
            }
            long j = i;
            if (C < j) {
                break;
            }
            int i2 = (int) (C - j);
            if (z2) {
                if (m != 1718909296 || i2 < 8) {
                    break;
                }
                c38Var.K(4);
                bd3Var.d(c38Var.a, 0, 4, false);
                if (c38Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                bd3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    bd3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
