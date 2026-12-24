// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zh1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final vj6 a;
    public final yh1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ ai1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh1(ai1 ai1Var, Activity activity) {
        super(activity);
        this.e = ai1Var;
        ai1Var.J = this;
        setPadding(cn.M(18.0f), cn.M(10.0f), cn.M(18.0f), cn.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        vj6 vj6Var = new vj6(activity, null);
        this.a = vj6Var;
        vj6Var.setTextSize(1, 15.0f);
        int i = l8c.z6;
        n9c.X(vj6Var, i, null);
        vj6Var.setGravity(xo6.a0 ? 5 : 3);
        int i2 = l8c.D6;
        n9c.G(vj6Var, i2, null);
        int i3 = l8c.E6;
        n9c.C(vj6Var, i3, null);
        vj6Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        yh1 yh1Var = new yh1(b, activity, this);
        ai1Var.K = yh1Var;
        this.b = yh1Var;
        yh1Var.setTextSize(1, 15.0f);
        n9c.X(yh1Var, i, null);
        yh1Var.setGravity(xo6.a0 ? 5 : 3);
        n9c.G(yh1Var, i2, null);
        n9c.C(yh1Var, i3, null);
        yh1Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
        addView(vj6Var, mgf.e(-1, -2, 48));
        addView(yh1Var, mgf.e(-1, -2, 48));
        if (ai1Var.y == 0) {
            vj6Var.setText(cn.W2(xo6.M0(2131743106, null)));
            return;
        }
        String M0 = xo6.M0(2131752881, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new ltc("https://fragment.com", (c7c) null), indexOf, lastIndexOf - 1, 33);
        }
        vj6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        yh1 yh1Var = this.b;
        if (yh1Var.getVisibility() == 0) {
            yh1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = cn.M(27.0f);
        vj6 vj6Var = this.a;
        final int height = vj6Var.getHeight() + M + ((yh1Var.getVisibility() != 0 || TextUtils.isEmpty(yh1Var.getText())) ? 0 : cn.M(8.0f) + yh1Var.getMeasuredHeight());
        final float translationY = vj6Var.getTranslationY();
        final float M2 = (yh1Var.getVisibility() != 0 || TextUtils.isEmpty(yh1Var.getText())) ? 0.0f : cn.M(8.0f) + yh1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: xh1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                zh1 zh1Var = zh1.this;
                zh1Var.a.setTranslationY(cn.V1(translationY, M2, floatValue));
                zh1Var.c = Integer.valueOf(cn.Y1(floatValue, measuredHeight, height));
                zh1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(m93.h);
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
