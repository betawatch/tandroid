// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vwa extends vf0 {
    public vna K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public vwa(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = b50.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        vwa vwaVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        vna vnaVar = this.K;
        if (vnaVar == null) {
            vnaVar = vna.e(this);
            this.K = vnaVar;
        }
        if (vnaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, width, height);
            this.L.rewind();
            this.L.addRoundRect(rectF, pm.M(24.0f), pm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            vwaVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, vwaVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            vwaVar = this;
            canvas2 = canvas;
        }
        int width2 = vwaVar.getWidth();
        Drawable drawable = vwaVar.N;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (vwaVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + vwaVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + vwaVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // vf0, android.view.View
    public final void onAttachedToWindow() {
        vna vnaVar = this.K;
        if (vnaVar != null) {
            vnaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // vf0, android.view.View
    public final void onDetachedFromWindow() {
        vna vnaVar = this.K;
        if (vnaVar != null) {
            vnaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
