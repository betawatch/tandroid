// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class yt4 {
    public final v7c a;
    public w7c d;
    public oe3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public dr4 l;
    public dr4 m;
    public boolean n;
    public final q7c b = new q7c();
    public final d38 c = new d38();
    public final d38 j = new d38(1);
    public final d38 k = new d38();

    public yt4(v7c v7cVar, w7c w7cVar, oe3 oe3Var, dr4 dr4Var) {
        this.a = v7cVar;
        this.d = w7cVar;
        this.e = oe3Var;
        this.m = dr4Var;
        if (kad.e(dr4Var.t)) {
            this.l = dr4Var;
        }
        this.d = w7cVar;
        this.e = oe3Var;
        if (this.l == null) {
            v7cVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final p7c b() {
        if (this.n) {
            q7c q7cVar = this.b;
            oe3 oe3Var = q7cVar.a;
            String str = hic.a;
            int i = oe3Var.a;
            p7c p7cVar = q7cVar.m;
            if (p7cVar == null) {
                p7c[] p7cVarArr = this.d.a.n;
                p7cVar = p7cVarArr == null ? null : p7cVarArr[i];
            }
            if (p7cVar != null && p7cVar.a) {
                return p7cVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f++;
        if (!this.n) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i, int i2) {
        d38 d38Var;
        p7c b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        q7c q7cVar = this.b;
        if (i3 != 0) {
            d38Var = q7cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = hic.a;
            int length = bArr.length;
            d38 d38Var2 = this.k;
            d38Var2.L(length, bArr);
            i3 = bArr.length;
            d38Var = d38Var2;
        }
        boolean z = q7cVar.k && q7cVar.l[this.f];
        boolean z2 = z || i2 != 0;
        d38 d38Var3 = this.j;
        d38Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        d38Var3.N(0);
        v7c v7cVar = this.a;
        v7cVar.b(d38Var3, 1, 1);
        v7cVar.b(d38Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        d38 d38Var4 = this.c;
        if (!z) {
            d38Var4.K(8);
            byte[] bArr2 = d38Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & es7.d4);
            bArr2[4] = (byte) ((i >> 24) & es7.d4);
            bArr2[5] = (byte) ((i >> 16) & es7.d4);
            bArr2[6] = (byte) ((i >> 8) & es7.d4);
            bArr2[7] = (byte) (i & es7.d4);
            v7cVar.b(d38Var4, 8, 1);
            return i3 + 9;
        }
        d38 d38Var5 = q7cVar.n;
        int H = d38Var5.H();
        d38Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            d38Var4.K(i4);
            byte[] bArr3 = d38Var4.a;
            d38Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & es7.d4);
            bArr3[3] = (byte) (i5 & es7.d4);
        } else {
            d38Var4 = d38Var5;
        }
        v7cVar.b(d38Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        q7c q7cVar = this.b;
        q7cVar.d = 0;
        q7cVar.p = 0L;
        q7cVar.q = false;
        q7cVar.k = false;
        q7cVar.o = false;
        q7cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
