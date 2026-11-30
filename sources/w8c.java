// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class w8c {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(o4c o4cVar, n4c n4cVar) {
        if (this.c > 0) {
            o4cVar.a(this.d, this.e, this.f, this.g, n4cVar);
            this.c = 0;
        }
    }

    public final void b(o4c o4cVar, long j, int i, int i2, int i3, n4c n4cVar) {
        yye.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
        if (this.b) {
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            if (i4 == 0) {
                this.d = j;
                this.e = i;
                this.f = 0;
            }
            this.f += i2;
            this.g = i3;
            if (i5 >= 16) {
                a(o4cVar, n4cVar);
            }
        }
    }

    public final void c(o84 o84Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        o84Var.b(0, 10, bArr);
        o84Var.h();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b = bArr[7];
            if ((b & 254) == 186) {
                r1 = 40 << ((bArr[((b & 255) == 187 ? 1 : 0) != 0 ? '\t' : '\b'] >> 4) & 7);
            }
        }
        if (r1 == 0) {
            return;
        }
        this.b = true;
    }
}
