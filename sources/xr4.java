// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xr4 {
    public final p8f a;
    public q8f d;
    public nc3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public wo4 l;
    public wo4 m;
    public boolean n;
    public final k8f b = new k8f();
    public final r18 c = new r18();
    public final r18 j = new r18(1);
    public final r18 k = new r18();

    public xr4(p8f p8fVar, q8f q8fVar, nc3 nc3Var, wo4 wo4Var) {
        this.a = p8fVar;
        this.d = q8fVar;
        this.e = nc3Var;
        this.m = wo4Var;
        if (oef.f(wo4Var.t)) {
            this.l = wo4Var;
        }
        this.d = q8fVar;
        this.e = nc3Var;
        if (this.l == null) {
            p8fVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i = !this.n ? this.d.g[this.f] : this.b.j[this.f] ? 1 : 0;
        return b() != null ? i | TLObject.FLAG_30 : i;
    }

    public final j8f b() {
        if (this.n) {
            k8f k8fVar = this.b;
            nc3 nc3Var = k8fVar.a;
            String str = ojf.a;
            int i = nc3Var.a;
            j8f j8fVar = k8fVar.m;
            if (j8fVar == null) {
                j8f[] j8fVarArr = this.d.a.n;
                j8fVar = j8fVarArr == null ? null : j8fVarArr[i];
            }
            if (j8fVar != null && j8fVar.a) {
                return j8fVar;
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
        r18 r18Var;
        j8f b = b();
        if (b == null) {
            return 0;
        }
        int i3 = b.d;
        k8f k8fVar = this.b;
        if (i3 != 0) {
            r18Var = k8fVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ojf.a;
            int length = bArr.length;
            r18 r18Var2 = this.k;
            r18Var2.L(length, bArr);
            i3 = bArr.length;
            r18Var = r18Var2;
        }
        boolean z = k8fVar.k && k8fVar.l[this.f];
        boolean z2 = z || i2 != 0;
        r18 r18Var3 = this.j;
        r18Var3.a[0] = (byte) ((z2 ? 128 : 0) | i3);
        r18Var3.N(0);
        p8f p8fVar = this.a;
        p8fVar.b(r18Var3, 1, 1);
        p8fVar.b(r18Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        r18 r18Var4 = this.c;
        if (!z) {
            r18Var4.K(8);
            byte[] bArr2 = r18Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & jq7.d4);
            bArr2[4] = (byte) ((i >> 24) & jq7.d4);
            bArr2[5] = (byte) ((i >> 16) & jq7.d4);
            bArr2[6] = (byte) ((i >> 8) & jq7.d4);
            bArr2[7] = (byte) (i & jq7.d4);
            p8fVar.b(r18Var4, 8, 1);
            return i3 + 9;
        }
        r18 r18Var5 = k8fVar.n;
        int H = r18Var5.H();
        r18Var5.O(-2);
        int i4 = (H * 6) + 2;
        if (i2 != 0) {
            r18Var4.K(i4);
            byte[] bArr3 = r18Var4.a;
            r18Var5.k(0, i4, bArr3);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i5 >> 8) & jq7.d4);
            bArr3[3] = (byte) (i5 & jq7.d4);
        } else {
            r18Var4 = r18Var5;
        }
        p8fVar.b(r18Var4, i4, 1);
        return i3 + 1 + i4;
    }

    public final void e() {
        k8f k8fVar = this.b;
        k8fVar.d = 0;
        k8fVar.p = 0L;
        k8fVar.q = false;
        k8fVar.k = false;
        k8fVar.o = false;
        k8fVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
