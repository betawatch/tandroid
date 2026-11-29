// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wr7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public bs7 g;
    public int h;
    public boolean i;

    public static wr7 b(int i, String str, boolean z) {
        wr7 wr7Var = new wr7(1, true);
        wr7Var.c = i;
        wr7Var.e = str;
        wr7Var.i = z;
        return wr7Var;
    }

    public static wr7 c(int i, String str, String str2) {
        wr7 wr7Var = new wr7(5, true);
        wr7Var.c = i;
        wr7Var.e = str;
        wr7Var.f = str2;
        return wr7Var;
    }

    public static wr7 d(int i, String str) {
        wr7 wr7Var = new wr7(4, true);
        wr7Var.c = i;
        wr7Var.e = str;
        return wr7Var;
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        if (this == kaVar) {
            return true;
        }
        if (wr7.class != kaVar.getClass()) {
            return false;
        }
        wr7 wr7Var = (wr7) kaVar;
        return this.c == wr7Var.c && this.d == wr7Var.d && this.h == wr7Var.h && this.i == wr7Var.i && Objects.equals(this.e, wr7Var.e) && Objects.equals(this.f, wr7Var.f) && this.g == wr7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wr7.class != obj.getClass()) {
            return false;
        }
        wr7 wr7Var = (wr7) obj;
        if (this.c != wr7Var.c || this.h != wr7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != wr7Var.d || !Objects.equals(this.e, wr7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, wr7Var.f)) {
                return false;
            }
        }
        return this.g == wr7Var.g;
    }
}
