// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zy8 extends zv3 {
    public final sl f2;
    public int g2;
    public final tn h2;
    public final /* synthetic */ oz8 i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy8(oz8 oz8Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.i2 = oz8Var;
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
        int a = this.f2.a(xtb.v0(this.g2 < 0 ? xtb.p7 : xtb.P5, this.i2.f), false);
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
