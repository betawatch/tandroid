// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xt7 extends ja {
    public int c;
    public int d;
    public String e;
    public String f;
    public cu7 g;
    public int h;
    public boolean i;

    public static xt7 b(int i, String str, boolean z) {
        xt7 xt7Var = new xt7(1, true);
        xt7Var.c = i;
        xt7Var.e = str;
        xt7Var.i = z;
        return xt7Var;
    }

    public static xt7 c(int i, String str, String str2) {
        xt7 xt7Var = new xt7(5, true);
        xt7Var.c = i;
        xt7Var.e = str;
        xt7Var.f = str2;
        return xt7Var;
    }

    public static xt7 d(int i, String str) {
        xt7 xt7Var = new xt7(4, true);
        xt7Var.c = i;
        xt7Var.e = str;
        return xt7Var;
    }

    @Override // ja
    public final boolean a(ja jaVar) {
        if (this == jaVar) {
            return true;
        }
        if (xt7.class != jaVar.getClass()) {
            return false;
        }
        xt7 xt7Var = (xt7) jaVar;
        return this.c == xt7Var.c && this.d == xt7Var.d && this.h == xt7Var.h && this.i == xt7Var.i && Objects.equals(this.e, xt7Var.e) && Objects.equals(this.f, xt7Var.f) && this.g == xt7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xt7.class != obj.getClass()) {
            return false;
        }
        xt7 xt7Var = (xt7) obj;
        if (this.c != xt7Var.c || this.h != xt7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != xt7Var.d || !Objects.equals(this.e, xt7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, xt7Var.f)) {
                return false;
            }
        }
        return this.g == xt7Var.g;
    }
}
