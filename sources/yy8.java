// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yy8 extends zv3 {
    public final sl f2;
    public int g2;
    public final tn h2;
    public final /* synthetic */ nz8 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy8(nz8 nz8Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.i2 = nz8Var;
        this.f2 = new sl(this);
        tn tnVar = new tn(false, true, true);
        this.h2 = tnVar;
        tnVar.n(0.2f, 160L, j63.h);
        tnVar.w(ol.M(15.33f));
        tnVar.setCallback(this);
        tnVar.b = 5;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.f2.a(wtb.v0(this.g2 < 0 ? wtb.p7 : wtb.P5, this.i2.f), false);
        tn tnVar = this.h2;
        tnVar.u(a);
        tnVar.setBounds(getScrollX(), 0, getWidth() + getScrollX(), getHeight());
        tnVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        tn tnVar = this.h2;
        if (tnVar != null) {
            this.g2 = 12 - charSequence.length();
            tnVar.a();
            tnVar.t(this.g2 > 4 ? "" : String.valueOf(this.g2), true, true);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.h2 || super.verifyDrawable(drawable);
    }
}
