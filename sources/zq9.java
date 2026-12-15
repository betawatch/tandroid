// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class zq9 implements os9 {
    public final /* synthetic */ x67 a;
    public final /* synthetic */ wl0 b;
    public final /* synthetic */ mr9 c;

    public zq9(mr9 mr9Var, x67 x67Var, wl0 wl0Var) {
        this.c = mr9Var;
        this.a = x67Var;
        this.b = wl0Var;
    }

    @Override // os9
    public final void a() {
        x67 x67Var = this.a;
        x67Var.a = (byte) 3;
        mr9 mr9Var = this.c;
        mr9Var.i4.remove(x67Var);
        mr9Var.y4(this.b, x67Var);
        mr9Var.q3.onContentChanged();
    }

    @Override // os9
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            x67 x67Var = this.a;
            x67Var.j = i;
            x67Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof js9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override // os9
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        x67 x67Var = this.a;
        x67Var.g = photo;
        x67Var.a = (byte) 2;
        TLRPC.PhotoSize x = xf4.x(photo.sizes, bm.a1(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            x67Var.j = i;
            x67Var.k = i2;
        }
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = mr9.Q3(wl0Var, x67Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        mr9 mr9Var = this.c;
        mr9Var.i4.remove(x67Var);
        mr9Var.v4(wl0Var);
        mr9Var.q3.onContentChanged();
    }

    @Override // os9
    public final void d(TLRPC.Document document) {
        x67 x67Var = this.a;
        x67Var.h = document;
        x67Var.a = (byte) 2;
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = mr9.Q3(wl0Var, x67Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        mr9 mr9Var = this.c;
        mr9Var.i4.remove(x67Var);
        mr9Var.v4(wl0Var);
        mr9Var.q3.onContentChanged();
    }

    @Override // os9
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        mr9 mr9Var = this.c;
        View J1 = mr9Var.J1(wl0Var);
        if (J1 instanceof js9) {
            J1.requestLayout();
            J1.invalidate();
        }
        mr9Var.q3.onContentChanged();
    }

    @Override // os9
    public final void e(TLRPC.Document document) {
    }

    @Override // os9
    public final void f(TLRPC.Document document) {
    }
}
