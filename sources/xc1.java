// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xc1 extends lx3 {
    public gn0 d0;
    public rm0 e0;
    public final /* synthetic */ yxb f0;
    public final /* synthetic */ cn0 g0;
    public final /* synthetic */ dd1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc1(dd1 dd1Var, Context context, mwa mwaVar, int i, s83 s83Var, yxb yxbVar, cn0 cn0Var) {
        super(context, mwaVar, null, i, true, s83Var);
        this.h0 = dd1Var;
        this.f0 = yxbVar;
        this.g0 = cn0Var;
    }

    @Override // lx3
    public final void C() {
        this.h0.M.a();
    }

    @Override // lx3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dd1 dd1Var = this.h0;
        if ((dd1Var instanceof md1) && ((md1) dd1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // lx3
    public final void g() {
        super.g();
        o54 emojiView = getEmojiView();
        if (emojiView != null) {
            dd1 dd1Var = this.h0;
            if (dd1Var.getEditTextStyle() == 2 || dd1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (dd1Var instanceof hd1) {
                    emojiView.setPadding(0, 0, 0, bm.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new sj((byte) 1));
        }
    }

    @Override // lx3
    public final void h(Canvas canvas, fx3 fx3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = fx3Var;
        dd1 dd1Var = this.h0;
        unb unbVar = dd1Var.d;
        RectF rectF = dd1Var.z0;
        rectF.set(0.0f, 0.0f, view.getWidth(), bm.M(29.0f) + view.getHeight());
        if (dd1Var.h0 != null) {
            if (this.e0 == null) {
                if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = getRootWindowInsets()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                    RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                    i2 = roundedCorner == null ? 0 : roundedCorner.getRadius();
                    i = roundedCorner2 == null ? 0 : roundedCorner2.getRadius();
                }
                rm0 c = dd1Var.h0.c(view, null, false);
                c.q(q4e.i(this.f0));
                this.e0 = c;
                c.u(bm.M(29.0f), bm.M(29.0f), i, i2, true);
                rm0 rm0Var = this.e0;
                rm0Var.V = true;
                rm0Var.v(bm.M(32.0f));
                rm0 rm0Var2 = this.e0;
                rm0Var2.T.g = 0.4f;
                rm0Var2.o();
            }
            Rect rect = bm.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
            return;
        }
        if (dd1Var.g()) {
            gn0 gn0Var = this.d0;
            if (gn0Var == null) {
                gn0Var = new gn0(this.g0, view, 7, false);
                this.d0 = gn0Var;
            }
            dd1Var.h(gn0Var, canvas, dd1Var.z0, bm.M(29.0f), false, 0.0f, -view.getY(), false);
            unbVar.m = bm.M(29.0f);
            unbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, bm.M(29.0f) + ((int) rectF.bottom));
            unbVar.draw(canvas);
            return;
        }
        Paint paint = dd1Var.e;
        FrameLayout frameLayout = dd1Var.K;
        if (dd1Var.o0 > 0.0f && dd1Var.u0 != null && dd1Var.s0 != null && (bitmap = dd1Var.r0) != null && !bitmap.isRecycled()) {
            dd1Var.t0.reset();
            dd1Var.t0.postScale(frameLayout.getWidth() / dd1Var.r0.getWidth(), frameLayout.getHeight() / dd1Var.r0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            dd1Var.t0.postTranslate(-f, -f2);
            dd1Var.s0.setLocalMatrix(dd1Var.t0);
            dd1Var.u0.setAlpha((int) (dd1Var.o0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, dd1Var.u0);
        }
        paint.setAlpha((int) (dd1Var.u0 == null ? 128.0f : bm.X1(dd1Var.o0, 128, rv7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // lx3
    public final void r() {
        this.h0.M.a();
    }

    @Override // lx3
    public final void t(int i, int i2) {
        this.h0.s(i, i2);
    }

    @Override // lx3
    public final boolean w(int i) {
        dd1 dd1Var = this.h0;
        xc1 xc1Var = dd1Var.f;
        ObjectAnimator objectAnimator = dd1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == dd1Var.c0) {
            return false;
        }
        dd1Var.invalidate();
        if (!dd1Var.a0) {
            return true;
        }
        dd1Var.a0 = false;
        if (dd1Var.b0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = dd1Var.g0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == dd1Var.c0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = dd1Var.g0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        xc1Var.getEditText().setScrollY(dd1Var.b0);
        xw3 editText = xc1Var.getEditText();
        int i2 = dd1Var.b0;
        dd1Var.c0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        dd1Var.g0 = ofInt;
        ofInt.setDuration(240L);
        dd1Var.g0.setInterpolator(f73.h);
        dd1Var.g0.addListener(new o91((Object) this, (byte) 2));
        dd1Var.g0.start();
        return false;
    }

    @Override // lx3
    public final void x() {
        this.h0.M.e = true;
    }
}
