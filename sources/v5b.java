// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v5b implements g40 {
    public final boolean b;
    public int c;
    public float d = 1.0f;
    public float e = 1.0f;
    public c40 f;
    public c40 g;
    public c40 h;
    public c40 i;
    public boolean j;
    public u5b k;
    public ByteBuffer l;
    public ByteBuffer m;
    public long n;
    public long o;
    public boolean p;

    public v5b(boolean z) {
        c40 c40Var = c40.e;
        this.f = c40Var;
        this.g = c40Var;
        this.h = c40Var;
        this.i = c40Var;
        ByteBuffer byteBuffer = g40.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.b = z;
    }

    @Override // g40
    public final boolean c() {
        if (this.p) {
            u5b u5bVar = this.k;
            if (u5bVar != null) {
                nif.q(u5bVar.k >= 0);
                if (u5bVar.i.o() * u5bVar.k * u5bVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // g40
    public final ByteBuffer d() {
        u5b u5bVar = this.k;
        if (u5bVar != null) {
            s5b s5bVar = u5bVar.i;
            int i = u5bVar.b;
            nif.q(u5bVar.k >= 0);
            int o = s5bVar.o() * u5bVar.k * i;
            if (o > 0) {
                if (this.l.capacity() < o) {
                    this.l = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.l.clear();
                }
                ByteBuffer byteBuffer = this.l;
                nif.q(u5bVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (s5bVar.o() * i), u5bVar.k);
                s5bVar.c(min, byteBuffer);
                u5bVar.k -= min;
                System.arraycopy(s5bVar.h(), min * i, s5bVar.h(), 0, u5bVar.k * i);
                this.l.flip();
                this.o += o;
                this.m = this.l;
            }
        }
        ByteBuffer byteBuffer2 = this.m;
        this.m = g40.a;
        return byteBuffer2;
    }

    @Override // g40
    public final void e(e40 e40Var) {
        if (isActive()) {
            c40 c40Var = this.f;
            this.h = c40Var;
            c40 c40Var2 = this.g;
            this.i = c40Var2;
            if (this.j) {
                this.k = new u5b(c40Var.a, c40Var.b, this.d, this.e, c40Var2.a, c40Var.c == 4);
            } else {
                u5b u5bVar = this.k;
                if (u5bVar != null) {
                    u5bVar.j = 0;
                    u5bVar.k = 0;
                    u5bVar.l = 0;
                    u5bVar.m = 0;
                    u5bVar.n = 0;
                    u5bVar.o = 0;
                    u5bVar.p = 0;
                    u5bVar.q = 0.0d;
                    u5bVar.i.flush();
                }
            }
        }
        this.m = g40.a;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }

    @Override // g40
    public final void f(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            u5b u5bVar = this.k;
            u5bVar.getClass();
            this.n += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = u5bVar.b;
            s5b s5bVar = u5bVar.i;
            int o = remaining / (s5bVar.o() * i);
            s5bVar.p(o);
            s5bVar.a(remaining, byteBuffer);
            u5bVar.j += o;
            u5bVar.b();
        }
    }

    @Override // g40
    public final c40 g(c40 c40Var) {
        int i = c40Var.c;
        if (i != 2 && i != 4) {
            throw new f40(c40Var);
        }
        int i2 = this.c;
        if (i2 == -1) {
            i2 = c40Var.a;
        }
        this.f = c40Var;
        c40 c40Var2 = new c40(i2, c40Var.b, c40Var.c);
        this.g = c40Var2;
        this.j = true;
        return c40Var2;
    }

    @Override // g40
    public final void h() {
        u5b u5bVar = this.k;
        if (u5bVar != null) {
            int i = u5bVar.j;
            float f = u5bVar.c;
            float f2 = u5bVar.d;
            double d = f / f2;
            int i2 = u5bVar.k + ((int) (((((((i - r7) / d) + u5bVar.o) + u5bVar.q) + u5bVar.l) / (u5bVar.e * f2)) + 0.5d));
            u5bVar.q = 0.0d;
            s5b s5bVar = u5bVar.i;
            int i3 = u5bVar.h << 1;
            s5bVar.p(i + i3);
            s5bVar.d(i * u5bVar.b, i3);
            u5bVar.j += i3;
            u5bVar.b();
            if (u5bVar.k > i2) {
                u5bVar.k = Math.max(i2, 0);
            }
            u5bVar.j = 0;
            u5bVar.o = 0;
            u5bVar.l = 0;
        }
        this.p = true;
    }

    @Override // g40
    public final long i(long j) {
        if (this.o < 1024) {
            return (long) (j / this.d);
        }
        long j2 = this.n;
        this.k.getClass();
        long o = j2 - (r2.i.o() * (r2.j * r2.b));
        int i = this.i.a;
        int i2 = this.h.a;
        long j3 = this.o;
        return i == i2 ? ovc.g0(j, j3, o, RoundingMode.DOWN) : ovc.g0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // g40
    public final boolean isActive() {
        if (this.g.a != -1) {
            return this.b || Math.abs(this.d - 1.0f) >= 1.0E-4f || Math.abs(this.e - 1.0f) >= 1.0E-4f || this.g.a != this.f.a;
        }
        return false;
    }

    @Override // g40
    public final void reset() {
        this.d = 1.0f;
        this.e = 1.0f;
        c40 c40Var = c40.e;
        this.f = c40Var;
        this.g = c40Var;
        this.h = c40Var;
        this.i = c40Var;
        ByteBuffer byteBuffer = g40.a;
        this.l = byteBuffer;
        this.m = byteBuffer;
        this.c = -1;
        this.j = false;
        this.k = null;
        this.n = 0L;
        this.o = 0L;
        this.p = false;
    }
}
