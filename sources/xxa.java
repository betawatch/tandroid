// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class xxa implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public wxa i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // w30
    public final boolean a() {
        if (this.n) {
            wxa wxaVar = this.i;
            if (wxaVar != null) {
                m7f.p(wxaVar.k >= 0);
                if (wxaVar.i.o() * wxaVar.k * wxaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // w30
    public final ByteBuffer b() {
        wxa wxaVar = this.i;
        if (wxaVar != null) {
            uxa uxaVar = wxaVar.i;
            int i = wxaVar.b;
            m7f.p(wxaVar.k >= 0);
            int o = uxaVar.o() * wxaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                m7f.p(wxaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (uxaVar.o() * i), wxaVar.k);
                uxaVar.b(min, byteBuffer);
                wxaVar.k -= min;
                System.arraycopy(uxaVar.h(), min * i, uxaVar.h(), 0, wxaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = w30.a;
        return byteBuffer2;
    }

    @Override // w30
    public final void c(u30 u30Var) {
        if (isActive()) {
            s30 s30Var = this.d;
            this.f = s30Var;
            s30 s30Var2 = this.e;
            this.g = s30Var2;
            if (this.h) {
                this.i = new wxa(s30Var.a, s30Var.b, this.b, this.c, s30Var2.a, s30Var.c == 4);
            } else {
                wxa wxaVar = this.i;
                if (wxaVar != null) {
                    wxaVar.j = 0;
                    wxaVar.k = 0;
                    wxaVar.l = 0;
                    wxaVar.m = 0;
                    wxaVar.n = 0;
                    wxaVar.o = 0;
                    wxaVar.p = 0;
                    wxaVar.q = 0.0d;
                    wxaVar.i.flush();
                }
            }
        }
        this.k = w30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // w30
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            wxa wxaVar = this.i;
            wxaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = wxaVar.b;
            uxa uxaVar = wxaVar.i;
            int o = remaining / (uxaVar.o() * i);
            uxaVar.p(o);
            uxaVar.a(remaining, byteBuffer);
            wxaVar.j += o;
            wxaVar.b();
        }
    }

    @Override // w30
    public final s30 e(s30 s30Var) {
        int i = s30Var.c;
        if (i != 2 && i != 4) {
            throw new v30(s30Var);
        }
        int i2 = s30Var.a;
        this.d = s30Var;
        s30 s30Var2 = new s30(i2, s30Var.b, i);
        this.e = s30Var2;
        this.h = true;
        return s30Var2;
    }

    @Override // w30
    public final void f() {
        wxa wxaVar = this.i;
        if (wxaVar != null) {
            int i = wxaVar.j;
            float f = wxaVar.c;
            float f2 = wxaVar.d;
            double d = f / f2;
            int i2 = wxaVar.k + ((int) (((((((i - r7) / d) + wxaVar.o) + wxaVar.q) + wxaVar.l) / (wxaVar.e * f2)) + 0.5d));
            wxaVar.q = 0.0d;
            uxa uxaVar = wxaVar.i;
            int i3 = wxaVar.h << 1;
            uxaVar.p(i + i3);
            uxaVar.c(i * wxaVar.b, i3);
            wxaVar.j += i3;
            wxaVar.b();
            if (wxaVar.k > i2) {
                wxaVar.k = Math.max(i2, 0);
            }
            wxaVar.j = 0;
            wxaVar.o = 0;
            wxaVar.l = 0;
        }
        this.n = true;
    }

    @Override // w30
    public final long g(long j) {
        if (this.m < 1024) {
            return (long) (j / this.b);
        }
        long j2 = this.l;
        this.i.getClass();
        long o = j2 - (r2.i.o() * (r2.j * r2.b));
        int i = this.g.a;
        int i2 = this.f.a;
        long j3 = this.m;
        return i == i2 ? pmc.b0(j, j3, o, RoundingMode.DOWN) : pmc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // w30
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // w30
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        s30 s30Var = s30.e;
        this.d = s30Var;
        this.e = s30Var;
        this.f = s30Var;
        this.g = s30Var;
        ByteBuffer byteBuffer = w30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
