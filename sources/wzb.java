// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wzb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final xha c;
    public final /* synthetic */ w0c d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wzb(w0c w0cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = w0cVar;
                super(context);
                this.b = new RectF();
                this.c = new xha(w0cVar.a);
                break;
            default:
                this.d = w0cVar;
                this.b = new RectF();
                this.c = new xha(w0cVar.a);
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        xha xhaVar = this.c;
        w0c w0cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                cyb.G1(w0cVar.F0, w0cVar.z0, xhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xhaVar.b(1.0f, 1));
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                cyb.G1(w0cVar.G0, w0cVar.z0, xhaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, xhaVar.b(1.0f, 1));
                break;
        }
    }
}
