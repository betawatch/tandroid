// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zbb {
    public static final zbb f = new zbb(z6c.b, 0, 0, 0);
    public final int a;
    public final z6c b;
    public final int c;
    public final int d;
    public final byte e;

    public zbb(z6c z6cVar, int i, int i2, int i3) {
        this.b = z6cVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final zbb a(int i) {
        z6c z6cVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = ym5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            z6cVar.getClass();
            i3 += i6;
            z6cVar = new yxa(z6cVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        zbb zbbVar = new zbb(z6cVar, i2, i9, i3 + i8);
        return i9 == 2078 ? zbbVar.b(i + 1) : zbbVar;
    }

    public final zbb b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        z6c z6cVar = this.b;
        z6cVar.getClass();
        return new zbb(new yj0(z6cVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(zbb zbbVar) {
        int i = this.d + (ym5.b[this.a][zbbVar.a] >> 16);
        int i2 = zbbVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += zbbVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= zbbVar.d;
    }

    public final zbb d(int i, int i2) {
        int i3 = this.d;
        z6c z6cVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = ym5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            z6cVar.getClass();
            i3 += i7;
            z6cVar = new yxa(z6cVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        z6cVar.getClass();
        return new zbb(new yxa(z6cVar, i2, i8), i, 0, i3 + i8);
    }

    public final zbb e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = ym5.d[i3][i];
        z6c z6cVar = this.b;
        z6cVar.getClass();
        return new zbb(new yxa(new yxa(z6cVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ym5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
