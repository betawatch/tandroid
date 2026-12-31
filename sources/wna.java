// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wna implements l40 {
    public long b;
    public long c;
    public h40 d;
    public h40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public ByteBuffer h;
    public long i;
    public long j;
    public boolean k;

    @Override // l40
    public final boolean d() {
        return this.k && this.i >= this.j && !this.h.hasRemaining();
    }

    @Override // l40
    public final ByteBuffer e() {
        if (this.k && !this.h.hasRemaining()) {
            long j = this.i;
            long j2 = this.j;
            if (j < j2) {
                long j3 = (j2 - j) * this.d.d;
                a7i.q(j3 >= 0);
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
        this.h = l40.a;
        return byteBuffer;
    }

    @Override // l40
    public final void f(j40 j40Var) {
        h40 h40Var = this.e;
        this.d = h40Var;
        long j = this.c;
        this.b = j;
        this.j = pjf.s(h40Var.a, j);
        this.i = 0L;
        ByteBuffer byteBuffer = l40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.h = byteBuffer;
        this.k = false;
        a7i.q(!isActive() || j40Var.a == 0);
    }

    @Override // l40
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

    @Override // l40
    public final h40 h(h40 h40Var) {
        if (!pjf.P(h40Var.c)) {
            throw new k40(h40Var);
        }
        this.e = h40Var;
        return h40Var;
    }

    @Override // l40
    public final void i() {
        this.k = true;
    }

    @Override // l40
    public final boolean isActive() {
        return (this.d.equals(h40.e) || this.b == -9223372036854775807L) ? false : true;
    }

    @Override // l40
    public final void reset() {
        h40 h40Var = h40.e;
        this.e = h40Var;
        this.d = h40Var;
        this.j = 0L;
        this.b = -9223372036854775807L;
        this.c = -9223372036854775807L;
        this.i = 0L;
        ByteBuffer byteBuffer = l40.a;
        this.g = byteBuffer;
        this.f = byteBuffer;
        this.k = false;
    }

    @Override // l40
    public final long j(long j) {
        return j;
    }
}
