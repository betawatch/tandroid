// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vf5 extends m8 {
    public final /* synthetic */ og5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf5(og5 og5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = og5Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        og5 og5Var = this.p;
        if (og5Var.T4 != this) {
            return;
        }
        og5Var.T4 = null;
        AnimatorSet animatorSet = og5Var.S4;
        if (animatorSet != null) {
            animatorSet.cancel();
            og5Var.S4 = null;
        }
        og5Var.Q1.X = true;
        og5Var.S4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(og5Var.K4, fp.b, 0));
        og5Var.S4.playTogether(arrayList);
        og5Var.S4.setDuration(220L);
        og5Var.S4.addListener(new ui4(this, (byte) 9));
        og5Var.S4.start();
    }
}
