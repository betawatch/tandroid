// default package

import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class yt7 extends ja {
    public int c;
    public int d;
    public String e;
    public String f;
    public du7 g;
    public int h;
    public boolean i;

    public static yt7 b(int i, String str, boolean z) {
        yt7 yt7Var = new yt7(1, true);
        yt7Var.c = i;
        yt7Var.e = str;
        yt7Var.i = z;
        return yt7Var;
    }

    public static yt7 c(int i, String str, String str2) {
        yt7 yt7Var = new yt7(5, true);
        yt7Var.c = i;
        yt7Var.e = str;
        yt7Var.f = str2;
        return yt7Var;
    }

    public static yt7 d(int i, String str) {
        yt7 yt7Var = new yt7(4, true);
        yt7Var.c = i;
        yt7Var.e = str;
        return yt7Var;
    }

    @Override // ja
    public final boolean a(ja jaVar) {
        if (this == jaVar) {
            return true;
        }
        if (yt7.class != jaVar.getClass()) {
            return false;
        }
        yt7 yt7Var = (yt7) jaVar;
        return this.c == yt7Var.c && this.d == yt7Var.d && this.h == yt7Var.h && this.i == yt7Var.i && Objects.equals(this.e, yt7Var.e) && Objects.equals(this.f, yt7Var.f) && this.g == yt7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yt7.class != obj.getClass()) {
            return false;
        }
        yt7 yt7Var = (yt7) obj;
        if (this.c != yt7Var.c || this.h != yt7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != yt7Var.d || !Objects.equals(this.e, yt7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, yt7Var.f)) {
                return false;
            }
        }
        return this.g == yt7Var.g;
    }
}
