// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class yp9 implements pr9 {
    public final /* synthetic */ v67 a;
    public final /* synthetic */ nm0 b;
    public final /* synthetic */ mq9 c;

    public yp9(mq9 mq9Var, v67 v67Var, nm0 nm0Var) {
        this.c = mq9Var;
        this.a = v67Var;
        this.b = nm0Var;
    }

    @Override // pr9
    public final void a() {
        v67 v67Var = this.a;
        v67Var.a = (byte) 3;
        mq9 mq9Var = this.c;
        mq9Var.k4.remove(v67Var);
        ArrayList arrayList = mq9Var.w3;
        int indexOf = arrayList.indexOf(this.b);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            mq9Var.j3.O(true);
        }
        mq9Var.s3.onContentChanged();
    }

    @Override // pr9
    public final void f(TLRPC.Document document) {
        v67 v67Var = this.a;
        v67Var.h = document;
        v67Var.i = document;
        v67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            ((TL_iv.pageBlockAudio) pageBlock).audio_id = document.id;
        }
        mq9 mq9Var = this.c;
        mq9Var.k4.remove(v67Var);
        mq9Var.j3.O(false);
        mq9Var.s3.onContentChanged();
    }

    @Override // pr9
    public final void g(float f) {
        this.a.f = f;
        nm0 nm0Var = this.b;
        mq9 mq9Var = this.c;
        View L1 = mq9Var.L1(nm0Var);
        if (L1 instanceof zm9) {
            ((zm9) L1).o(false);
            L1.invalidate();
        }
        mq9Var.s3.onContentChanged();
    }

    @Override // pr9
    public final void c(TLRPC.Photo photo) {
    }

    @Override // pr9
    public final void d(TLRPC.Document document) {
    }

    @Override // pr9
    public final void e(TLRPC.Document document) {
    }

    @Override // pr9
    public final void b(int i, int i2) {
    }
}
