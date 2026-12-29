// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zqf extends EditTextBoldCursor {
    public int Q1;
    public final rm R1;
    public final uo S1;
    public final /* synthetic */ ule T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zqf(Context context, ule uleVar) {
        super(context);
        this.T1 = uleVar;
        this.Q1 = 960;
        this.R1 = new rm(this);
        uo uoVar = new uo(false, true, true);
        this.S1 = uoVar;
        uoVar.n(0.2f, 160L, i63.h);
        uoVar.w(nm.M(15.33f));
        uoVar.b = 5;
        uoVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.R1.a(yle.u0(this.Q1 <= 0 ? yle.j7 : yle.J5, this.T1), false);
        uo uoVar = this.S1;
        uoVar.u(a);
        int M = nm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        uoVar.setBounds(M - nm.M(48.0f), height - Math.min(nm.M(44.0f), getHeight()), M, height);
        uoVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, sx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, sx3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        uo uoVar = this.S1;
        if (uoVar == null) {
            return;
        }
        this.Q1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        uoVar.a();
        int i4 = this.Q1;
        uoVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S1 || super.verifyDrawable(drawable);
    }
}
