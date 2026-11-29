// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v71 extends ka {
    public final int c;
    public String d;
    public String e;
    public int f;
    public long g;
    public int h;
    public boolean i;
    public boolean j;

    public v71(int i, String str) {
        super(i, true);
        this.c = -1;
        this.d = str;
    }

    public static v71 b(int i, long j, String str, int i2) {
        v71 v71Var = new v71(11);
        v71Var.f = i;
        v71Var.d = str;
        v71Var.g = j;
        v71Var.h = i2;
        v71Var.j = false;
        return v71Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || v71.class != obj.getClass()) {
                return false;
            }
            v71 v71Var = (v71) obj;
            int i = this.a;
            if (i != v71Var.a) {
                return false;
            }
            if (i != 9 && i != 10 && i != 8 && i != 4 && i != 2 && i != 0 && i != 13) {
                if (i == 3) {
                    return Objects.equals(this.d, v71Var.d);
                }
                if (i == 1) {
                    return Objects.equals(this.e, v71Var.e);
                }
                if (i == 11) {
                    if (this.f != v71Var.f || this.g != v71Var.g) {
                        return false;
                    }
                } else if (i != 7 || this.c != v71Var.c) {
                    return false;
                }
            }
        }
        return true;
    }

    public v71(int i, int i2) {
        super(7, true);
        this.c = i;
    }

    public v71(int i) {
        super(i, true);
        this.c = -1;
    }
}
