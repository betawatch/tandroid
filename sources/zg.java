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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0 b;

    public /* synthetic */ zg(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer num;
        byte b = this.a;
        byte b2 = 0;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                ly0Var.dismiss();
                break;
            case 1:
                int intValue = ((Integer) view.getTag()).intValue();
                ArrayList arrayList = ly0Var.v0;
                if (!ly0Var.I) {
                    ly0Var.I = true;
                    AnimatorSet animatorSet = ly0Var.y0;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        ly0Var.y0 = null;
                    }
                    byte b3 = 2;
                    ly0Var.z0 = (byte) 2;
                    ly0Var.y0 = new AnimatorSet();
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ly0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, Math.max(0, Math.min(pl.n, ly0Var.K())) + pl.M(10.0f) + ly0Var.L() + ly0Var.e);
                    ofFloat.addUpdateListener(new zx0(ly0Var, (byte) 5));
                    ly0Var.y0.playTogether(ofFloat, ObjectAnimator.ofInt(ly0Var.Y, go.d, 0));
                    ly0Var.y0.setDuration(ly0Var.W == 4 ? 330L : 180L);
                    ly0Var.y0.setInterpolator(j63.g);
                    ly0Var.y0.addListener(new qn(ly0Var, intValue, b3));
                    rt7.e().k(101, 512);
                    ly0Var.y0.start();
                    if (ly0Var.W == 4 && (num = ly0Var.X) != null) {
                        int currentTextColor = ((fy0) arrayList.get(num.intValue())).getTextView().getCurrentTextColor();
                        int currentTextColor2 = ((fy0) arrayList.get(intValue)).getTextView().getCurrentTextColor();
                        ValueAnimator ofArgb = ValueAnimator.ofArgb(currentTextColor, currentTextColor2);
                        ofArgb.addUpdateListener(new zx0(ly0Var, (byte) 6));
                        ofArgb.setDuration(130L);
                        j63 j63Var = j63.f;
                        ofArgb.setInterpolator(j63Var);
                        ofArgb.start();
                        ValueAnimator ofArgb2 = ValueAnimator.ofArgb(currentTextColor2, currentTextColor);
                        ofArgb2.addUpdateListener(new by0(ly0Var, intValue, b2));
                        ofArgb2.setDuration(130L);
                        ofArgb2.setInterpolator(j63Var);
                        ofArgb2.start();
                        break;
                    }
                }
                break;
            case 2:
                ly0Var.dismiss();
                break;
            case 3:
                ly0Var.dismiss();
                break;
            case 4:
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    ly0Var.dismiss();
                    break;
                }
                break;
            case 5:
                ly0Var.dismiss();
                break;
            case 6:
                ly0Var.dismiss();
                break;
            case 7:
                ly0Var.dismiss();
                break;
            case 8:
                ly0Var.dismiss();
                break;
            default:
                ly0Var.dismiss();
                break;
        }
    }
}
