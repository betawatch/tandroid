// default package

import android.app.Dialog;
import android.os.Bundle;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.n;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xq1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0129  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        cj4 cj4Var;
        qh7 qh7Var;
        ri4 ri4Var;
        ri4 ri4Var2;
        wx1 wx1Var;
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
                ct1 ct1Var = (ct1) obj;
                i = ((e) ((wx1) ct1Var.d)).currentAccount;
                v28.f(i).j(ct1Var.b);
                break;
            case 6:
                dt1 dt1Var = (dt1) obj;
                i2 = ((e) dt1Var.d).currentAccount;
                v28.f(i2).j(dt1Var.a);
                break;
            case 7:
                ((tt1) obj).J3.M4();
                break;
            case 8:
                ((wt1) obj).T.H0.J(false);
                break;
            case 9:
                Bundle bundle = new Bundle();
                ew1 ew1Var = ((xv1) obj).c.a;
                i3 = ((e) ew1Var.U).currentAccount;
                bundle.putLong("user_id", yuc.h(i3).n);
                ew1Var.U.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                ((gw1) obj).b.J7(true);
                break;
            case 11:
                ((bt1) obj).c(false);
                break;
            case 12:
                wx1 wx1Var2 = ((hx1) obj).h;
                wx1Var2.getNotificationCenter().j(wx1Var2.qa);
                break;
            case 13:
                wx1 wx1Var3 = ((nx1) obj).b;
                wx1Var3.o0.getSearchField().requestFocus();
                cn.I3(wx1Var3.o0.getSearchField());
                if (wx1Var3.Xa > 0) {
                    fq1 fq1Var = new fq1(wx1Var3, b2);
                    wx1Var3.Ya = fq1Var;
                    cn.h3(fq1Var, 200L);
                    break;
                }
                break;
            case 14:
                float f = ChatActivityEnterView.s9;
                ((dz1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 15:
                ((Dialog) obj).dismiss();
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((x02) obj).c;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.k2(true);
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView2 = ((y02) obj).f;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView2.l2();
                break;
            case 18:
                cn.F2((v9d) obj);
                break;
            case 19:
                ((y12) obj).D0();
                break;
            case 20:
                ((n) obj).invalidate();
                break;
            case 21:
                ((m22) obj).s = null;
                break;
            case 22:
                w22 w22Var = (w22) obj;
                w22Var.L = false;
                boolean e = si4.e(w22Var.r);
                if (e && (((meVar = (wx1Var = w22Var.r).d4) == null || meVar.getVisibility() != 0 || wx1Var.d4.getAlpha() < 0.5f) && si4.d(w22Var.I))) {
                    wx1 wx1Var4 = w22Var.r;
                    if (!wx1Var4.Kb || !wx1Var4.Lb) {
                        z = true;
                        MediaController x = MediaController.x();
                        cj4Var = w22Var.h;
                        if (cj4Var.b == null) {
                            w22Var.s = null;
                        }
                        qh7Var = w22Var.s;
                        if (qh7Var != null ? !PhotoViewer.D0() || !PhotoViewer.r0().W0() : !x.H(qh7Var) || x.G()) {
                        }
                        cj4Var.c(e, e, z2, si4.l(w22Var.r));
                        w22Var.e();
                        ri4Var = w22Var.J;
                        if (ri4Var != null) {
                            ri4Var.a.b(z);
                            w22Var.J.a.c();
                        }
                        if (!w22Var.x || w22Var.e.size() > 0 || w22Var.h.b != null || ((ri4Var2 = w22Var.J) != null && !ri4Var2.a.c.isEmpty())) {
                            w22Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController x2 = MediaController.x();
                cj4Var = w22Var.h;
                if (cj4Var.b == null) {
                }
                qh7Var = w22Var.s;
                z2 = qh7Var != null ? false : false;
                cj4Var.c(e, e, z2, si4.l(w22Var.r));
                w22Var.e();
                ri4Var = w22Var.J;
                if (ri4Var != null) {
                }
                if (!w22Var.x) {
                }
                w22Var.h(!z ? 100L : 400L);
                break;
            case 23:
                ((h42) obj).e0.H2.f();
                break;
            case 24:
                r52 r52Var = (r52) obj;
                r52Var.U = r52Var.r;
                break;
            case 25:
                e72 e72Var = (e72) ((vl) obj).b;
                try {
                    File file = e72Var.g0;
                    if (file == null) {
                        e72Var.g0();
                    } else {
                        e72Var.f0(file);
                    }
                    e72Var.n0();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 26:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((y82) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 27:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((w82) obj).c;
                g92 g92Var = chatAttachAlertPhotoLayout2.h0;
                if (g92Var != null && !chatAttachAlertPhotoLayout2.d.Q) {
                    g92Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 28:
                t92 t92Var = (t92) obj;
                y42 y42Var = t92Var.d;
                if (t92Var.i0) {
                    m42 m42Var = y42Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = y42Var.s1;
                    if (m42Var == t92Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.A1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(uo6.M0(2131753710, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            default:
                ta2 ta2Var = (ta2) obj;
                ta2Var.B1 = -1;
                ta2Var.z1 = null;
                break;
        }
    }
}
