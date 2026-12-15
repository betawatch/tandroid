// default package

import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xx7 extends na {
    public int c;
    public int d;
    public String e;
    public String f;
    public cy7 g;
    public int h;
    public boolean i;

    public static xx7 b(int i, String str, boolean z) {
        xx7 xx7Var = new xx7(1, true);
        xx7Var.c = i;
        xx7Var.e = str;
        xx7Var.i = z;
        return xx7Var;
    }

    public static xx7 c(int i, String str, String str2) {
        xx7 xx7Var = new xx7(5, true);
        xx7Var.c = i;
        xx7Var.e = str;
        xx7Var.f = str2;
        return xx7Var;
    }

    public static xx7 d(int i, String str) {
        xx7 xx7Var = new xx7(4, true);
        xx7Var.c = i;
        xx7Var.e = str;
        return xx7Var;
    }

    @Override // na
    public final boolean a(na naVar) {
        if (this == naVar) {
            return true;
        }
        if (xx7.class != naVar.getClass()) {
            return false;
        }
        xx7 xx7Var = (xx7) naVar;
        return this.c == xx7Var.c && this.d == xx7Var.d && this.h == xx7Var.h && this.i == xx7Var.i && Objects.equals(this.e, xx7Var.e) && Objects.equals(this.f, xx7Var.f) && this.g == xx7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xx7.class != obj.getClass()) {
            return false;
        }
        xx7 xx7Var = (xx7) obj;
        if (this.c != xx7Var.c || this.h != xx7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != xx7Var.d || !Objects.equals(this.e, xx7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, xx7Var.f)) {
                return false;
            }
        }
        return this.g == xx7Var.g;
    }
}
