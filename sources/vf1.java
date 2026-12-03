// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vf1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final ma6 a;
    public final uf1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ wf1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf1(wf1 wf1Var, Activity activity) {
        super(activity);
        this.e = wf1Var;
        wf1Var.G = this;
        setPadding(ol.M(18.0f), ol.M(10.0f), ol.M(18.0f), ol.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        ma6 ma6Var = new ma6(activity, null);
        this.a = ma6Var;
        ma6Var.setTextSize(1, 15.0f);
        int i = wtb.F6;
        uub.X(ma6Var, i, null);
        ma6Var.setGravity(of6.a0 ? 5 : 3);
        int i2 = wtb.J6;
        uub.G(ma6Var, i2, null);
        int i3 = wtb.K6;
        uub.C(ma6Var, i3, null);
        ma6Var.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        uf1 uf1Var = new uf1(b, activity, this);
        wf1Var.H = uf1Var;
        this.b = uf1Var;
        uf1Var.setTextSize(1, 15.0f);
        uub.X(uf1Var, i, null);
        uf1Var.setGravity(of6.a0 ? 5 : 3);
        uub.G(uf1Var, i2, null);
        uub.C(uf1Var, i3, null);
        uf1Var.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        addView(ma6Var, sye.e(-1, -2, 48));
        addView(uf1Var, sye.e(-1, -2, 48));
        if (wf1Var.y == 0) {
            ma6Var.setText(ol.T2(of6.M0(2131743301, null)));
            return;
        }
        String M0 = of6.M0(2131752911, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new fec("https://fragment.com", (osb) null), indexOf, lastIndexOf - 1, 33);
        }
        ma6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        uf1 uf1Var = this.b;
        if (uf1Var.getVisibility() == 0) {
            uf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = ol.M(27.0f);
        ma6 ma6Var = this.a;
        final int height = ma6Var.getHeight() + M + ((uf1Var.getVisibility() != 0 || TextUtils.isEmpty(uf1Var.getText())) ? 0 : ol.M(8.0f) + uf1Var.getMeasuredHeight());
        final float translationY = ma6Var.getTranslationY();
        final float M2 = (uf1Var.getVisibility() != 0 || TextUtils.isEmpty(uf1Var.getText())) ? 0.0f : ol.M(8.0f) + uf1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tf1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                vf1 vf1Var = vf1.this;
                vf1Var.a.setTranslationY(ol.S1(translationY, M2, floatValue));
                vf1Var.c = Integer.valueOf(ol.V1(floatValue, measuredHeight, height));
                vf1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(j63.h);
        this.d.start();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer num = this.c;
        if (num != null) {
            i2 = View.MeasureSpec.makeMeasureSpec(num.intValue(), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
