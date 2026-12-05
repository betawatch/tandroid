// default package

import android.location.Location;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg5 implements id9, ch6 {
    public final /* synthetic */ ah5 a;

    public /* synthetic */ wg5(ah5 ah5Var) {
        this.a = ah5Var;
    }

    @Override // ch6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        ah5 ah5Var = this.a;
        Location location = ah5Var.V;
        location.setLatitude(messageMedia.geo.lat);
        location.setLongitude(messageMedia.geo._long);
        ah5Var.U = messageMedia.address;
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        boolean z = view instanceof bub;
        ah5 ah5Var = this.a;
        if (z) {
            if (!pl.J1(ah5Var)) {
                return;
            }
            gh6 gh6Var = new gh6(4);
            gh6Var.m0 = 0L;
            gh6Var.M0 = new wg5(ah5Var);
            ah5Var.presentFragment(gh6Var);
        }
        if (!(view instanceof dsb) || ah5Var.Q == 5) {
            return;
        }
        n8 n8Var = ah5Var.x;
        if (n8Var == null || !n8Var.isShowing()) {
            y70 y70Var = new y70(ah5Var.getParentActivity(), null, new qj4((Object) ah5Var, (byte) 7), true, 1, null);
            y70Var.u(ah5Var.X);
            n8 n8Var2 = new n8((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b, -2, -2);
            ah5Var.x = n8Var2;
            n8Var2.e = true;
            n8Var2.c = (short) 220;
            n8Var2.setOutsideTouchable(true);
            ah5Var.x.setClippingEnabled(true);
            ah5Var.x.setAnimationStyle(R.style.PopupContextAnimation);
            ah5Var.x.setFocusable(true);
            ((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b).measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
            ah5Var.x.setInputMethodMode(2);
            ah5Var.x.getContentView().setFocusableInTouchMode(true);
            ah5Var.x.showAtLocation(ah5Var.getFragmentView(), 0, (int) (view.getX() + f), (int) ((((ActionBarPopupWindow$ActionBarPopupWindowLayout) y70Var.b).getMeasuredHeight() / 2.0f) + view.getY() + f2));
            ah5Var.x.b();
        }
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
