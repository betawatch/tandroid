// default package

import java.io.EOFException;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zob implements hcc {
    public final hcc a;
    public final wob b;
    public yob g;
    public is4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = smc.b;
    public final v68 c = new v68();

    public zob(hcc hccVar, wob wobVar) {
        this.a = hccVar;
        this.b = wobVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // hcc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, gcc gccVar) {
        zob zobVar;
        int i4;
        int i5;
        int i6;
        yob yobVar;
        byte[] bArr;
        xob xobVar;
        fg fgVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, gccVar);
            return;
        }
        o7f.e("DRM on subtitles is not supported", gccVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            yobVar = this.g;
            bArr = this.f;
            xobVar = xob.c;
            fgVar = new fg((Object) this, j, i, (byte) 7);
            zobVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            zobVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            yobVar.m(bArr, i5, i4, xobVar, fgVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!zobVar.i) {
                throw runtimeException;
            }
            nqd.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            zobVar.d = i6;
            if (i6 != zobVar.e) {
            }
        }
        i6 = i5 + i4;
        zobVar.d = i6;
        if (i6 != zobVar.e) {
            zobVar.d = 0;
            zobVar.e = 0;
        }
    }

    @Override // hcc
    public final void b(v68 v68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(v68Var, i, i2);
            return;
        }
        h(i);
        v68Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // hcc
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

    @Override // hcc
    public final /* synthetic */ void e(int i, v68 v68Var) {
        n4c.b(this, v68Var, i);
    }

    @Override // hcc
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override // hcc
    public final void g(is4 is4Var) {
        is4Var.t.getClass();
        String str = is4Var.t;
        o7f.f(wm7.h(str) == 3);
        boolean equals = is4Var.equals(this.h);
        wob wobVar = this.b;
        if (!equals) {
            this.h = is4Var;
            this.g = wobVar.g(is4Var) ? wobVar.p(is4Var) : null;
        }
        yob yobVar = this.g;
        hcc hccVar = this.a;
        if (yobVar == null) {
            hccVar.g(is4Var);
            return;
        }
        hs4 a = is4Var.a();
        a.s = wm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = wobVar.y(is4Var);
        n4c.v(a, hccVar);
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

    @Override // hcc
    public final void d(long j) {
    }
}
