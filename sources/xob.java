// default package

import java.io.EOFException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xob implements fcc {
    public final fcc a;
    public final uob b;
    public wob g;
    public is4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = pmc.b;
    public final t68 c = new t68();

    public xob(fcc fccVar, uob uobVar) {
        this.a = fccVar;
        this.b = uobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // fcc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, ecc eccVar) {
        xob xobVar;
        int i4;
        int i5;
        int i6;
        wob wobVar;
        byte[] bArr;
        vob vobVar;
        fg fgVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, eccVar);
            return;
        }
        m7f.e("DRM on subtitles is not supported", eccVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            wobVar = this.g;
            bArr = this.f;
            vobVar = vob.c;
            fgVar = new fg((Object) this, j, i, (byte) 7);
            xobVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            xobVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            wobVar.m(bArr, i5, i4, vobVar, fgVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!xobVar.i) {
                throw runtimeException;
            }
            lqd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            xobVar.d = i6;
            if (i6 != xobVar.e) {
            }
        }
        i6 = i5 + i4;
        xobVar.d = i6;
        if (i6 != xobVar.e) {
            xobVar.d = 0;
            xobVar.e = 0;
        }
    }

    @Override // fcc
    public final void b(t68 t68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(t68Var, i, i2);
            return;
        }
        h(i);
        t68Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // fcc
    public final int c(u93 u93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(u93Var, i, z);
        }
        h(i);
        int read = u93Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // fcc
    public final /* synthetic */ void e(int i, t68 t68Var) {
        l4c.b(this, t68Var, i);
    }

    @Override // fcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // fcc
    public final void g(is4 is4Var) {
        is4Var.t.getClass();
        String str = is4Var.t;
        m7f.f(um7.h(str) == 3);
        boolean equals = is4Var.equals(this.h);
        uob uobVar = this.b;
        if (!equals) {
            this.h = is4Var;
            this.g = uobVar.g(is4Var) ? uobVar.p(is4Var) : null;
        }
        wob wobVar = this.g;
        fcc fccVar = this.a;
        if (wobVar == null) {
            fccVar.g(is4Var);
            return;
        }
        hs4 a = is4Var.a();
        a.s = um7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = uobVar.y(is4Var);
        l4c.v(a, fccVar);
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

    @Override // fcc
    public final void d(long j) {
    }
}
