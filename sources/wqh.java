// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class wqh {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(td3 td3Var, boolean z) {
        int i;
        r88 r88Var = new r88(16);
        boolean z2 = true;
        while (true) {
            r88Var.K(8);
            if (!td3Var.i(r88Var.a, 0, 8, true)) {
                break;
            }
            long C = r88Var.C();
            int m = r88Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!td3Var.i(r88Var.a, 8, 8, true)) {
                    break;
                }
                r88Var.M(16);
                C = r88Var.G();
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
                r88Var.K(4);
                td3Var.i(r88Var.a, 0, 4, false);
                if (r88Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                td3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    td3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
