// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xt8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final gz c;
    public final vg0 d;
    private Path e;
    public final /* synthetic */ yt8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt8(yt8 yt8Var, Context context) {
        super(context);
        this.f = yt8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new sk((byte) 8));
        frameLayout.setClipToOutline(true);
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        frameLayout.addView(vg0Var);
        frameLayout.setWillNotDraw(false);
        gz gzVar = new gz(context);
        this.c = gzVar;
        gzVar.setBackgroundColor(0);
        frameLayout.addView(gzVar, hyg.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        gzVar.addView(textureView, hyg.c(-1.0f, -1));
        addView(frameLayout, hyg.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        Path path;
        Path path2;
        Path path3;
        yt8 yt8Var = this.f;
        float[] fArr = yt8Var.m;
        s7b s7bVar = yt8Var.j;
        if (!yt8Var.n || yt8Var.e == null || yt8Var.a == null) {
            return;
        }
        yt8Var.i();
        float left = yt8Var.o - getLeft();
        float top = yt8Var.p - getTop();
        canvas.save();
        float f2 = yt8Var.O;
        float f3 = yt8Var.A;
        float f4 = ((f2 * f3) + 1.0f) - f3;
        canvas.scale(f4, f4, yt8Var.s + left, yt8Var.t + top);
        float f5 = yt8Var.J;
        float f6 = yt8Var.A;
        canvas.translate((f5 * f6) + left, (yt8Var.K * f6) + top);
        ImageReceiver imageReceiver = yt8Var.g;
        if (imageReceiver != null && imageReceiver.D()) {
            float f7 = yt8Var.B;
            if (f7 != 1.0f) {
                float f8 = f7 + 0.10666667f;
                yt8Var.B = f8;
                if (f8 > 1.0f) {
                    yt8Var.B = 1.0f;
                } else {
                    yt8Var.f();
                }
            }
            yt8Var.g.setAlpha(yt8Var.B);
        }
        float f9 = yt8Var.u;
        float f10 = yt8Var.v;
        float f11 = yt8Var.w;
        float f12 = yt8Var.y;
        if (f11 == f12 && yt8Var.x == yt8Var.z) {
            f = 1.0f;
        } else {
            float f13 = f4 < 1.0f ? 0.0f : f4 < 1.4f ? (f4 - 1.0f) / 0.4f : 1.0f;
            float f14 = yt8Var.z;
            f = 1.0f;
            float f15 = yt8Var.x;
            float f16 = ((f14 - f15) / 2.0f) * f13;
            f9 -= f16;
            float f17 = ((f12 - f11) / 2.0f) * f13;
            f10 -= f17;
            ImageReceiver imageReceiver2 = yt8Var.f;
            if (imageReceiver2 != null) {
                imageReceiver2.h0(f9, f10, (f16 * 2.0f) + f15, (f17 * 2.0f) + f11);
            }
        }
        if (yt8Var.R) {
            float f18 = yt8Var.s - yt8Var.u;
            FrameLayout frameLayout = this.a;
            frameLayout.setPivotX(f18);
            frameLayout.setPivotY(yt8Var.t - yt8Var.v);
            frameLayout.setScaleY(f4);
            frameLayout.setScaleX(f4);
            frameLayout.setTranslationX((yt8Var.J * f4 * yt8Var.A) + f9 + left);
            frameLayout.setTranslationY((yt8Var.K * f4 * yt8Var.A) + f10 + top);
        } else {
            ImageReceiver imageReceiver3 = yt8Var.f;
            if (imageReceiver3 != null) {
                if (yt8Var.B != f) {
                    if (imageReceiver3.x() != null || yt8Var.f.l() != null || yt8Var.g.x() != null || yt8Var.g.l() != null) {
                        invalidate();
                    }
                    yt8Var.f.g(canvas);
                    ImageReceiver imageReceiver4 = yt8Var.g;
                    ImageReceiver imageReceiver5 = yt8Var.f;
                    imageReceiver4.h0(imageReceiver5.O0, imageReceiver5.P0, imageReceiver5.Q0, imageReceiver5.R0);
                    yt8Var.g.g(canvas);
                } else {
                    yt8Var.g.h0(imageReceiver3.O0, imageReceiver3.P0, imageReceiver3.Q0, imageReceiver3.R0);
                    yt8Var.g.g(canvas);
                    if (yt8Var.g.x() != null || yt8Var.g.l() != null) {
                        invalidate();
                    }
                }
            }
        }
        if (yt8Var.i) {
            yt8Var.h.setAlpha(yt8Var.f.getAlpha());
            yt8Var.h.r0(yt8Var.f.y());
            ImageReceiver imageReceiver6 = yt8Var.h;
            ImageReceiver imageReceiver7 = yt8Var.f;
            imageReceiver6.h0(imageReceiver7.O0, imageReceiver7.P0, imageReceiver7.Q0, imageReceiver7.R0);
            yt8Var.h.g(canvas);
            int[] y = yt8Var.f.y();
            float f19 = y[0];
            fArr[1] = f19;
            fArr[0] = f19;
            float f20 = y[1];
            fArr[3] = f20;
            fArr[2] = f20;
            float f21 = y[2];
            fArr[5] = f21;
            fArr[4] = f21;
            float f22 = y[3];
            fArr[7] = f22;
            fArr[6] = f22;
            RectF rectF = an.P;
            ImageReceiver imageReceiver8 = yt8Var.f;
            rectF.set(imageReceiver8.O0, imageReceiver8.P0, imageReceiver8.v(), yt8Var.f.w());
            path = yt8Var.l;
            path.rewind();
            path2 = yt8Var.l;
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.save();
            path3 = yt8Var.l;
            canvas.clipPath(path3);
            if (yt8Var.k != null) {
                ImageReceiver imageReceiver9 = yt8Var.f;
                canvas.translate(imageReceiver9.O0, imageReceiver9.P0);
                r7b r7bVar = yt8Var.k;
                xt8 xt8Var = yt8Var.d;
                ImageReceiver imageReceiver10 = yt8Var.f;
                r7bVar.c(canvas, xt8Var, (int) imageReceiver10.Q0, (int) imageReceiver10.R0, 1.0f, false);
            } else {
                s7bVar.h(fr2.p(-1, (int) (yt8Var.f.getAlpha() * 82.875f)));
                ImageReceiver imageReceiver11 = yt8Var.f;
                s7bVar.setBounds((int) imageReceiver11.O0, (int) imageReceiver11.P0, (int) imageReceiver11.v(), (int) yt8Var.f.w());
                s7bVar.draw(canvas);
            }
            canvas.restore();
            invalidate();
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        wt8 wt8Var;
        yt8 yt8Var = this.f;
        float[] fArr = yt8Var.Q;
        if (yt8Var.C == null) {
            float f3 = yt8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                yt8Var.P = f4;
                if (f4 > 1.0f) {
                    yt8Var.P = 1.0f;
                } else {
                    yt8Var.f();
                }
            }
        }
        float interpolation = c93.f.getInterpolation(yt8Var.P) * yt8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation == 1.0f || (wt8Var = yt8Var.F) == null) {
            a(canvas);
            super.dispatchDraw(canvas);
            f = 0.0f;
            f2 = measuredHeight;
        } else {
            wt8Var.b(fArr);
            canvas.save();
            float f5 = 1.0f - interpolation;
            float f6 = fArr[0] * f5;
            float measuredHeight2 = (fArr[1] * f5) + (getMeasuredHeight() * interpolation);
            canvas.clipRect(0.0f, f6, getMeasuredWidth(), measuredHeight2);
            a(canvas);
            super.dispatchDraw(canvas);
            canvas.restore();
            f2 = measuredHeight2;
            f = f6;
        }
        yt8Var.d(canvas, 1.0f - interpolation, yt8Var.o - getLeft(), yt8Var.p - getTop(), f, f2);
    }
}
