// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xd5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ xf5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = xf5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        yg5 yg5Var;
        xf5 xf5Var = this.d;
        vd5 vd5Var = xf5Var.h1;
        if (xf5Var.S3 != 1.0f) {
            if (xf5Var.I4 != null && xf5Var.M4) {
                canvas.save();
                float measuredHeight = (xf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / xf5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - xf5Var.S3) * measuredHeight;
                float M = bm.M(13.0f);
                float f2 = xf5Var.S3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                xf5Var.I4.getAvatarWavesDrawable().a(canvas, xf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, xf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                xf5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                xf5Var.I4.getAvatarImageView().t(i, i, i2, i2);
                xf5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                xf5Var.I4.getAvatarImageView().setRoundRadius(xf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (xf5Var.L4 != null && xf5Var.K4 == null && xf5Var.A4) {
                canvas.save();
                float measuredHeight2 = (xf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / xf5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - xf5Var.S3) * measuredHeight2;
                float M2 = bm.M(13.0f);
                float f4 = xf5Var.S3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                xf5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                xf5Var.L4.getAvatarImageView().t(i3, i3, i4, i4);
                xf5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                xf5Var.L4.getAvatarImageView().setRoundRadius(xf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        vd5Var.setAlpha(xf5Var.S3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (vd5Var.j1) {
            for (int i5 = 0; i5 < vd5Var.getChildCount(); i5++) {
                view = vd5Var.getChildAt(i5);
                if (view instanceof l29) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (yg5Var = xf5Var.K4) != null && yg5Var.w && !xf5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            vd5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-vd5Var.getMeasuredWidth())) {
                i6 += vd5Var.getMeasuredWidth() << 1;
            } else if (i6 > vd5Var.getMeasuredWidth()) {
                i6 -= vd5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            xf5Var.K4.draw(canvas);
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
