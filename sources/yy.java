// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;

    public /* synthetic */ yy(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        yc2 yc2Var;
        a87 messageObject;
        byte b = this.a;
        byte b2 = 5;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.Bc();
                break;
            case 1:
                ov1Var.Aa("");
                break;
            case 2:
                ov1Var.uc = true;
                ov1Var.dd(true);
                break;
            case 3:
                us1 us1Var = ov1Var.Qb;
                if (us1Var != null) {
                    us1Var.requestLayout();
                    break;
                }
                break;
            case 4:
                ov1Var.D9();
                break;
            case 5:
                ov1Var.e8 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                ov1Var.g8 = false;
                ov1Var.h8 = 0L;
                ov1Var.i8 = null;
                ov1Var.j8 = null;
                ov1Var.k8 = null;
                ov1Var.l8 = -1;
                ov1Var.f8 = false;
                ov1Var.Ed(false);
                ov1Var.n8 = null;
                break;
            case 6:
                FrameLayout.LayoutParams e = uxe.e(-1, -2, 87);
                e.bottomMargin = ov1Var.a0.getMeasuredHeight();
                ov1Var.m1.addView(ov1Var.N1, e);
                ov1Var.N1.setTranslationY(-gl.n);
                ov1Var.N1.p(0.0f, ov1Var.a0.getEmojiButton().getX() + gl.M(22.0f));
                ov1Var.N1.w();
                break;
            case 7:
                ov1Var.Vb(false, true);
                break;
            case 8:
                ov1Var.getNotificationCenter().j(ov1Var.ea);
                break;
            case 9:
                ov1Var.c9();
                break;
            case 10:
                vm1 vm1Var = new vm1(ov1Var, (byte) 13);
                if (d6d.A()) {
                    vm1Var.run();
                    break;
                } else {
                    zoa zoaVar = new zoa((Object) vm1Var, (byte) 20);
                    d6d.h.add(zoaVar);
                    gl.e3(zoaVar, 150L);
                    break;
                }
            case 11:
                ov1Var.V4();
                break;
            case 12:
                ov1Var.Ea(null, ov1Var.J8);
                ov1Var.J8 = null;
                break;
            case 13:
                gl.e0(ov1Var.A0, new mm0(b2));
                xt1 xt1Var = ov1Var.D0;
                if (xt1Var != null) {
                    xt1Var.J(true);
                    break;
                }
                break;
            case 14:
                gl.e0(ov1Var.A0, new mm0((byte) 4));
                xt1 xt1Var2 = ov1Var.D0;
                if (xt1Var2 != null) {
                    xt1Var2.J(false);
                    break;
                }
                break;
            case 15:
                ov1Var.ad();
                break;
            case 16:
                ov1Var.k5();
                break;
            case 17:
                ov1Var.a0.o1();
                break;
            case 18:
                ov1 ov1Var2 = this.b;
                int i = ov1Var2.jc;
                if (i != 0) {
                    ov1Var2.J(i, ov1Var2.kc, ov1Var2.mc ? 1 : 0, ov1Var2.oc, ov1Var2.lc, ov1Var2.nc);
                    ov1Var2.jc = 0;
                    break;
                }
                break;
            case 19:
                if (!ov1Var.A3 && ov1Var.A0 != null && ov1Var.getParentActivity() != null && ov1Var.fragmentView != null) {
                    dsc dscVar = ov1Var.K2;
                    if (dscVar == null) {
                        cu1 cu1Var = ov1Var.m1;
                        int indexOfChild = cu1Var.indexOfChild(ov1Var.U);
                        if (indexOfChild != -1) {
                            dsc dscVar2 = new dsc(ov1Var.getParentActivity());
                            ov1Var.K2 = dscVar2;
                            dscVar2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                            ov1Var.K2.l(ov1Var.L);
                            cu1Var.addView(ov1Var.K2, indexOfChild + 1, uxe.e(-1, nr7.f2, 55));
                        }
                    } else if (dscVar.W) {
                    }
                    int childCount = ov1Var.A0.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = ov1Var.A0.getChildAt(i2);
                        if ((childAt instanceof yc2) && (messageObject = (yc2Var = (yc2) childAt).getMessageObject()) != null && messageObject.O3() && messageObject.p4()) {
                            dsc dscVar3 = ov1Var.K2;
                            int[] iArr = (int[]) dscVar3.Z0;
                            if (dscVar3.getParent() instanceof View) {
                                yc2Var.getLocationInWindow(iArr);
                                int i3 = iArr[0];
                                int i4 = iArr[1];
                                ((View) dscVar3.getParent()).getLocationInWindow(iArr);
                                float f = i4 - iArr[1];
                                if (f > gl.M(80.0f)) {
                                    for (r69 r69Var : (r69[]) dscVar3.Y0) {
                                        r69Var.I(0, false, false);
                                        r69Var.start();
                                    }
                                    dscVar3.x(gl.M(5.0f) + yc2Var.getChecksX() + (i3 - iArr[0]), f + yc2Var.getChecksY() + gl.M(6.0f), true);
                                    ov1Var.getMessagesController().v4(0L, "NEWCOMER_TICKS");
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
            case 20:
                ov1Var.d9();
                break;
            case 21:
                ov1Var.g9();
                break;
            case 22:
                as1 as1Var = ov1Var.a0;
                if (as1Var != null && ov1Var.hc != 5) {
                    as1Var.o1();
                    break;
                }
                break;
            case 23:
                je2 je2Var = ((je2[]) ov1Var.c0.b)[0];
                dra draVar = je2Var.d;
                dra draVar2 = je2Var.e;
                ov1Var.U1 = !ov1Var.U1;
                draVar.setPivotX(0.0f);
                draVar2.setPivotX(0.0f);
                if (ov1Var.U1) {
                    draVar.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    draVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                } else {
                    draVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    draVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                }
                gl.e3(ov1Var.V1, 6000L);
                break;
            case 24:
                p31.b0(ov1Var).I(R.raw.chats_infotip, ve6.M0(2131753275, null), ve6.M0(2131753276, null)).j();
                break;
            case 25:
                ov1Var.l5(false);
                break;
            case 26:
                ov1Var.P9();
                break;
            case 27:
                if (ov1Var.getUserConfig().p()) {
                    ov1Var.Fc = null;
                    ov1Var.xd(true);
                    p31.b0(ov1Var).c(ve6.M0(2131754481, null)).j();
                    ov1Var.getMessagesController().n0(true);
                    break;
                } else {
                    ov1Var.showDialog(new np8((e) ov1Var, 3, true));
                    break;
                }
            case 28:
                gl.C2(ov1Var.Z0);
                break;
            default:
                ov1Var.G9();
                break;
        }
    }
}
