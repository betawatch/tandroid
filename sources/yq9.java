// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class yq9 implements os9 {
    public final /* synthetic */ x67 a;
    public final /* synthetic */ wl0 b;
    public final /* synthetic */ mr9 c;

    public yq9(mr9 mr9Var, x67 x67Var, wl0 wl0Var) {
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
        ArrayList arrayList = mr9Var.u3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            mr9Var.h3.O(true);
        }
        mr9Var.q3.onContentChanged();
    }

    @Override // os9
    public final void f(TLRPC.Document document) {
        x67 x67Var = this.a;
        x67Var.h = document;
        x67Var.i = document;
        x67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        mr9 mr9Var = this.c;
        mr9Var.i4.remove(x67Var);
        mr9Var.h3.O(false);
        mr9Var.q3.onContentChanged();
    }

    @Override // os9
    public final void g(float f) {
        this.a.f = f;
        wl0 wl0Var = this.b;
        mr9 mr9Var = this.c;
        View J1 = mr9Var.J1(wl0Var);
        if (J1 instanceof vn9) {
            ((vn9) J1).o(false);
            J1.invalidate();
        }
        mr9Var.q3.onContentChanged();
    }

    @Override // os9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // os9
    public final void d(TLRPC.Document document) {
    }

    @Override // os9
    public final void e(TLRPC.Document document) {
    }

    @Override // os9
    public final void b(int i, int i2) {
    }
}
