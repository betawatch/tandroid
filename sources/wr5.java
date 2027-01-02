// default package

import android.graphics.Insets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wr5 {
    public static final wr5 e = new wr5(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public wr5(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static wr5 a(wr5 wr5Var, wr5 wr5Var2) {
        return b(Math.max(wr5Var.a, wr5Var2.a), Math.max(wr5Var.b, wr5Var2.b), Math.max(wr5Var.c, wr5Var2.c), Math.max(wr5Var.d, wr5Var2.d));
    }

    public static wr5 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new wr5(i, i2, i3, i4);
    }

    public static wr5 c(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public final Insets d() {
        return re.u(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wr5.class != obj.getClass()) {
            return false;
        }
        wr5 wr5Var = (wr5) obj;
        return this.d == wr5Var.d && this.a == wr5Var.a && this.c == wr5Var.c && this.b == wr5Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
