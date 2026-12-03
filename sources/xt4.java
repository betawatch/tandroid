// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xt4 {
    public final u7c a;
    public v7c d;
    public oe3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public cr4 l;
    public cr4 m;
    public boolean n;
    public final p7c b = new p7c();
    public final c38 c = new c38();
    public final c38 j = new c38(1);
    public final c38 k = new c38();

    public xt4(u7c u7cVar, v7c v7cVar, oe3 oe3Var, cr4 cr4Var) {
        this.a = u7cVar;
        this.d = v7cVar;
        this.e = oe3Var;
        this.m = cr4Var;
        if (jad.e(cr4Var.t)) {
            this.l = cr4Var;
        }
        this.d = v7cVar;
        this.e = oe3Var;
        if (this.l == null) {
            u7cVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final o7c b() {
        if (this.n) {
            p7c p7cVar = this.b;
            oe3 oe3Var = p7cVar.a;
            String str = gic.a;
            int i = oe3Var.a;
            o7c o7cVar = p7cVar.m;
            if (o7cVar == null) {
                o7c[] o7cVarArr = this.d.a.n;
                o7cVar = o7cVarArr == null ? null : o7cVarArr[i];
            }
            if (o7cVar != null && o7cVar.a) {
                return o7cVar;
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
        c38 c38Var;
        o7c b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        p7c p7cVar = this.b;
        if (i3 != 0) {
            c38Var = p7cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = gic.a;
            int length = bArr.length;
            c38 c38Var2 = this.k;
            c38Var2.L(length, bArr);
            i3 = bArr.length;
            c38Var = c38Var2;
        }
        boolean z = p7cVar.k && p7cVar.l[this.f];
        boolean z2 = z || i2 != 0;
        c38 c38Var3 = this.j;
        c38Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        c38Var3.N(0);
        u7c u7cVar = this.a;
        u7cVar.b(c38Var3, 1, 1);
        u7cVar.b(c38Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        c38 c38Var4 = this.c;
        if (!z) {
            c38Var4.K(8);
            byte[] bArr2 = c38Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & ds7.d4);
            bArr2[4] = (byte) ((i >> 24) & ds7.d4);
            bArr2[5] = (byte) ((i >> 16) & ds7.d4);
            bArr2[6] = (byte) ((i >> 8) & ds7.d4);
            bArr2[7] = (byte) (i & ds7.d4);
            u7cVar.b(c38Var4, 8, 1);
            return i3 + 9;
        }
        c38 c38Var5 = p7cVar.n;
        int H = c38Var5.H();
        c38Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            c38Var4.K(i4);
            byte[] bArr3 = c38Var4.a;
            c38Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & ds7.d4);
            bArr3[3] = (byte) (i5 & ds7.d4);
        } else {
            c38Var4 = c38Var5;
        }
        u7cVar.b(c38Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        p7c p7cVar = this.b;
        p7cVar.d = 0;
        p7cVar.p = 0L;
        p7cVar.q = false;
        p7cVar.k = false;
        p7cVar.o = false;
        p7cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
