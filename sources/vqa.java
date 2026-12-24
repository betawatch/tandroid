// default package

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vqa implements uaa {
    public final uaa a;
    public final int b;
    public long c;
    public final /* synthetic */ wqa d;

    public vqa(wqa wqaVar, uaa uaaVar, int i) {
        this.d = wqaVar;
        this.a = uaaVar;
        this.b = i;
    }

    @Override // uaa
    public final Surface a() {
        return this.a.a();
    }

    @Override // uaa
    public final bf3 b() {
        return this.a.b();
    }

    @Override // uaa
    public final int d() {
        return this.a.d();
    }

    @Override // uaa
    public final int e(Bitmap bitmap, jy2 jy2Var) {
        return this.a.e(bitmap, jy2Var.a());
    }

    @Override // uaa
    public final void f() {
        wqa wqaVar = this.d;
        AtomicInteger atomicInteger = wqaVar.k;
        atomicInteger.decrementAndGet();
        if (wqaVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            wqaVar.f.f(new fka(this, (byte) 11));
        }
    }

    @Override // uaa
    public final boolean g() {
        uaa uaaVar = this.a;
        bf3 b = uaaVar.b();
        b.getClass();
        if (b.isEndOfStream()) {
            wqa wqaVar = this.d;
            wqaVar.k.decrementAndGet();
            if (!wqaVar.j()) {
                if (this.b == 1 && wqaVar.p) {
                    alf.q(uaaVar.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (wqaVar.k.get() == 0) {
                    wqaVar.f.f(new fka(this, (byte) 11));
                }
                return true;
            }
        }
        alf.q(uaaVar.g());
        return true;
    }

    @Override // uaa
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
