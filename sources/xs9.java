// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xs9 extends na {
    public final zs9 c;
    public final String d;

    public xs9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        zs9 zs9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || xs9.class != obj.getClass()) {
            return false;
        }
        xs9 xs9Var = (xs9) obj;
        if (this.a != xs9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, xs9Var.d);
        }
        zs9 zs9Var2 = this.c;
        return zs9Var2 == null || (zs9Var = xs9Var.c) == null || zs9Var2.d == zs9Var.d;
    }

    public xs9(zs9 zs9Var) {
        super(2, false);
        this.c = zs9Var;
    }

    public xs9(int i) {
        super(i, false);
        this.c = null;
    }
}
