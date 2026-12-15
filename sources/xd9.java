// default package

import java.util.Comparator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xd9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        yd9 yd9Var = (yd9) obj;
        yd9 yd9Var2 = (yd9) obj2;
        if (this.a >= 0) {
            boolean z = yd9Var.l;
            if (z != yd9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = yd9Var.P;
            if (z2 != yd9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = yd9Var.j) != (i4 = yd9Var2.j)) {
                return i3 - i4;
            }
            i = yd9Var.a.lastDrawnPosition;
            i2 = yd9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = yd9Var.l;
            if (z3 != yd9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = yd9Var.i;
            int i6 = yd9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = yd9Var.a.lastDrawnPosition;
            i2 = yd9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
