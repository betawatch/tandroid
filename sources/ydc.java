// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ydc {
    public final byte[] a = new byte[10];
    public boolean b;
    public int c;
    public long d;
    public int e;
    public int f;
    public int g;

    public final void a(p9c p9cVar, o9c o9cVar) {
        if (this.c > 0) {
            p9cVar.a(this.d, this.e, this.f, this.g, o9cVar);
            this.c = 0;
        }
    }

    public final void b(p9c p9cVar, long j, int i, int i2, int i3, o9c o9cVar) {
        u4f.o("TrueHD chunk samples must be contiguous in the sample queue.", this.g <= i2 + i3);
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
                a(p9cVar, o9cVar);
            }
        }
    }

    public final void c(ja4 ja4Var) {
        if (this.b) {
            return;
        }
        byte[] bArr = this.a;
        ja4Var.b(0, 10, bArr);
        ja4Var.j();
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
