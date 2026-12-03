// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class z5b {
    public static final z5b f = new z5b(vzb.b, 0, 0, 0);
    public final int a;
    public final vzb b;
    public final int c;
    public final int d;
    public final byte e;

    public z5b(vzb vzbVar, int i, int i2, int i3) {
        this.b = vzbVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final z5b a(int i) {
        vzb vzbVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = wj5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            vzbVar.getClass();
            i3 += i6;
            vzbVar = new vra(vzbVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        z5b z5bVar = new z5b(vzbVar, i2, i9, i3 + i8);
        return i9 == 2078 ? z5bVar.b(i + 1) : z5bVar;
    }

    public final z5b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        vzb vzbVar = this.b;
        vzbVar.getClass();
        return new z5b(new oj0(vzbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(z5b z5bVar) {
        int i = this.d + (wj5.b[this.a][z5bVar.a] >> 16);
        int i2 = z5bVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += z5bVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= z5bVar.d;
    }

    public final z5b d(int i, int i2) {
        int i3 = this.d;
        vzb vzbVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = wj5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            vzbVar.getClass();
            i3 += i7;
            vzbVar = new vra(vzbVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        vzbVar.getClass();
        return new z5b(new vra(vzbVar, i2, i8), i, 0, i3 + i8);
    }

    public final z5b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = wj5.d[i3][i];
        vzb vzbVar = this.b;
        vzbVar.getClass();
        return new z5b(new vra(new vra(vzbVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", wj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
