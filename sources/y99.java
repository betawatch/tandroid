// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y99 extends af0 {
    public boolean H;
    public dm I;
    public fm J;
    public boolean K;
    public final /* synthetic */ aa9 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y99(aa9 aa9Var, Context context) {
        super(context);
        this.L = aa9Var;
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
            this.I.setAlpha(ds7.d4);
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
            aa9 aa9Var = this.L;
            if (aa9Var.a != 2 || aa9Var.z) {
                getImageReceiver().y().J(0, false, false);
                getImageReceiver().y().start();
            } else {
                getImageReceiver().y().J(getImageReceiver().y().e[0] - 1, false, false);
            }
        }
        super.onDraw(canvas);
    }
}
