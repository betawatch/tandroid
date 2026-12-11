// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vre {
    public static final vre f = new vre(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public vre(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static vre b() {
        return new vre(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int b;
        int c;
        int b2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 == 1) {
                    ((Long) this.c[i3]).getClass();
                    b2 = r9e.b(i5 << 3) + 8;
                } else if (i6 == 2) {
                    o8e o8eVar = (o8e) this.c[i3];
                    int b3 = r9e.b(i5 << 3);
                    int j = o8eVar.j();
                    i2 = gwb.h(j, j, b3, i2);
                } else if (i6 == 3) {
                    b = r9e.b(i5 << 3) << 1;
                    c = ((vre) this.c[i3]).a();
                } else {
                    if (i6 != 5) {
                        sma.l(new che());
                        return 0;
                    }
                    ((Integer) this.c[i3]).getClass();
                    b2 = r9e.b(i5 << 3) + 4;
                }
                i2 = b2 + i2;
            } else {
                long longValue = ((Long) this.c[i3]).longValue();
                b = r9e.b(i5 << 3);
                c = r9e.c(longValue);
            }
            i2 = c + b + i2;
        }
        this.d = i2;
        return i2;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            t8d.b();
            return;
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(r6d r6dVar) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    ((r9e) r6dVar.b).p(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    ((r9e) r6dVar.b).h(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    ((r9e) r6dVar.b).e(i4, (o8e) obj);
                } else if (i3 == 3) {
                    ((r9e) r6dVar.b).m(i4, 3);
                    ((vre) obj).d(r6dVar);
                    ((r9e) r6dVar.b).m(i4, 4);
                } else {
                    if (i3 != 5) {
                        xpb.f(new che());
                        return;
                    }
                    ((r9e) r6dVar.b).f(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof vre)) {
            vre vreVar = (vre) obj;
            int i = this.a;
            if (i == vreVar.a) {
                int[] iArr = this.b;
                int[] iArr2 = vreVar.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= i) {
                        Object[] objArr = this.c;
                        Object[] objArr2 = vreVar.c;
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
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = ((i2 * 31) + i4) * 31;
        Object[] objArr = this.c;
        int i7 = this.a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
