// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class wyh {
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(ec3 ec3Var, boolean z) {
        int i;
        h48 h48Var = new h48(16);
        boolean z2 = true;
        while (true) {
            h48Var.K(8);
            if (!ec3Var.f(h48Var.a, 0, 8, true)) {
                break;
            }
            long C = h48Var.C();
            int m = h48Var.m();
            if (C != 1) {
                i = 8;
            } else {
                if (!ec3Var.f(h48Var.a, 8, 8, true)) {
                    break;
                }
                h48Var.M(16);
                C = h48Var.G();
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
                h48Var.K(4);
                ec3Var.f(h48Var.a, 0, 4, false);
                if (h48Var.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    break;
                }
                ec3Var.a(i2 - 4, false);
                z2 = false;
            } else {
                if (m == 1836086884) {
                    break;
                }
                if (i2 != 0) {
                    ec3Var.a(i2, false);
                }
            }
        }
        return false;
    }
}
