// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xjb {
    public static final xjb f = new xjb(xec.b, 0, 0, 0);
    public final int a;
    public final xec b;
    public final int c;
    public final int d;
    public final byte e;

    public xjb(xec xecVar, int i, int i2, int i3) {
        this.b = xecVar;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? (byte) 21 : i2 > 31 ? (byte) 20 : i2 > 0 ? (byte) 10 : (byte) 0;
    }

    public final xjb a(int i) {
        xec xecVar = this.b;
        int i2 = this.a;
        int i3 = this.d;
        if (i2 == 4 || i2 == 2) {
            int[] iArr = ms5.b[i2];
            i2 = 0;
            int i4 = iArr[0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            xecVar.getClass();
            i3 += i6;
            xecVar = new q5b(xecVar, i5, i6);
        }
        int i7 = this.c;
        int i8 = (i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8;
        int i9 = i7 + 1;
        xjb xjbVar = new xjb(xecVar, i2, i9, i3 + i8);
        return i9 == 2078 ? xjbVar.b(i + 1) : xjbVar;
    }

    public final xjb b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        xec xecVar = this.b;
        xecVar.getClass();
        return new xjb(new kl0(xecVar, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(xjb xjbVar) {
        int i = this.d + (ms5.b[this.a][xjbVar.a] >> 16);
        int i2 = xjbVar.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += xjbVar.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= xjbVar.d;
    }

    public final xjb d(int i, int i2) {
        int i3 = this.d;
        xec xecVar = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = ms5.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            xecVar.getClass();
            i3 += i7;
            xecVar = new q5b(xecVar, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        xecVar.getClass();
        return new xjb(new q5b(xecVar, i2, i8), i, 0, i3 + i8);
    }

    public final xjb e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = ms5.d[i3][i];
        xec xecVar = this.b;
        xecVar.getClass();
        return new xjb(new q5b(new q5b(xecVar, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", ms5.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
