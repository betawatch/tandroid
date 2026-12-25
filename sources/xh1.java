// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xh1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final tj6 a;
    public final wh1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ yh1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh1(yh1 yh1Var, Activity activity) {
        super(activity);
        this.e = yh1Var;
        yh1Var.J = this;
        setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        tj6 tj6Var = new tj6(activity, null);
        this.a = tj6Var;
        tj6Var.setTextSize(1, 15.0f);
        int i = d7c.z6;
        f8c.X(tj6Var, i, null);
        tj6Var.setGravity(uo6.a0 ? 5 : 3);
        int i2 = d7c.D6;
        f8c.G(tj6Var, i2, null);
        int i3 = d7c.E6;
        f8c.C(tj6Var, i3, null);
        tj6Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        wh1 wh1Var = new wh1(b, activity, this);
        yh1Var.K = wh1Var;
        this.b = wh1Var;
        wh1Var.setTextSize(1, 15.0f);
        f8c.X(wh1Var, i, null);
        wh1Var.setGravity(uo6.a0 ? 5 : 3);
        f8c.G(wh1Var, i2, null);
        f8c.C(wh1Var, i3, null);
        wh1Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        addView(tj6Var, eff.e(-1, -2, 48));
        addView(wh1Var, eff.e(-1, -2, 48));
        if (yh1Var.y == 0) {
            tj6Var.setText(cn.W2(uo6.M0(2131743109, null)));
            return;
        }
        String M0 = uo6.M0(2131752881, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new csc("https://fragment.com", (v5c) null), indexOf, lastIndexOf - 1, 33);
        }
        tj6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        wh1 wh1Var = this.b;
        if (wh1Var.getVisibility() == 0) {
            wh1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = cn.M(27.0f);
        tj6 tj6Var = this.a;
        final int height = tj6Var.getHeight() + M + ((wh1Var.getVisibility() != 0 || TextUtils.isEmpty(wh1Var.getText())) ? 0 : cn.M(8.0f) + wh1Var.getMeasuredHeight());
        final float translationY = tj6Var.getTranslationY();
        final float M2 = (wh1Var.getVisibility() != 0 || TextUtils.isEmpty(wh1Var.getText())) ? 0.0f : cn.M(8.0f) + wh1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vh1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                xh1 xh1Var = xh1.this;
                xh1Var.a.setTranslationY(cn.V1(translationY, M2, floatValue));
                xh1Var.c = Integer.valueOf(cn.Y1(floatValue, measuredHeight, height));
                xh1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(k93.h);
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
