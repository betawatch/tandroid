// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class xq9 implements ms9 {
    public final /* synthetic */ v67 a;
    public final /* synthetic */ wl0 b;
    public final /* synthetic */ kr9 c;

    public xq9(kr9 kr9Var, v67 v67Var, wl0 wl0Var) {
        this.c = kr9Var;
        this.a = v67Var;
        this.b = wl0Var;
    }

    @Override // ms9
    public final void a() {
        v67 v67Var = this.a;
        v67Var.a = (byte) 3;
        kr9 kr9Var = this.c;
        kr9Var.i4.remove(v67Var);
        kr9Var.y4(this.b, v67Var);
        kr9Var.q3.onContentChanged();
    }

    @Override // ms9
    public final void b(int i, int i2) {
        if (i > 0 && i2 > 0) {
            v67 v67Var = this.a;
            v67Var.j = i;
            v67Var.k = i2;
        }
        View J1 = this.c.J1(this.b);
        if (J1 instanceof hs9) {
            J1.requestLayout();
            J1.invalidate();
        }
    }

    @Override // ms9
    public final void c(TLRPC.Photo photo) {
        int i;
        int i2;
        v67 v67Var = this.a;
        v67Var.g = photo;
        v67Var.a = (byte) 2;
        TLRPC.PhotoSize x = xf4.x(photo.sizes, bm.a1(false), false, null, false);
        if (x != null && (i = x.w) > 0 && (i2 = x.h) > 0) {
            v67Var.j = i;
            v67Var.k = i2;
        }
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = kr9.Q3(wl0Var, v67Var);
        if (Q3 instanceof TL_iv.pageBlockPhoto) {
            ((TL_iv.pageBlockPhoto) Q3).photo_id = photo.id;
        }
        kr9 kr9Var = this.c;
        kr9Var.i4.remove(v67Var);
        kr9Var.v4(wl0Var);
        kr9Var.q3.onContentChanged();
    }

    @Override // ms9
    public final void d(TLRPC.Document document) {
        v67 v67Var = this.a;
        v67Var.h = document;
        v67Var.a = (byte) 2;
        wl0 wl0Var = this.b;
        TL_iv.PageBlock Q3 = kr9.Q3(wl0Var, v67Var);
        if (Q3 instanceof TL_iv.pageBlockVideo) {
            ((TL_iv.pageBlockVideo) Q3).video_id = document.id;
        }
        kr9 kr9Var = this.c;
        kr9Var.i4.remove(v67Var);
        kr9Var.v4(wl0Var);
        kr9Var.q3.onContentChanged();
    }

    @Override // ms9
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        kr9 kr9Var = this.c;
        View J1 = kr9Var.J1(wl0Var);
        if (J1 instanceof hs9) {
            J1.requestLayout();
            J1.invalidate();
        }
        kr9Var.q3.onContentChanged();
    }

    @Override // ms9
    public final void e(TLRPC.Document document) {
    }

    @Override // ms9
    public final void f(TLRPC.Document document) {
    }
}
