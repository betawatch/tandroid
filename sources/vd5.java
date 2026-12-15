// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vd5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ vf5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd5(vf5 vf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = vf5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        wg5 wg5Var;
        vf5 vf5Var = this.d;
        td5 td5Var = vf5Var.h1;
        if (vf5Var.S3 != 1.0f) {
            if (vf5Var.I4 != null && vf5Var.M4) {
                canvas.save();
                float measuredHeight = (vf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / vf5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - vf5Var.S3) * measuredHeight;
                float M = bm.M(13.0f);
                float f2 = vf5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                vf5Var.I4.getAvatarWavesDrawable().a(canvas, vf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, vf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                vf5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                vf5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                vf5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                vf5Var.I4.getAvatarImageView().setRoundRadius(vf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (vf5Var.L4 != null && vf5Var.K4 == null && vf5Var.A4) {
                canvas.save();
                float measuredHeight2 = (vf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / vf5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - vf5Var.S3) * measuredHeight2;
                float M2 = bm.M(13.0f);
                float f4 = vf5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                vf5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                vf5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                vf5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                vf5Var.L4.getAvatarImageView().setRoundRadius(vf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        td5Var.setAlpha(vf5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (td5Var.j1) {
            for (int i5 = 0; i5 < td5Var.getChildCount(); i5++) {
                view = td5Var.getChildAt(i5);
                if (view instanceof j29) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (wg5Var = vf5Var.K4) != null && wg5Var.w && !vf5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            td5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-td5Var.getMeasuredWidth())) {
                i6 += td5Var.getMeasuredWidth() << 1;
            } else if (i6 > td5Var.getMeasuredWidth()) {
                i6 -= td5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            vf5Var.K4.draw(canvas);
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
