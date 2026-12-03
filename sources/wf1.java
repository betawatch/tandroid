// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wf1 extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final oa6 a;
    public final vf1 b;
    public Integer c;
    public ValueAnimator d;
    public final /* synthetic */ xf1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wf1(xf1 xf1Var, Activity activity) {
        super(activity);
        this.e = xf1Var;
        xf1Var.G = this;
        setPadding(pl.M(18.0f), pl.M(10.0f), pl.M(18.0f), pl.M(17.0f));
        byte b = 0;
        setClipChildren(false);
        oa6 oa6Var = new oa6(activity, null);
        this.a = oa6Var;
        oa6Var.setTextSize(1, 15.0f);
        int i = wtb.F6;
        uub.X(oa6Var, i, null);
        oa6Var.setGravity(qf6.a0 ? 5 : 3);
        int i2 = wtb.J6;
        uub.G(oa6Var, i2, null);
        int i3 = wtb.K6;
        uub.C(oa6Var, i3, null);
        oa6Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        vf1 vf1Var = new vf1(b, activity, this);
        xf1Var.H = vf1Var;
        this.b = vf1Var;
        vf1Var.setTextSize(1, 15.0f);
        uub.X(vf1Var, i, null);
        vf1Var.setGravity(qf6.a0 ? 5 : 3);
        uub.G(vf1Var, i2, null);
        uub.C(vf1Var, i3, null);
        vf1Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        addView(oa6Var, sye.e(-1, -2, 48));
        addView(vf1Var, sye.e(-1, -2, 48));
        if (xf1Var.y == 0) {
            oa6Var.setText(pl.U2(qf6.M0(2131743299, null)));
            return;
        }
        String M0 = qf6.M0(2131752911, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf(42);
        int lastIndexOf = M0.lastIndexOf(42);
        if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
            spannableStringBuilder.setSpan(new gec("https://fragment.com", (psb) null), indexOf, lastIndexOf - 1, 33);
        }
        oa6Var.setText(spannableStringBuilder);
    }

    public final void a() {
        vf1 vf1Var = this.b;
        if (vf1Var.getVisibility() == 0) {
            vf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        final int measuredHeight = num == null ? getMeasuredHeight() : num.intValue();
        int M = pl.M(27.0f);
        oa6 oa6Var = this.a;
        final int height = oa6Var.getHeight() + M + ((vf1Var.getVisibility() != 0 || TextUtils.isEmpty(vf1Var.getText())) ? 0 : pl.M(8.0f) + vf1Var.getMeasuredHeight());
        final float translationY = oa6Var.getTranslationY();
        final float M2 = (vf1Var.getVisibility() != 0 || TextUtils.isEmpty(vf1Var.getText())) ? 0.0f : pl.M(8.0f) + vf1Var.getMeasuredHeight();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: uf1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                wf1 wf1Var = wf1.this;
                wf1Var.a.setTranslationY(pl.T1(translationY, M2, floatValue));
                wf1Var.c = Integer.valueOf(pl.W1(floatValue, measuredHeight, height));
                wf1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(k63.h);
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
