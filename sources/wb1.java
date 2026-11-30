// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Objects;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.z;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class wb1 extends sb1 {
    public boolean S0;
    public final ImageView T0;
    public boolean U0;
    public final ImageView V0;
    public final rb1 W0;
    public gv5 X0;
    public final gc Y0;
    public final ImageView Z0;
    public jh5 a1;
    public int b1;
    public final int[] c1;
    public final jh5 d1;
    public final Runnable e1;
    public final RectF f1;
    public final Drawable g1;
    public final gn h1;
    public final w41 i1;
    public jl0 j1;
    public final lm k1;
    public final lm l1;
    public final lm m1;
    public boolean n1;
    public boolean o1;
    public final tb1 p1;
    public boolean q1;
    public gfc r1;
    public boolean s1;

    public wb1(Context context, z zVar, jpa jpaVar, FrameLayout frameLayout, kqb kqbVar, tl0 tl0Var, Runnable runnable) {
        super(context, zVar, jpaVar, frameLayout, kqbVar, tl0Var);
        float f;
        float f2;
        this.b1 = 0;
        byte b = 3;
        this.c1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.f1 = new RectF();
        gn gnVar = new gn(false, false, false);
        this.h1 = gnVar;
        this.i1 = new w41(this);
        t43 t43Var = t43.h;
        this.k1 = new lm(this, 0L, 350L, t43Var);
        this.l1 = new lm(this, 0L, 350L, t43Var);
        this.m1 = new lm(this, 0L, 350L, t43Var);
        this.p1 = new tb1(this, (byte) 0);
        this.e1 = runnable;
        gnVar.w(gl.M(14.0f));
        gnVar.N = gl.q.x;
        gnVar.u(-1);
        boolean z = this instanceof pd8;
        if (z) {
            gnVar.t(sc6.M0(2131748071, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            gnVar.t(sc6.M0(2131748070, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.T0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(pqb.f0(1090519039, 1, gl.M(18.0f)));
        C(false);
        int i = (z ? 48 : 80) | 3;
        float f3 = z ? 6.0f : 0.0f;
        if (z) {
            f2 = 0.0f;
            f = 0.0f;
        } else {
            f = 6.0f;
            f2 = 0.0f;
        }
        float f4 = f2;
        addView(imageView, que.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.V0 = imageView2;
        rb1 rb1Var = new rb1(5);
        this.W0 = rb1Var;
        imageView2.setImageDrawable(rb1Var);
        imageView2.setBackground(pqb.f0(1090519039, 1, gl.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, que.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        jh5 jh5Var = new jh5(context, z ? 1 : 3);
        this.d1 = jh5Var;
        jh5Var.r(12.0f);
        jh5Var.setPadding(gl.M(12.0f), gl.M(z ? 8.0f : f4), gl.M(12.0f), gl.M(z ? f4 : 8.0f));
        jh5Var.o(1.0f, -21.0f);
        jh5Var.q(true);
        addView(jh5Var, que.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.Z0 = imageView3;
        gc gcVar = new gc(context);
        this.Y0 = gcVar;
        imageView3.setImageDrawable(gcVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(pqb.f0(1090519039, 1, gl.M(16.0f)));
        addView(imageView3, que.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(sc6.M0(2131755003, null));
        g1f.a(imageView3);
        this.f.getEditText().addTextChangedListener(new b7(this, b));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new t81(this, (byte) 4));
        imageView2.setOnClickListener(new ub1((Object) this, (Object) zVar, (byte) 0));
    }

    public abstract void A();

    public abstract void B();

    public final void C(boolean z) {
        this.S0 = z;
        ImageView imageView = this.T0;
        imageView.animate().cancel();
        int i = 0;
        imageView.setVisibility(z ? 0 : 8);
        imageView.setAlpha(z ? 1.0f : 0.0f);
        imageView.setTranslationX(z ? 0.0f : gl.M(-8.0f));
        mb1 mb1Var = this.f;
        mb1Var.getEditText().setTranslationX(gl.V1(this.o0, getEditTextLeft() + gl.M(-26.0f), gl.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mb1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = gl.M(32 + i);
        mb1Var.setLayoutParams(marginLayoutParams);
    }

    public final void D(boolean z, boolean z2) {
        if (this.n1 == z && z2) {
            return;
        }
        this.n1 = z;
        if (!z2) {
            this.l1.f(z, true);
        }
        invalidate();
    }

    public final void E(boolean z, boolean z2) {
        this.U0 = z;
        ImageView imageView = this.V0;
        imageView.animate().cancel();
        int i = 0;
        if (z2) {
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : gl.M(8.0f)).withEndAction(new vb1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : gl.M(8.0f));
        }
        mb1 mb1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mb1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = gl.M(32 + i);
        mb1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.s1 != z) {
            if (z) {
                ce7.s1(this.V).Q1().b();
            }
            this.s1 = z;
            ImageView imageView = this.Z0;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(t43.h).setDuration(420L).withEndAction(new vb1(this, z, (byte) 1)).start();
            if (!z) {
                jh5 jh5Var = this.a1;
                if (jh5Var != null) {
                    jh5Var.f(true);
                    this.a1 = null;
                    return;
                }
                return;
            }
            gc gcVar = this.Y0;
            Objects.requireNonNull(gcVar);
            imageView.postDelayed(new fc(gcVar, (byte) 1), 220L);
            jh5 jh5Var2 = this.a1;
            if (jh5Var2 != null) {
                jh5Var2.f(true);
                this.a1 = null;
            }
            if (ce7.e1().getInt("aihintshown", 0) < 3) {
                jh5 jh5Var3 = new jh5(getContext(), 3);
                this.a1 = jh5Var3;
                jh5Var3.q(true);
                this.a1.u(sc6.M0(2131754989, null));
                this.a1.p(1.0f, ((-imageView.getWidth()) / 2.0f) + gl.M(4.0f));
                addView(this.a1, que.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                jh5 jh5Var4 = this.a1;
                jh5Var4.r0 = new a31(this, jh5Var3, (byte) 14);
                jh5Var4.d = 4000L;
                jh5Var4.w();
                ce7.e1().edit().putInt("aihintshown", ce7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(kqb kqbVar) {
        this.a = kqbVar;
        this.h.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, pqb.U5, false), PorterDuff.Mode.SRC_IN));
        int M = gl.M(16.0f);
        int i = pqb.qg;
        ShapeDrawable K = pqb.K(M, pqb.v0(i, kqbVar));
        in2 in2Var = this.n;
        in2Var.a = K;
        in2Var.invalidateSelf();
        this.W0.g(-1, pqb.v0(i, kqbVar), -1);
    }

    @Override // sb1
    public final int a() {
        return 0;
    }

    @Override // sb1
    public final void c(boolean z) {
        int i = (z || !this.U0) ? 8 : 0;
        ImageView imageView = this.V0;
        imageView.setVisibility(i);
        int i2 = (z || !this.S0) ? 8 : 0;
        ImageView imageView2 = this.T0;
        imageView2.setVisibility(i2);
        if (z) {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
        }
    }

    @Override // sb1
    public final void d(boolean z) {
        if (!z) {
            this.V0.setVisibility(this.U0 ? 0 : 8);
            this.T0.setVisibility(this.S0 ? 0 : 8);
        }
        jh5 jh5Var = this.d1;
        if (jh5Var != null) {
            jh5Var.f(true);
        }
    }

    @Override // sb1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.A0;
        ImageView imageView = this.Z0;
        if (imageView != null) {
            imageView.setTranslationX(-gl.M((1.0f - this.o0) * 4.0f));
            if (this instanceof pd8) {
                f2 = rectF.bottom - gl.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.k1.e(false, this.f.getEditText().getLineCount())) + 4.0f) * gl.M(3.0f) * i) + f2);
        }
        float f3 = this.l1.f(this.n1, !G());
        float d = this.m1.d(this.o1);
        if (f3 > 0.0f) {
            float a = this.i1.a(0.03f);
            int M = gl.M((1.0f - this.o0) * 4.0f);
            boolean z = this instanceof pd8;
            gn gnVar = this.h1;
            RectF rectF2 = this.f1;
            if (z) {
                f = 1.0f;
                rectF2.set(gl.M(7.0f) + M, rectF.bottom + gl.M(10.0f), ck9.v(gnVar.c(), gl.M(11.0f), d, gl.M(44.0f) + M), rectF.bottom + gl.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(gl.M(7.0f) + M, rectF.top - gl.M(42.0f), ck9.v(gnVar.c(), gl.M(11.0f), d, gl.M(44.0f) + M), rectF.top - gl.M(10.0f));
            }
            if (f3 < f) {
                canvas.saveLayerAlpha(rectF2, (int) (f3 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            ll0 ll0Var = this.h0;
            if (ll0Var != null) {
                if (this.j1 == null) {
                    jl0 c = ll0Var.c(this, null, false);
                    c.q(awd.i(this.a));
                    c.r(gl.M(5.0f));
                    c.s(gl.M(16.0f));
                    this.j1 = c;
                }
                Rect rect = gl.Q;
                rectF2.round(rect);
                rect.inset(-gl.M(5.0f), -gl.M(5.0f));
                this.j1.setBounds(rect);
                this.j1.draw(canvas);
            }
            int M2 = (int) (rectF2.left + gl.M(9.0f));
            int centerY = (int) (rectF2.centerY() - gl.M(10.0f));
            int M3 = (int) (rectF2.left + gl.M(29.0f));
            int centerY2 = (int) (rectF2.centerY() + gl.M(10.0f));
            Drawable drawable = this.g1;
            drawable.setBounds(M2, centerY, M3, centerY2);
            drawable.draw(canvas);
            gnVar.o(rectF2.left + gl.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            gnVar.C = (int) (d * 255.0f);
            gnVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // sb1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.f1;
        lm lmVar = this.l1;
        w41 w41Var = this.i1;
        if (action == 0) {
            w41Var.c(lmVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (w41Var.i && (lmVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                w41Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && w41Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.h1.t(sc6.M0(this instanceof pd8 ? 2131748071 : 2131748070, null), true, true);
            }
            w41Var.c(false);
            return true;
        }
        return w41Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // sb1
    public final boolean f(View view) {
        return view != this.d1;
    }

    @Override // sb1
    public int getCaptionDefaultLimit() {
        return ce7.s1(this.V).l4.o1.f();
    }

    @Override // sb1
    public int getCaptionLimit() {
        return pdc.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // sb1
    public int getCaptionPremiumLimit() {
        return ce7.s1(this.V).l4.p1.f();
    }

    @Override // sb1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // sb1
    public int getEditTextLeft() {
        if (this.S0) {
            return gl.M(31.0f);
        }
        return 0;
    }

    @Override // sb1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // sb1
    public final void r(int i) {
        this.d1.setTranslationY(((-Math.min(gl.M(34.0f), i)) - gl.M(10.0f)) * (this instanceof pd8 ? -1.0f : 1.0f));
    }

    @Override // sb1
    public final void s(int i, int i2) {
        CharSequence text = getText();
        F((i2 <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        if (this.s1) {
            if ((i < 3) != (i2 < 3)) {
                invalidate();
            }
        }
    }

    public void setIsVideo(boolean z) {
        this.q1 = z;
    }

    public void setOnAddPhotoClick(View.OnClickListener onClickListener) {
        this.T0.setOnClickListener(onClickListener);
    }

    public void setOnTimerChange(gfc gfcVar) {
        this.r1 = gfcVar;
    }

    @Override // sb1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.b1 = i;
        this.W0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.b1 > 0, true);
        jh5 jh5Var = this.d1;
        if (jh5Var != null) {
            jh5Var.f(true);
        }
    }

    @Override // sb1
    public final void t() {
        Runnable runnable = this.e1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // sb1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.V0.setAlpha(f2);
        this.T0.setAlpha(f2);
    }

    @Override // sb1
    public void x(int i) {
        boolean z = this.m0;
        super.x(i);
        if (z || !this.M.c()) {
            return;
        }
        B();
    }

    public final void z() {
        boolean z;
        tb1 tb1Var = this.p1;
        gl.r(tb1Var);
        if (ce7.s1(this.V).Y3.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = g11.a;
            z = false;
        } else {
            z = true;
        }
        this.o1 = z;
        if (z) {
            SharedPreferences sharedPreferences = ce7.s1(this.V).Y3;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            gl.e3(tb1Var, 5000L);
        }
    }
}
