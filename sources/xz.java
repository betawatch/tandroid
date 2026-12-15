// default package

import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    public /* synthetic */ xz(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        yd2 yd2Var;
        db7 messageObject;
        byte b = this.a;
        byte b2 = 5;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.Cc();
                break;
            case 1:
                gw1Var.ya("");
                break;
            case 2:
                bm.E2(gw1Var.Z0);
                break;
            case 3:
                gw1Var.Cc = true;
                gw1Var.gd(true);
                break;
            case 4:
                nt1 nt1Var = gw1Var.Yb;
                if (nt1Var != null) {
                    nt1Var.requestLayout();
                    break;
                }
                break;
            case 5:
                gw1Var.Vb(false, true);
                break;
            case 6:
                gw1Var.B9();
                break;
            case 7:
                gw1Var.e8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                gw1Var.g8 = false;
                gw1Var.h8 = 0L;
                gw1Var.i8 = null;
                gw1Var.j8 = null;
                gw1Var.k8 = null;
                gw1Var.l8 = -1;
                gw1Var.f8 = false;
                gw1Var.Hd(false);
                gw1Var.n8 = null;
                break;
            case 8:
                gw1Var.Ca(null, gw1Var.J8);
                gw1Var.J8 = null;
                break;
            case 9:
                gw1Var.getNotificationCenter().j(gw1Var.ha);
                break;
            case 10:
                gw1Var.a9();
                break;
            case 11:
                on1 on1Var = new on1(gw1Var, (byte) 9);
                if (rbd.A()) {
                    on1Var.run();
                    break;
                } else {
                    dua duaVar = new dua((Object) on1Var, (byte) 19);
                    rbd.h.add(duaVar);
                    bm.g3(duaVar, 150L);
                    break;
                }
            case 12:
                gw1Var.V4();
                break;
            case 13:
                gw1Var.Gc(true);
                break;
            case 14:
                bm.e0(gw1Var.A0, new jn0((byte) 4));
                pu1 pu1Var = gw1Var.D0;
                if (pu1Var != null) {
                    pu1Var.J(true);
                    break;
                }
                break;
            case 15:
                bm.e0(gw1Var.A0, new jn0(b2));
                pu1 pu1Var2 = gw1Var.D0;
                if (pu1Var2 != null) {
                    pu1Var2.J(false);
                    break;
                }
                break;
            case 16:
                gw1Var.dd();
                break;
            case 17:
                gw1Var.k5();
                break;
            case 18:
                gw1Var.e9();
                break;
            case 19:
                gw1Var.a0.n1();
                break;
            case 20:
                gw1 gw1Var2 = this.b;
                int i = gw1Var2.rc;
                if (i != 0) {
                    gw1Var2.k(i, gw1Var2.sc, gw1Var2.tc, gw1Var2.uc ? 1 : 0, gw1Var2.vc, gw1Var2.wc);
                    gw1Var2.rc = 0;
                    break;
                }
                break;
            case 21:
                if (!gw1Var.A3 && gw1Var.A0 != null && gw1Var.getParentActivity() != null && gw1Var.fragmentView != null) {
                    mxc mxcVar = gw1Var.K2;
                    if (mxcVar == null) {
                        uu1 uu1Var = gw1Var.m1;
                        int indexOfChild = uu1Var.indexOfChild(gw1Var.U);
                        if (indexOfChild != -1) {
                            mxc mxcVar2 = new mxc(gw1Var.getParentActivity());
                            gw1Var.K2 = mxcVar2;
                            mxcVar2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                            gw1Var.K2.l(gw1Var.L);
                            uu1Var.addView(gw1Var.K2, indexOfChild + 1, l3f.e(-1, uv7.f2, 55));
                        }
                    } else if (mxcVar.W) {
                    }
                    int childCount = gw1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = gw1Var.A0.getChildAt(i2);
                        if ((childAt instanceof yd2) && (messageObject = (yd2Var = (yd2) childAt).getMessageObject()) != null && messageObject.Q3() && messageObject.r4()) {
                            mxc mxcVar3 = gw1Var.K2;
                            int[] iArr = (int[]) mxcVar3.n1;
                            if (mxcVar3.getParent() instanceof View) {
                                yd2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) mxcVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > bm.M(80.0f)) {
                                    for (gb9 gb9Var : (gb9[]) mxcVar3.m1) {
                                        gb9Var.J(0, false, false);
                                        gb9Var.start();
                                    }
                                    mxcVar3.x(bm.M(5.0f) + yd2Var.getChecksX() + (i3 - iArr[0]), f + yd2Var.getChecksY() + bm.M(6.0f), true);
                                    gw1Var.getMessagesController().w4(0L, "NEWCOMER_TICKS");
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
                gw1Var.b9();
                break;
            case 23:
                ws1 ws1Var = gw1Var.a0;
                if (ws1Var != null && gw1Var.pc != 5) {
                    ws1Var.n1();
                    break;
                }
                break;
            case 24:
                nf2 nf2Var = ((nf2[]) gw1Var.c0.b)[0];
                yva yvaVar = nf2Var.d;
                yva yvaVar2 = nf2Var.e;
                gw1Var.U1 = !gw1Var.U1;
                yvaVar.setPivotX(0.0f);
                yvaVar2.setPivotX(0.0f);
                if (gw1Var.U1) {
                    yvaVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    yvaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    yvaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    yvaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                bm.g3(gw1Var.V1, 6000L);
                break;
            case 25:
                m41.b0(gw1Var).I(R.raw.chats_infotip, ki6.M0(2131753277, null), ki6.M0(2131753278, null)).j();
                break;
            case 26:
                gw1Var.l5(false);
                break;
            case 27:
                gw1Var.E9();
                break;
            case 28:
                gw1Var.N9();
                break;
            default:
                if (gw1Var.getUserConfig().p()) {
                    gw1Var.Nc = null;
                    gw1Var.Ad(true);
                    m41.b0(gw1Var).c(ki6.M0(2131754481, null)).j();
                    gw1Var.getMessagesController().n0(true);
                    break;
                } else {
                    gw1Var.showDialog(new ut8((e) gw1Var, 3, true));
                    break;
                }
        }
    }
}
