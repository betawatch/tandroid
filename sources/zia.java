// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zia implements k40 {
    public long b;
    public long c;
    public g40 d;
    public g40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public ByteBuffer h;
    public long i;
    public long j;
    public boolean k;

    @Override // k40
    public final boolean d() {
        return this.k && this.i >= this.j && !this.h.hasRemaining();
    }

    @Override // k40
    public final ByteBuffer e() {
        if (this.k && !this.h.hasRemaining()) {
            long j = this.i;
            long j2 = this.j;
            if (j < j2) {
                long j3 = (j2 - j) * this.d.d;
                d7i.q(j3 >= 0);
                if (this.g.capacity() == 0) {
                    this.g = ByteBuffer.allocateDirect(this.d.d << 12).order(ByteOrder.nativeOrder());
                }
                this.g.clear();
                if (j3 < this.g.capacity()) {
                    this.g.limit((int) j3);
                }
                this.i += this.g.remaining() / this.d.d;
                return this.g;
            }
        }
        ByteBuffer byteBuffer = this.h;
        this.h = k40.a;
        return byteBuffer;
    }

    @Override // k40
    public final void f(i40 i40Var) {
        g40 g40Var = this.e;
        this.d = g40Var;
        long j = this.c;
        this.b = j;
        this.j = ojf.s(g40Var.a, j);
        this.i = 0L;
        ByteBuffer byteBuffer = k40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.h = byteBuffer;
        this.k = false;
        d7i.q(!isActive() || i40Var.a == 0);
    }

    @Override // k40
    public final void g(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            this.i += byteBuffer.remaining() / this.d.d;
            int remaining = byteBuffer.remaining();
            if (this.f.capacity() < remaining) {
                this.f = ByteBuffer.allocateDirect(remaining).order(ByteOrder.nativeOrder());
            } else {
                this.f.clear();
            }
            this.f.put(byteBuffer).flip();
            this.h = this.f;
        }
    }

    @Override // k40
    public final g40 h(g40 g40Var) {
        if (!ojf.P(g40Var.c)) {
            throw new j40(g40Var);
        }
        this.e = g40Var;
        return g40Var;
    }

    @Override // k40
    public final void i() {
        this.k = true;
    }

    @Override // k40
    public final boolean isActive() {
        return (this.d.equals(g40.e) || this.b == -9223372036854775807L) ? false : true;
    }

    @Override // k40
    public final void reset() {
        g40 g40Var = g40.e;
        this.e = g40Var;
        this.d = g40Var;
        this.j = 0L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        this.i = 0L;
        ByteBuffer byteBuffer = k40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.k = false;
    }

    @Override // k40
    public final long j(long j) {
        return j;
    }
}
