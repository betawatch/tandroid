// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vf1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final na6 a;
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
        na6 na6Var = new na6(activity, null);
        this.a = na6Var;
        na6Var.setTextSize(1, 15.0f);
        int i = xtb.F6;
        vub.X(na6Var, i, null);
        na6Var.setGravity(pf6.a0 ? 5 : 3);
        int i2 = xtb.J6;
        vub.G(na6Var, i2, null);
        int i3 = xtb.K6;
        vub.C(na6Var, i3, null);
        na6Var.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        uf1 uf1Var = new uf1(b, activity, this);
        wf1Var.H = uf1Var;
        this.b = uf1Var;
        uf1Var.setTextSize(1, 15.0f);
        vub.X(uf1Var, i, null);
        uf1Var.setGravity(pf6.a0 ? 5 : 3);
        vub.G(uf1Var, i2, null);
        vub.C(uf1Var, i3, null);
        uf1Var.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        addView(na6Var, tye.e(-1, -2, 48));
        addView(uf1Var, tye.e(-1, -2, 48));
        if (wf1Var.y == 0) {
            na6Var.setText(ol.T2(pf6.M0(2131743301, null)));
            return;
        }
        String M0 = pf6.M0(2131752911, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new gec("https://fragment.com", (psb) null), indexOf, lastIndexOf - 1, 33);
        }
        na6Var.setText(spannableStringBuilder);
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
        na6 na6Var = this.a;
        final int height = na6Var.getHeight() + M + ((uf1Var.getVisibility() != 0 || TextUtils.isEmpty(uf1Var.getText())) ? 0 : ol.M(8.0f) + uf1Var.getMeasuredHeight());
        final float translationY = na6Var.getTranslationY();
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
