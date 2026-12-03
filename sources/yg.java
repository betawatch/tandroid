// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky0 b;

    public /* synthetic */ yg(ky0 ky0Var, byte b) {
        this.a = b;
        this.b = ky0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        byte b = this.a;
        byte b2 = 0;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                ky0Var.dismiss();
                break;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = ky0Var.v0;
                if (!ky0Var.I) {
                    ky0Var.I = true;
                    AnimatorSet animatorSet = ky0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        ky0Var.y0 = null;
                    }
                    byte b3 = 2;
                    ky0Var.z0 = (byte) 2;
                    ky0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ky0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, Math.max(0, Math.min(ol.n, ky0Var.K())) + ol.M(10.0f) + ky0Var.L() + ky0Var.e);
                    ofFloat.addUpdateListener(new yx0(ky0Var, (byte) 5));
                    ky0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(ky0Var.Y, fo.d, 0));
                    ky0Var.y0.setDuration(ky0Var.W == 4 ? 330L : 180L);
                    ky0Var.y0.setInterpolator(j63.g);
                    ky0Var.y0.addListener(new pn(ky0Var, intValue, b3));
                    es7.e().k(99, 512);
                    ky0Var.y0.start();
                    if (ky0Var.W == 4 && (num = ky0Var.X) != null) {
                        int currentTextColor = ((ey0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((ey0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new yx0(ky0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        j63 j63Var = j63.f;
                        ofArgb.setInterpolator(j63Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new ay0(ky0Var, intValue, b2));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(j63Var);
                        ofArgb2.start();
                        break;
                    }
                }
                break;
            case 2:
                ky0Var.dismiss();
                break;
            case 3:
                ky0Var.dismiss();
                break;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    ky0Var.dismiss();
                    break;
                }
                break;
            case 5:
                ky0Var.dismiss();
                break;
            case 6:
                ky0Var.dismiss();
                break;
            case 7:
                ky0Var.dismiss();
                break;
            case 8:
                ky0Var.dismiss();
                break;
            default:
                ky0Var.dismiss();
                break;
        }
    }
}
