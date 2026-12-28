// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w4f {
    public static v4f a(Object obj) {
        b05 b05Var = (b05) obj;
        v4f v4fVar = b05Var.unknownFields;
        if (v4fVar != v4f.f) {
            return v4fVar;
        }
        v4f v4fVar2 = new v4f(0, new int[8], new Object[8], true);
        b05Var.unknownFields = v4fVar2;
        return v4fVar2;
    }

    public static boolean b(int i, bh0 bh0Var, Object obj) {
        pm2 pm2Var = (pm2) bh0Var.d;
        int i2 = bh0Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            bh0Var.B(0);
            ((v4f) obj).c(i3 << 3, Long.valueOf(pm2Var.n()));
            return true;
        }
        if (i4 == 1) {
            bh0Var.B(1);
            ((v4f) obj).c((i3 << 3) | 1, Long.valueOf(pm2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((v4f) obj).c((i3 << 3) | 2, bh0Var.h());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw dz5.b();
            }
            bh0Var.B(5);
            ((v4f) obj).c((i3 << 3) | 5, Integer.valueOf(pm2Var.j()));
            return true;
        }
        v4f v4fVar = new v4f(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new dz5("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (bh0Var.c() != Integer.MAX_VALUE && b(i7, bh0Var, v4fVar)) {
        }
        if (i6 != bh0Var.a) {
            throw new dz5("Protocol message end-group tag did not match expected tag.");
        }
        if (v4fVar.e) {
            v4fVar.e = false;
        }
        ((v4f) obj).c(i5 | 3, v4fVar);
        return true;
    }
}
