// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vcc {
    public static ucc a(Object obj) {
        bw4 bw4Var = (bw4) obj;
        ucc uccVar = bw4Var.unknownFields;
        if (uccVar != ucc.f) {
            return uccVar;
        }
        ucc uccVar2 = new ucc(0, new int[8], new Object[8], true);
        bw4Var.unknownFields = uccVar2;
        return uccVar2;
    }

    public static boolean b(int i, cg0 cg0Var, Object obj) {
        cm2 cm2Var = (cm2) cg0Var.d;
        int i2 = cg0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            cg0Var.B(0);
            ((ucc) obj).c(i3 << 3, Long.valueOf(cm2Var.n()));
            return true;
        }
        if (i4 == 1) {
            cg0Var.B(1);
            ((ucc) obj).c((i3 << 3) | 1, Long.valueOf(cm2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((ucc) obj).c((i3 << 3) | 2, cg0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw wt5.b();
            }
            cg0Var.B(5);
            ((ucc) obj).c((i3 << 3) | 5, Integer.valueOf(cm2Var.j()));
            return true;
        }
        ucc uccVar = new ucc(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new wt5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (cg0Var.c() != Integer.MAX_VALUE && b(i7, cg0Var, uccVar)) {
        }
        if (i6 != cg0Var.a) {
            throw new wt5("Protocol message end-group tag did not match expected tag.");
        }
        if (uccVar.e) {
            uccVar.e = false;
        }
        ((ucc) obj).c(i5 | 3, uccVar);
        return true;
    }
}
