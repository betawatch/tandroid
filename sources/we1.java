// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class we1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final v86 a;
    public final ve1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ xe1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we1(xe1 xe1Var, Activity activity) {
        super(activity);
        this.e = xe1Var;
        xe1Var.G = this;
        setPadding(hl.M(18.0f), hl.M(10.0f), hl.M(18.0f), hl.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        v86 v86Var = new v86(activity, null);
        this.a = v86Var;
        v86Var.setTextSize(1, 15.0f);
        int i = xrb.F6;
        vsb.X(v86Var, i, null);
        v86Var.setGravity(xd6.a0 ? 5 : 3);
        int i2 = xrb.J6;
        vsb.G(v86Var, i2, null);
        int i3 = xrb.K6;
        vsb.C(v86Var, i3, null);
        v86Var.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
        ve1 ve1Var = new ve1(b, activity, this);
        xe1Var.H = ve1Var;
        this.b = ve1Var;
        ve1Var.setTextSize(1, 15.0f);
        vsb.X(ve1Var, i, null);
        ve1Var.setGravity(xd6.a0 ? 5 : 3);
        vsb.G(ve1Var, i2, null);
        vsb.C(ve1Var, i3, null);
        ve1Var.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
        addView(v86Var, rwe.e(-1, -2, 48));
        addView(ve1Var, rwe.e(-1, -2, 48));
        if (xe1Var.y == 0) {
            v86Var.setText(hl.T2(xd6.M0(2131743307, null)));
            return;
        }
        String M0 = xd6.M0(2131752911, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new ecc("https://fragment.com", (pqb) null), indexOf, lastIndexOf - 1, 33);
        }
        v86Var.setText(spannableStringBuilder);
    }

    public final void a() {
        ve1 ve1Var = this.b;
        if (ve1Var.getVisibility() == 0) {
            ve1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = hl.M(27.0f);
        v86 v86Var = this.a;
        final int height = v86Var.getHeight() + M + ((ve1Var.getVisibility() != 0 || TextUtils.isEmpty(ve1Var.getText())) ? 0 : hl.M(8.0f) + ve1Var.getMeasuredHeight());
        final float translationY = v86Var.getTranslationY();
        final float M2 = (ve1Var.getVisibility() != 0 || TextUtils.isEmpty(ve1Var.getText())) ? 0.0f : hl.M(8.0f) + ve1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ue1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                we1 we1Var = we1.this;
                we1Var.a.setTranslationY(hl.S1(translationY, M2, floatValue));
                we1Var.c = Integer.valueOf(hl.V1(floatValue, measuredHeight, height));
                we1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(v43.h);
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
