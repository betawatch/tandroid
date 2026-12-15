// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class wq9 implements ls9 {
    public final /* synthetic */ u67 a;
    public final /* synthetic */ wl0 b;
    public final /* synthetic */ jr9 c;

    public wq9(jr9 jr9Var, u67 u67Var, wl0 wl0Var) {
        this.c = jr9Var;
        this.a = u67Var;
        this.b = wl0Var;
    }

    @Override // ls9
    public final void a() {
        u67 u67Var = this.a;
        u67Var.a = (byte) 3;
        jr9 jr9Var = this.c;
        jr9Var.i4.remove(u67Var);
        jr9Var.y4(this.b, u67Var);
        jr9Var.q3.onContentChanged();
    }

    @Override // ls9
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            u67 u67Var = this.a;
            u67Var.j = i;
            u67Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof gs9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override // ls9
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        u67 u67Var = this.a;
        u67Var.g = photo;
        u67Var.a = (byte) 2;
        TLRPC.PhotoSize x = wf4.x(photo.sizes, bm.a1(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            u67Var.j = i;
            u67Var.k = i2;
        }
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = jr9.Q3(wl0Var, u67Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        jr9 jr9Var = this.c;
        jr9Var.i4.remove(u67Var);
        jr9Var.v4(wl0Var);
        jr9Var.q3.onContentChanged();
    }

    @Override // ls9
    public final void d(TLRPC.Document document) {
        u67 u67Var = this.a;
        u67Var.h = document;
        u67Var.a = (byte) 2;
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = jr9.Q3(wl0Var, u67Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        jr9 jr9Var = this.c;
        jr9Var.i4.remove(u67Var);
        jr9Var.v4(wl0Var);
        jr9Var.q3.onContentChanged();
    }

    @Override // ls9
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        jr9 jr9Var = this.c;
        View J1 = jr9Var.J1(wl0Var);
        if (J1 instanceof gs9) {
            J1.requestLayout();
            J1.invalidate();
        }
        jr9Var.q3.onContentChanged();
    }

    @Override // ls9
    public final void e(TLRPC.Document document) {
    }

    @Override // ls9
    public final void f(TLRPC.Document document) {
    }
}
