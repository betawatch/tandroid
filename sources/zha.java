// default package

import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zha implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zla b;

    public /* synthetic */ zha(zla zlaVar, byte b) {
        this.a = b;
        this.b = zlaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zla zlaVar = this.b;
        switch (b) {
            case 0:
                moa moaVar = zlaVar.J;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = moaVar.b;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.d();
                }
                if (zlaVar.K(zlaVar.getClosestTab(), new et8(zlaVar, (byte) 12))) {
                    moaVar.U(null, null);
                    break;
                }
                break;
            case 1:
                zlaVar.E(true);
                break;
            case 2:
                aja ajaVar = zlaVar.c0;
                xia xiaVar = zlaVar.b0;
                if (zlaVar.t0.getAlpha() >= 0.1f) {
                    if (xiaVar != null && xiaVar.g()) {
                        xiaVar.i();
                    }
                    if (ajaVar != null && ajaVar.f) {
                        yla t1 = zlaVar.t1(zlaVar.s1(zlaVar.getClosestTab()));
                        uka P = zlaVar.P(t1.a);
                        if (P != null) {
                            ajaVar.setReorderingAlbums(false);
                            eja ejaVar = P.h;
                            for (int i = 0; i < ejaVar.getChildCount(); i++) {
                                View childAt = ejaVar.getChildAt(i);
                                if (childAt instanceof dma) {
                                    ((dma) childAt).l(false, true);
                                }
                            }
                            xla xlaVar = t1.c;
                            if (xlaVar != null && xlaVar.y) {
                                xlaVar.y = false;
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                e eVar = zlaVar.y1;
                eVar.getMessagesController().Y3.edit().putBoolean("story_keep", true).apply();
                seb.D(eVar.getParentActivity(), eVar.getCurrentAccount()).R(null);
                break;
            default:
                int closestTab = zlaVar.getClosestTab();
                bw5 I = bw5.I(zlaVar.y1, view);
                I.J = false;
                if (zlaVar.K(closestTab, new dr8(I, (byte) 16))) {
                    if (closestTab == 13 || closestTab == 11) {
                        I.b0(0.0f, -hm.L(52.0f));
                    } else {
                        I.e0 = true;
                    }
                    I.s = (short) 0;
                    I.a0();
                    break;
                }
                break;
        }
    }
}
