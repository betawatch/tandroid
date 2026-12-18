// default package

import java.io.EOFException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zwb implements rkc {
    public final rkc a;
    public final wwb b;
    public ywb g;
    public ew4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ovc.b;
    public final jd8 c = new jd8();

    public zwb(rkc rkcVar, wwb wwbVar) {
        this.a = rkcVar;
        this.b = wwbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // rkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, qkc qkcVar) {
        zwb zwbVar;
        int i4;
        int i5;
        int i6;
        ywb ywbVar;
        byte[] bArr;
        xwb xwbVar;
        gg ggVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, qkcVar);
            return;
        }
        nif.e("DRM on subtitles is not supported", qkcVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            ywbVar = this.g;
            bArr = this.f;
            xwbVar = xwb.c;
            ggVar = new gg((Object) this, j, i, (byte) 7);
            zwbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            zwbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            ywbVar.q(bArr, i5, i4, xwbVar, ggVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!zwbVar.i) {
                throw runtimeException;
            }
            v0e.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            zwbVar.d = i6;
            if (i6 != zwbVar.e) {
            }
        }
        i6 = i5 + i4;
        zwbVar.d = i6;
        if (i6 != zwbVar.e) {
            zwbVar.d = 0;
            zwbVar.e = 0;
        }
    }

    @Override // rkc
    public final void b(jd8 jd8Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(jd8Var, i, i2);
            return;
        }
        h(i);
        jd8Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // rkc
    public final int c(ab3 ab3Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(ab3Var, i, z);
        }
        h(i);
        int read = ab3Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // rkc
    public final /* synthetic */ void e(int i, jd8 jd8Var) {
        cyb.d(this, jd8Var, i);
    }

    @Override // rkc
    public final int f(ab3 ab3Var, int i, boolean z) {
        return c(ab3Var, i, z);
    }

    @Override // rkc
    public final void g(ew4 ew4Var) {
        ew4Var.t.getClass();
        String str = ew4Var.t;
        nif.f(ns7.h(str) == 3);
        boolean equals = ew4Var.equals(this.h);
        wwb wwbVar = this.b;
        if (!equals) {
            this.h = ew4Var;
            this.g = wwbVar.s(ew4Var) ? wwbVar.M(ew4Var) : null;
        }
        ywb ywbVar = this.g;
        rkc rkcVar = this.a;
        if (ywbVar == null) {
            rkcVar.g(ew4Var);
            return;
        }
        dw4 a = ew4Var.a();
        a.s = ns7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = wwbVar.b1(ew4Var);
        cyb.t(a, rkcVar);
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

    @Override // rkc
    public final void d(long j) {
    }
}
