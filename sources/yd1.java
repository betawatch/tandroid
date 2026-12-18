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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class yd1 extends ud1 {
    public boolean V0;
    public final ImageView W0;
    public boolean X0;
    public final ImageView Y0;
    public final td1 Z0;
    public y56 a1;
    public final sc b1;
    public final ImageView c1;
    public pr5 d1;
    public int e1;
    public final int[] f1;
    public final pr5 g1;
    public final Runnable h1;
    public final RectF i1;
    public final Drawable j1;
    public final jo k1;
    public final v61 l1;
    public hn0 m1;
    public final hn n1;
    public final hn o1;
    public final hn p1;
    public boolean q1;
    public boolean r1;
    public final vd1 s1;
    public boolean t1;
    public yvc u1;
    public boolean v1;

    public yd1(Context context, z zVar, l4b l4bVar, FrameLayout frameLayout, f6c f6cVar, tn0 tn0Var, Runnable runnable) {
        super(context, zVar, l4bVar, frameLayout, f6cVar, tn0Var);
        float f;
        float f2;
        this.e1 = 0;
        byte b = 3;
        this.f1 = new int[]{ConnectionsManager.DEFAULT_DATACENTER_ID, 3, 10, 30, 0};
        this.i1 = new RectF();
        jo joVar = new jo(false, false, false);
        this.k1 = joVar;
        this.l1 = new v61(this);
        i83 i83Var = i83.h;
        this.n1 = new hn(this, 0L, 350L, i83Var);
        this.o1 = new hn(this, 0L, 350L, i83Var);
        this.p1 = new hn(this, 0L, 350L, i83Var);
        this.s1 = new vd1(this, (byte) 0);
        this.h1 = runnable;
        joVar.w(cm.M(14.0f));
        joVar.N = cm.q.x;
        joVar.u(-1);
        boolean z = this instanceof zq8;
        if (z) {
            joVar.t(on6.M0(2131748000, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_below);
        } else {
            joVar.t(on6.M0(2131747999, null), true, true);
            this.j1 = context.getResources().getDrawable(R.drawable.menu_link_above);
        }
        ImageView imageView = new ImageView(context);
        this.W0 = imageView;
        imageView.setImageResource(R.drawable.filled_add_photo);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        imageView.setBackground(j6c.c0(1090519039, 1, cm.M(18.0f)));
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
        addView(imageView, zdf.d(44, 44.0f, i, 14.0f, f3, 0.0f, f));
        ImageView imageView2 = new ImageView(context);
        this.Y0 = imageView2;
        byte b2 = 5;
        td1 td1Var = new td1(5);
        this.Z0 = td1Var;
        imageView2.setImageDrawable(td1Var);
        imageView2.setBackground(j6c.c0(1090519039, 1, cm.M(18.0f)));
        imageView2.setScaleType(scaleType);
        E(false, false);
        addView(imageView2, zdf.d(44, 44.0f, (z ? 48 : 80) | 5, 0.0f, z ? 6.0f : f4, 10.0f, z ? f4 : 6.0f));
        pr5 pr5Var = new pr5(context, z ? 1 : 3);
        this.g1 = pr5Var;
        pr5Var.s(12.0f);
        pr5Var.setPadding(cm.M(12.0f), cm.M(z ? 8.0f : f4), cm.M(12.0f), cm.M(z ? f4 : 8.0f));
        pr5Var.p(1.0f, -21.0f);
        pr5Var.r(true);
        addView(pr5Var, zdf.e(-1, 80, (z ? 48 : 80) | 5));
        ImageView imageView3 = new ImageView(context);
        this.c1 = imageView3;
        sc scVar = new sc(context);
        this.b1 = scVar;
        imageView3.setImageDrawable(scVar);
        imageView3.setScaleType(scaleType);
        imageView3.setColorFilter(new PorterDuffColorFilter(-1140850689, PorterDuff.Mode.MULTIPLY));
        imageView3.setBackground(j6c.c0(1090519039, 1, cm.M(16.0f)));
        addView(imageView3, zdf.d(44, 44.0f, 53, 8.0f, 0.0f, 8.0f, 0.0f));
        imageView3.setContentDescription(on6.M0(2131755003, null));
        nkf.a(imageView3);
        this.f.getEditText().addTextChangedListener(new d7(this, b));
        imageView3.setVisibility(8);
        imageView3.setAlpha(0.0f);
        imageView3.setScaleX(0.6f);
        imageView3.setScaleY(0.6f);
        imageView3.setOnClickListener(new o91(this, b2));
        imageView2.setOnClickListener(new wd1((Object) this, (Object) zVar, (byte) 0));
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
        imageView.setTranslationX(z ? 0.0f : cm.M(-8.0f));
        od1 od1Var = this.f;
        od1Var.getEditText().setTranslationX(cm.X1(this.r0, getEditTextLeft() + cm.M(-26.0f), cm.M(2.0f)));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) od1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = cm.M(32 + i);
        od1Var.setLayoutParams(marginLayoutParams);
    }

    public final void D(boolean z, boolean z2) {
        if (this.q1 == z && z2) {
            return;
        }
        this.q1 = z;
        if (!z2) {
            this.o1.f(z, true);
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
            imageView.animate().alpha(z ? 1.0f : 0.0f).translationX(z ? 0.0f : cm.M(8.0f)).withEndAction(new xd1(this, z, (byte) 0)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            imageView.setAlpha(z ? 1.0f : 0.0f);
            imageView.setTranslationX(z ? 0.0f : cm.M(8.0f));
        }
        od1 od1Var = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) od1Var.getLayoutParams();
        if (this.V0 && this.X0) {
            i = 33;
        }
        marginLayoutParams.rightMargin = cm.M(32 + i);
        od1Var.setLayoutParams(marginLayoutParams);
    }

    public final void F(boolean z) {
        if (this.v1 != z) {
            if (z) {
                ep7.s1(this.b0).Q1().b();
            }
            this.v1 = z;
            ImageView imageView = this.c1;
            imageView.setVisibility(0);
            imageView.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f).setInterpolator(i83.h).setDuration(420L).withEndAction(new xd1(this, z, (byte) 1)).start();
            if (!z) {
                pr5 pr5Var = this.d1;
                if (pr5Var != null) {
                    pr5Var.f(true);
                    this.d1 = null;
                    return;
                }
                return;
            }
            sc scVar = this.b1;
            Objects.requireNonNull(scVar);
            imageView.postDelayed(new rc(scVar, (byte) 1), 220L);
            pr5 pr5Var2 = this.d1;
            if (pr5Var2 != null) {
                pr5Var2.f(true);
                this.d1 = null;
            }
            if (ep7.e1().getInt("aihintshown", 0) < 3) {
                pr5 pr5Var3 = new pr5(getContext(), 3);
                this.d1 = pr5Var3;
                pr5Var3.r(true);
                this.d1.v(on6.M0(2131754989, null));
                this.d1.q(1.0f, ((-imageView.getWidth()) / 2.0f) + cm.M(4.0f));
                addView(this.d1, zdf.d(-1, 200.0f, 48, 0.0f, -196.0f, 0.0f, 0.0f));
                pr5 pr5Var4 = this.d1;
                pr5Var4.u0 = new m21(this, pr5Var3, (byte) 16);
                pr5Var4.d = 4000L;
                pr5Var4.x();
                ep7.e1().edit().putInt("aihintshown", ep7.e1().getInt("aihintshown", 0) + 1).apply();
            }
        }
    }

    public abstract boolean G();

    public final void H(f6c f6cVar) {
        this.a = f6cVar;
        this.h.setColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.O5, false), PorterDuff.Mode.SRC_IN));
        int M = cm.M(16.0f);
        int i = j6c.ig;
        ShapeDrawable H = j6c.H(M, j6c.u0(i, f6cVar));
        pq2 pq2Var = this.n;
        pq2Var.a = H;
        pq2Var.invalidateSelf();
        this.Z0.g(-1, j6c.u0(i, f6cVar), -1);
    }

    @Override // ud1
    public final int a() {
        return 0;
    }

    @Override // ud1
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

    @Override // ud1
    public final void d(boolean z) {
        if (!z) {
            this.Y0.setVisibility(this.X0 ? 0 : 8);
            this.W0.setVisibility(this.V0 ? 0 : 8);
        }
        pr5 pr5Var = this.g1;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
    }

    @Override // ud1, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        int i;
        super.dispatchDraw(canvas);
        RectF rectF = this.D0;
        ImageView imageView = this.c1;
        if (imageView != null) {
            imageView.setTranslationX(-cm.M((1.0f - this.r0) * 4.0f));
            if (this instanceof zq8) {
                f2 = rectF.bottom - cm.M(44.0f);
                i = 1;
            } else {
                f2 = rectF.top;
                i = -1;
            }
            imageView.setTranslationY((Utilities.l((-this.n1.e(false, this.f.getEditText().getLineCount())) + 4.0f) * cm.M(3.0f) * i) + f2);
        }
        float f3 = this.o1.f(this.q1, !G());
        float d = this.p1.d(this.r1);
        if (f3 > 0.0f) {
            float a = this.l1.a(0.03f);
            int M = cm.M((1.0f - this.r0) * 4.0f);
            boolean z = this instanceof zq8;
            jo joVar = this.k1;
            RectF rectF2 = this.i1;
            if (z) {
                f = 1.0f;
                rectF2.set(cm.M(7.0f) + M, rectF.bottom + cm.M(10.0f), cyb.e(joVar.c(), cm.M(11.0f), d, cm.M(44.0f) + M), rectF.bottom + cm.M(42.0f));
            } else {
                f = 1.0f;
                rectF2.set(cm.M(7.0f) + M, rectF.top - cm.M(42.0f), cyb.e(joVar.c(), cm.M(11.0f), d, cm.M(44.0f) + M), rectF.top - cm.M(10.0f));
            }
            if (f3 < f) {
                canvas.saveLayerAlpha(rectF2, (int) (f3 * 255.0f), 31);
            } else {
                canvas.save();
            }
            canvas.scale(a, a, rectF2.centerX(), rectF2.centerY());
            canvas.clipRect(rectF2);
            jn0 jn0Var = this.k0;
            if (jn0Var != null) {
                if (this.m1 == null) {
                    hn0 c = jn0Var.c(this, null, false);
                    c.q(pfe.i(this.a));
                    c.r(cm.M(5.0f));
                    c.s(cm.M(16.0f));
                    this.m1 = c;
                }
                Rect rect = cm.Q;
                rectF2.round(rect);
                rect.inset(-cm.M(5.0f), -cm.M(5.0f));
                this.m1.setBounds(rect);
                this.m1.draw(canvas);
            }
            int M2 = (int) (rectF2.left + cm.M(9.0f));
            int centerY = (int) (rectF2.centerY() - cm.M(10.0f));
            int M3 = (int) (rectF2.left + cm.M(29.0f));
            int centerY2 = (int) (rectF2.centerY() + cm.M(10.0f));
            Drawable drawable = this.j1;
            drawable.setBounds(M2, centerY, M3, centerY2);
            drawable.draw(canvas);
            joVar.o(rectF2.left + cm.M(37.0f), rectF2.top, rectF2.right, rectF2.bottom);
            joVar.C = (int) (d * 255.0f);
            joVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override // ud1, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        RectF rectF = this.i1;
        hn hnVar = this.o1;
        v61 v61Var = this.l1;
        if (action == 0) {
            v61Var.c(hnVar.c > 0.0f && rectF.contains(motionEvent.getX(), motionEvent.getY()));
        } else if (motionEvent.getAction() == 2) {
            if (v61Var.i && (hnVar.c <= 0.0f || !rectF.contains(motionEvent.getX(), motionEvent.getY()))) {
                v61Var.c(false);
            }
        } else if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && v61Var.i) {
            if (motionEvent.getAction() == 1) {
                A();
                this.k1.t(on6.M0(this instanceof zq8 ? 2131748000 : 2131747999, null), true, true);
            }
            v61Var.c(false);
            return true;
        }
        return v61Var.i || super.dispatchTouchEvent(motionEvent);
    }

    @Override // ud1
    public final boolean f(View view) {
        return view != this.g1;
    }

    @Override // ud1
    public int getCaptionDefaultLimit() {
        return ep7.s1(this.b0).q4.q1.f();
    }

    @Override // ud1
    public int getCaptionLimit() {
        return ztc.h(this.b0).p() ? getCaptionPremiumLimit() : getCaptionDefaultLimit();
    }

    @Override // ud1
    public int getCaptionPremiumLimit() {
        return ep7.s1(this.b0).q4.r1.f();
    }

    @Override // ud1
    public int getEditTextHeight() {
        return super.getEditTextHeight();
    }

    @Override // ud1
    public int getEditTextLeft() {
        if (this.V0) {
            return cm.M(31.0f);
        }
        return 0;
    }

    @Override // ud1
    public int getEditTextStyle() {
        return 3;
    }

    @Override // ud1
    public final void r(int i) {
        this.g1.setTranslationY(((-Math.min(cm.M(34.0f), i)) - cm.M(10.0f)) * (this instanceof zq8 ? -1.0f : 1.0f));
    }

    @Override // ud1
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

    public void setOnTimerChange(yvc yvcVar) {
        this.u1 = yvcVar;
    }

    @Override // ud1
    public void setText(CharSequence charSequence) {
        super.setText(charSequence);
    }

    public void setTimer(int i) {
        this.e1 = i;
        this.Z0.f(i == Integer.MAX_VALUE ? 1 : Math.max(1, i), this.e1 > 0, true);
        pr5 pr5Var = this.g1;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
    }

    @Override // ud1
    public final void t() {
        Runnable runnable = this.h1;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // ud1
    public void u(float f) {
        float f2 = 1.0f - f;
        this.Y0.setAlpha(f2);
        this.W0.setAlpha(f2);
    }

    @Override // ud1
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
        vd1 vd1Var = this.s1;
        cm.r(vd1Var);
        if (ep7.s1(this.b0).d4.getInt("movecaptionhint", 0) >= 24) {
            boolean z2 = g31.a;
            z = false;
        } else {
            z = true;
        }
        this.r1 = z;
        if (z) {
            SharedPreferences sharedPreferences = ep7.s1(this.b0).d4;
            sharedPreferences.edit().putInt("movecaptionhint", sharedPreferences.getInt("movecaptionhint", 0) + 1).apply();
            invalidate();
            cm.g3(vd1Var, 5000L);
        }
    }
}
