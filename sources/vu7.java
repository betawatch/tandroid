// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vu7 extends z66 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public vu7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // z66
    public final String toString() {
        return z66.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final vu7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            vu7 vu7Var = (vu7) arrayList.get(i2);
            if (vu7Var.b == i) {
                return vu7Var;
            }
        }
        return null;
    }

    public final wu7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            wu7 wu7Var = (wu7) arrayList.get(i2);
            if (wu7Var.b == i) {
                return wu7Var;
            }
        }
        return null;
    }
}
