// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class xd0 extends FrameLayout implements r18 {
    public static final /* synthetic */ int J = 0;
    public ud0 H;
    public boolean I;
    public final OvershootInterpolator a;
    public final ld b;
    public final pd0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final qd0 e;
    public final f6c f;
    public final x95 h;
    public AnimatorSet n;
    public boolean r;
    public yd0[] s;
    public final View w;
    public boolean x;
    public String y;

    public xd0(Context context, f6c f6cVar, qd0 qd0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        x95 x95Var = new x95();
        this.h = x95Var;
        jn0 jn0Var = new jn0(x95Var, x95Var, x95Var);
        this.e = qd0Var;
        this.f = f6cVar;
        jn0Var.h = new s3d(this);
        jn0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new j1(this, (byte) 16));
        addView(view, zdf.c(-1.0f, -1));
        ld ldVar = new ld((byte) 2, context, (Object) this);
        this.b = ldVar;
        addView(ldVar, zdf.c(-1.0f, -1));
        pd0 pd0Var = new pd0(context, f6cVar);
        this.c = pd0Var;
        float M = cm.M(12.0f);
        tj tjVar = t2d.a;
        pd0Var.setOutlineProvider(new r2d(0, M));
        pd0Var.setElevation(cm.M(4.0f));
        pd0Var.setClipToOutline(true);
        ldVar.addView(pd0Var, zdf.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            pd0Var.setOutlineSpotShadowColor(TLObject.FLAG_31);
            pd0Var.setOutlineAmbientShadowColor(TLObject.FLAG_31);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, f6cVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        hn0 c = jn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(pfe.k(f6cVar));
        c.r(cm.M(8.0f));
        c.W.e = true;
        c.s(cm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        ldVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, zdf.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(sd0 sd0Var) {
        this.s = sd0Var.i;
        byte b = 0;
        boolean z = sd0Var.c != null;
        pd0 pd0Var = this.c;
        pd0Var.c = z;
        pd0Var.invalidate();
        this.y = sd0Var.f;
        ud0 ud0Var = this.H;
        if (ud0Var != null) {
            if (ud0Var.g) {
                ud0Var.g = false;
                ud0Var.b.n(ud0Var.a, ud0Var.e);
            }
            this.H = null;
        }
        ud0 ud0Var2 = sd0Var.j;
        if (ud0Var2 != null) {
            this.H = ud0Var2;
            wd0 wd0Var = new wd0(this, sd0Var, b);
            if (!ud0Var2.g) {
                ud0Var2.g = true;
                ud0Var2.f = wd0Var;
                ud0Var2.b.a(ud0Var2.a, ud0Var2.e);
                ud0Var2.a();
            }
        }
        int i = ztc.w0;
        qy5 qy5Var = sd0Var.c;
        String str = sd0Var.e;
        qy5 qy5Var2 = sd0Var.a;
        qy5 qy5Var3 = sd0Var.b;
        String str2 = sd0Var.d;
        BitmapDrawable bitmapDrawable = sd0Var.g;
        Object obj = sd0Var.h;
        xf0 xf0Var = pd0Var.a;
        xf0Var.getImageReceiver().d = i;
        xf0Var.getImageReceiver().X(qy5Var, str, qy5Var2, null, qy5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        xf0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            yd0[] yd0VarArr = this.s;
            if (i2 >= yd0VarArr.length) {
                b(true);
                return;
            }
            yd0 yd0Var = yd0VarArr[i2];
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            c8 c = t7.c(i2 == 0, i2 == this.s.length - 1, actionBarPopupWindow$ActionBarPopupWindowLayout2, yd0Var.c, on6.M0(yd0Var.b, yd0Var.a), false, this.f);
            c.setTag(Integer.valueOf(i2));
            c.setOnClickListener(new s(this, yd0Var, (byte) 23));
            i2++;
            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        }
    }

    public final void b(final boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(z ? this.a : i83.h);
        final byte b = 0;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vd0
            public final /* synthetic */ xd0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = b;
                boolean z2 = z;
                xd0 xd0Var = this.b;
                switch (b2) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xd0Var.d;
                        ld ldVar = xd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = dff.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        ldVar.setScaleX(f);
                        ldVar.setScaleY(f);
                        ldVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        xd0Var.c.setTranslationY(cm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-cm.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        break;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        xd0Var.w.setAlpha(floatValue2);
                        xd0Var.invalidate();
                        break;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        final byte b2 = 1;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vd0
            public final /* synthetic */ xd0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                boolean z2 = z;
                xd0 xd0Var = this.b;
                switch (b22) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xd0Var.d;
                        ld ldVar = xd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = dff.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        ldVar.setScaleX(f);
                        ldVar.setScaleY(f);
                        ldVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        xd0Var.c.setTranslationY(cm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-cm.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        break;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        xd0Var.w.setAlpha(floatValue2);
                        xd0Var.invalidate();
                        break;
                }
            }
        });
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        animatorSet2.setDuration(z ? 190L : 150L);
        this.n.playTogether(ofFloat, ofFloat2);
        this.n.addListener(new a8((byte) 4, (Object) this, z));
        this.n.start();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pd0 pd0Var = this.c;
        boolean z = pd0Var.c;
        RadialProgress2 radialProgress2 = pd0Var.b;
        if (!z || TextUtils.isEmpty(this.y)) {
            return;
        }
        if (i == v18.a2) {
            if (TextUtils.equals((String) objArr[0], this.y)) {
                radialProgress2.n(true, 1.0f);
            }
        } else if (i == v18.Z1 && TextUtils.equals((String) objArr[0], this.y)) {
            radialProgress2.n(true, Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() != 4 && keyEvent.getKeyCode() != 111) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.startTracking(keyEvent, this);
            }
            return true;
        }
        if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b(false);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(ztc.w0).b(this, v18.a2);
        v18.f(ztc.w0).b(this, v18.Z1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(ztc.w0).n(this, v18.a2);
        v18.f(ztc.w0).n(this, v18.Z1);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            cm.f3(new a00(this, (byte) 8));
        }
        um0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
