// default package

import java.util.Comparator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yc9 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        zc9 zc9Var = (zc9) obj;
        zc9 zc9Var2 = (zc9) obj2;
        if (this.a >= 0) {
            boolean z = zc9Var.l;
            if (z != zc9Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = zc9Var.P;
            if (z2 != zc9Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = zc9Var.j) != (i4 = zc9Var2.j)) {
                return i3 - i4;
            }
            i = zc9Var.a.lastDrawnPosition;
            i2 = zc9Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = zc9Var.l;
            if (z3 != zc9Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = zc9Var.i;
            int i6 = zc9Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = zc9Var.a.lastDrawnPosition;
            i2 = zc9Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
