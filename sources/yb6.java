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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yb6 extends FrameLayout implements tue {
    public final /* synthetic */ ac6 H;
    public final wi0 a;
    public final SpannableStringBuilder b;
    public final zg2 c;
    public final TextView d;
    public final zg2 e;
    public final TextView f;
    public final v2a h;
    public final wb6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public yb6(ac6 ac6Var, Context context) {
        super(context);
        this.H = ac6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setGravity(rf6.a0 ? 5 : 3);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        boolean z = true;
        os2.t(textView, 1, 15.0f);
        int i = ave.F6;
        bwe.X(textView, i, null);
        textView.setGravity(rf6.a0 ? 5 : 3);
        textView.setText(rf6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, g2i.r(-2, -2, 16));
        zg2 zg2Var = new zg2(context, z, false, 0 == true ? 1 : 0);
        zg2Var.w = ave.Z(pm.M(4.0f), ave.q1(0.15f, ave.v0(null, i, false)));
        this.c = zg2Var;
        zg2Var.setTypeface(pm.o());
        zg2Var.setPadding(pm.M(5.33f), pm.M(2.0f), pm.M(5.33f), pm.M(2.0f));
        zg2Var.setTextSize(pm.M(12.0f));
        bwe.U(zg2Var, i, null);
        linearLayout.addView(zg2Var, g2i.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, g2i.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        v2a v2aVar = new v2a(null, context, true);
        this.h = v2aVar;
        v2aVar.setReportChanges(true);
        v2aVar.setDelegate(new lh3(this, (byte) 18));
        v2aVar.setProgress(a3i.c() / 100.0f);
        v2aVar.setImportantForAccessibility(2);
        addView(v2aVar, g2i.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = ave.s6;
        textView2.setTextColor(ave.v0(null, i2, false));
        textView2.setGravity(3);
        textView2.setText(rf6.M0(2131748510, null));
        frameLayout.addView(textView2, g2i.e(-2, -2, 19));
        zg2 zg2Var2 = new zg2(this, context);
        this.e = zg2Var2;
        zg2Var2.b(0.45f, 240L, t43.h);
        zg2Var2.setGravity(1);
        zg2Var2.setTextSize(pm.M(13.0f));
        bwe.U(zg2Var2, ave.h6, null);
        frameLayout.addView(zg2Var2, g2i.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        wi0 wi0Var = new wi0();
        this.a = wi0Var;
        wi0Var.a = zg2Var2.getPaint();
        wi0Var.f = pm.M(1.5f);
        wi0Var.setBounds(pm.M(3.0f), pm.M(-20.0f), pm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(wi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(ave.v0(null, i2, false));
        textView3.setGravity(5);
        textView3.setText(rf6.M0(2131748509, null));
        frameLayout.addView(textView3, g2i.e(-2, -2, 21));
        addView(frameLayout, g2i.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new wb6(this, 0 == true ? 1 : 0);
        a();
    }

    public final void a() {
        int c = a3i.c();
        zg2 zg2Var = this.e;
        zg2Var.a();
        final byte b = 0;
        final byte b2 = 1;
        if (c <= 0) {
            zg2Var.c(rf6.M0(2131748512, null), !rf6.a0, true);
        } else if (c >= 100) {
            zg2Var.c(rf6.M0(2131748511, null), !rf6.a0, true);
        } else {
            float f = c;
            this.a.a(true, f / 100.0f);
            zg2Var.c(pm.L2(rf6.M0(2131748503, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f))), this.b), "%s"), !rf6.a0, true);
        }
        String upperCase = rf6.M0(a3i.f() ? 2131748509 : 2131748510, null).toUpperCase();
        zg2 zg2Var2 = this.c;
        zg2Var2.setText(upperCase);
        boolean z = c > 0 && c < 100;
        if (z != this.r) {
            this.r = z;
            zg2Var2.clearAnimation();
            qp8.u(zg2Var2.animate().alpha(z ? 1.0f : 0.0f), t43.h, 220L);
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vb6
                public final /* synthetic */ yb6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b3 = b;
                    yb6 yb6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = yb6Var.f;
                            int v0 = ave.v0(null, ave.s6, false);
                            int v02 = ave.v0(null, ave.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            yb6Var.s = floatValue;
                            textView.setTextColor(en2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = yb6Var.d;
                            int v03 = ave.v0(null, ave.s6, false);
                            int v04 = ave.v0(null, ave.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            yb6Var.x = floatValue2;
                            textView2.setTextColor(en2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.w.addListener(new xb6(this, f2, (byte) 0));
            this.w.setInterpolator(t43.h);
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
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: vb6
                public final /* synthetic */ yb6 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b3 = b2;
                    yb6 yb6Var = this.b;
                    switch (b3) {
                        case 0:
                            TextView textView = yb6Var.f;
                            int v0 = ave.v0(null, ave.s6, false);
                            int v02 = ave.v0(null, ave.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            yb6Var.s = floatValue;
                            textView.setTextColor(en2.f(floatValue, v0, v02));
                            break;
                        default:
                            TextView textView2 = yb6Var.d;
                            int v03 = ave.v0(null, ave.s6, false);
                            int v04 = ave.v0(null, ave.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            yb6Var.x = floatValue2;
                            textView2.setTextColor(en2.f(floatValue2, v03, v04));
                            break;
                    }
                }
            });
            this.y.addListener(new xb6(this, f3, (byte) 1));
            this.y.setInterpolator(t43.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.s6));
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

    @Override // tue
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(en2.f(this.s, ave.v0(null, ave.s6, false), ave.v0(null, ave.h6, false)));
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(en2.f(this.x, ave.v0(null, ave.s6, false), ave.v0(null, ave.h6, false)));
        }
        zg2 zg2Var = this.c;
        if (zg2Var != null) {
            zg2Var.invalidate();
        }
    }
}
