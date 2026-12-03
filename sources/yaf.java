// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yaf {
    public static final yaf f = new yaf(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public yaf(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static yaf b() {
        return new yaf(0, new int[8], new Object[8], true);
    }

    public final void a(int i, Object obj) {
        if (!this.e) {
            h7d.b();
            return;
        }
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.b = Arrays.copyOf(iArr, i3);
            this.c = Arrays.copyOf(this.c, i3);
        }
        int[] iArr2 = this.b;
        int i4 = this.a;
        iArr2[i4] = i;
        this.c[i4] = obj;
        this.a = i4 + 1;
    }

    public final void c(yc9 yc9Var) {
        if (this.a != 0) {
            yc9Var.getClass();
            sue sueVar = (sue) yc9Var.b;
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    long longValue = ((Long) obj).longValue();
                    sueVar.c(i3, 0);
                    sueVar.d(longValue);
                } else if (i4 == 1) {
                    long longValue2 = ((Long) obj).longValue();
                    sueVar.c(i3, 1);
                    sueVar.j(longValue2);
                } else if (i4 == 2) {
                    yc9Var.s(i3, (zte) obj);
                } else if (i4 == 3) {
                    sueVar.c(i3, 3);
                    ((yaf) obj).c(yc9Var);
                    sueVar.c(i3, 4);
                } else if (i4 != 5) {
                    knb.h(new c1f("Protocol message tag had invalid wire type."));
                    return;
                } else {
                    int intValue = ((Integer) obj).intValue();
                    sueVar.c(i3, 5);
                    sueVar.l(intValue);
                }
            }
        }
    }

    public final int d() {
        int n;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 == 0) {
                n = sue.n(i5, ((Long) this.c[i3]).longValue());
            } else if (i6 == 1) {
                ((Long) this.c[i3]).getClass();
                n = sue.r(i5);
            } else if (i6 == 2) {
                n = sue.i(i5, (zte) this.c[i3]);
            } else if (i6 == 3) {
                i2 = ((yaf) this.c[i3]).d() + (sue.m(i5) << 1) + i2;
            } else {
                if (i6 != 5) {
                    cqa.k(new c1f("Protocol message tag had invalid wire type."));
                    return 0;
                }
                ((Integer) this.c[i3]).getClass();
                n = sue.v(i5);
            }
            i2 = n + i2;
        }
        this.d = i2;
        return i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof yaf)) {
            return false;
        }
        yaf yafVar = (yaf) obj;
        int i = this.a;
        if (i == yafVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = yafVar.b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.c;
                    Object[] objArr2 = yafVar.c;
                    int i3 = this.a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                }
                if (iArr[i2] != iArr2[i2]) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
