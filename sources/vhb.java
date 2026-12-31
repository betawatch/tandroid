// default package

import java.io.EOFException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vhb implements m8f {
    public final m8f a;
    public final shb b;
    public uhb g;
    public qq4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = pjf.b;
    public final h48 c = new h48();

    public vhb(m8f m8fVar, shb shbVar) {
        this.a = m8fVar;
        this.b = shbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // m8f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, l8f l8fVar) {
        vhb vhbVar;
        int i4;
        int i5;
        int i6;
        uhb uhbVar;
        byte[] bArr;
        thb thbVar;
        eh ehVar;
        if (this.g == null) {
            this.a.a(j, i, i2, i3, l8fVar);
            return;
        }
        a7i.e("DRM on subtitles is not supported", l8fVar == null);
        int i7 = (this.e - i3) - i2;
        try {
            uhbVar = this.g;
            bArr = this.f;
            thbVar = thb.c;
            ehVar = new eh((Object) this, j, i, (byte) 7);
            vhbVar = this;
            i4 = i2;
            i5 = i7;
        } catch (RuntimeException e) {
            e = e;
            vhbVar = this;
            i4 = i2;
            i5 = i7;
        }
        try {
            uhbVar.O0(bArr, i5, i4, thbVar, ehVar);
        } catch (RuntimeException e2) {
            e = e2;
            RuntimeException runtimeException = e;
            if (!vhbVar.i) {
                throw runtimeException;
            }
            log.h("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            i6 = i5 + i4;
            vhbVar.d = i6;
            if (i6 != vhbVar.e) {
            }
        }
        i6 = i5 + i4;
        vhbVar.d = i6;
        if (i6 != vhbVar.e) {
            vhbVar.d = 0;
            vhbVar.e = 0;
        }
    }

    @Override // m8f
    public final void b(h48 h48Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(h48Var, i, i2);
            return;
        }
        h(i);
        h48Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override // m8f
    public final int c(l73 l73Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(l73Var, i, z);
        }
        h(i);
        int read = l73Var.read(this.f, this.e, i);
        if (read != -1) {
            this.e += read;
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // m8f
    public final /* synthetic */ void e(int i, h48 h48Var) {
        loa.f(this, h48Var, i);
    }

    @Override // m8f
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override // m8f
    public final void g(qq4 qq4Var) {
        qq4Var.t.getClass();
        String str = qq4Var.t;
        a7i.f(rj7.h(str) == 3);
        boolean equals = qq4Var.equals(this.h);
        shb shbVar = this.b;
        if (!equals) {
            this.h = qq4Var;
            this.g = shbVar.l(qq4Var) ? shbVar.v(qq4Var) : null;
        }
        uhb uhbVar = this.g;
        m8f m8fVar = this.a;
        if (uhbVar == null) {
            m8fVar.g(qq4Var);
            return;
        }
        pq4 a = qq4Var.a();
        a.s = rj7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = shbVar.C(qq4Var);
        loa.t(a, m8fVar);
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

    @Override // m8f
    public final void d(long j) {
    }
}
