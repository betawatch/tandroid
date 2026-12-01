// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zx9 extends ja {
    public final by9 c;
    public final String d;

    public zx9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        by9 by9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || zx9.class != obj.getClass()) {
            return false;
        }
        zx9 zx9Var = (zx9) obj;
        if (this.a != zx9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, zx9Var.d);
        }
        by9 by9Var2 = this.c;
        return by9Var2 == null || (by9Var = zx9Var.c) == null || by9Var2.d == by9Var.d;
    }

    public zx9(by9 by9Var) {
        super(2, false);
        this.c = by9Var;
    }

    public zx9(int i) {
        super(i, false);
        this.c = null;
    }
}
