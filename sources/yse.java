// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class yse {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(ob3 ob3Var, boolean z) {
        int i;
        i18 i18Var = new i18(16);
        boolean z2 = true;
        while (true) {
            i18Var.K(8);
            if (!ob3Var.d(i18Var.a, 0, 8, true)) {
                break;
            }
            long C = i18Var.C();
            int m = i18Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!ob3Var.d(i18Var.a, 8, 8, true)) {
                    break;
                }
                i18Var.M(16);
                C = i18Var.G();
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
                i18Var.K(4);
                ob3Var.d(i18Var.a, 0, 4, false);
                if (i18Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                ob3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    ob3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
