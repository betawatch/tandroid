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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xb1 extends tv3 {
    public im0 d0;
    public ul0 e0;
    public final /* synthetic */ atb f0;
    public final /* synthetic */ em0 g0;
    public final /* synthetic */ dc1 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb1(dc1 dc1Var, Context context, wra wraVar, int i, d73 d73Var, atb atbVar, em0 em0Var) {
        super(context, wraVar, null, i, true, d73Var);
        this.h0 = dc1Var;
        this.f0 = atbVar;
        this.g0 = em0Var;
    }

    @Override // tv3
    public final void C() {
        this.h0.M.a();
    }

    @Override // tv3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dc1 dc1Var = this.h0;
        if ((dc1Var instanceof mc1) && ((mc1) dc1Var).O1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // tv3
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        if (emojiView != null) {
            dc1 dc1Var = this.h0;
            if (dc1Var.getEditTextStyle() == 2 || dc1Var.getEditTextStyle() == 3) {
                emojiView.x0 = false;
                emojiView.x2 = false;
                emojiView.setShouldDrawBackground(false);
                if (dc1Var instanceof hc1) {
                    emojiView.setPadding(0, 0, 0, gl.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.L2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new xi((byte) 1));
        }
    }

    @Override // tv3
    public final void h(Canvas canvas, nv3 nv3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = nv3Var;
        dc1 dc1Var = this.h0;
        wib wibVar = dc1Var.d;
        RectF rectF = dc1Var.z0;
        rectF.set(0.0f, 0.0f, view.getWidth(), gl.M(29.0f) + view.getHeight());
        if (dc1Var.h0 != null) {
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
                ul0 c = dc1Var.h0.c(view, null, false);
                c.q(izd.i(this.f0));
                this.e0 = c;
                c.u(gl.M(29.0f), gl.M(29.0f), i, i2, true);
                ul0 ul0Var = this.e0;
                ul0Var.U = true;
                ul0Var.v(gl.M(32.0f));
                ul0 ul0Var2 = this.e0;
                ul0Var2.S.g = 0.4f;
                ul0Var2.o();
            }
            Rect rect = gl.Q;
            rectF.round(rect);
            this.e0.setBounds(rect);
            this.e0.draw(canvas);
            return;
        }
        if (dc1Var.g()) {
            im0 im0Var = this.d0;
            if (im0Var == null) {
                im0Var = new im0(this.g0, view, 7, false);
                this.d0 = im0Var;
            }
            dc1Var.h(im0Var, canvas, dc1Var.z0, gl.M(29.0f), false, 0.0f, -view.getY(), false);
            wibVar.m = gl.M(29.0f);
            wibVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, gl.M(29.0f) + ((int) rectF.bottom));
            wibVar.draw(canvas);
            return;
        }
        Paint paint = dc1Var.e;
        FrameLayout frameLayout = dc1Var.K;
        if (dc1Var.o0 > 0.0f && dc1Var.u0 != null && dc1Var.s0 != null && (bitmap = dc1Var.r0) != null && !bitmap.isRecycled()) {
            dc1Var.t0.reset();
            dc1Var.t0.postScale(frameLayout.getWidth() / dc1Var.r0.getWidth(), frameLayout.getHeight() / dc1Var.r0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            dc1Var.t0.postTranslate(-f, -f2);
            dc1Var.s0.setLocalMatrix(dc1Var.t0);
            dc1Var.u0.setAlpha((int) (dc1Var.o0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, dc1Var.u0);
        }
        paint.setAlpha((int) (dc1Var.u0 == null ? 128.0f : gl.V1(dc1Var.o0, 128, or7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // tv3
    public final void r() {
        this.h0.M.a();
    }

    @Override // tv3
    public final void t(int i, int i2) {
        this.h0.s(i, i2);
    }

    @Override // tv3
    public final boolean w(int i) {
        dc1 dc1Var = this.h0;
        xb1 xb1Var = dc1Var.f;
        ObjectAnimator objectAnimator = dc1Var.g0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == dc1Var.c0) {
            return false;
        }
        dc1Var.invalidate();
        if (!dc1Var.a0) {
            return true;
        }
        dc1Var.a0 = false;
        if (dc1Var.b0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = dc1Var.g0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == dc1Var.c0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = dc1Var.g0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        xb1Var.getEditText().setScrollY(dc1Var.b0);
        fv3 editText = xb1Var.getEditText();
        int i2 = dc1Var.b0;
        dc1Var.c0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        dc1Var.g0 = ofInt;
        ofInt.setDuration(240L);
        dc1Var.g0.setInterpolator(q53.h);
        dc1Var.g0.addListener(new n81((Object) this, (byte) 2));
        dc1Var.g0.start();
        return false;
    }

    @Override // tv3
    public final void x() {
        this.h0.M.e = true;
    }
}
