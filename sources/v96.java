// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v96 extends FrameLayout implements xue {
    public final /* synthetic */ x96 H;
    public final vi0 a;
    public final SpannableStringBuilder b;
    public final eg2 c;
    public final TextView d;
    public final eg2 e;
    public final TextView f;
    public final ly9 h;
    public final t96 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v96(x96 x96Var, Context context) {
        super(context);
        this.H = x96Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(md6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        sr2.s(textView, 1, 15.0f);
        int i = eve.F6;
        fwe.X(textView, i, null);
        textView.setGravity(md6.a0 ? 5 : 3);
        textView.setText(md6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, f2i.r(-2, -2, 16));
        eg2 eg2Var = new eg2(context, z, false, 0 == true ? 1 : 0);
        eg2Var.w = eve.Z(pm.M(4.0f), eve.q1(0.15f, eve.v0(null, i, false)));
        this.c = eg2Var;
        eg2Var.setTypeface(pm.o());
        eg2Var.setPadding(pm.M(5.33f), pm.M(2.0f), pm.M(5.33f), pm.M(2.0f));
        eg2Var.setTextSize(pm.M(12.0f));
        fwe.U(eg2Var, i, null);
        linearLayout.addView(eg2Var, f2i.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, f2i.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        ly9 ly9Var = new ly9(null, context, true);
        this.h = ly9Var;
        ly9Var.setReportChanges(true);
        ly9Var.setDelegate(new o53(this, (byte) 25));
        ly9Var.setProgress(a3i.c() / 100.0f);
        ly9Var.setImportantForAccessibility(2);
        addView(ly9Var, f2i.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = eve.s6;
        textView2.setTextColor(eve.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(md6.M0(2131748510, null));
        frameLayout.addView(textView2, f2i.e(-2, -2, 19));
        eg2 eg2Var2 = new eg2(this, context);
        this.e = eg2Var2;
        eg2Var2.b(0.45f, 240L, q33.h);
        eg2Var2.setGravity(1);
        eg2Var2.setTextSize(pm.M(13.0f));
        fwe.U(eg2Var2, eve.h6, null);
        frameLayout.addView(eg2Var2, f2i.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        vi0 vi0Var = new vi0();
        this.a = vi0Var;
        vi0Var.a = eg2Var2.getPaint();
        vi0Var.f = pm.M(1.5f);
        vi0Var.setBounds(pm.M(3.0f), pm.M(-20.0f), pm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(vi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(eve.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(md6.M0(2131748509, null));
        frameLayout.addView(textView3, f2i.e(-2, -2, 21));
        addView(frameLayout, f2i.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new t96(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = a3i.c();
        eg2 eg2Var = this.e;
        eg2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            eg2Var.c(md6.M0(2131748512, null), !md6.a0, true);
        } else if (c >= 100) {
            eg2Var.c(md6.M0(2131748511, null), !md6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            eg2Var.c(pm.L2(md6.M0(2131748503, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !md6.a0, true);
        }
        String upperCase = md6.M0(a3i.f() ? 2131748509 : 2131748510, null).toUpperCase();
        eg2 eg2Var2 = this.c;
        eg2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            eg2Var2.clearAnimation();
            qm8.u(eg2Var2.animate().alpha(z ? 1.0f : 0.0f), q33.h, 220L);
        }
        float f2 = c >= 100 ? 1.0f : 0.0f;
        if (this.s != f2) {
            this.s = f2;
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.w = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, f2);
            this.w = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: s96
                public final /* synthetic */ v96 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    v96 v96Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = v96Var.f;
                            int v0 = eve.v0(null, eve.s6, false);
                            int v02 = eve.v0(null, eve.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            v96Var.s = floatValue;
                            textView.setTextColor(im2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = v96Var.d;
                            int v03 = eve.v0(null, eve.s6, false);
                            int v04 = eve.v0(null, eve.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            v96Var.x = floatValue2;
                            textView2.setTextColor(im2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new u96(this, f2, (byte) 0));
            this.w.setInterpolator(q33.h);
            this.w.setDuration(320L);
            this.w.start();
        }
        float f3 = c <= 0 ? 1.0f : 0.0f;
        if (this.x != f3) {
            this.x = f3;
            ValueAnimator valueAnimator2 = this.y;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.y = null;
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.x, f3);
            this.y = ofFloat2;
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: s96
                public final /* synthetic */ v96 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    v96 v96Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = v96Var.f;
                            int v0 = eve.v0(null, eve.s6, false);
                            int v02 = eve.v0(null, eve.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            v96Var.s = floatValue;
                            textView.setTextColor(im2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = v96Var.d;
                            int v03 = eve.v0(null, eve.s6, false);
                            int v04 = eve.v0(null, eve.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            v96Var.x = floatValue2;
                            textView2.setTextColor(im2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new u96(this, f3, (byte) 1));
            this.y.setInterpolator(q33.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.s6));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(112.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        this.n.onPopulateAccessibilityEvent(this, accessibilityEvent);
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return this.n.performAccessibilityAction(this, i, bundle);
    }

    @Override // xue
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(im2.f(this.s, eve.v0(null, eve.s6, false), eve.v0(null, eve.h6, false)));
                }
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(im2.f(this.x, eve.v0(null, eve.s6, false), eve.v0(null, eve.h6, false)));
        }
        eg2 eg2Var = this.c;
        if (eg2Var != null) {
            eg2Var.invalidate();
        }
    }
}
