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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zc1 extends zx3 {
    public xn0 g0;
    public in0 h0;
    public final /* synthetic */ wie i0;
    public final /* synthetic */ tn0 j0;
    public final /* synthetic */ ed1 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc1(ed1 ed1Var, Context context, zua zuaVar, int i, x73 x73Var, wie wieVar, tn0 tn0Var) {
        super(context, zuaVar, null, i, true, x73Var);
        this.k0 = ed1Var;
        this.i0 = wieVar;
        this.j0 = tn0Var;
    }

    @Override // zx3
    public final void C() {
        this.k0.P.a();
    }

    @Override // zx3
    public final boolean b() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ed1 ed1Var = this.k0;
        if ((ed1Var instanceof od1) && ((od1) ed1Var).R1) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // zx3
    public final void g() {
        super.g();
        t54 emojiView = getEmojiView();
        if (emojiView != null) {
            ed1 ed1Var = this.k0;
            if (ed1Var.getEditTextStyle() == 2 || ed1Var.getEditTextStyle() == 3) {
                emojiView.A0 = false;
                emojiView.z2 = false;
                emojiView.setShouldDrawBackground(false);
                if (ed1Var instanceof id1) {
                    emojiView.setPadding(0, 0, 0, nm.n);
                    emojiView.c = 3;
                }
                emojiView.updateColors();
            }
        }
        if (emojiView != null) {
            emojiView.N2 = true;
            emojiView.setClipToOutline(true);
            emojiView.setOutlineProvider(new hk((byte) 1));
        }
    }

    @Override // zx3
    public final void h(Canvas canvas, ux3 ux3Var) {
        Bitmap bitmap;
        int i;
        int i2;
        WindowInsets rootWindowInsets;
        View view = ux3Var;
        ed1 ed1Var = this.k0;
        xlb xlbVar = ed1Var.d;
        RectF rectF = ed1Var.C0;
        rectF.set(0.0f, 0.0f, view.getWidth(), nm.M(29.0f) + view.getHeight());
        if (ed1Var.k0 != null) {
            if (this.h0 == null) {
                if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = getRootWindowInsets()) == null) {
                    i = 0;
                    i2 = 0;
                } else {
                    RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(3);
                    RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(2);
                    i2 = roundedCorner == null ? 0 : roundedCorner.getRadius();
                    i = roundedCorner2 == null ? 0 : roundedCorner2.getRadius();
                }
                in0 c = ed1Var.k0.c(view, null, false);
                c.q(ksg.i(this.i0));
                this.h0 = c;
                c.u(nm.M(29.0f), nm.M(29.0f), i, i2, true);
                in0 in0Var = this.h0;
                in0Var.X = true;
                in0Var.v(nm.M(32.0f));
                in0 in0Var2 = this.h0;
                in0Var2.V.g = 0.4f;
                in0Var2.o();
            }
            Rect rect = nm.Q;
            rectF.round(rect);
            this.h0.setBounds(rect);
            this.h0.draw(canvas);
            return;
        }
        if (ed1Var.g()) {
            xn0 xn0Var = this.g0;
            if (xn0Var == null) {
                xn0Var = new xn0(this.j0, view, 7, false);
                this.g0 = xn0Var;
            }
            ed1Var.h(xn0Var, canvas, ed1Var.C0, nm.M(29.0f), false, 0.0f, -view.getY(), false);
            xlbVar.m = nm.M(29.0f);
            xlbVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, nm.M(29.0f) + ((int) rectF.bottom));
            xlbVar.draw(canvas);
            return;
        }
        Paint paint = ed1Var.e;
        FrameLayout frameLayout = ed1Var.N;
        if (ed1Var.r0 > 0.0f && ed1Var.x0 != null && ed1Var.v0 != null && (bitmap = ed1Var.u0) != null && !bitmap.isRecycled()) {
            ed1Var.w0.reset();
            ed1Var.w0.postScale(frameLayout.getWidth() / ed1Var.u0.getWidth(), frameLayout.getHeight() / ed1Var.u0.getHeight());
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i3 = 0; i3 < 8 && view != null; i3++) {
                f += view.getX();
                f2 += view.getY();
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            ed1Var.w0.postTranslate(-f, -f2);
            ed1Var.v0.setLocalMatrix(ed1Var.w0);
            ed1Var.x0.setAlpha((int) (ed1Var.r0 * 255.0f * 0.95f));
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, ed1Var.x0);
        }
        paint.setAlpha((int) (ed1Var.x0 == null ? 128.0f : nm.Y1(ed1Var.r0, 128, yv7.i2) * 0.95f));
        canvas.drawRoundRect(rectF, 0.0f, 0.0f, paint);
    }

    @Override // zx3
    public final void r() {
        this.k0.P.a();
    }

    @Override // zx3
    public final void t(int i, int i2) {
        this.k0.s(i, i2);
    }

    @Override // zx3
    public final boolean w(int i) {
        ed1 ed1Var = this.k0;
        zc1 zc1Var = ed1Var.f;
        ObjectAnimator objectAnimator = ed1Var.j0;
        if (objectAnimator != null && objectAnimator.isRunning() && i == ed1Var.f0) {
            return false;
        }
        ed1Var.invalidate();
        if (!ed1Var.d0) {
            return true;
        }
        ed1Var.d0 = false;
        if (ed1Var.e0 == i) {
            return true;
        }
        ObjectAnimator objectAnimator2 = ed1Var.j0;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && i == ed1Var.f0) {
            return true;
        }
        ObjectAnimator objectAnimator3 = ed1Var.j0;
        if (objectAnimator3 != null) {
            objectAnimator3.cancel();
        }
        zc1Var.getEditText().setScrollY(ed1Var.e0);
        nx3 editText = zc1Var.getEditText();
        int i2 = ed1Var.e0;
        ed1Var.f0 = i;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", i2, i);
        ed1Var.j0 = ofInt;
        ofInt.setDuration(240L);
        ed1Var.j0.setInterpolator(h63.h);
        ed1Var.j0.addListener(new sz0(this, (byte) 3));
        ed1Var.j0.start();
        return false;
    }

    @Override // zx3
    public final void x() {
        this.k0.P.e = true;
    }
}
