// default package

import java.io.EOFException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vxb implements llc {
    public final llc a;
    public final sxb b;
    public uxb g;
    public gx4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = swc.b;
    public final yd8 c = new yd8();

    public vxb(llc llcVar, sxb sxbVar) {
        this.a = llcVar;
        this.b = sxbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // llc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, klc klcVar) {
        vxb vxbVar;
        int i4;
        int i5;
        int i6;
        uxb uxbVar;
        byte[] bArr;
        txb txbVar;
        gh ghVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, klcVar);
            return;
        }
        tjf.e("DRM on subtitles is not supported", klcVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            uxbVar = this.g;
            bArr = this.f;
            txbVar = txb.c;
            ghVar = new gh((Object) this, j, i, (byte) 7);
            vxbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            vxbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            uxbVar.s(bArr, i5, i4, txbVar, ghVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!vxbVar.i) {
                throw runtimeException;
            }
            b2e.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            vxbVar.d = i6;
            if (i6 != vxbVar.e) {
            }
        }
        i6 = i5 + i4;
        vxbVar.d = i6;
        if (i6 != vxbVar.e) {
            vxbVar.d = 0;
            vxbVar.e = 0;
        }
    }

    @Override // llc
    public final void b(yd8 yd8Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(yd8Var, i, i2);
            return;
        }
        h(i);
        yd8Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // llc
    public final int c(cc3 cc3Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(cc3Var, i, z);
        }
        h(i);
        int read = cc3Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // llc
    public final /* synthetic */ void e(int i, yd8 yd8Var) {
        bxb.e(this, yd8Var, i);
    }

    @Override // llc
    public final int f(cc3 cc3Var, int i, boolean z) {
        return c(cc3Var, i, z);
    }

    @Override // llc
    public final void g(gx4 gx4Var) {
        gx4Var.t.getClass();
        String str = gx4Var.t;
        tjf.f(lt7.h(str) == 3);
        boolean equals = gx4Var.equals(this.h);
        sxb sxbVar = this.b;
        if (!equals) {
            this.h = gx4Var;
            this.g = sxbVar.t(gx4Var) ? sxbVar.M(gx4Var) : null;
        }
        uxb uxbVar = this.g;
        llc llcVar = this.a;
        if (uxbVar == null) {
            llcVar.g(gx4Var);
            return;
        }
        fx4 a = gx4Var.a();
        a.s = lt7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = sxbVar.V0(gx4Var);
        bxb.t(a, llcVar);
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

    @Override // llc
    public final void d(long j) {
    }
}
