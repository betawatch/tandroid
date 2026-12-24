// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xj5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final /* synthetic */ yl5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = yl5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view;
        ym5 ym5Var;
        yl5 yl5Var = this.d;
        vj5 vj5Var = yl5Var.k1;
        if (yl5Var.V3 != 1.0f) {
            if (yl5Var.L4 != null && yl5Var.P4) {
                canvas.save();
                float measuredHeight = (yl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / yl5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = (1.0f - yl5Var.V3) * measuredHeight;
                float M = cn.M(13.0f);
                float f2 = yl5Var.V3;
                int i = (int) ((M * f2) + f);
                int i2 = (int) ((1.0f - f2) * measuredHeight);
                yl5Var.L4.getAvatarWavesDrawable().a(canvas, yl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, yl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                yl5Var.L4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yl5Var.L4.getAvatarImageView().t(i, i, i2, i2);
                yl5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                yl5Var.L4.getAvatarImageView().setRoundRadius(yl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (yl5Var.O4 != null && yl5Var.N4 == null && yl5Var.D4) {
                canvas.save();
                float measuredHeight2 = (yl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / yl5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f3 = (1.0f - yl5Var.V3) * measuredHeight2;
                float M2 = cn.M(13.0f);
                float f4 = yl5Var.V3;
                int i3 = (int) ((M2 * f4) + f3);
                int i4 = (int) ((1.0f - f4) * measuredHeight2);
                yl5Var.O4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yl5Var.O4.getAvatarImageView().t(i3, i3, i4, i4);
                yl5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                yl5Var.O4.getAvatarImageView().setRoundRadius(yl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        vj5Var.setAlpha(yl5Var.V3);
        this.c.reset();
        float measuredHeight3 = getMeasuredHeight();
        float measuredWidth = getMeasuredWidth();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, measuredHeight3, measuredWidth);
        this.c.addRoundRect(rectF, new float[]{cn.M(13.0f), cn.M(13.0f), cn.M(13.0f), cn.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (vj5Var.m1) {
            for (int i5 = 0; i5 < vj5Var.getChildCount(); i5++) {
                view = vj5Var.getChildAt(i5);
                if (view instanceof na9) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (ym5Var = yl5Var.N4) != null && ym5Var.w && !yl5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            vj5Var.getChildVisibleRect(view, rect, null);
            int i6 = rect.left;
            if (i6 < (-vj5Var.getMeasuredWidth())) {
                i6 += vj5Var.getMeasuredWidth() << 1;
            } else if (i6 > vj5Var.getMeasuredWidth()) {
                i6 -= vj5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i6, 0.0f);
            yl5Var.N4.draw(canvas);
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
