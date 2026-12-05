// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xz9 extends ka {
    public final zz9 c;
    public final String d;

    public xz9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        zz9 zz9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || xz9.class != obj.getClass()) {
            return false;
        }
        xz9 xz9Var = (xz9) obj;
        if (this.a != xz9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, xz9Var.d);
        }
        zz9 zz9Var2 = this.c;
        return zz9Var2 == null || (zz9Var = xz9Var.c) == null || zz9Var2.d == zz9Var.d;
    }

    public xz9(zz9 zz9Var) {
        super(2, false);
        this.c = zz9Var;
    }

    public xz9(int i) {
        super(i, false);
        this.c = null;
    }
}
