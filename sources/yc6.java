// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yc6 extends ma {
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public yc6(int i, int i2, int i3, int i4, String str) {
        super(i, false);
        this.c = str;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }

    public static yc6 b(int i, String str) {
        return new yc6(4, 0, i, 0, str);
    }

    public static yc6 c(int i, int i2, String str) {
        return new yc6(3, i, i2, 0, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yc6)) {
            return false;
        }
        yc6 yc6Var = (yc6) obj;
        int i = yc6Var.a;
        int i2 = this.a;
        if (i != i2) {
            return false;
        }
        if (i2 == 3 && yc6Var.d != this.d) {
            return false;
        }
        if (i2 == 5 && yc6Var.f != this.f) {
            return false;
        }
        if ((i2 == 3 || i2 == 4) && yc6Var.e != this.e) {
            return false;
        }
        return !(i2 == 0 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) || TextUtils.equals(yc6Var.c, this.c);
    }
}
