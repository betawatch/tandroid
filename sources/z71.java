// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z71 extends ma {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public z71(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static z71 b(int i, long j, String str, int i2) {
        z71 z71Var = new z71(11);
        z71Var.f = i;
        z71Var.d = str;
        z71Var.g = j;
        z71Var.h = i2;
        z71Var.j = false;
        return z71Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || z71.class != obj.getClass()) {
                return false;
            }
            z71 z71Var = (z71) obj;
            int i = this.a;
            if (i != z71Var.a) {
                return false;
            }
            if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                if (i == 3) {
                    return Objects.equals(this.d, z71Var.d);
                }
                if (i == 1) {
                    return Objects.equals(this.e, z71Var.e);
                }
                if (i == 11) {
                    if (this.f != z71Var.f || this.g != z71Var.g) {
                        return false;
                    }
                } else if (i != 7 || this.c != z71Var.c) {
                    return false;
                }
            }
        }
        return true;
    }

    public z71(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public z71(int i) {
        super(i, true);
        this.c = -1;
    }
}
