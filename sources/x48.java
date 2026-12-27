// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x48 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public c58 g;
    public int h;
    public boolean i;

    public static x48 b(int i, String str, boolean z) {
        x48 x48Var = new x48(1, true);
        x48Var.c = i;
        x48Var.e = str;
        x48Var.i = z;
        return x48Var;
    }

    public static x48 c(int i, String str, String str2) {
        x48 x48Var = new x48(5, true);
        x48Var.c = i;
        x48Var.e = str;
        x48Var.f = str2;
        return x48Var;
    }

    public static x48 d(int i, String str) {
        x48 x48Var = new x48(4, true);
        x48Var.c = i;
        x48Var.e = str;
        return x48Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (x48.class != naVar.getClass()) {
            return false;
        }
        x48 x48Var = (x48) naVar;
        return this.c == x48Var.c && this.d == x48Var.d && this.h == x48Var.h && this.i == x48Var.i && Objects.equals(this.e, x48Var.e) && Objects.equals(this.f, x48Var.f) && this.g == x48Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x48.class != obj.getClass()) {
            return false;
        }
        x48 x48Var = (x48) obj;
        if (this.c != x48Var.c || this.h != x48Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != x48Var.d || !Objects.equals(this.e, x48Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, x48Var.f)) {
                return false;
            }
        }
        return this.g == x48Var.g;
    }
}
