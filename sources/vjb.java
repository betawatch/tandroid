// default package

import java.io.EOFException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vjb implements a7c {
    public final a7c a;
    public final sjb b;
    public ujb g;
    public kq4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = jhc.b;
    public final m28 c = new m28();

    public vjb(a7c a7cVar, sjb sjbVar) {
        this.a = a7cVar;
        this.b = sjbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // a7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, z6c z6cVar) {
        vjb vjbVar;
        int i4;
        int i5;
        int i6;
        ujb ujbVar;
        byte[] bArr;
        tjb tjbVar;
        kf kfVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, z6cVar);
            return;
        }
        x1f.e("DRM on subtitles is not supported", z6cVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            ujbVar = this.g;
            bArr = this.f;
            tjbVar = tjb.c;
            kfVar = new kf((Object) this, j, i, (byte) 7);
            vjbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            vjbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            ujbVar.B(bArr, i5, i4, tjbVar, kfVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!vjbVar.i) {
                throw runtimeException;
            }
            ald.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            vjbVar.d = i6;
            if (i6 != vjbVar.e) {
            }
        }
        i6 = i5 + i4;
        vjbVar.d = i6;
        if (i6 != vjbVar.e) {
            vjbVar.d = 0;
            vjbVar.e = 0;
        }
    }

    @Override // a7c
    public final void b(m28 m28Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(m28Var, i, i2);
            return;
        }
        h(i);
        m28Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // a7c
    public final int c(f83 f83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(f83Var, i, z);
        }
        h(i);
        int read = f83Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // a7c
    public final /* synthetic */ void e(int i, m28 m28Var) {
        nsb.b(this, m28Var, i);
    }

    @Override // a7c
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override // a7c
    public final void g(kq4 kq4Var) {
        kq4Var.t.getClass();
        String str = kq4Var.t;
        x1f.f(pj7.h(str) == 3);
        boolean equals = kq4Var.equals(this.h);
        sjb sjbVar = this.b;
        if (!equals) {
            this.h = kq4Var;
            this.g = sjbVar.i(kq4Var) ? sjbVar.v(kq4Var) : null;
        }
        ujb ujbVar = this.g;
        a7c a7cVar = this.a;
        if (ujbVar == null) {
            a7cVar.g(kq4Var);
            return;
        }
        jq4 a = kq4Var.a();
        a.s = pj7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = sjbVar.B(kq4Var);
        nsb.w(a, a7cVar);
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

    @Override // a7c
    public final void d(long j) {
    }
}
