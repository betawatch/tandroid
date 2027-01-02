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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xd0 extends FrameLayout implements fq7 {
    public static final /* synthetic */ int J = 0;
    public sd0 H;
    public boolean I;
    public final OvershootInterpolator a;
    public final ke b;
    public final qd0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final rd0 e;
    public final ave f;
    public final j25 h;
    public AnimatorSet n;
    public boolean r;
    public yd0[] s;
    public final View w;
    public boolean x;
    public String y;

    public xd0(Context context, ave aveVar, rd0 rd0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        j25 j25Var = new j25();
        this.h = j25Var;
        bn0 bn0Var = new bn0(j25Var, j25Var, j25Var);
        this.e = rd0Var;
        this.f = aveVar;
        bn0Var.h = new vrf(this);
        bn0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new j1(this, (byte) 17));
        addView(view, f2i.c(-1.0f, -1));
        ke keVar = new ke((byte) 2, context, (Object) this);
        this.b = keVar;
        addView(keVar, f2i.c(-1.0f, -1));
        qd0 qd0Var = new qd0(context, aveVar);
        this.c = qd0Var;
        float M = pm.M(12.0f);
        jk jkVar = xqf.a;
        qd0Var.setOutlineProvider(new vqf(0, M));
        qd0Var.setElevation(pm.M(4.0f));
        qd0Var.setClipToOutline(true);
        keVar.addView(qd0Var, f2i.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            qd0Var.setOutlineSpotShadowColor(TLObject.FLAG_31);
            qd0Var.setOutlineAmbientShadowColor(TLObject.FLAG_31);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, aveVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        zm0 c = bn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(n3h.k(aveVar));
        c.r(pm.M(8.0f));
        c.V.e = true;
        c.s(pm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        keVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, f2i.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(td0 td0Var) {
        this.s = td0Var.i;
        byte b = 0;
        boolean z = td0Var.c != null;
        qd0 qd0Var = this.c;
        qd0Var.c = z;
        qd0Var.invalidate();
        this.y = td0Var.f;
        sd0 sd0Var = this.H;
        if (sd0Var != null) {
            if (sd0Var.g) {
                sd0Var.g = false;
                sd0Var.b.n(sd0Var.a, sd0Var.e);
            }
            this.H = null;
        }
        sd0 sd0Var2 = td0Var.j;
        if (sd0Var2 != null) {
            this.H = sd0Var2;
            wd0 wd0Var = new wd0(this, td0Var, b);
            if (!sd0Var2.g) {
                sd0Var2.g = true;
                sd0Var2.f = wd0Var;
                sd0Var2.b.a(sd0Var2.a, sd0Var2.e);
                switch (sd0Var2.h) {
                    case 0:
                        rd7.w1(yhf.w0).h3(sd0Var2.d, ((jlb) sd0Var2.c).id, false);
                        break;
                    default:
                        rd7.w1(yhf.w0).r3(sd0Var2.d, (w8d) sd0Var2.c, false);
                        break;
                }
            }
        }
        int i = yhf.w0;
        vo5 vo5Var = td0Var.c;
        String str = td0Var.e;
        vo5 vo5Var2 = td0Var.a;
        vo5 vo5Var3 = td0Var.b;
        String str2 = td0Var.d;
        BitmapDrawable bitmapDrawable = td0Var.g;
        Object obj = td0Var.h;
        vf0 vf0Var = qd0Var.a;
        vf0Var.getImageReceiver().d = i;
        vf0Var.getImageReceiver().W(vo5Var, str, vo5Var2, null, vo5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        vf0Var.g();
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
            c8 c = t7.c(i2 == 0, i2 == this.s.length - 1, actionBarPopupWindow$ActionBarPopupWindowLayout2, yd0Var.c, md6.M0(yd0Var.b, yd0Var.a), false, this.f);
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
        ofFloat.setInterpolator(z ? this.a : q33.h);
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
                        ke keVar = xd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = s3i.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        keVar.setScaleX(f);
                        keVar.setScaleY(f);
                        keVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        xd0Var.c.setTranslationY(pm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-pm.M(70.0f)) * f2);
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
                        ke keVar = xd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = s3i.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        keVar.setScaleX(f);
                        keVar.setScaleY(f);
                        keVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        xd0Var.c.setTranslationY(pm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-pm.M(70.0f)) * f2);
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
        this.n.addListener(new a8((Object) this, z, (byte) 4));
        this.n.start();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qd0 qd0Var = this.c;
        boolean z = qd0Var.c;
        RadialProgress2 radialProgress2 = qd0Var.b;
        if (!z || TextUtils.isEmpty(this.y)) {
            return;
        }
        if (i == jq7.a2) {
            if (TextUtils.equals((String) objArr[0], this.y)) {
                radialProgress2.n(true, 1.0f);
            }
        } else if (i == jq7.Z1 && TextUtils.equals((String) objArr[0], this.y)) {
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
        jq7.f(yhf.w0).b(this, jq7.a2);
        jq7.f(yhf.w0).b(this, jq7.Z1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(yhf.w0).n(this, jq7.a2);
        jq7.f(yhf.w0).n(this, jq7.Z1);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            pm.h3(new lz(this, (byte) 10));
        }
        mm0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
