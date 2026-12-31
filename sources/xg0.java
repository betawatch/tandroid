// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class xg0 implements l40 {
    public h40 b;
    public h40 c;
    public h40 d;
    public h40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public xg0() {
        ByteBuffer byteBuffer = l40.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        h40 h40Var = h40.e;
        this.d = h40Var;
        this.e = h40Var;
        this.b = h40Var;
        this.c = h40Var;
    }

    public h40 a(h40 h40Var) {
        if (h40Var.c == 2) {
            return h40Var.a == -1 ? h40.e : h40Var;
        }
        throw new k40(h40Var);
    }

    @Override // l40
    public boolean d() {
        return this.h && this.g == l40.a;
    }

    @Override // l40
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.g;
        this.g = l40.a;
        return byteBuffer;
    }

    @Override // l40
    public final void f(j40 j40Var) {
        this.g = l40.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // l40
    public final h40 h(h40 h40Var) {
        this.d = h40Var;
        this.e = a(h40Var);
        return isActive() ? this.e : h40.e;
    }

    @Override // l40
    public final void i() {
        this.h = true;
        c();
    }

    @Override // l40
    public boolean isActive() {
        return this.e != h40.e;
    }

    public final ByteBuffer l(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // l40
    public final void reset() {
        ByteBuffer byteBuffer = l40.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        h40 h40Var = h40.e;
        this.d = h40Var;
        this.e = h40Var;
        this.b = h40Var;
        this.c = h40Var;
        k();
    }

    public void b() {
    }

    public void c() {
    }

    public void k() {
    }

    @Override // l40
    public long j(long j) {
        return j;
    }
}
