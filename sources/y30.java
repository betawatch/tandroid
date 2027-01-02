// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y30 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y30(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        xx9 xx9Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                vf0 vf0Var = (vf0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf0Var.setScaleX(floatValue);
                vf0Var.setScaleY(floatValue);
                if (!z) {
                    vf0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    break;
                }
                break;
            case 1:
                kd0 kd0Var = (kd0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kd0Var.x0(false, floatValue2);
                if (z) {
                    bd0 bd0Var = kd0Var.a;
                    bd0Var.x = floatValue2;
                    bd0Var.invalidate();
                    break;
                }
                break;
            case 2:
                nb2 nb2Var = (nb2) obj;
                nb2Var.fc = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb2Var.invalidate();
                if (z && nb2Var.getParent() != null) {
                    ((View) nb2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 3:
                j43 j43Var = (j43) obj;
                j43Var.y = null;
                j43Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j43Var.k();
                j43Var.l();
                j43Var.n.setCustomEmojiEnterProgress(Utilities.i(j43Var.j, 1.0f, 0.0f));
                j43Var.a.invalidate();
                j43Var.m.invalidateOutline();
                if (j43Var.x) {
                    j43Var.j(z, j43Var.j);
                    break;
                }
                break;
            case 4:
                e06 e06Var = (e06) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e06Var.e = floatValue3;
                if (!z) {
                    e06Var.c.setAlpha(1.0f - floatValue3);
                }
                e06Var.b.invalidate();
                break;
            case 5:
                n47 n47Var = (n47) obj;
                n47Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n47Var.invalidate();
                if (z) {
                    n47Var.requestLayout();
                    break;
                }
                break;
            case 6:
                h77 h77Var = (h77) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h77Var.H = floatValue4;
                h77Var.K.setAlpha(floatValue4);
                h77Var.N.setAlpha(h77Var.H);
                if (!z && (viewGroup = h77Var.c0) != null) {
                    viewGroup.setAlpha(h77Var.H);
                }
                h77Var.I.invalidate();
                h77Var.J.invalidate();
                break;
            case 7:
                o08 o08Var = (o08) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o08Var.e = floatValue5;
                if (!z) {
                    o08Var.c.setAlpha(1.0f - floatValue5);
                }
                o08Var.b.invalidate();
                break;
            case 8:
                yx9 yx9Var = (yx9) obj;
                yx9Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yx9Var.b.invalidate();
                yx9Var.c.invalidate();
                if (yx9Var.W) {
                    yx9Var.R.invalidate();
                }
                yx9Var.e();
                TextView textView = yx9Var.H;
                if (textView != null) {
                    textView.setAlpha(yx9Var.s);
                }
                if (!yx9Var.W && (xx9Var = yx9Var.R) != null && xx9Var.getSeekBarWaveform() != null) {
                    oy9 seekBarWaveform = yx9Var.R.getSeekBarWaveform();
                    seekBarWaveform.L = (z ? q33.g : q33.i).getInterpolation(Utilities.i(yx9Var.s * 1.25f, 1.0f, 0.0f));
                    nb2 nb2Var2 = seekBarWaveform.n;
                    if (nb2Var2 != null) {
                        nb2Var2.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                m5b m5bVar = (m5b) obj;
                m5bVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m5bVar.invalidate();
                if (z) {
                    m5bVar.requestLayout();
                    break;
                }
                break;
            case 10:
                jt1 jt1Var = (jt1) obj;
                jt1Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pte pteVar = jt1Var.C;
                if (pteVar != null) {
                    pteVar.invalidate();
                }
                lte lteVar = jt1Var.W;
                if (lteVar != null && ((nb2) lteVar).getCurrentMessagesGroup() == null && z) {
                    ((nb2) jt1Var.W).setSelectedBackgroundProgress(1.0f - jt1Var.U);
                    break;
                }
                break;
            default:
                ivf ivfVar = (ivf) obj;
                TextView[] textViewArr = ivfVar.h;
                ivfVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ivfVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - ivfVar.s);
                    textViewArr[0].setScaleX(1.0f - ivfVar.s);
                    textViewArr[0].setScaleY(1.0f - ivfVar.s);
                    textViewArr[1].setAlpha(ivfVar.s);
                    textViewArr[1].setScaleX(ivfVar.s);
                    textViewArr[1].setScaleY(ivfVar.s);
                    break;
                }
                break;
        }
    }
}
