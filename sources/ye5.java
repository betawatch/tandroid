// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ye5 extends o8 {
    public final /* synthetic */ uf5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye5(uf5 uf5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = uf5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        uf5 uf5Var = this.p;
        if (uf5Var.Q4 != this) {
            return;
        }
        uf5Var.Q4 = null;
        AnimatorSet animatorSet = uf5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            uf5Var.P4 = null;
        }
        uf5Var.N1.X = true;
        uf5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(uf5Var.H4, to.b, 0));
        uf5Var.P4.playTogether(arrayList);
        uf5Var.P4.setDuration(220L);
        uf5Var.P4.addListener(new px4(this, (byte) 5));
        uf5Var.P4.start();
    }
}
