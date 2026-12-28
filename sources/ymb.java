// default package

import java.io.EOFException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ymb implements axe {
    public final axe a;
    public final vmb b;
    public xmb g;
    public dt4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = t7f.b;
    public final z68 c = new z68();

    public ymb(axe axeVar, vmb vmbVar) {
        this.a = axeVar;
        this.b = vmbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // axe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, zwe zweVar) {
        ymb ymbVar;
        int i4;
        int i5;
        int i6;
        xmb xmbVar;
        byte[] bArr;
        wmb wmbVar;
        ch chVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, zweVar);
            return;
        }
        evh.e("DRM on subtitles is not supported", zweVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            xmbVar = this.g;
            bArr = this.f;
            wmbVar = wmb.c;
            chVar = new ch((Object) this, j, i, (byte) 7);
            ymbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            ymbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            xmbVar.l0(bArr, i5, i4, wmbVar, chVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!ymbVar.i) {
                throw runtimeException;
            }
            cdg.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            ymbVar.d = i6;
            if (i6 != ymbVar.e) {
            }
        }
        i6 = i5 + i4;
        ymbVar.d = i6;
        if (i6 != ymbVar.e) {
            ymbVar.d = 0;
            ymbVar.e = 0;
        }
    }

    @Override // axe
    public final void b(z68 z68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(z68Var, i, i2);
            return;
        }
        h(i);
        z68Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // axe
    public final int c(z83 z83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(z83Var, i, z);
        }
        h(i);
        int read = z83Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // axe
    public final /* synthetic */ void e(int i, z68 z68Var) {
        emb.f(this, z68Var, i);
    }

    @Override // axe
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override // axe
    public final void g(dt4 dt4Var) {
        dt4Var.t.getClass();
        String str = dt4Var.t;
        evh.f(sm7.h(str) == 3);
        boolean equals = dt4Var.equals(this.h);
        vmb vmbVar = this.b;
        if (!equals) {
            this.h = dt4Var;
            this.g = vmbVar.h(dt4Var) ? vmbVar.m(dt4Var) : null;
        }
        xmb xmbVar = this.g;
        axe axeVar = this.a;
        if (xmbVar == null) {
            axeVar.g(dt4Var);
            return;
        }
        ct4 a = dt4Var.a();
        a.s = sm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = vmbVar.x(dt4Var);
        emb.u(a, axeVar);
    }

    public final void h(int i) {
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int max = Math.max(i3 << 1, i + i3);
        byte[] bArr = this.f;
        byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
        System.arraycopy(bArr, this.d, bArr2, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr2;
    }

    @Override // axe
    public final void d(long j) {
    }
}
