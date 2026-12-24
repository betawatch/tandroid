// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class zh0 implements h50 {
    public d50 b;
    public d50 c;
    public d50 d;
    public d50 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public zh0() {
        ByteBuffer byteBuffer = h50.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        d50 d50Var = d50.e;
        this.d = d50Var;
        this.e = d50Var;
        this.b = d50Var;
        this.c = d50Var;
    }

    public d50 a(d50 d50Var) {
        if (d50Var.c == 2) {
            return d50Var.a == -1 ? d50.e : d50Var;
        }
        throw new g50(d50Var);
    }

    @Override // h50
    public boolean c() {
        return this.h && this.g == h50.a;
    }

    @Override // h50
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.g;
        this.g = h50.a;
        return byteBuffer;
    }

    @Override // h50
    public final void e(f50 f50Var) {
        this.g = h50.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // h50
    public final d50 g(d50 d50Var) {
        this.d = d50Var;
        this.e = a(d50Var);
        return isActive() ? this.e : d50.e;
    }

    @Override // h50
    public final void h() {
        this.h = true;
        j();
    }

    @Override // h50
    public boolean isActive() {
        return this.e != d50.e;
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

    @Override // h50
    public final void reset() {
        ByteBuffer byteBuffer = h50.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        d50 d50Var = d50.e;
        this.d = d50Var;
        this.e = d50Var;
        this.b = d50Var;
        this.c = d50Var;
        k();
    }

    public void b() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // h50
    public long i(long j) {
        return j;
    }
}
