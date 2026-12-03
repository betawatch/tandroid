// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class z99 extends af0 {
    public boolean H;
    public dm I;
    public fm J;
    public boolean K;
    public final /* synthetic */ ba9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z99(ba9 ba9Var, Context context) {
        super(context);
        this.L = ba9Var;
        getImageReceiver().T(3);
    }

    @Override // af0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.K = true;
        dm dmVar = this.I;
        if (dmVar != null) {
            dmVar.b(this);
        }
        fm fmVar = this.J;
        if (fmVar != null) {
            fmVar.f(this);
        }
    }

    @Override // af0, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.K = false;
        dm dmVar = this.I;
        if (dmVar != null) {
            dmVar.o(this);
        }
        fm fmVar = this.J;
        if (fmVar != null) {
            fmVar.d(this);
        }
    }

    @Override // af0, android.view.View
    public final void onDraw(Canvas canvas) {
        dm dmVar = this.I;
        if (dmVar != null) {
            dmVar.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.I.setAlpha(es7.d4);
            this.I.draw(canvas);
            this.H = true;
            return;
        }
        fm fmVar = this.J;
        if (fmVar != null) {
            fmVar.e(0, 0, getMeasuredWidth(), getMeasuredHeight());
            this.J.b(canvas);
            this.H = true;
            return;
        }
        if (getImageReceiver().y() != null && getImageReceiver().y().l0) {
            this.H = true;
        }
        if (!this.H && getImageReceiver().y() != null && !getImageReceiver().y().l0) {
            ba9 ba9Var = this.L;
            if (ba9Var.a != 2 || ba9Var.z) {
                getImageReceiver().y().I(0, false, false);
                getImageReceiver().y().start();
            } else {
                getImageReceiver().y().I(getImageReceiver().y().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
