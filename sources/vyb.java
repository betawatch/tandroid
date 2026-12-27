// default package

import java.io.EOFException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vyb implements z5e {
    public final z5e a;
    public final syb b;
    public uyb g;
    public cx4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ghe.b;
    public final te8 c = new te8();

    public vyb(z5e z5eVar, syb sybVar) {
        this.a = z5eVar;
        this.b = sybVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // z5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, y5e y5eVar) {
        vyb vybVar;
        int i4;
        int i5;
        int i6;
        uyb uybVar;
        byte[] bArr;
        tyb tybVar;
        fh fhVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, y5eVar);
            return;
        }
        i4h.e("DRM on subtitles is not supported", y5eVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            uybVar = this.g;
            bArr = this.f;
            tybVar = tyb.c;
            fhVar = new fh((Object) this, j, i, (byte) 7);
            vybVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            vybVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            uybVar.u(bArr, i5, i4, tybVar, fhVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!vybVar.i) {
                throw runtimeException;
            }
            rmf.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            vybVar.d = i6;
            if (i6 != vybVar.e) {
            }
        }
        i6 = i5 + i4;
        vybVar.d = i6;
        if (i6 != vybVar.e) {
            vybVar.d = 0;
            vybVar.e = 0;
        }
    }

    @Override // z5e
    public final void b(te8 te8Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(te8Var, i, i2);
            return;
        }
        h(i);
        te8Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // z5e
    public final int c(wb3 wb3Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(wb3Var, i, z);
        }
        h(i);
        int read = wb3Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // z5e
    public final /* synthetic */ void e(int i, te8 te8Var) {
        ayb.e(this, te8Var, i);
    }

    @Override // z5e
    public final int f(wb3 wb3Var, int i, boolean z) {
        return c(wb3Var, i, z);
    }

    @Override // z5e
    public final void g(cx4 cx4Var) {
        cx4Var.t.getClass();
        String str = cx4Var.t;
        i4h.f(vt7.h(str) == 3);
        boolean equals = cx4Var.equals(this.h);
        syb sybVar = this.b;
        if (!equals) {
            this.h = cx4Var;
            this.g = sybVar.t(cx4Var) ? sybVar.Y(cx4Var) : null;
        }
        uyb uybVar = this.g;
        z5e z5eVar = this.a;
        if (uybVar == null) {
            z5eVar.g(cx4Var);
            return;
        }
        bx4 a = cx4Var.a();
        a.s = vt7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = sybVar.V0(cx4Var);
        ayb.t(a, z5eVar);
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

    @Override // z5e
    public final void d(long j) {
    }
}
