// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vpa implements u9a {
    public final u9a a;
    public final int b;
    public long c;
    public final /* synthetic */ wpa d;

    public vpa(wpa wpaVar, u9a u9aVar, int i) {
        this.d = wpaVar;
        this.a = u9aVar;
        this.b = i;
    }

    @Override // u9a
    public final Surface a() {
        return this.a.a();
    }

    @Override // u9a
    public final ze3 b() {
        return this.a.b();
    }

    @Override // u9a
    public final int d() {
        return this.a.d();
    }

    @Override // u9a
    public final int e(Bitmap bitmap, hy2 hy2Var) {
        return this.a.e(bitmap, hy2Var.a());
    }

    @Override // u9a
    public final void f() {
        wpa wpaVar = this.d;
        AtomicInteger atomicInteger = wpaVar.k;
        atomicInteger.decrementAndGet();
        if (wpaVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            wpaVar.f.f(new kia(this, (byte) 13));
        }
    }

    @Override // u9a
    public final boolean g() {
        u9a u9aVar = this.a;
        ze3 b = u9aVar.b();
        b.getClass();
        if (b.isEndOfStream()) {
            wpa wpaVar = this.d;
            wpaVar.k.decrementAndGet();
            if (!wpaVar.j()) {
                if (this.b == 1 && wpaVar.p) {
                    tjf.q(u9aVar.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (wpaVar.k.get() == 0) {
                    wpaVar.f.f(new kia(this, (byte) 13));
                }
                return true;
            }
        }
        tjf.q(u9aVar.g());
        return true;
    }

    @Override // u9a
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
