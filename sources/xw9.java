// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xw9 extends ka {
    public final zw9 c;
    public final String d;

    public xw9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        zw9 zw9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || xw9.class != obj.getClass()) {
            return false;
        }
        xw9 xw9Var = (xw9) obj;
        if (this.a != xw9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, xw9Var.d);
        }
        zw9 zw9Var2 = this.c;
        return zw9Var2 == null || (zw9Var = xw9Var.c) == null || zw9Var2.d == zw9Var.d;
    }

    public xw9(zw9 zw9Var) {
        super(2, false);
        this.c = zw9Var;
    }

    public xw9(int i) {
        super(i, false);
        this.c = null;
    }
}
