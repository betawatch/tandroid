// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wg0 implements k40 {
    public g40 b;
    public g40 c;
    public g40 d;
    public g40 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public wg0() {
        ByteBuffer byteBuffer = k40.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        g40 g40Var = g40.e;
        this.d = g40Var;
        this.e = g40Var;
        this.b = g40Var;
        this.c = g40Var;
    }

    public g40 a(g40 g40Var) {
        if (g40Var.c == 2) {
            return g40Var.a == -1 ? g40.e : g40Var;
        }
        throw new j40(g40Var);
    }

    @Override // k40
    public boolean d() {
        return this.h && this.g == k40.a;
    }

    @Override // k40
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.g;
        this.g = k40.a;
        return byteBuffer;
    }

    @Override // k40
    public final void f(i40 i40Var) {
        this.g = k40.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // k40
    public final g40 h(g40 g40Var) {
        this.d = g40Var;
        this.e = a(g40Var);
        return isActive() ? this.e : g40.e;
    }

    @Override // k40
    public final void i() {
        this.h = true;
        c();
    }

    @Override // k40
    public boolean isActive() {
        return this.e != g40.e;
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

    @Override // k40
    public final void reset() {
        ByteBuffer byteBuffer = k40.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        g40 g40Var = g40.e;
        this.d = g40Var;
        this.e = g40Var;
        this.b = g40Var;
        this.c = g40Var;
        k();
    }

    public void b() {
    }

    public void c() {
    }

    public void k() {
    }

    @Override // k40
    public long j(long j) {
        return j;
    }
}
