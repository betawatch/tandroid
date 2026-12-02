// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zta implements m30 {
    public float b;
    public float c;
    public i30 d;
    public i30 e;
    public i30 f;
    public i30 g;
    public boolean h;
    public yta i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // m30
    public final boolean a() {
        if (this.n) {
            yta ytaVar = this.i;
            if (ytaVar != null) {
                w2f.p(ytaVar.k >= 0);
                if (ytaVar.i.o() * ytaVar.k * ytaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // m30
    public final ByteBuffer b() {
        yta ytaVar = this.i;
        if (ytaVar != null) {
            wta wtaVar = ytaVar.i;
            int i = ytaVar.b;
            w2f.p(ytaVar.k >= 0);
            int o = wtaVar.o() * ytaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                w2f.p(ytaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (wtaVar.o() * i), ytaVar.k);
                wtaVar.b(min, byteBuffer);
                ytaVar.k -= min;
                System.arraycopy(wtaVar.h(), min * i, wtaVar.h(), 0, ytaVar.k * i);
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
                this.i = new yta(i30Var.a, i30Var.b, this.b, this.c, i30Var2.a, i30Var.c == 4);
            } else {
                yta ytaVar = this.i;
                if (ytaVar != null) {
                    ytaVar.j = 0;
                    ytaVar.k = 0;
                    ytaVar.l = 0;
                    ytaVar.m = 0;
                    ytaVar.n = 0;
                    ytaVar.o = 0;
                    ytaVar.p = 0;
                    ytaVar.q = 0.0d;
                    ytaVar.i.flush();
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
            yta ytaVar = this.i;
            ytaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = ytaVar.b;
            wta wtaVar = ytaVar.i;
            int o = remaining / (wtaVar.o() * i);
            wtaVar.p(o);
            wtaVar.a(remaining, byteBuffer);
            ytaVar.j += o;
            ytaVar.b();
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
        yta ytaVar = this.i;
        if (ytaVar != null) {
            int i = ytaVar.j;
            float f = ytaVar.c;
            float f2 = ytaVar.d;
            double d = f / f2;
            int i2 = ytaVar.k + ((int) (((((((i - r7) / d) + ytaVar.o) + ytaVar.q) + ytaVar.l) / (ytaVar.e * f2)) + 0.5d));
            ytaVar.q = 0.0d;
            wta wtaVar = ytaVar.i;
            int i3 = ytaVar.h << 1;
            wtaVar.p(i + i3);
            wtaVar.c(i * ytaVar.b, i3);
            ytaVar.j += i3;
            ytaVar.b();
            if (ytaVar.k > i2) {
                ytaVar.k = Math.max(i2, 0);
            }
            ytaVar.j = 0;
            ytaVar.o = 0;
            ytaVar.l = 0;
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
        return i == i2 ? hic.b0(j, j3, o, RoundingMode.DOWN) : hic.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
