// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yib {
    public static final yib f = new yib(ndc.b, 0, 0, 0);
    public final int a;
    public final ndc b;
    public final int c;
    public final int d;
    public final byte e;

    public yib(ndc ndcVar, int i, int i2, int i3) {
        this.b = ndcVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final yib a(int i) {
        ndc ndcVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = is5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            ndcVar.getClass();
            i3 += i6;
            ndcVar = new r4b(ndcVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        yib yibVar = new yib(ndcVar, i2, i9, i3 + i8);
        return i9 == 2078 ? yibVar.b(i + 1) : yibVar;
    }

    public final yib b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        ndc ndcVar = this.b;
        ndcVar.getClass();
        return new yib(new kl0(ndcVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(yib yibVar) {
        int i = this.d + (is5.b[this.a][yibVar.a] >> 16);
        int i2 = yibVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += yibVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= yibVar.d;
    }

    public final yib d(int i, int i2) {
        int i3 = this.d;
        ndc ndcVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = is5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            ndcVar.getClass();
            i3 += i7;
            ndcVar = new r4b(ndcVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        ndcVar.getClass();
        return new yib(new r4b(ndcVar, i2, i8), i, 0, i3 + i8);
    }

    public final yib e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = is5.d[i3][i];
        ndc ndcVar = this.b;
        ndcVar.getClass();
        return new yib(new r4b(new r4b(ndcVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", is5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
