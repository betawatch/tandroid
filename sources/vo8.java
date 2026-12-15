// default package

import android.util.SparseBooleanArray;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vo8 {
    public static final io4 b;
    public static final io4 c;
    public final w41 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i : new int[]{16, 17, 18, 21, 22, 23, 28, 30}) {
            o7f.p(!false);
            sparseBooleanArray.append(i, true);
        }
        o7f.p(!false);
        b = new io4(sparseBooleanArray);
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
        for (int i2 : new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 19, 31, 20, 24, 25, 33, 26, 34, 35, 27, 29, 32}) {
            o7f.p(!false);
            sparseBooleanArray2.append(i2, true);
        }
        o7f.p(!false);
        c = new io4(sparseBooleanArray2);
    }

    public vo8(wo8 wo8Var) {
        w41 w41Var = new w41();
        this.a = w41Var;
        w41Var.c(wo8Var.a);
    }

    public final void a(int i, boolean z) {
        if (z) {
            this.a.b(i);
        }
    }

    public final wo8 b() {
        return new wo8(this.a.f());
    }

    public vo8() {
        this.a = new w41();
    }
}
