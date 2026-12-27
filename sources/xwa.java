// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t0b b;

    public /* synthetic */ xwa(t0b t0bVar, byte b) {
        this.a = b;
        this.b = t0bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        t0b t0bVar = this.b;
        switch (b) {
            case 0:
                int closestTab = t0bVar.getClosestTab();
                w66 K = w66.K(t0bVar.k1, view);
                K.Q = false;
                if (t0bVar.M(closestTab, new d79(K, (byte) 15))) {
                    if (closestTab == 13 || closestTab == 11) {
                        K.d0(0.0f, -an.M(52.0f));
                    } else {
                        K.q0 = true;
                    }
                    K.s = (short) 0;
                    K.c0();
                    break;
                }
                break;
            case 1:
                v3b v3bVar = t0bVar.h;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v3bVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (t0bVar.M(t0bVar.getClosestTab(), new qr8(t0bVar, (byte) 14))) {
                    v3bVar.U(null, null);
                    break;
                }
                break;
            case 2:
                t0bVar.E(true);
                break;
            case 3:
                if (t0bVar.h0.getAlpha() >= 0.1f) {
                    vxa vxaVar = t0bVar.O;
                    if (vxaVar != null && vxaVar.h()) {
                        vxaVar.j();
                    }
                    yxa yxaVar = t0bVar.P;
                    if (yxaVar != null && yxaVar.f) {
                        t0bVar.w1(true);
                        break;
                    }
                }
                break;
            default:
                e eVar = t0bVar.k1;
                eVar.getMessagesController().d4.edit().putBoolean("story_keep", true).apply();
                nub.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
        }
    }
}
