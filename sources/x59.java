// default package

import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x59 implements Comparator {
    public long a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        y59 y59Var = (y59) obj;
        y59 y59Var2 = (y59) obj2;
        if (this.a >= 0) {
            boolean z = y59Var.l;
            if (z != y59Var2.l) {
                return z ? -1 : 1;
            }
            boolean z2 = y59Var.P;
            if (z2 != y59Var2.P) {
                return z2 ? -1 : 1;
            }
            if (z2 && (i3 = y59Var.j) != (i4 = y59Var2.j)) {
                return i3 - i4;
            }
            i = y59Var.a.lastDrawnPosition;
            i2 = y59Var2.a.lastDrawnPosition;
        } else {
            boolean z3 = y59Var.l;
            if (z3 != y59Var2.l) {
                return z3 ? -1 : 1;
            }
            int i5 = y59Var.i;
            int i6 = y59Var2.i;
            if (i5 != i6) {
                return i6 - i5;
            }
            i = y59Var.a.lastDrawnPosition;
            i2 = y59Var2.a.lastDrawnPosition;
        }
        return i - i2;
    }
}
