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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class ve1 extends re1 {
    public boolean V0;
    public final ImageView W0;
    public boolean X0;
    public final ImageView Y0;
    public final qe1 Z0;
    public d76 a1;
    public final ud b1;
    public final ImageView c1;
    public ss5 d1;
    public int e1;
    public final int[] f1;
    public final ss5 g1;
    public final Runnable h1;
    public final RectF i1;
    public final Drawable j1;
    public final jp k1;
    public final t71 l1;
    public ho0 m1;
    public final io n1;
    public final io o1;
    public final io p1;
    public boolean q1;
    public boolean r1;
    public final se1 s1;
    public boolean t1;
    public cxc u1;
    public boolean v1;

    public ve1(Context context, z zVar, j5b j5bVar, FrameLayout frameLayout, z6c z6cVar, so0 so0Var, Runnable runnable) {
        super(context, zVar, j5bVar, frameLayout, z6cVar, so0Var);
        float f;
        float f2;
        this.e1 = 0;
        this.f1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.i1 = new RectF();
        jp jpVar = new jp(false, false, false);
        this.k1 = jpVar;
        this.l1 = new t71(this);
        k93 k93Var = k93.h;
        this.n1 = new io(this, 0L, 350L, k93Var);
        this.o1 = new io(this, 0L, 350L, k93Var);
        this.p1 = new io(this, 0L, 350L, k93Var);
        this.s1 = new se1(this, (byte) 0);
        this.h1 = runnable;
        jpVar.w(cn.M(14.0f));
        jpVar.N = cn.q.x;
        jpVar.u(-1);
        boolean z = this instanceof nr8;
        if (z) {
            jpVar.t(uo6.M0(2131747959, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            jpVar.t(uo6.M0(2131747958, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(d7c.d0(1090519039, 1, cn.M(18.0f)));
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
        addView(imageView, eff.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.Y0 = imageView2;
        qe1 qe1Var = new qe1(5);
        this.Z0 = qe1Var;
        imageView2.setImageDrawable(qe1Var);
        imageView2.setBackground(d7c.d0(1090519039, 1, cn.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, eff.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        ss5 ss5Var = new ss5(context, z ? 1 : 3);
        this.g1 = ss5Var;
        ss5Var.s(12.0f);
        ss5Var.setPadding(cn.M(12.0f), cn.M(z ? 8.0f : f4), cn.M(12.0f), cn.M(z ? f4 : 8.0f));
        ss5Var.p(1.0f, -21.0f);
        ss5Var.r(true);
        addView(ss5Var, eff.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.c1 = imageView3;
        ud udVar = new ud(context);
        this.b1 = udVar;
        imageView3.setImageDrawable(udVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(d7c.d0(1090519039, 1, cn.M(16.0f)));
        addView(imageView3, eff.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(uo6.M0(2131755003, null));
        slf.a(imageView3);
        this.f.getEditText().addTextChangedListener(new d7(this, (byte) 4));
        imageView3.setVisibility(8);
        imageView3.setAlpha(f4);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new x91(this, (byte) 6));
        imageView2.setOnClickListener(new te1((Object) this, (Object) zVar, (byte) 0));
    }

    public abstract void A();

    public abstract void B();

    public final void C(boolean z) {
        this.V0 = z;
        ImageView imageView = this.W0;
        imageView.animate().cancel();
        int i = 0;
        imageView.setVisibility(z ? 0 : 8);
        imageView.setAlpha(z ? 1.0f : 0.0f);
        imageView.setTranslationX(z ? 0.0f : cn.M(-8.0f));
        le1 le1Var = this.f;
        le1Var.getEditText().setTranslationX(cn.Y1(this.r0, getEditTextLeft() + cn.M(-26.0f), cn.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) le1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = cn.M(32 + i);
        le1Var.setLayoutParams(marginLayoutParams);
    }

    public final void D(boolean z, boolean z2) {
        if (this.q1 == z && z2) {
            return;
        }
        this.q1 = z;
        if (!z2) {
            this.o1.g(z, true);
        }
        invalidate();
    }

    public final void E(boolean z, boolean z2) {
        this.X0 = z;
        ImageView imageView = this.Y0;
        imageView.animate().cancel();
        int i = 0;
        if (z2) {
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : cn.M(8.0f)).withEndAction(new ue1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : cn.M(8.0f));
        }
        le1 le1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) le1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = cn.M(32 + i);
        le1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.v1 != z) {
            if (z) {
                cq7.w1(this.b0).U1().b();
            }
            this.v1 = z;
            ImageView imageView = this.c1;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(k93.h).setDuration(420L).withEndAction(new ue1(this, z, (byte) 1)).start();
            if (!z) {
                ss5 ss5Var = this.d1;
                if (ss5Var != null) {
                    ss5Var.f(true);
                    this.d1 = null;
                    return;
                }
                return;
            }
            ud udVar = this.b1;
            Objects.requireNonNull(udVar);
            imageView.postDelayed(new td(udVar, (byte) 1), 220L);
            ss5 ss5Var2 = this.d1;
            if (ss5Var2 != null) {
                ss5Var2.f(true);
                this.d1 = null;
            }
            if (cq7.g1().getInt("aihintshown", 0) < 3) {
                ss5 ss5Var3 = new ss5(getContext(), 3);
                this.d1 = ss5Var3;
                ss5Var3.r(true);
                this.d1.v(uo6.M0(2131754989, null));
                this.d1.q(1.0f, ((-imageView.getWidth()) / 2.0f) + cn.M(4.0f));
                addView(this.d1, eff.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ss5 ss5Var4 = this.d1;
                ss5Var4.u0 = new f31(this, ss5Var3, (byte) 17);
                ss5Var4.d = 4000L;
                ss5Var4.y();
                cq7.g1().edit().putInt("aihintshown", cq7.g1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(z6c z6cVar) {
        this.a = z6cVar;
        this.h.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.O5, false), PorterDuff.Mode.SRC_IN));
        int M = cn.M(16.0f);
        int i = d7c.ig;
        ShapeDrawable I = d7c.I(M, d7c.u0(i, z6cVar));
        qr2 qr2Var = this.n;
        qr2Var.a = I;
        qr2Var.invalidateSelf();
        this.Z0.g(-1, d7c.u0(i, z6cVar), -1);
    }

    @Override // re1
    public final int a() {
        return 0;
    }

    @Override // re1
    public final void c(boolean z) {
        int i = (z || !this.X0) ? 8 : 0;
        ImageView imageView = this.Y0;
        imageView.setVisibility(i);
        int i2 = (z || !this.V0) ? 8 : 0;
        ImageView imageView2 = this.W0;
        imageView2.setVisibility(i2);
        if (z) {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
        }
    }

    @Override // re1
    public final void d(boolean z) {
        if (!z) {
            this.Y0.setVisibility(this.X0 ? 0 : 8);
            this.W0.setVisibility(this.V0 ? 0 : 8);
        }
        ss5 ss5Var = this.g1;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
    }

    @Override // re1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.D0;
        ImageView imageView = this.c1;
        if (imageView != null) {
            imageView.setTranslationX(-cn.M((1.0f - this.r0) * 4.0f));
            if (this instanceof nr8) {
                f2 = rectF.bottom - cn.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.n1.f(false, this.f.getEditText().getLineCount())) + 4.0f) * cn.M(3.0f) * i) + f2);
        }
        float g = this.o1.g(this.q1, !G());
        float e = this.p1.e(this.r1);
        if (g > 0.0f) {
            float a = this.l1.a(0.03f);
            int M = cn.M((1.0f - this.r0) * 4.0f);
            boolean z = this instanceof nr8;
            jp jpVar = this.k1;
            RectF rectF2 = this.i1;
            if (z) {
                f = 1.0f;
                rectF2.set(cn.M(7.0f) + M, rectF.bottom + cn.M(10.0f), bxb.f(jpVar.c(), cn.M(11.0f), e, cn.M(44.0f) + M), rectF.bottom + cn.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(cn.M(7.0f) + M, rectF.top - cn.M(42.0f), bxb.f(jpVar.c(), cn.M(11.0f), e, cn.M(44.0f) + M), rectF.top - cn.M(10.0f));
            }
            if (g < f) {
                canvas.saveLayerAlpha(rectF2, (int) (g * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            jo0 jo0Var = this.k0;
            if (jo0Var != null) {
                if (this.m1 == null) {
                    ho0 c = jo0Var.c(this, null, false);
                    c.q(che.i(this.a));
                    c.r(cn.M(5.0f));
                    c.s(cn.M(16.0f));
                    this.m1 = c;
                }
                Rect rect = cn.Q;
                rectF2.round(rect);
                rect.inset(-cn.M(5.0f), -cn.M(5.0f));
                this.m1.setBounds(rect);
                this.m1.draw(canvas);
            }
            int M2 = (int) (rectF2.left + cn.M(9.0f));
            int centerY = (int) (rectF2.centerY() - cn.M(10.0f));
            int M3 = (int) (rectF2.left + cn.M(29.0f));
            int centerY2 = (int) (rectF2.centerY() + cn.M(10.0f));
            Drawable drawable = this.j1;
            drawable.setBounds(M2, centerY, M3, centerY2);
            drawable.draw(canvas);
            jpVar.o(rectF2.left + cn.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            jpVar.C = (int) (e * 255.0f);
            jpVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // re1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.i1;
        io ioVar = this.o1;
        t71 t71Var = this.l1;
        if (action == 0) {
            t71Var.c(ioVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (t71Var.i && (ioVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                t71Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && t71Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.k1.t(uo6.M0(this instanceof nr8 ? 2131747959 : 2131747958, null), true, true);
            }
            t71Var.c(false);
            return true;
        }
        return t71Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // re1
    public final boolean f(View view) {
        return view != this.g1;
    }

    @Override // re1
    public int getCaptionDefaultLimit() {
        return cq7.w1(this.b0).r4.v1.f();
    }

    @Override // re1
    public int getCaptionLimit() {
        return yuc.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // re1
    public int getCaptionPremiumLimit() {
        return cq7.w1(this.b0).r4.w1.f();
    }

    @Override // re1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // re1
    public int getEditTextLeft() {
        if (this.V0) {
            return cn.M(31.0f);
        }
        return 0;
    }

    @Override // re1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // re1
    public final void r(int i) {
        this.g1.setTranslationY(((-Math.min(cn.M(34.0f), i)) - cn.M(10.0f)) * (this instanceof nr8 ? -1.0f : 1.0f));
    }

    @Override // re1
    public final void s(int i, int i2) {
        CharSequence text = getText();
        F((i2 <= 2 || text == null || TextUtils.isEmpty(text.toString().trim())) ? false : true);
        if (this.v1) {
            if ((i < 3) != (i2 < 3)) {
                invalidate();
            }
        }
    }

    public void setIsVideo(boolean z) {
        this.t1 = z;
    }

    public void setOnAddPhotoClick(View.OnClickListener onClickListener) {
        this.W0.setOnClickListener(onClickListener);
    }

    public void setOnTimerChange(cxc cxcVar) {
        this.u1 = cxcVar;
    }

    @Override // re1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.e1 = i;
        this.Z0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.e1 > 0, true);
        ss5 ss5Var = this.g1;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
    }

    @Override // re1
    public final void t() {
        Runnable runnable = this.h1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // re1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.Y0.setAlpha(f2);
        this.W0.setAlpha(f2);
    }

    @Override // re1
    public void x(int i) {
        boolean z = this.p0;
        super.x(i);
        if (z || !this.P.c()) {
            return;
        }
        B();
    }

    public final void z() {
        boolean z;
        se1 se1Var = this.s1;
        cn.r(se1Var);
        if (cq7.w1(this.b0).d4.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = e41.a;
            z = false;
        } else {
            z = true;
        }
        this.r1 = z;
        if (z) {
            SharedPreferences sharedPreferences = cq7.w1(this.b0).d4;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            cn.h3(se1Var, 5000L);
        }
    }
}
