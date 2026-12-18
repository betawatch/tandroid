// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import java.nio.charset.StandardCharsets;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zad extends EditTextBoldCursor {
    public int Q1;
    public final gm R1;
    public final jo S1;
    public final /* synthetic */ f6c T1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zad(Context context, f6c f6cVar) {
        super(context);
        this.T1 = f6cVar;
        this.Q1 = 960;
        this.R1 = new gm(this);
        jo joVar = new jo(false, true, true);
        this.S1 = joVar;
        joVar.n(0.2f, 160L, i83.h);
        joVar.w(cm.M(15.33f));
        joVar.b = 5;
        joVar.setCallback(this);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int a = this.R1.a(j6c.u0(this.Q1 <= 0 ? j6c.j7 : j6c.J5, this.T1), false);
        jo joVar = this.S1;
        joVar.u(a);
        int M = cm.M(48.0f) + ((getWidth() + getScrollX()) - getPaddingRight());
        int height = getHeight() + getScrollY();
        joVar.setBounds(M - cm.M(48.0f), height - Math.min(cm.M(44.0f), getHeight()), M, height);
        joVar.draw(canvas);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getPaddingLeft() + getScrollX(), getScrollY(), (getWidth() + getScrollX()) - getPaddingRight(), getHeight() + getScrollY());
        super.onDraw(canvas);
        canvas.restore();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        jo joVar = this.S1;
        if (joVar == null) {
            return;
        }
        this.Q1 = 960 - charSequence.toString().getBytes(StandardCharsets.UTF_8).length;
        joVar.a();
        int i4 = this.Q1;
        joVar.t(i4 <= 100 ? Integer.toString(i4) : "", isAttachedToWindow(), true);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S1 || super.verifyDrawable(drawable);
    }
}
