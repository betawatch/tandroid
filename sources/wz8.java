// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wz8 {
    public final /* synthetic */ byte a;
    public final kvb b;
    public final b08 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public wz8(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new kvb(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new b08();
                break;
            default:
                this.b = new kvb(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new b08();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    public static long c(b08 b08Var) {
        int i = b08Var.b;
        if (b08Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        b08Var.k(0, 9, bArr);
        b08Var.N(i);
        byte b = bArr[0];
        if ((b & 196) != 68) {
            return -9223372036854775807L;
        }
        byte b2 = bArr[2];
        if ((b2 & 4) != 4) {
            return -9223372036854775807L;
        }
        byte b3 = bArr[4];
        if ((b3 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return -9223372036854775807L;
        }
        long j = b;
        long j2 = b2;
        return (((56 & j) >> 3) << 30) | ((j & 3) << 28) | ((bArr[1] & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((j2 & 3) << 13) | ((bArr[3] & 255) << 5) | ((b3 & 248) >> 3);
    }

    public final void a(lb3 lb3Var) {
        byte b = this.a;
        b08 b08Var = this.c;
        switch (b) {
            case 0:
                byte[] bArr = xec.b;
                b08Var.L(bArr.length, bArr);
                this.d = true;
                lb3Var.f = 0;
                break;
            default:
                byte[] bArr2 = xec.b;
                b08Var.L(bArr2.length, bArr2);
                this.d = true;
                lb3Var.f = 0;
                break;
        }
    }
}
