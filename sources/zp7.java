// default package

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq7 b;

    public /* synthetic */ zp7(wq7 wq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, sq7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        en6 en6Var;
        tq7[] tq7VarArr;
        xq7 ad;
        byte b = this.a;
        boolean z = false;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.n0();
                break;
            case 1:
                wq7Var.S = null;
                wq7Var.S0(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                b8d b8dVar = launchActivity != null ? launchActivity.g1 : null;
                if ((b8dVar == null || b8dVar.c <= 0) && wq7Var.P != (i = wq7Var.Q)) {
                    wq7Var.P = i;
                    wq7Var.s1(false);
                    break;
                }
                break;
            case 3:
                wq7Var.O0();
                break;
            case 4:
                wq7Var.x1();
                wq7Var.p1(0);
                wq7Var.u1(0, true);
                wq7Var.b1(0);
                wq7Var.Z0(0);
                break;
            case 5:
                wq7Var.x1();
                wq7Var.p1(1);
                wq7Var.u1(1, true);
                wq7Var.b1(1);
                wq7Var.Z0(1);
                break;
            case 6:
                wq7Var.getClass();
                wq7Var.showDialog(new cq8((e) wq7Var, 3, true));
                break;
            case 7:
                tq7[] tq7VarArr2 = wq7Var.b;
                fd4 fd4Var = wq7Var.b0;
                uc4[] uc4VarArr = wq7Var.Z;
                if (wq7Var.getParentLayout() != null) {
                    en6Var = null;
                    for (e eVar : wq7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof en6) {
                            en6Var = (en6) eVar;
                        }
                    }
                } else {
                    en6Var = null;
                }
                boolean z2 = en6Var != null && en6Var.c0() == wq7Var;
                boolean z3 = vc4.e(en6Var) && !vc4.b(wq7Var);
                boolean z4 = z2 && z3;
                fd4Var.c(z3, z4, PhotoViewer.C0() && PhotoViewer.r0().V0(), vc4.l(wq7Var));
                if (!z2 && wq7Var.d0) {
                    fd4Var.b();
                }
                if (z2 && !wq7Var.d0) {
                    for (yq7 yq7Var : wq7Var.f0) {
                        if (yq7Var != null) {
                            yq7Var.h = false;
                        }
                    }
                }
                wq7Var.d0 = z2;
                int i2 = 0;
                boolean z5 = false;
                while (i2 < uc4VarArr.length) {
                    boolean z6 = (z3 && vc4.d(tq7VarArr2[i2].g)) ? true : z;
                    z5 |= z6;
                    if (z6) {
                        yq7 f0 = wq7Var.f0(i2);
                        ?? r12 = tq7VarArr2[i2].g;
                        if (f0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof rb4) && childAt.getHeight() > 0) {
                                    rb4 rb4Var = (rb4) childAt;
                                    if (!rb4Var.P) {
                                        tq7VarArr = tq7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = rb4Var.getAd()) != null && !ad.k) {
                                            ad.k = true;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(f0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        tq7VarArr2 = tq7VarArr;
                                    }
                                }
                                tq7VarArr = tq7VarArr2;
                                tq7VarArr2 = tq7VarArr;
                            }
                        }
                    }
                    wq7Var.w1(i2);
                    uc4VarArr[i2].a.b(z6);
                    uc4VarArr[i2].a.c();
                    i2++;
                    tq7VarArr2 = tq7VarArr2;
                    z = false;
                }
                ol.e3(wq7Var.a0, (z5 || z4) ? 100L : 400L);
                break;
            default:
                wq7Var.I.setVisibility(8);
                break;
        }
    }
}
