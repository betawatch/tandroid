// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class vp9 implements lr9 {
    public final /* synthetic */ i67 a;
    public final /* synthetic */ vl0 b;
    public final /* synthetic */ jq9 c;

    public vp9(jq9 jq9Var, i67 i67Var, vl0 vl0Var) {
        this.c = jq9Var;
        this.a = i67Var;
        this.b = vl0Var;
    }

    @Override // lr9
    public final void a() {
        i67 i67Var = this.a;
        i67Var.a = (byte) 3;
        jq9 jq9Var = this.c;
        jq9Var.i4.remove(i67Var);
        ArrayList arrayList = jq9Var.u3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            jq9Var.h3.O(true);
        }
        jq9Var.q3.onContentChanged();
    }

    @Override // lr9
    public final void f(TLRPC.Document document) {
        i67 i67Var = this.a;
        i67Var.h = document;
        i67Var.i = document;
        i67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        jq9 jq9Var = this.c;
        jq9Var.i4.remove(i67Var);
        jq9Var.h3.O(false);
        jq9Var.q3.onContentChanged();
    }

    @Override // lr9
    public final void g(float f) {
        this.a.f = f;
        vl0 vl0Var = this.b;
        jq9 jq9Var = this.c;
        View J1 = jq9Var.J1(vl0Var);
        if (J1 instanceof um9) {
            ((um9) J1).o(false);
            J1.invalidate();
        }
        jq9Var.q3.onContentChanged();
    }

    @Override // lr9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // lr9
    public final void d(TLRPC.Document document) {
    }

    @Override // lr9
    public final void e(TLRPC.Document document) {
    }

    @Override // lr9
    public final void b(int i, int i2) {
    }
}
