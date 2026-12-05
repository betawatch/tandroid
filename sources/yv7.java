// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yv7 extends ka {
    public int c;
    public int d;
    public String e;
    public String f;
    public dw7 g;
    public int h;
    public boolean i;

    public static yv7 b(int i, String str, boolean z) {
        yv7 yv7Var = new yv7(1, true);
        yv7Var.c = i;
        yv7Var.e = str;
        yv7Var.i = z;
        return yv7Var;
    }

    public static yv7 c(int i, String str, String str2) {
        yv7 yv7Var = new yv7(5, true);
        yv7Var.c = i;
        yv7Var.e = str;
        yv7Var.f = str2;
        return yv7Var;
    }

    public static yv7 d(int i, String str) {
        yv7 yv7Var = new yv7(4, true);
        yv7Var.c = i;
        yv7Var.e = str;
        return yv7Var;
    }

    @Override // ka
    public final boolean a(ka kaVar) {
        if (this == kaVar) {
            return true;
        }
        if (yv7.class != kaVar.getClass()) {
            return false;
        }
        yv7 yv7Var = (yv7) kaVar;
        return this.c == yv7Var.c && this.d == yv7Var.d && this.h == yv7Var.h && this.i == yv7Var.i && Objects.equals(this.e, yv7Var.e) && Objects.equals(this.f, yv7Var.f) && this.g == yv7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yv7.class != obj.getClass()) {
            return false;
        }
        yv7 yv7Var = (yv7) obj;
        if (this.c != yv7Var.c || this.h != yv7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != yv7Var.d || !Objects.equals(this.e, yv7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, yv7Var.f)) {
                return false;
            }
        }
        return this.g == yv7Var.g;
    }
}
