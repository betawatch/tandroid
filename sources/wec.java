// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wec {
    public static vec a(Object obj) {
        yw4 yw4Var = (yw4) obj;
        vec vecVar = yw4Var.unknownFields;
        if (vecVar != vec.f) {
            return vecVar;
        }
        vec vecVar2 = new vec(0, new int[8], new Object[8], true);
        yw4Var.unknownFields = vecVar2;
        return vecVar2;
    }

    public static boolean b(int i, mf0 mf0Var, Object obj) {
        yl2 yl2Var = (yl2) mf0Var.d;
        int i2 = mf0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            mf0Var.B(0);
            ((vec) obj).c(i3 << 3, Long.valueOf(yl2Var.n()));
            return true;
        }
        if (i4 == 1) {
            mf0Var.B(1);
            ((vec) obj).c((i3 << 3) | 1, Long.valueOf(yl2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((vec) obj).c((i3 << 3) | 2, mf0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw cv5.b();
            }
            mf0Var.B(5);
            ((vec) obj).c((i3 << 3) | 5, Integer.valueOf(yl2Var.j()));
            return true;
        }
        vec vecVar = new vec(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new cv5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (mf0Var.c() != Integer.MAX_VALUE && b(i7, mf0Var, vecVar)) {
        }
        if (i6 != mf0Var.a) {
            throw new cv5("Protocol message end-group tag did not match expected tag.");
        }
        if (vecVar.e) {
            vecVar.e = false;
        }
        ((vec) obj).c(i5 | 3, vecVar);
        return true;
    }
}
