// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wc5 extends o8 {
    public final /* synthetic */ td5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc5(td5 td5Var, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        super(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
        this.p = td5Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        td5 td5Var = this.p;
        if (td5Var.Q4 != this) {
            return;
        }
        td5Var.Q4 = null;
        AnimatorSet animatorSet = td5Var.P4;
        if (animatorSet != null) {
            animatorSet.cancel();
            td5Var.P4 = null;
        }
        td5Var.N1.X = true;
        td5Var.P4 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofInt(td5Var.H4, lo.b, 0));
        td5Var.P4.playTogether(arrayList);
        td5Var.P4.setDuration(220L);
        td5Var.P4.addListener(new xw4(this, (byte) 2));
        td5Var.P4.start();
    }
}
