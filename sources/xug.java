// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xug {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(og3 og3Var, boolean z) {
        int i;
        td8 td8Var = new td8(16);
        boolean z2 = true;
        while (true) {
            td8Var.K(8);
            if (!og3Var.e(td8Var.a, 0, 8, true)) {
                break;
            }
            long C = td8Var.C();
            int m = td8Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!og3Var.e(td8Var.a, 8, 8, true)) {
                    break;
                }
                td8Var.M(16);
                C = td8Var.G();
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
                td8Var.K(4);
                og3Var.e(td8Var.a, 0, 4, false);
                if (td8Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                og3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    og3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
