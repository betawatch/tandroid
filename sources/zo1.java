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
import org.telegram.ui.Components.l;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zo1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0194  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        qb4 qb4Var;
        s67 s67Var;
        gb4 gb4Var;
        gb4 gb4Var2;
        zv1 zv1Var;
        zd zdVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) obj).invalidate();
                break;
            case 1:
                ((a8) obj).performClick();
                break;
            case 2:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 3:
                ((p) obj).a(Boolean.FALSE, null);
                break;
            case 4:
                er1 er1Var = (er1) obj;
                i = ((e) ((zv1) er1Var.d)).currentAccount;
                op7.f(i).j(er1Var.b);
                break;
            case 5:
                fr1 fr1Var = (fr1) obj;
                i2 = ((e) ((zv1) fr1Var.e)).currentAccount;
                op7.f(i2).j(fr1Var.c);
                break;
            case 6:
                ((wr1) obj).G3.G4();
                break;
            case 7:
                ((zr1) obj).T.D0.J(false);
                break;
            case 8:
                Bundle bundle = new Bundle();
                iu1 iu1Var = ((cu1) obj).c.a;
                i3 = ((e) iu1Var.R).currentAccount;
                bundle.putLong("user_id", aec.h(i3).n);
                iu1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                ((ku1) obj).b.E7(true);
                break;
            case 10:
                ((dr1) obj).c(false);
                break;
            case 11:
                zv1 zv1Var2 = ((kv1) obj).h;
                zv1Var2.getNotificationCenter().j(zv1Var2.ga);
                break;
            case 12:
                zv1 zv1Var3 = ((qv1) obj).b;
                zv1Var3.k0.getSearchField().requestFocus();
                hm.E3(zv1Var3.k0.getSearchField());
                if (zv1Var3.Na > 0) {
                    hn1 hn1Var = new hn1(zv1Var3, (byte) 27);
                    zv1Var3.Oa = hn1Var;
                    hm.d3(hn1Var, 200L);
                    break;
                }
                break;
            case 13:
                int i4 = ChatActivityEnterView.f8;
                ((ex1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 14:
                ((Dialog) obj).dismiss();
                break;
            case 15:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((wy1) obj).c;
                int i5 = ChatActivityEnterView.f8;
                chatActivityEnterView.g2(true);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView2 = ((xy1) obj).f;
                int i6 = ChatActivityEnterView.f8;
                chatActivityEnterView2.h2();
                break;
            case 17:
                hm.B2((xqc) obj);
                break;
            case 18:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.z().J()) {
                    ye7.f1().edit().putInt("voicepausehint", 3).apply();
                }
                if (chatActivityEnterView3.j5) {
                    chatActivityEnterView3.x4 = true;
                }
                MediaController.z().H0(chatActivityEnterView3.P);
                chatActivityEnterView3.O3.v0(0);
                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView3.Z1;
                if (slideTextView != null) {
                    slideTextView.setEnabled(false);
                    break;
                }
                break;
            case 19:
                ((h02) obj).s = null;
                break;
            case 20:
                r02 r02Var = (r02) obj;
                r02Var.I = false;
                boolean e = hb4.e(r02Var.r);
                if (e && (((zdVar = (zv1Var = r02Var.r).Z3) == null || zdVar.getVisibility() != 0 || zv1Var.Z3.getAlpha() < 0.5f) && hb4.d(r02Var.F))) {
                    zv1 zv1Var4 = r02Var.r;
                    if (!zv1Var4.vb || !zv1Var4.wb) {
                        z = true;
                        MediaController z3 = MediaController.z();
                        qb4Var = r02Var.h;
                        if (qb4Var.b == null) {
                            r02Var.s = null;
                        }
                        s67Var = r02Var.s;
                        if (s67Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.r0().V0()) : !(!z3.H(s67Var) || z3.G())) {
                            z2 = true;
                        }
                        qb4Var.c(e, e, z2, hb4.l(r02Var.r));
                        r02Var.e();
                        gb4Var = r02Var.G;
                        if (gb4Var != null) {
                            gb4Var.a.b(z);
                            r02Var.G.a.c();
                        }
                        if (!r02Var.x || r02Var.e.size() > 0 || r02Var.h.b != null || ((gb4Var2 = r02Var.G) != null && !gb4Var2.a.c.isEmpty())) {
                            r02Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController z32 = MediaController.z();
                qb4Var = r02Var.h;
                if (qb4Var.b == null) {
                }
                s67Var = r02Var.s;
                if (s67Var != null) {
                    qb4Var.c(e, e, z2, hb4.l(r02Var.r));
                    r02Var.e();
                    gb4Var = r02Var.G;
                    if (gb4Var != null) {
                    }
                    if (!r02Var.x) {
                    }
                    r02Var.h(z ? 100L : 400L);
                } else {
                    qb4Var.c(e, e, z2, hb4.l(r02Var.r));
                    r02Var.e();
                    gb4Var = r02Var.G;
                    if (gb4Var != null) {
                    }
                    if (!r02Var.x) {
                    }
                    r02Var.h(z ? 100L : 400L);
                }
                break;
            case 21:
                ((b22) obj).r0.x3.f();
                break;
            case 22:
                j32 j32Var = (j32) obj;
                j32Var.R = j32Var.r;
                break;
            case 23:
                v42 v42Var = (v42) ((al) obj).b;
                try {
                    File file = v42Var.P;
                    if (file == null) {
                        v42Var.S();
                    } else {
                        v42Var.R(file);
                    }
                    v42Var.a0();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 24:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((m62) obj).b;
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                chatAttachAlertPhotoLayout2.t0(-1, true);
                break;
            case 25:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = ((k62) obj).c;
                t62 t62Var = chatAttachAlertPhotoLayout3.Q;
                if (t62Var != null && !chatAttachAlertPhotoLayout3.b.J) {
                    t62Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 26:
                f72 f72Var = (f72) obj;
                o22 o22Var = f72Var.b;
                if (f72Var.R && (chatAttachAlertPhotoLayout = o22Var.d2) != null) {
                    chatAttachAlertPhotoLayout.h1.setIcon(R.drawable.ic_ab_back);
                    chatAttachAlertPhotoLayout.h1.setText(nd6.M0(2131753717, null));
                    chatAttachAlertPhotoLayout.h1.setRightIcon(0);
                    break;
                }
                break;
            case 27:
                d82 d82Var = (d82) obj;
                d82Var.m1 = -1;
                d82Var.l1 = null;
                break;
            case 28:
                ja2 ja2Var = ((ga2) obj).a;
                ja2Var.e.setImageDrawable(ja2Var.r);
                ja2Var.c0.o(R.drawable.msg_addphoto, nd6.M0(2131752145, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ja2Var.D0;
                if (user != null) {
                    user.photo = null;
                    ja2Var.getMessagesController().j4(ja2Var.D0, true, false);
                }
                ja2Var.P0 = true;
                if (ja2Var.S0 == null) {
                    ja2Var.S0 = new q49(R.raw.camera_outline, hm.L(50.0f), hm.L(50.0f), false, null);
                }
                ja2Var.c0.e.setTranslationX(-hm.L(8.0f));
                ja2Var.c0.e.setAnimation(ja2Var.S0);
                break;
            default:
                vc2 vc2Var = ((jd2) obj).e;
                if (vc2Var != null) {
                    vc2Var.i();
                    break;
                }
                break;
        }
    }
}
