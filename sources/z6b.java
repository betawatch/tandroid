// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class z6b extends cg0 {
    public oxa K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public z6b(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = h50.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        z6b z6bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        oxa oxaVar = this.K;
        if (oxaVar == null) {
            oxaVar = oxa.e(this);
            this.K = oxaVar;
        }
        if (oxaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, width, height);
            this.L.rewind();
            this.L.addRoundRect(rectF, nm.M(24.0f), nm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            z6bVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, z6bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            z6bVar = this;
            canvas2 = canvas;
        }
        int width2 = z6bVar.getWidth();
        Drawable drawable = z6bVar.N;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (z6bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + z6bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + z6bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // cg0, android.view.View
    public final void onAttachedToWindow() {
        oxa oxaVar = this.K;
        if (oxaVar != null) {
            oxaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // cg0, android.view.View
    public final void onDetachedFromWindow() {
        oxa oxaVar = this.K;
        if (oxaVar != null) {
            oxaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
