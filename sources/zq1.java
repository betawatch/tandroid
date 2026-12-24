// default package

import android.app.Dialog;
import android.os.Bundle;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zq1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        ej4 ej4Var;
        fi7 fi7Var;
        ti4 ti4Var;
        ti4 ti4Var2;
        yx1 yx1Var;
        me meVar;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((se) obj).a(Boolean.FALSE);
                break;
            case 1:
                ((a) obj).invalidate();
                break;
            case 2:
                ((c8) obj).performClick();
                break;
            case 3:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 4:
                ((o) obj).a(Boolean.FALSE, null);
                break;
            case 5:
                et1 et1Var = (et1) obj;
                i = ((e) ((yx1) et1Var.d)).currentAccount;
                j38.f(i).j(et1Var.b);
                break;
            case 6:
                ft1 ft1Var = (ft1) obj;
                i2 = ((e) ft1Var.d).currentAccount;
                j38.f(i2).j(ft1Var.a);
                break;
            case 7:
                ((vt1) obj).J3.M4();
                break;
            case 8:
                ((yt1) obj).T.H0.J(false);
                break;
            case 9:
                Bundle bundle = new Bundle();
                gw1 gw1Var = ((zv1) obj).c.a;
                i3 = ((e) gw1Var.U).currentAccount;
                bundle.putLong("user_id", hwc.h(i3).n);
                gw1Var.U.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                ((iw1) obj).b.J7(true);
                break;
            case 11:
                ((dt1) obj).c(false);
                break;
            case 12:
                yx1 yx1Var2 = ((jx1) obj).h;
                yx1Var2.getNotificationCenter().j(yx1Var2.qa);
                break;
            case 13:
                yx1 yx1Var3 = ((px1) obj).b;
                yx1Var3.o0.getSearchField().requestFocus();
                cn.I3(yx1Var3.o0.getSearchField());
                if (yx1Var3.Xa > 0) {
                    hq1 hq1Var = new hq1(yx1Var3, b2);
                    yx1Var3.Ya = hq1Var;
                    cn.h3(hq1Var, 200L);
                    break;
                }
                break;
            case 14:
                float f = ChatActivityEnterView.s9;
                ((fz1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 15:
                ((Dialog) obj).dismiss();
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((z02) obj).c;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.k2(true);
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView2 = ((a12) obj).f;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView2.l2();
                break;
            case 18:
                cn.F2((fbd) obj);
                break;
            case 19:
                ((a22) obj).E0();
                break;
            case 20:
                ((o22) obj).s = null;
                break;
            case 21:
                y22 y22Var = (y22) obj;
                y22Var.L = false;
                boolean e = ui4.e(y22Var.r);
                if (e && (((meVar = (yx1Var = y22Var.r).d4) == null || meVar.getVisibility() != 0 || yx1Var.d4.getAlpha() < 0.5f) && ui4.d(y22Var.I))) {
                    yx1 yx1Var4 = y22Var.r;
                    if (!yx1Var4.Kb || !yx1Var4.Lb) {
                        z = true;
                        MediaController x = MediaController.x();
                        ej4Var = y22Var.h;
                        if (ej4Var.b == null) {
                            y22Var.s = null;
                        }
                        fi7Var = y22Var.s;
                        if (fi7Var != null ? !PhotoViewer.D0() || !PhotoViewer.r0().W0() : !x.H(fi7Var) || x.G()) {
                        }
                        ej4Var.c(e, e, z2, ui4.l(y22Var.r));
                        y22Var.e();
                        ti4Var = y22Var.J;
                        if (ti4Var != null) {
                            ti4Var.a.b(z);
                            y22Var.J.a.c();
                        }
                        if (!y22Var.x || y22Var.e.size() > 0 || y22Var.h.b != null || ((ti4Var2 = y22Var.J) != null && !ti4Var2.a.c.isEmpty())) {
                            y22Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController x2 = MediaController.x();
                ej4Var = y22Var.h;
                if (ej4Var.b == null) {
                }
                fi7Var = y22Var.s;
                z2 = fi7Var != null ? false : false;
                ej4Var.c(e, e, z2, ui4.l(y22Var.r));
                y22Var.e();
                ti4Var = y22Var.J;
                if (ti4Var != null) {
                }
                if (!y22Var.x) {
                }
                y22Var.h(!z ? 100L : 400L);
                break;
            case 22:
                ((j42) obj).e0.H2.f();
                break;
            case 23:
                t52 t52Var = (t52) obj;
                t52Var.U = t52Var.r;
                break;
            case 24:
                g72 g72Var = (g72) ((vl) obj).b;
                try {
                    File file = g72Var.g0;
                    if (file == null) {
                        g72Var.g0();
                    } else {
                        g72Var.f0(file);
                    }
                    g72Var.n0();
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 25:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((a92) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 26:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((y82) obj).c;
                i92 i92Var = chatAttachAlertPhotoLayout2.h0;
                if (i92Var != null && !chatAttachAlertPhotoLayout2.d.Q) {
                    i92Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 27:
                v92 v92Var = (v92) obj;
                a52 a52Var = v92Var.d;
                if (v92Var.i0) {
                    o42 o42Var = a52Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = a52Var.s1;
                    if (o42Var == v92Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.A1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(xo6.M0(2131753710, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            case 28:
                va2 va2Var = (va2) obj;
                va2Var.B1 = -1;
                va2Var.z1 = null;
                break;
            default:
                jd2 jd2Var = ((fd2) obj).a;
                jd2Var.e.setImageDrawable(jd2Var.r);
                jd2Var.g0.o(R.drawable.msg_addphoto, xo6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = jd2Var.H0;
                if (user != null) {
                    user.photo = null;
                    jd2Var.getMessagesController().n4(jd2Var.H0, true, false);
                }
                jd2Var.T0 = true;
                if (jd2Var.W0 == null) {
                    jd2Var.W0 = new vj9(R.raw.camera_outline, cn.M(50.0f), cn.M(50.0f), false, null);
                }
                jd2Var.g0.e.setTranslationX(-cn.M(8.0f));
                jd2Var.g0.e.setAnimation(jd2Var.W0);
                break;
        }
    }
}
