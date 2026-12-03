// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yta implements m30 {
    public float b;
    public float c;
    public i30 d;
    public i30 e;
    public i30 f;
    public i30 g;
    public boolean h;
    public xta i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // m30
    public final boolean a() {
        if (this.n) {
            xta xtaVar = this.i;
            if (xtaVar != null) {
                v2f.p(xtaVar.k >= 0);
                if (xtaVar.i.o() * xtaVar.k * xtaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // m30
    public final ByteBuffer b() {
        xta xtaVar = this.i;
        if (xtaVar != null) {
            vta vtaVar = xtaVar.i;
            int i = xtaVar.b;
            v2f.p(xtaVar.k >= 0);
            int o = vtaVar.o() * xtaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                v2f.p(xtaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (vtaVar.o() * i), xtaVar.k);
                vtaVar.b(min, byteBuffer);
                xtaVar.k -= min;
                System.arraycopy(vtaVar.h(), min * i, vtaVar.h(), 0, xtaVar.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = m30.a;
        return byteBuffer2;
    }

    @Override // m30
    public final void c(k30 k30Var) {
        if (isActive()) {
            i30 i30Var = this.d;
            this.f = i30Var;
            i30 i30Var2 = this.e;
            this.g = i30Var2;
            if (this.h) {
                this.i = new xta(i30Var.a, i30Var.b, this.b, this.c, i30Var2.a, i30Var.c == 4);
            } else {
                xta xtaVar = this.i;
                if (xtaVar != null) {
                    xtaVar.j = 0;
                    xtaVar.k = 0;
                    xtaVar.l = 0;
                    xtaVar.m = 0;
                    xtaVar.n = 0;
                    xtaVar.o = 0;
                    xtaVar.p = 0;
                    xtaVar.q = 0.0d;
                    xtaVar.i.flush();
                }
            }
        }
        this.k = m30.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // m30
    public final void d(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            xta xtaVar = this.i;
            xtaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = xtaVar.b;
            vta vtaVar = xtaVar.i;
            int o = remaining / (vtaVar.o() * i);
            vtaVar.p(o);
            vtaVar.a(remaining, byteBuffer);
            xtaVar.j += o;
            xtaVar.b();
        }
    }

    @Override // m30
    public final i30 e(i30 i30Var) {
        int i = i30Var.c;
        if (i != 2 && i != 4) {
            throw new l30(i30Var);
        }
        int i2 = i30Var.a;
        this.d = i30Var;
        i30 i30Var2 = new i30(i2, i30Var.b, i);
        this.e = i30Var2;
        this.h = true;
        return i30Var2;
    }

    @Override // m30
    public final void f() {
        xta xtaVar = this.i;
        if (xtaVar != null) {
            int i = xtaVar.j;
            float f = xtaVar.c;
            float f2 = xtaVar.d;
            double d = f / f2;
            int i2 = xtaVar.k + ((int) (((((((i - r7) / d) + xtaVar.o) + xtaVar.q) + xtaVar.l) / (xtaVar.e * f2)) + 0.5d));
            xtaVar.q = 0.0d;
            vta vtaVar = xtaVar.i;
            int i3 = xtaVar.h << 1;
            vtaVar.p(i + i3);
            vtaVar.c(i * xtaVar.b, i3);
            xtaVar.j += i3;
            xtaVar.b();
            if (xtaVar.k > i2) {
                xtaVar.k = Math.max(i2, 0);
            }
            xtaVar.j = 0;
            xtaVar.o = 0;
            xtaVar.l = 0;
        }
        this.n = true;
    }

    @Override // m30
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
        return i == i2 ? gic.b0(j, j3, o, RoundingMode.DOWN) : gic.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // m30
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // m30
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        i30 i30Var = i30.e;
        this.d = i30Var;
        this.e = i30Var;
        this.f = i30Var;
        this.g = i30Var;
        ByteBuffer byteBuffer = m30.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
