// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yx7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public dy7 g;
    public int h;
    public boolean i;

    public static yx7 b(int i, String str, boolean z) {
        yx7 yx7Var = new yx7(1, true);
        yx7Var.c = i;
        yx7Var.e = str;
        yx7Var.i = z;
        return yx7Var;
    }

    public static yx7 c(int i, String str, String str2) {
        yx7 yx7Var = new yx7(5, true);
        yx7Var.c = i;
        yx7Var.e = str;
        yx7Var.f = str2;
        return yx7Var;
    }

    public static yx7 d(int i, String str) {
        yx7 yx7Var = new yx7(4, true);
        yx7Var.c = i;
        yx7Var.e = str;
        return yx7Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (yx7.class != naVar.getClass()) {
            return false;
        }
        yx7 yx7Var = (yx7) naVar;
        return this.c == yx7Var.c && this.d == yx7Var.d && this.h == yx7Var.h && this.i == yx7Var.i && Objects.equals(this.e, yx7Var.e) && Objects.equals(this.f, yx7Var.f) && this.g == yx7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yx7.class != obj.getClass()) {
            return false;
        }
        yx7 yx7Var = (yx7) obj;
        if (this.c != yx7Var.c || this.h != yx7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != yx7Var.d || !Objects.equals(this.e, yx7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, yx7Var.f)) {
                return false;
            }
        }
        return this.g == yx7Var.g;
    }
}
