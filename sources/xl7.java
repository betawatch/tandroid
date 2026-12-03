// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xl7 extends fy5 {
    public final long e;
    public final ArrayList f;
    public final ArrayList g;

    public xl7(int i, long j) {
        super(i, (byte) 1);
        this.e = j;
        this.f = new ArrayList();
        this.g = new ArrayList();
    }

    @Override // fy5
    public final String toString() {
        return fy5.e(this.b) + " leaves: " + Arrays.toString(this.f.toArray()) + " containers: " + Arrays.toString(this.g.toArray());
    }

    public final xl7 u(int i) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            xl7 xl7Var = (xl7) arrayList.get(i2);
            if (xl7Var.b == i) {
                return xl7Var;
            }
        }
        return null;
    }

    public final yl7 v(int i) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            yl7 yl7Var = (yl7) arrayList.get(i2);
            if (yl7Var.b == i) {
                return yl7Var;
            }
        }
        return null;
    }
}
