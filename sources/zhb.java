// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zhb {
    public static final zhb f = new zhb(rcc.b, 0, 0, 0);
    public final int a;
    public final rcc b;
    public final int c;
    public final int d;
    public final byte e;

    public zhb(rcc rccVar, int i, int i2, int i3) {
        this.b = rccVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final zhb a(int i) {
        rcc rccVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = fr5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            rccVar.getClass();
            i3 += i6;
            rccVar = new u3b(rccVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        zhb zhbVar = new zhb(rccVar, i2, i9, i3 + i8);
        return i9 == 2078 ? zhbVar.b(i + 1) : zhbVar;
    }

    public final zhb b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        rcc rccVar = this.b;
        rccVar.getClass();
        return new zhb(new kk0(rccVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(zhb zhbVar) {
        int i = this.d + (fr5.b[this.a][zhbVar.a] >> 16);
        int i2 = zhbVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += zhbVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= zhbVar.d;
    }

    public final zhb d(int i, int i2) {
        int i3 = this.d;
        rcc rccVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = fr5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            rccVar.getClass();
            i3 += i7;
            rccVar = new u3b(rccVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        rccVar.getClass();
        return new zhb(new u3b(rccVar, i2, i8), i, 0, i3 + i8);
    }

    public final zhb e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = fr5.d[i3][i];
        rcc rccVar = this.b;
        rccVar.getClass();
        return new zhb(new u3b(new u3b(rccVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", fr5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
