// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;

    public /* synthetic */ yz(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        yd2 yd2Var;
        fc7 messageObject;
        byte b = this.a;
        byte b2 = 5;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.Gc();
                break;
            case 1:
                zv1Var.Aa("");
                break;
            case 2:
                bm.F2(zv1Var.a1);
                break;
            case 3:
                zv1Var.Fc = true;
                zv1Var.kd(true);
                break;
            case 4:
                gt1 gt1Var = zv1Var.bc;
                if (gt1Var != null) {
                    gt1Var.requestLayout();
                    break;
                }
                break;
            case 5:
                zv1Var.Yb(false, true);
                break;
            case 6:
                zv1Var.D9();
                break;
            case 7:
                zv1Var.g8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                zv1Var.i8 = false;
                zv1Var.j8 = 0L;
                zv1Var.k8 = null;
                zv1Var.l8 = null;
                zv1Var.m8 = null;
                zv1Var.n8 = -1;
                zv1Var.h8 = false;
                zv1Var.Ld(false);
                zv1Var.p8 = null;
                break;
            case 8:
                zv1Var.Ea(null, zv1Var.L8);
                zv1Var.L8 = null;
                break;
            case 9:
                zv1Var.getNotificationCenter().j(zv1Var.ja);
                break;
            case 10:
                zv1Var.c9();
                break;
            case 11:
                an1 an1Var = new an1(zv1Var, (byte) 10);
                if (zed.z()) {
                    an1Var.run();
                    break;
                } else {
                    uva uvaVar = new uva((Object) an1Var, (byte) 20);
                    zed.h.add(uvaVar);
                    bm.h3(uvaVar, 150L);
                    break;
                }
            case 12:
                zv1Var.V4();
                break;
            case 13:
                zv1Var.Kc(true);
                break;
            case 14:
                bm.e0(zv1Var.B0, new hn0((byte) 4));
                iu1 iu1Var = zv1Var.E0;
                if (iu1Var != null) {
                    iu1Var.J(true);
                    break;
                }
                break;
            case 15:
                bm.e0(zv1Var.B0, new hn0(b2));
                iu1 iu1Var2 = zv1Var.E0;
                if (iu1Var2 != null) {
                    iu1Var2.J(false);
                    break;
                }
                break;
            case 16:
                zv1Var.hd();
                break;
            case 17:
                zv1Var.k5();
                break;
            case 18:
                zv1Var.b0.o1();
                break;
            case 19:
                zv1Var.g9();
                break;
            case 20:
                zv1 zv1Var2 = this.b;
                int i = zv1Var2.uc;
                if (i != 0) {
                    zv1Var2.k(i, zv1Var2.vc, zv1Var2.wc, zv1Var2.xc ? 1 : 0, zv1Var2.yc, zv1Var2.zc);
                    zv1Var2.uc = 0;
                    break;
                }
                break;
            case 21:
                if (!zv1Var.B3 && zv1Var.B0 != null && zv1Var.getParentActivity() != null && zv1Var.fragmentView != null) {
                    t0d t0dVar = zv1Var.L2;
                    if (t0dVar == null) {
                        nu1 nu1Var = zv1Var.n1;
                        int indexOfChild = nu1Var.indexOfChild(zv1Var.V);
                        if (indexOfChild != -1) {
                            t0d t0dVar2 = new t0d(zv1Var.getParentActivity());
                            zv1Var.L2 = t0dVar2;
                            t0dVar2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            zv1Var.L2.l(zv1Var.M);
                            nu1Var.addView(zv1Var.L2, indexOfChild + 1, o6f.e(-1, xw7.f2, 55));
                        }
                    } else if (t0dVar.W) {
                    }
                    int childCount = zv1Var.B0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = zv1Var.B0.getChildAt(i2);
                        if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.Y3() && messageObject.z4()) {
                            t0d t0dVar3 = zv1Var.L2;
                            int[] iArr = (int[]) t0dVar3.n1;
                            if (t0dVar3.getParent() instanceof View) {
                                yd2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) t0dVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > bm.M(80.0f)) {
                                    for (cd9 cd9Var : (cd9[]) t0dVar3.m1) {
                                        cd9Var.J(0, false, false);
                                        cd9Var.start();
                                    }
                                    t0dVar3.y(bm.M(5.0f) + yd2Var.getChecksX() + (i3 - iArr[0]), f + yd2Var.getChecksY() + bm.M(6.0f), true);
                                    zv1Var.getMessagesController().y4(0L, "NEWCOMER_TICKS");
                                    break;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    break;
                }
                break;
            case 22:
                zv1Var.showDialog(new lv8((e) zv1Var, 2, false));
                break;
            case 23:
                zv1Var.d9();
                break;
            case 24:
                ps1 ps1Var = zv1Var.b0;
                if (ps1Var != null && zv1Var.sc != 5) {
                    ps1Var.o1();
                    break;
                }
                break;
            case 25:
                nf2 nf2Var = ((nf2[]) zv1Var.d0.b)[0];
                xxa xxaVar = nf2Var.d;
                xxa xxaVar2 = nf2Var.e;
                zv1Var.V1 = !zv1Var.V1;
                xxaVar.setPivotX(0.0f);
                xxaVar2.setPivotX(0.0f);
                if (zv1Var.V1) {
                    xxaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    xxaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    xxaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    xxaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                bm.h3(zv1Var.W1, 6000L);
                break;
            case 26:
                j41.b0(zv1Var).I(R.raw.chats_infotip, wi6.M0(2131753277, null), wi6.M0(2131753278, null)).j();
                break;
            case 27:
                zv1Var.l5(false);
                break;
            case 28:
                zv1Var.G9();
                break;
            default:
                zv1Var.P9();
                break;
        }
    }
}
