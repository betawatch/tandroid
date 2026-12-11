// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xc5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ xe5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = xe5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        yf5 yf5Var;
        xe5 xe5Var = this.d;
        vc5 vc5Var = xe5Var.h1;
        if (xe5Var.S3 != 1.0f) {
            if (xe5Var.I4 != null && xe5Var.M4) {
                canvas.save();
                float measuredHeight = (xe5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / xe5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - xe5Var.S3) * measuredHeight;
                float M = am.M(13.0f);
                float f2 = xe5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                xe5Var.I4.getAvatarWavesDrawable().a(canvas, xe5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, xe5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                xe5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                xe5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                xe5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                xe5Var.I4.getAvatarImageView().setRoundRadius(xe5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (xe5Var.L4 != null && xe5Var.K4 == null && xe5Var.A4) {
                canvas.save();
                float measuredHeight2 = (xe5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / xe5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - xe5Var.S3) * measuredHeight2;
                float M2 = am.M(13.0f);
                float f4 = xe5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                xe5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                xe5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                xe5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                xe5Var.L4.getAvatarImageView().setRoundRadius(xe5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        vc5Var.setAlpha(xe5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{am.M(13.0f), am.M(13.0f), am.M(13.0f), am.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (vc5Var.j1) {
            for (int i5 = 0; i5 < vc5Var.getChildCount(); i5++) {
                view = vc5Var.getChildAt(i5);
                if (view instanceof c19) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (yf5Var = xe5Var.K4) != null && yf5Var.w && !xe5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            vc5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-vc5Var.getMeasuredWidth())) {
                i6 += vc5Var.getMeasuredWidth() << 1;
            } else if (i6 > vc5Var.getMeasuredWidth()) {
                i6 -= vc5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            xe5Var.K4.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.d.b.invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, TLObject.FLAG_30));
    }
}
