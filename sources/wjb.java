// default package

import java.io.EOFException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class wjb implements c7c {
    public final c7c a;
    public final tjb b;
    public vjb g;
    public jq4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = mhc.b;
    public final n28 c = new n28();

    public wjb(c7c c7cVar, tjb tjbVar) {
        this.a = c7cVar;
        this.b = tjbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // c7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, b7c b7cVar) {
        wjb wjbVar;
        int i4;
        int i5;
        int i6;
        vjb vjbVar;
        byte[] bArr;
        ujb ujbVar;
        kf kfVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, b7cVar);
            return;
        }
        y1f.e("DRM on subtitles is not supported", b7cVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            vjbVar = this.g;
            bArr = this.f;
            ujbVar = ujb.c;
            kfVar = new kf((Object) this, j, i, (byte) 7);
            wjbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            wjbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            vjbVar.B(bArr, i5, i4, ujbVar, kfVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!wjbVar.i) {
                throw runtimeException;
            }
            bld.g("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            wjbVar.d = i6;
            if (i6 != wjbVar.e) {
            }
        }
        i6 = i5 + i4;
        wjbVar.d = i6;
        if (i6 != wjbVar.e) {
            wjbVar.d = 0;
            wjbVar.e = 0;
        }
    }

    @Override // c7c
    public final void b(n28 n28Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(n28Var, i, i2);
            return;
        }
        h(i);
        n28Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // c7c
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

    @Override // c7c
    public final /* synthetic */ void e(int i, n28 n28Var) {
        psb.b(this, n28Var, i);
    }

    @Override // c7c
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override // c7c
    public final void g(jq4 jq4Var) {
        jq4Var.t.getClass();
        String str = jq4Var.t;
        y1f.f(pj7.h(str) == 3);
        boolean equals = jq4Var.equals(this.h);
        tjb tjbVar = this.b;
        if (!equals) {
            this.h = jq4Var;
            this.g = tjbVar.i(jq4Var) ? tjbVar.v(jq4Var) : null;
        }
        vjb vjbVar = this.g;
        c7c c7cVar = this.a;
        if (vjbVar == null) {
            c7cVar.g(jq4Var);
            return;
        }
        iq4 a = jq4Var.a();
        a.s = pj7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = tjbVar.B(jq4Var);
        psb.w(a, c7cVar);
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

    @Override // c7c
    public final void d(long j) {
    }
}
