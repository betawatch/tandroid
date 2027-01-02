// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w71 extends na {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public w71(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static w71 b(int i, long j, String str, int i2) {
        w71 w71Var = new w71(11);
        w71Var.f = i;
        w71Var.d = str;
        w71Var.g = j;
        w71Var.h = i2;
        w71Var.j = false;
        return w71Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || w71.class != obj.getClass()) {
                return false;
            }
            w71 w71Var = (w71) obj;
            int i = this.a;
            if (i != w71Var.a) {
                return false;
            }
            if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                if (i == 3) {
                    return Objects.equals(this.d, w71Var.d);
                }
                if (i == 1) {
                    return Objects.equals(this.e, w71Var.e);
                }
                if (i == 11) {
                    if (this.f != w71Var.f || this.g != w71Var.g) {
                        return false;
                    }
                } else if (i != 7 || this.c != w71Var.c) {
                    return false;
                }
            }
        }
        return true;
    }

    public w71(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public w71(int i) {
        super(i, true);
        this.c = -1;
    }
}
