// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class vm9 implements lo9 {
    public final /* synthetic */ t37 a;
    public final /* synthetic */ xk0 b;
    public final /* synthetic */ in9 c;

    public vm9(in9 in9Var, t37 t37Var, xk0 xk0Var) {
        this.c = in9Var;
        this.a = t37Var;
        this.b = xk0Var;
    }

    @Override // lo9
    public final void a() {
        t37 t37Var = this.a;
        t37Var.a = (byte) 3;
        in9 in9Var = this.c;
        in9Var.h4.remove(t37Var);
        in9Var.x4(this.b, t37Var);
        in9Var.p3.onContentChanged();
    }

    @Override // lo9
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            t37 t37Var = this.a;
            t37Var.j = i;
            t37Var.k = i2;
        }
        View I1 = this.c.I1(this.b);
        if (I1 instanceof fo9) {
            I1.requestLayout();
            I1.invalidate();
        }
    }

    @Override // lo9
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        t37 t37Var = this.a;
        t37Var.g = photo;
        t37Var.a = (byte) 2;
        TLRPC.PhotoSize x = ud4.x(photo.sizes, gl.Z0(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            t37Var.j = i;
            t37Var.k = i2;
        }
        xk0 xk0Var = this.b;
        TL_iv.PageBlock P3 = in9.P3(xk0Var, t37Var);
        if (P3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) P3).photo_id = photo.id;
        }
        in9 in9Var = this.c;
        in9Var.h4.remove(t37Var);
        in9Var.u4(xk0Var);
        in9Var.p3.onContentChanged();
    }

    @Override // lo9
    public final void d(TLRPC.Document document) {
        t37 t37Var = this.a;
        t37Var.h = document;
        t37Var.a = (byte) 2;
        xk0 xk0Var = this.b;
        TL_iv.PageBlock P3 = in9.P3(xk0Var, t37Var);
        if (P3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) P3).video_id = document.id;
        }
        in9 in9Var = this.c;
        in9Var.h4.remove(t37Var);
        in9Var.u4(xk0Var);
        in9Var.p3.onContentChanged();
    }

    @Override // lo9
    public final void g(float f) {
        this.a.f = f;
        xk0 xk0Var = this.b;
        in9 in9Var = this.c;
        View I1 = in9Var.I1(xk0Var);
        if (I1 instanceof fo9) {
            I1.requestLayout();
            I1.invalidate();
        }
        in9Var.p3.onContentChanged();
    }

    @Override // lo9
    public final void e(TLRPC.Document document) {
    }

    @Override // lo9
    public final void f(TLRPC.Document document) {
    }
}
