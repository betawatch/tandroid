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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class vc1 extends rc1 {
    public boolean S0;
    public final ImageView T0;
    public boolean U0;
    public final ImageView V0;
    public final qc1 W0;
    public bw5 X0;
    public final id Y0;
    public final ImageView Z0;
    public ei5 a1;
    public int b1;
    public final int[] c1;
    public final ei5 d1;
    public final Runnable e1;
    public final RectF f1;
    public final Drawable g1;
    public final io h1;
    public final v51 i1;
    public jm0 j1;
    public final mn k1;
    public final mn l1;
    public final mn m1;
    public boolean n1;
    public boolean o1;
    public final sc1 p1;
    public boolean q1;
    public rfc r1;
    public boolean s1;

    public vc1(Context context, z zVar, rpa rpaVar, FrameLayout frameLayout, wqb wqbVar, tm0 tm0Var, Runnable runnable) {
        super(context, zVar, rpaVar, frameLayout, wqbVar, tm0Var);
        float f;
        float f2;
        this.b1 = 0;
        this.c1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.f1 = new RectF();
        io ioVar = new io(false, false, false);
        this.h1 = ioVar;
        this.i1 = new v51(this);
        r53 r53Var = r53.h;
        this.k1 = new mn(this, 0L, 350L, r53Var);
        this.l1 = new mn(this, 0L, 350L, r53Var);
        this.m1 = new mn(this, 0L, 350L, r53Var);
        this.p1 = new sc1(this, (byte) 0);
        this.e1 = runnable;
        ioVar.w(hm.L(14.0f));
        ioVar.N = hm.q.x;
        ioVar.u(-1);
        boolean z = this instanceof zd8;
        if (z) {
            ioVar.t(nd6.M0(2131748047, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            ioVar.t(nd6.M0(2131748046, null), true, true);
            this.g1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.T0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(brb.f0(1090519039, 1, hm.L(18.0f)));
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
        addView(imageView, dve.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.V0 = imageView2;
        byte b = 5;
        qc1 qc1Var = new qc1(5);
        this.W0 = qc1Var;
        imageView2.setImageDrawable(qc1Var);
        imageView2.setBackground(brb.f0(1090519039, 1, hm.L(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, dve.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        ei5 ei5Var = new ei5(context, z ? 1 : 3);
        this.d1 = ei5Var;
        ei5Var.r(12.0f);
        ei5Var.setPadding(hm.L(12.0f), hm.L(z ? 8.0f : f4), hm.L(12.0f), hm.L(z ? f4 : 8.0f));
        ei5Var.o(1.0f, -21.0f);
        ei5Var.q(true);
        addView(ei5Var, dve.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.Z0 = imageView3;
        id idVar = new id(context);
        this.Y0 = idVar;
        imageView3.setImageDrawable(idVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(brb.f0(1090519039, 1, hm.L(16.0f)));
        addView(imageView3, dve.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(nd6.M0(2131755003, null));
        s1f.a(imageView3);
        this.f.getEditText().addTextChangedListener(new b7(this, (byte) 4));
        imageView3.setVisibility(8);
        imageView3.setAlpha(f4);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new l81(this, b));
        imageView2.setOnClickListener(new tc1((Object) this, (Object) zVar, (byte) 0));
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
        imageView.setTranslationX(z ? 0.0f : hm.L(-8.0f));
        lc1 lc1Var = this.f;
        lc1Var.getEditText().setTranslationX(hm.U1(this.o0, getEditTextLeft() + hm.L(-26.0f), hm.L(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lc1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = hm.L(32 + i);
        lc1Var.setLayoutParams(marginLayoutParams);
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
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : hm.L(8.0f)).withEndAction(new uc1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : hm.L(8.0f));
        }
        lc1 lc1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lc1Var.getLayoutParams();
        if (this.S0 && this.U0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = hm.L(32 + i);
        lc1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.s1 != z) {
            if (z) {
                ye7.t1(this.V).R1().b();
            }
            this.s1 = z;
            ImageView imageView = this.Z0;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(r53.h).setDuration(420L).withEndAction(new uc1(this, z, (byte) 1)).start();
            if (!z) {
                ei5 ei5Var = this.a1;
                if (ei5Var != null) {
                    ei5Var.f(true);
                    this.a1 = null;
                    return;
                }
                return;
            }
            id idVar = this.Y0;
            Objects.requireNonNull(idVar);
            imageView.postDelayed(new hd(idVar, (byte) 1), 220L);
            ei5 ei5Var2 = this.a1;
            if (ei5Var2 != null) {
                ei5Var2.f(true);
                this.a1 = null;
            }
            if (ye7.f1().getInt("aihintshown", 0) < 3) {
                ei5 ei5Var3 = new ei5(getContext(), 3);
                this.a1 = ei5Var3;
                ei5Var3.q(true);
                this.a1.u(nd6.M0(2131754989, null));
                this.a1.p(1.0f, ((-imageView.getWidth()) / 2.0f) + hm.L(4.0f));
                addView(this.a1, dve.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                ei5 ei5Var4 = this.a1;
                ei5Var4.r0 = new z31(this, ei5Var3, (byte) 15);
                ei5Var4.d = 4000L;
                ei5Var4.w();
                ye7.f1().edit().putInt("aihintshown", ye7.f1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(wqb wqbVar) {
        this.a = wqbVar;
        this.h.setColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.U5, false), PorterDuff.Mode.SRC_IN));
        int L = hm.L(16.0f);
        int i = brb.qg;
        ShapeDrawable K = brb.K(L, brb.v0(i, wqbVar));
        go2 go2Var = this.n;
        go2Var.a = K;
        go2Var.invalidateSelf();
        this.W0.g(-1, brb.v0(i, wqbVar), -1);
    }

    @Override // rc1
    public final int a() {
        return 0;
    }

    @Override // rc1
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

    @Override // rc1
    public final void d(boolean z) {
        if (!z) {
            this.V0.setVisibility(this.U0 ? 0 : 8);
            this.T0.setVisibility(this.S0 ? 0 : 8);
        }
        ei5 ei5Var = this.d1;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
    }

    @Override // rc1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.A0;
        ImageView imageView = this.Z0;
        if (imageView != null) {
            imageView.setTranslationX(-hm.L((1.0f - this.o0) * 4.0f));
            if (this instanceof zd8) {
                f2 = rectF.bottom - hm.L(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.k1.e(false, this.f.getEditText().getLineCount())) + 4.0f) * hm.L(3.0f) * i) + f2);
        }
        float f3 = this.l1.f(this.n1, !G());
        float d = this.m1.d(this.o1);
        if (f3 > 0.0f) {
            float a = this.i1.a(0.03f);
            int L = hm.L((1.0f - this.o0) * 4.0f);
            boolean z = this instanceof zd8;
            io ioVar = this.h1;
            RectF rectF2 = this.f1;
            if (z) {
                f = 1.0f;
                rectF2.set(hm.L(7.0f) + L, rectF.bottom + hm.L(10.0f), mk9.v(ioVar.c(), hm.L(11.0f), d, hm.L(44.0f) + L), rectF.bottom + hm.L(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(hm.L(7.0f) + L, rectF.top - hm.L(42.0f), mk9.v(ioVar.c(), hm.L(11.0f), d, hm.L(44.0f) + L), rectF.top - hm.L(10.0f));
            }
            if (f3 < f) {
                canvas.saveLayerAlpha(rectF2, (int) (f3 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            lm0 lm0Var = this.h0;
            if (lm0Var != null) {
                if (this.j1 == null) {
                    jm0 c = lm0Var.c(this, null, false);
                    c.q(swd.i(this.a));
                    c.r(hm.L(5.0f));
                    c.s(hm.L(16.0f));
                    this.j1 = c;
                }
                Rect rect = hm.Q;
                rectF2.round(rect);
                rect.inset(-hm.L(5.0f), -hm.L(5.0f));
                this.j1.setBounds(rect);
                this.j1.draw(canvas);
            }
            int L2 = (int) (rectF2.left + hm.L(9.0f));
            int centerY = (int) (rectF2.centerY() - hm.L(10.0f));
            int L3 = (int) (rectF2.left + hm.L(29.0f));
            int centerY2 = (int) (rectF2.centerY() + hm.L(10.0f));
            Drawable drawable = this.g1;
            drawable.setBounds(L2, centerY, L3, centerY2);
            drawable.draw(canvas);
            ioVar.o(rectF2.left + hm.L(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            ioVar.C = (int) (d * 255.0f);
            ioVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // rc1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.f1;
        mn mnVar = this.l1;
        v51 v51Var = this.i1;
        if (action == 0) {
            v51Var.c(mnVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (v51Var.i && (mnVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                v51Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && v51Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.h1.t(nd6.M0(this instanceof zd8 ? 2131748047 : 2131748046, null), true, true);
            }
            v51Var.c(false);
            return true;
        }
        return v51Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // rc1
    public final boolean f(View view) {
        return view != this.d1;
    }

    @Override // rc1
    public int getCaptionDefaultLimit() {
        return ye7.t1(this.V).m4.o1.f();
    }

    @Override // rc1
    public int getCaptionLimit() {
        return aec.h(this.V).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // rc1
    public int getCaptionPremiumLimit() {
        return ye7.t1(this.V).m4.p1.f();
    }

    @Override // rc1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // rc1
    public int getEditTextLeft() {
        if (this.S0) {
            return hm.L(31.0f);
        }
        return 0;
    }

    @Override // rc1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // rc1
    public final void r(int i) {
        this.d1.setTranslationY(((-Math.min(hm.L(34.0f), i)) - hm.L(10.0f)) * (this instanceof zd8 ? -1.0f : 1.0f));
    }

    @Override // rc1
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

    public void setOnTimerChange(rfc rfcVar) {
        this.r1 = rfcVar;
    }

    @Override // rc1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.b1 = i;
        this.W0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.b1 > 0, true);
        ei5 ei5Var = this.d1;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
    }

    @Override // rc1
    public final void t() {
        Runnable runnable = this.e1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // rc1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.V0.setAlpha(f2);
        this.T0.setAlpha(f2);
    }

    @Override // rc1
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
        sc1 sc1Var = this.p1;
        hm.r(sc1Var);
        if (ye7.t1(this.V).Y3.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = f21.a;
            z = false;
        } else {
            z = true;
        }
        this.o1 = z;
        if (z) {
            SharedPreferences sharedPreferences = ye7.t1(this.V).Y3;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            hm.d3(sc1Var, 5000L);
        }
    }
}
