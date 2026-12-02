// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class z5b {
    public static final z5b f = new z5b(wzb.b, 0, 0, 0);
    public final int a;
    public final wzb b;
    public final int c;
    public final int d;
    public final byte e;

    public z5b(wzb wzbVar, int i, int i2, int i3) {
        this.b = wzbVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final z5b a(int i) {
        wzb wzbVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = vj5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            wzbVar.getClass();
            i3 += i6;
            wzbVar = new vra(wzbVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        z5b z5bVar = new z5b(wzbVar, i2, i9, i3 + i8);
        return i9 == 2078 ? z5bVar.b(i + 1) : z5bVar;
    }

    public final z5b b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        wzb wzbVar = this.b;
        wzbVar.getClass();
        return new z5b(new nj0(wzbVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(z5b z5bVar) {
        int i = this.d + (vj5.b[this.a][z5bVar.a] >> 16);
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
        wzb wzbVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = vj5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            wzbVar.getClass();
            i3 += i7;
            wzbVar = new vra(wzbVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        wzbVar.getClass();
        return new z5b(new vra(wzbVar, i2, i8), i, 0, i3 + i8);
    }

    public final z5b e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = vj5.d[i3][i];
        wzb wzbVar = this.b;
        wzbVar.getClass();
        return new z5b(new vra(new vra(wzbVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", vj5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
