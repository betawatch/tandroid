// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.TextureView;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zm8 extends FrameLayout {
    public final FrameLayout a;
    public final TextureView b;
    public final gy c;
    public final mf0 d;
    private Path e;
    public final /* synthetic */ an8 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm8(an8 an8Var, Context context) {
        super(context);
        this.f = an8Var;
        this.e = new Path();
        new Paint(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        frameLayout.setOutlineProvider(new sj((byte) 10));
        frameLayout.setClipToOutline(true);
        mf0 mf0Var = new mf0(context);
        this.d = mf0Var;
        frameLayout.addView(mf0Var);
        frameLayout.setWillNotDraw(false);
        gy gyVar = new gy(context);
        this.c = gyVar;
        gyVar.setBackgroundColor(0);
        frameLayout.addView(gyVar, l3f.e(-1, -1, 17));
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        textureView.setOpaque(false);
        gyVar.addView(textureView, l3f.c(-1.0f, -1));
        addView(frameLayout, l3f.c(-2.0f, -2));
        setWillNotDraw(false);
    }

    public final void a(Canvas canvas) {
        float f;
        Path path;
        Path path2;
        Path path3;
        an8 an8Var = this.f;
        float[] fArr = an8Var.m;
        fza fzaVar = an8Var.j;
        if (!an8Var.n || an8Var.e == null || an8Var.a == null) {
            return;
        }
        an8Var.i();
        float left = an8Var.o - getLeft();
        float top = an8Var.p - getTop();
        canvas.save();
        float f2 = an8Var.O;
        float f3 = an8Var.A;
        float f4 = ((f2 * f3) + 1.0f) - f3;
        canvas.scale(f4, f4, an8Var.s + left, an8Var.t + top);
        float f5 = an8Var.J;
        float f6 = an8Var.A;
        canvas.translate((f5 * f6) + left, (an8Var.K * f6) + top);
        ImageReceiver imageReceiver = an8Var.g;
        if (imageReceiver != null && imageReceiver.E()) {
            float f7 = an8Var.B;
            if (f7 != 1.0f) {
                float f8 = f7 + 0.10666667f;
                an8Var.B = f8;
                if (f8 > 1.0f) {
                    an8Var.B = 1.0f;
                } else {
                    an8Var.f();
                }
            }
            an8Var.g.setAlpha(an8Var.B);
        }
        float f9 = an8Var.u;
        float f10 = an8Var.v;
        float f11 = an8Var.w;
        float f12 = an8Var.y;
        if (f11 == f12 && an8Var.x == an8Var.z) {
            f = 1.0f;
        } else {
            float f13 = f4 < 1.0f ? 0.0f : f4 < 1.4f ? (f4 - 1.0f) / 0.4f : 1.0f;
            float f14 = an8Var.z;
            f = 1.0f;
            float f15 = an8Var.x;
            float f16 = ((f14 - f15) / 2.0f) * f13;
            f9 -= f16;
            float f17 = ((f12 - f11) / 2.0f) * f13;
            f10 -= f17;
            ImageReceiver imageReceiver2 = an8Var.f;
            if (imageReceiver2 != null) {
                imageReceiver2.i0(f9, f10, (f16 * 2.0f) + f15, (f17 * 2.0f) + f11);
            }
        }
        if (an8Var.R) {
            float f18 = an8Var.s - an8Var.u;
            FrameLayout frameLayout = this.a;
            frameLayout.setPivotX(f18);
            frameLayout.setPivotY(an8Var.t - an8Var.v);
            frameLayout.setScaleY(f4);
            frameLayout.setScaleX(f4);
            frameLayout.setTranslationX((an8Var.J * f4 * an8Var.A) + f9 + left);
            frameLayout.setTranslationY((an8Var.K * f4 * an8Var.A) + f10 + top);
        } else {
            ImageReceiver imageReceiver3 = an8Var.f;
            if (imageReceiver3 != null) {
                if (an8Var.B != f) {
                    if (imageReceiver3.y() != null || an8Var.f.m() != null || an8Var.g.y() != null || an8Var.g.m() != null) {
                        invalidate();
                    }
                    an8Var.f.h(canvas, null);
                    ImageReceiver imageReceiver4 = an8Var.g;
                    ImageReceiver imageReceiver5 = an8Var.f;
                    imageReceiver4.i0(imageReceiver5.L0, imageReceiver5.M0, imageReceiver5.N0, imageReceiver5.O0);
                    an8Var.g.h(canvas, null);
                } else {
                    an8Var.g.i0(imageReceiver3.L0, imageReceiver3.M0, imageReceiver3.N0, imageReceiver3.O0);
                    an8Var.g.h(canvas, null);
                    if (an8Var.g.y() != null || an8Var.g.m() != null) {
                        invalidate();
                    }
                }
            }
        }
        if (an8Var.i) {
            an8Var.h.setAlpha(an8Var.f.getAlpha());
            an8Var.h.s0(an8Var.f.z());
            ImageReceiver imageReceiver6 = an8Var.h;
            ImageReceiver imageReceiver7 = an8Var.f;
            imageReceiver6.i0(imageReceiver7.L0, imageReceiver7.M0, imageReceiver7.N0, imageReceiver7.O0);
            an8Var.h.h(canvas, null);
            int[] z = an8Var.f.z();
            float f19 = z[0];
            fArr[1] = f19;
            fArr[0] = f19;
            float f20 = z[1];
            fArr[3] = f20;
            fArr[2] = f20;
            float f21 = z[2];
            fArr[5] = f21;
            fArr[4] = f21;
            float f22 = z[3];
            fArr[7] = f22;
            fArr[6] = f22;
            RectF rectF = bm.P;
            ImageReceiver imageReceiver8 = an8Var.f;
            rectF.set(imageReceiver8.L0, imageReceiver8.M0, imageReceiver8.w(), an8Var.f.x());
            path = an8Var.l;
            path.rewind();
            path2 = an8Var.l;
            path2.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.save();
            path3 = an8Var.l;
            canvas.clipPath(path3);
            if (an8Var.k != null) {
                ImageReceiver imageReceiver9 = an8Var.f;
                canvas.translate(imageReceiver9.L0, imageReceiver9.M0);
                eza ezaVar = an8Var.k;
                zm8 zm8Var = an8Var.d;
                ImageReceiver imageReceiver10 = an8Var.f;
                ezaVar.c(canvas, zm8Var, (int) imageReceiver10.N0, (int) imageReceiver10.O0, 1.0f, false);
            } else {
                fzaVar.h(hp2.o(-1, (int) (an8Var.f.getAlpha() * 82.875f)));
                ImageReceiver imageReceiver11 = an8Var.f;
                fzaVar.setBounds((int) imageReceiver11.L0, (int) imageReceiver11.M0, (int) imageReceiver11.w(), (int) an8Var.f.x());
                fzaVar.draw(canvas);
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
        ym8 ym8Var;
        an8 an8Var = this.f;
        float[] fArr = an8Var.Q;
        if (an8Var.C == null) {
            float f3 = an8Var.P;
            if (f3 != 1.0f) {
                float f4 = f3 + 0.07272727f;
                an8Var.P = f4;
                if (f4 > 1.0f) {
                    an8Var.P = 1.0f;
                } else {
                    an8Var.f();
                }
            }
        }
        float interpolation = f73.f.getInterpolation(an8Var.P) * an8Var.A;
        float measuredHeight = getMeasuredHeight();
        if (interpolation == 1.0f || (ym8Var = an8Var.F) == null) {
            a(canvas);
            super.dispatchDraw(canvas);
            f = 0.0f;
            f2 = measuredHeight;
        } else {
            ym8Var.b(fArr);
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
        an8Var.d(canvas, 1.0f - interpolation, an8Var.o - getLeft(), an8Var.p - getTop(), f, f2);
    }
}
