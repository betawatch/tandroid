// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xw7 extends ma {
    public int c;
    public int d;
    public String e;
    public String f;
    public cx7 g;
    public int h;
    public boolean i;

    public static xw7 b(int i, String str, boolean z) {
        xw7 xw7Var = new xw7(1, true);
        xw7Var.c = i;
        xw7Var.e = str;
        xw7Var.i = z;
        return xw7Var;
    }

    public static xw7 c(int i, String str, String str2) {
        xw7 xw7Var = new xw7(5, true);
        xw7Var.c = i;
        xw7Var.e = str;
        xw7Var.f = str2;
        return xw7Var;
    }

    public static xw7 d(int i, String str) {
        xw7 xw7Var = new xw7(4, true);
        xw7Var.c = i;
        xw7Var.e = str;
        return xw7Var;
    }

    @Override // ma
    public final boolean a(ma maVar) {
        if (this == maVar) {
            return true;
        }
        if (xw7.class != maVar.getClass()) {
            return false;
        }
        xw7 xw7Var = (xw7) maVar;
        return this.c == xw7Var.c && this.d == xw7Var.d && this.h == xw7Var.h && this.i == xw7Var.i && Objects.equals(this.e, xw7Var.e) && Objects.equals(this.f, xw7Var.f) && this.g == xw7Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xw7.class != obj.getClass()) {
            return false;
        }
        xw7 xw7Var = (xw7) obj;
        if (this.c != xw7Var.c || this.h != xw7Var.h) {
            return false;
        }
        if (this.a != 8) {
            if (this.d != xw7Var.d || !Objects.equals(this.e, xw7Var.e)) {
                return false;
            }
            if (this.a != 6 && !Objects.equals(this.f, xw7Var.f)) {
                return false;
            }
        }
        return this.g == xw7Var.g;
    }
}
