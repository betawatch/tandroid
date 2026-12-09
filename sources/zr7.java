// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zs7 b;

    public /* synthetic */ zr7(zs7 zs7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, us7] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        cp6 cp6Var;
        vs7[] vs7VarArr;
        at7 ad;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.x0();
                break;
            case 1:
                zs7Var.S = null;
                zs7Var.s1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.H1;
                qad qadVar = launchActivity != null ? launchActivity.g1 : null;
                if ((qadVar == null || qadVar.c <= 0) && zs7Var.P != (i = zs7Var.Q)) {
                    zs7Var.P = i;
                    zs7Var.Z1(false);
                    break;
                }
                break;
            case 3:
                zs7Var.S1();
                break;
            case 4:
                zs7Var.l1();
                break;
            case 5:
                zs7Var.e2();
                zs7Var.V1(0);
                zs7Var.b2(0, true);
                zs7Var.D1(0);
                zs7Var.B1(0);
                break;
            case 6:
                zs7Var.e2();
                zs7Var.V1(1);
                zs7Var.b2(1, true);
                zs7Var.D1(1);
                zs7Var.B1(1);
                break;
            case 7:
                zs7Var.getClass();
                zs7Var.showDialog(new ys8((e) zs7Var, 3, true));
                break;
            case 8:
                zs7Var.J0();
                break;
            case 9:
                vs7[] vs7VarArr2 = zs7Var.b;
                xd4 xd4Var = zs7Var.b0;
                nd4[] nd4VarArr = zs7Var.Z;
                if (zs7Var.getParentLayout() != null) {
                    cp6Var = null;
                    for (e eVar : zs7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof cp6) {
                            cp6Var = (cp6) eVar;
                        }
                    }
                } else {
                    cp6Var = null;
                }
                boolean z3 = cp6Var != null && cp6Var.c0() == zs7Var;
                boolean z4 = od4.e(cp6Var) && !od4.b(zs7Var);
                boolean z5 = z3 && z4;
                xd4Var.c(z4, z5, PhotoViewer.C0() && PhotoViewer.r0().V0(), od4.l(zs7Var));
                if (!z3 && zs7Var.d0) {
                    xd4Var.b();
                }
                if (z3 && !zs7Var.d0) {
                    for (bt7 bt7Var : zs7Var.s0) {
                        if (bt7Var != null) {
                            bt7Var.h = false;
                        }
                    }
                }
                zs7Var.d0 = z3;
                int i2 = 0;
                boolean z6 = false;
                while (i2 < nd4VarArr.length) {
                    boolean z7 = (z4 && od4.d(vs7VarArr2[i2].g)) ? z2 : z;
                    z6 |= z7;
                    if (z7) {
                        bt7 g0 = zs7Var.g0(i2);
                        ?? r12 = vs7VarArr2[i2].g;
                        if (g0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            for (?? r15 = z; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof zb4) && childAt.getHeight() > 0) {
                                    zb4 zb4Var = (zb4) childAt;
                                    boolean z8 = z2;
                                    if (!zb4Var.P) {
                                        vs7VarArr = vs7VarArr2;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = zb4Var.getAd()) != null && !ad.k) {
                                            ad.k = z8;
                                            TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
                                            tL_messages_viewSponsoredMessage.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(g0.a).sendRequest(tL_messages_viewSponsoredMessage, null);
                                        }
                                        vs7VarArr2 = vs7VarArr;
                                        z2 = true;
                                    }
                                }
                                vs7VarArr = vs7VarArr2;
                                vs7VarArr2 = vs7VarArr;
                                z2 = true;
                            }
                        }
                    }
                    zs7Var.d2(i2);
                    nd4VarArr[i2].a.b(z7);
                    nd4VarArr[i2].a.c();
                    i2++;
                    vs7VarArr2 = vs7VarArr2;
                    z = false;
                    z2 = true;
                }
                bm.g3(zs7Var.a0, (z6 || z5) ? 100L : 400L);
                break;
            case 10:
                vs7[] vs7VarArr3 = zs7Var.b;
                if (zs7Var.w0) {
                    zs7Var.w0 = false;
                    zs7Var.Y1(vs7VarArr3[0]);
                    zs7Var.Y1(vs7VarArr3[1]);
                    break;
                }
                break;
            case 11:
                zs7Var.n1();
                break;
            case 12:
                zs7Var.m0(false);
                break;
            case 13:
                if (zs7Var.q0) {
                    zs7Var.q0 = false;
                    zs7Var.p0 = false;
                    zs7Var.Y1(zs7Var.b[0]);
                    break;
                }
                break;
            case 14:
                zs7Var.getClass();
                zs7Var.presentFragment(new xt7(new so4((Object) zs7Var, (byte) 19)));
                break;
            case 15:
                zs7Var.l0(true);
                break;
            case 16:
                zs7Var.l0(false);
                break;
            case 17:
                vs7[] vs7VarArr4 = zs7Var.b;
                if (zs7Var.i0 != 0) {
                    zs7Var.i0 = (byte) 0;
                    zs7Var.Y1(vs7VarArr4[1]);
                    HashSet hashSet = zs7Var.n0;
                    if (hashSet != null) {
                        if (hashSet.equals(zs7Var.U1())) {
                            zs7Var.n0 = null;
                            break;
                        } else {
                            us7 us7Var = vs7VarArr4[1].g;
                            if (us7Var == null) {
                                zs7Var.n0 = null;
                                break;
                            } else {
                                us7Var.animate().cancel();
                                us7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(t63.g).withEndAction(new sk7(zs7Var, us7Var, (byte) 11)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                zs7Var.I.setVisibility(8);
                break;
        }
    }
}
