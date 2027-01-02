// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vv4 {
    public final uv4 a;
    public final int[] b;

    public vv4(uv4 uv4Var, int[] iArr) {
        if (iArr.length == 0) {
            r28.d();
            throw null;
        }
        this.a = uv4Var;
        int length = iArr.length;
        int i = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.b = iArr;
            return;
        }
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.b = new int[]{0};
            return;
        }
        int i2 = length - i;
        int[] iArr2 = new int[i2];
        this.b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, i2);
    }

    public final vv4 a(vv4 vv4Var) {
        uv4 uv4Var = vv4Var.a;
        uv4 uv4Var2 = this.a;
        if (!uv4Var2.equals(uv4Var)) {
            ld6.l("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (d()) {
            return vv4Var;
        }
        if (vv4Var.d()) {
            return this;
        }
        int[] iArr = vv4Var.b;
        int[] iArr2 = this.b;
        if (iArr2.length > iArr.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i = length; i < iArr.length; i++) {
            iArr3[i] = iArr2[i - length] ^ iArr[i];
        }
        return new vv4(uv4Var2, iArr3);
    }

    public final int b(int i) {
        return this.b[(r1.length - 1) - i];
    }

    public final int c() {
        return this.b.length - 1;
    }

    public final boolean d() {
        return this.b[0] == 0;
    }

    public final vv4 e(int i) {
        uv4 uv4Var = this.a;
        if (i == 0) {
            return uv4Var.c;
        }
        if (i == 1) {
            return this;
        }
        int d = uv4Var.d(i);
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr2[i2] = uv4Var.f(iArr[i2], d);
        }
        return new vv4(uv4Var, iArr2);
    }

    public final vv4 f(vv4 vv4Var) {
        uv4 uv4Var = vv4Var.a;
        uv4 uv4Var2 = this.a;
        if (!uv4Var2.equals(uv4Var)) {
            ld6.l("GenericGFPolys do not have same GenericGF field");
            return null;
        }
        if (d() || vv4Var.d()) {
            return uv4Var2.c;
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = vv4Var.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                int d = uv4Var2.d(i2);
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = iArr3[i4] ^ uv4Var2.f(iArr2[i3], d);
                }
            }
        }
        return new vv4(uv4Var2, iArr3);
    }

    public final vv4 g(int i, int i2) {
        if (i < 0) {
            r28.d();
            return null;
        }
        uv4 uv4Var = this.a;
        if (i2 == 0) {
            return uv4Var.c;
        }
        int d = uv4Var.d(i2);
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = uv4Var.f(iArr[i3], d);
        }
        return new vv4(uv4Var, iArr2);
    }

    public final String toString() {
        if (d()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder(c() << 3);
        for (int c = c(); c >= 0; c--) {
            int b = b(c);
            if (b != 0) {
                if (b < 0) {
                    if (c == c()) {
                        sb.append("-");
                    } else {
                        sb.append(" - ");
                    }
                    b = -b;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (c == 0 || b != 1) {
                    int d = this.a.d(b);
                    if (d == 0) {
                        sb.append('1');
                    } else if (d == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(d);
                    }
                }
                if (c != 0) {
                    if (c == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }
}
