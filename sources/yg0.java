// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class yg0 implements g40 {
    public c40 b;
    public c40 c;
    public c40 d;
    public c40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public yg0() {
        ByteBuffer byteBuffer = g40.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        c40 c40Var = c40.e;
        this.d = c40Var;
        this.e = c40Var;
        this.b = c40Var;
        this.c = c40Var;
    }

    public c40 a(c40 c40Var) {
        if (c40Var.c == 2) {
            return c40Var.a == -1 ? c40.e : c40Var;
        }
        throw new f40(c40Var);
    }

    @Override // g40
    public boolean c() {
        return this.h && this.g == g40.a;
    }

    @Override // g40
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.g;
        this.g = g40.a;
        return byteBuffer;
    }

    @Override // g40
    public final void e(e40 e40Var) {
        this.g = g40.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // g40
    public final c40 g(c40 c40Var) {
        this.d = c40Var;
        this.e = a(c40Var);
        return isActive() ? this.e : c40.e;
    }

    @Override // g40
    public final void h() {
        this.h = true;
        j();
    }

    @Override // g40
    public boolean isActive() {
        return this.e != c40.e;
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

    @Override // g40
    public final void reset() {
        ByteBuffer byteBuffer = g40.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        c40 c40Var = c40.e;
        this.d = c40Var;
        this.e = c40Var;
        this.b = c40Var;
        this.c = c40Var;
        k();
    }

    public void b() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // g40
    public long i(long j) {
        return j;
    }
}
