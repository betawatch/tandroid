// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class yqe {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(lb3 lb3Var, boolean z) {
        int i;
        b08 b08Var = new b08(16);
        boolean z2 = true;
        while (true) {
            b08Var.K(8);
            if (!lb3Var.d(b08Var.a, 0, 8, true)) {
                break;
            }
            long C = b08Var.C();
            int m = b08Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!lb3Var.d(b08Var.a, 8, 8, true)) {
                    break;
                }
                b08Var.M(16);
                C = b08Var.G();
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
                b08Var.K(4);
                lb3Var.d(b08Var.a, 0, 4, false);
                if (b08Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                lb3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    lb3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
