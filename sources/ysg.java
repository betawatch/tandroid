// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ysg {
    public static ys7 a(og3 og3Var, boolean z, boolean z2) {
        ys7 T = new al3((byte) 12).T(og3Var, !z ? wx5.b : z2 ? wx5.c : null, 0);
        if (T == null || T.a.length == 0) {
            return null;
        }
        return T;
    }

    public static ts4 b(td8 td8Var) {
        td8Var.O(1);
        int D = td8Var.D();
        long j = td8Var.b + D;
        int i = D / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long u = td8Var.u();
            if (u == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = u;
            jArr2[i2] = td8Var.u();
            td8Var.O(2);
            i2++;
        }
        td8Var.O((int) (j - td8Var.b));
        return new ts4(jArr, jArr2, (byte) 0);
    }
}
