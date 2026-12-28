// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xp9 implements pr9 {
    public final /* synthetic */ v67 a;
    public final /* synthetic */ nm0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ mq9 d;

    public xp9(mq9 mq9Var, v67 v67Var, nm0 nm0Var, String str) {
        this.d = mq9Var;
        this.a = v67Var;
        this.b = nm0Var;
        this.c = str;
    }

    @Override // pr9
    public final void a() {
        v67 v67Var = this.a;
        v67Var.a = (byte) 3;
        mq9 mq9Var = this.d;
        mq9Var.k4.remove(v67Var);
        mq9Var.w3.remove(this.b);
        mq9Var.j3.O(true);
        mq9Var.s3.onContentChanged();
    }

    @Override // pr9
    public final void e(TLRPC.Document document) {
        String str = this.c;
        document.localPath = str;
        mq9 mq9Var = this.d;
        og4.I(mq9Var.q3).h0(str, document);
        v67 v67Var = this.a;
        v67Var.h = document;
        v67Var.a = (byte) 2;
        TL_iv.PageBlock pageBlock = this.b.b;
        if (pageBlock instanceof TL_iv.pageBlockDocument) {
            ((TL_iv.pageBlockDocument) pageBlock).document_id = document.id;
        }
        mq9Var.k4.remove(v67Var);
        mq9Var.j3.O(false);
        mq9Var.s3.onContentChanged();
    }

    @Override // pr9
    public final void g(float f) {
        this.a.f = f;
        nm0 nm0Var = this.b;
        mq9 mq9Var = this.d;
        View L1 = mq9Var.L1(nm0Var);
        if (L1 instanceof xn9) {
            xn9 xn9Var = (xn9) L1;
            xn9Var.g(xn9Var.i());
            xn9Var.l();
            xn9Var.m(false);
            xn9Var.requestLayout();
            xn9Var.invalidate();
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
    public final void f(TLRPC.Document document) {
    }

    @Override // pr9
    public final void b(int i, int i2) {
    }
}
