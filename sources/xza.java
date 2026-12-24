// default package

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xza implements w30 {
    public float b;
    public float c;
    public s30 d;
    public s30 e;
    public s30 f;
    public s30 g;
    public boolean h;
    public wza i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // w30
    public final boolean a() {
        if (this.n) {
            wza wzaVar = this.i;
            if (wzaVar != null) {
                uaf.p(wzaVar.k >= 0);
                if (wzaVar.i.o() * wzaVar.k * wzaVar.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // w30
    public final ByteBuffer b() {
        wza wzaVar = this.i;
        if (wzaVar != null) {
            uza uzaVar = wzaVar.i;
            int i = wzaVar.b;
            uaf.p(wzaVar.k >= 0);
            int o = uzaVar.o() * wzaVar.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                uaf.p(wzaVar.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (uzaVar.o() * i), wzaVar.k);
                uzaVar.b(min, byteBuffer);
                wzaVar.k -= min;
                System.arraycopy(uzaVar.h(), min * i, uzaVar.h(), 0, wzaVar.k * i);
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
                this.i = new wza(s30Var.a, s30Var.b, this.b, this.c, s30Var2.a, s30Var.c == 4);
            } else {
                wza wzaVar = this.i;
                if (wzaVar != null) {
                    wzaVar.j = 0;
                    wzaVar.k = 0;
                    wzaVar.l = 0;
                    wzaVar.m = 0;
                    wzaVar.n = 0;
                    wzaVar.o = 0;
                    wzaVar.p = 0;
                    wzaVar.q = 0.0d;
                    wzaVar.i.flush();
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
            wza wzaVar = this.i;
            wzaVar.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = wzaVar.b;
            uza uzaVar = wzaVar.i;
            int o = remaining / (uzaVar.o() * i);
            uzaVar.p(o);
            uzaVar.a(remaining, byteBuffer);
            wzaVar.j += o;
            wzaVar.b();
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
        wza wzaVar = this.i;
        if (wzaVar != null) {
            int i = wzaVar.j;
            float f = wzaVar.c;
            float f2 = wzaVar.d;
            double d = f / f2;
            int i2 = wzaVar.k + ((int) (((((((i - r7) / d) + wzaVar.o) + wzaVar.q) + wzaVar.l) / (wzaVar.e * f2)) + 0.5d));
            wzaVar.q = 0.0d;
            uza uzaVar = wzaVar.i;
            int i3 = wzaVar.h << 1;
            uzaVar.p(i + i3);
            uzaVar.c(i * wzaVar.b, i3);
            wzaVar.j += i3;
            wzaVar.b();
            if (wzaVar.k > i2) {
                wzaVar.k = Math.max(i2, 0);
            }
            wzaVar.j = 0;
            wzaVar.o = 0;
            wzaVar.l = 0;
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
        return i == i2 ? spc.b0(j, j3, o, RoundingMode.DOWN) : spc.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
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
