// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xf1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final aa6 a;
    public final wf1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ yf1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xf1(yf1 yf1Var, Activity activity) {
        super(activity);
        this.e = yf1Var;
        yf1Var.J = this;
        setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        aa6 aa6Var = new aa6(activity, null);
        this.a = aa6Var;
        aa6Var.setTextSize(1, 15.0f);
        int i = ave.z6;
        bwe.X(aa6Var, i, null);
        aa6Var.setGravity(rf6.a0 ? 5 : 3);
        int i2 = ave.D6;
        bwe.G(aa6Var, i2, null);
        int i3 = ave.E6;
        bwe.C(aa6Var, i3, null);
        aa6Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        wf1 wf1Var = new wf1(b, activity, this);
        yf1Var.K = wf1Var;
        this.b = wf1Var;
        wf1Var.setTextSize(1, 15.0f);
        bwe.X(wf1Var, i, null);
        wf1Var.setGravity(rf6.a0 ? 5 : 3);
        bwe.G(wf1Var, i2, null);
        bwe.C(wf1Var, i3, null);
        wf1Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        addView(aa6Var, g2i.e(-1, -2, 48));
        addView(wf1Var, g2i.e(-1, -2, 48));
        if (yf1Var.y == 0) {
            aa6Var.setText(pm.X2(rf6.M0(2131743073, null)));
            return;
        }
        String M0 = rf6.M0(2131752881, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new eff("https://fragment.com", (qte) null), indexOf, lastIndexOf - 1, 33);
        }
        aa6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        wf1 wf1Var = this.b;
        if (wf1Var.getVisibility() == 0) {
            wf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = pm.M(27.0f);
        aa6 aa6Var = this.a;
        final int height = aa6Var.getHeight() + M + ((wf1Var.getVisibility() != 0 || TextUtils.isEmpty(wf1Var.getText())) ? 0 : pm.M(8.0f) + wf1Var.getMeasuredHeight());
        final float translationY = aa6Var.getTranslationY();
        final float M2 = (wf1Var.getVisibility() != 0 || TextUtils.isEmpty(wf1Var.getText())) ? 0.0f : pm.M(8.0f) + wf1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vf1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                xf1 xf1Var = xf1.this;
                xf1Var.a.setTranslationY(pm.V1(translationY, M2, floatValue));
                xf1Var.c = Integer.valueOf(pm.Y1(floatValue, measuredHeight, height));
                xf1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(t43.h);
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
