// default package

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wh0 implements f50 {
    public b50 b;
    public b50 c;
    public b50 d;
    public b50 e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public wh0() {
        ByteBuffer byteBuffer = f50.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        b50 b50Var = b50.e;
        this.d = b50Var;
        this.e = b50Var;
        this.b = b50Var;
        this.c = b50Var;
    }

    public b50 a(b50 b50Var) {
        if (b50Var.c == 2) {
            return b50Var.a == -1 ? b50.e : b50Var;
        }
        throw new e50(b50Var);
    }

    @Override // f50
    public boolean c() {
        return this.h && this.g == f50.a;
    }

    @Override // f50
    public ByteBuffer d() {
        ByteBuffer byteBuffer = this.g;
        this.g = f50.a;
        return byteBuffer;
    }

    @Override // f50
    public final void e(d50 d50Var) {
        this.g = f50.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        b();
    }

    @Override // f50
    public final b50 g(b50 b50Var) {
        this.d = b50Var;
        this.e = a(b50Var);
        return isActive() ? this.e : b50.e;
    }

    @Override // f50
    public final void h() {
        this.h = true;
        j();
    }

    @Override // f50
    public boolean isActive() {
        return this.e != b50.e;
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

    @Override // f50
    public final void reset() {
        ByteBuffer byteBuffer = f50.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        b50 b50Var = b50.e;
        this.d = b50Var;
        this.e = b50Var;
        this.b = b50Var;
        this.c = b50Var;
        k();
    }

    public void b() {
    }

    public void j() {
    }

    public void k() {
    }

    @Override // f50
    public long i(long j) {
        return j;
    }
}
