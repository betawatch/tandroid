// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ColorPicker$RadioButton;
import org.telegram.ui.Components.q;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vp2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q b;

    public /* synthetic */ vp2(q qVar, byte b) {
        this.a = b;
        this.b = qVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q qVar = this.b;
        switch (b) {
            case 0:
                if (qVar.O == qVar.P) {
                    qVar.K.setVisibility(4);
                }
                qVar.H = null;
                break;
            default:
                ColorPicker$RadioButton[] colorPicker$RadioButtonArr = qVar.w;
                if (qVar.O == 1) {
                    qVar.J.setVisibility(4);
                }
                for (int i = 0; i < colorPicker$RadioButtonArr.length; i++) {
                    if (colorPicker$RadioButtonArr[i].getTag(R.id.index_tag) == null) {
                        colorPicker$RadioButtonArr[i].setVisibility(4);
                    }
                }
                qVar.H = null;
                break;
        }
    }
}
