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
import org.telegram.ui.Components.l;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wj1(Object obj, byte b) {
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
        xd4 xd4Var;
        pa7 pa7Var;
        nd4 nd4Var;
        nd4 nd4Var2;
        kw1 kw1Var;
        kd kdVar;
        byte b = this.a;
        boolean z2 = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                e10 e10Var = (e10) obj;
                Runnable runnable = (Runnable) e10Var.w;
                e10Var.w = null;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 1:
                ((rd) obj).a(Boolean.FALSE);
                break;
            case 2:
                ((a) obj).invalidate();
                break;
            case 3:
                ((c8) obj).performClick();
                break;
            case 4:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 5:
                ((p) obj).a(Boolean.FALSE, null);
                break;
            case 6:
                qr1 qr1Var = (qr1) obj;
                i = ((e) ((kw1) qr1Var.d)).currentAccount;
                dv7.f(i).j(qr1Var.b);
                break;
            case 7:
                rr1 rr1Var = (rr1) obj;
                i2 = ((e) ((kw1) rr1Var.e)).currentAccount;
                dv7.f(i2).j(rr1Var.c);
                break;
            case 8:
                ((hs1) obj).H3.G4();
                break;
            case 9:
                ((ks1) obj).T.D0.J(false);
                break;
            case 10:
                Bundle bundle = new Bundle();
                tu1 tu1Var = ((nu1) obj).c.a;
                i3 = ((e) tu1Var.R).currentAccount;
                bundle.putLong("user_id", njc.h(i3).n);
                tu1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 11:
                ((vu1) obj).b.D7(true);
                break;
            case 12:
                ((pr1) obj).c(false);
                break;
            case 13:
                kw1 kw1Var2 = ((vv1) obj).h;
                kw1Var2.getNotificationCenter().j(kw1Var2.ha);
                break;
            case 14:
                kw1 kw1Var3 = ((bw1) obj).b;
                kw1Var3.k0.getSearchField().requestFocus();
                bm.H3(kw1Var3.k0.getSearchField());
                if (kw1Var3.Oa > 0) {
                    sn1 sn1Var = new sn1(kw1Var3, (byte) 29);
                    kw1Var3.Pa = sn1Var;
                    bm.g3(sn1Var, 200L);
                    break;
                }
                break;
            case 15:
                int i4 = ChatActivityEnterView.W7;
                ((mx1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 16:
                ((Dialog) obj).dismiss();
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((hz1) obj).c;
                int i5 = ChatActivityEnterView.W7;
                chatActivityEnterView.d2(true);
                break;
            case 18:
                ChatActivityEnterView chatActivityEnterView2 = ((iz1) obj).f;
                int i6 = ChatActivityEnterView.W7;
                chatActivityEnterView2.e2();
                break;
            case 19:
                bm.E2((nwc) obj);
                break;
            case 20:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.z().J()) {
                    xi7.e1().edit().putInt("voicepausehint", 3).apply();
                }
                if (chatActivityEnterView3.j5) {
                    chatActivityEnterView3.x4 = true;
                }
                MediaController.z().H0(chatActivityEnterView3.P);
                chatActivityEnterView3.O3.A0(0);
                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView3.Z1;
                if (slideTextView != null) {
                    slideTextView.setEnabled(false);
                    break;
                }
                break;
            case 21:
                ((s02) obj).s = null;
                break;
            case 22:
                c12 c12Var = (c12) obj;
                c12Var.I = false;
                boolean e = od4.e(c12Var.r);
                if (e && (((kdVar = (kw1Var = c12Var.r).Z3) == null || kdVar.getVisibility() != 0 || kw1Var.Z3.getAlpha() < 0.5f) && od4.d(c12Var.F))) {
                    kw1 kw1Var4 = c12Var.r;
                    if (!kw1Var4.Bb || !kw1Var4.Cb) {
                        z = true;
                        MediaController z3 = MediaController.z();
                        xd4Var = c12Var.h;
                        if (xd4Var.b == null) {
                            c12Var.s = null;
                        }
                        pa7Var = c12Var.s;
                        if (pa7Var != null ? !PhotoViewer.C0() || !PhotoViewer.r0().V0() : !z3.H(pa7Var) || z3.G()) {
                        }
                        xd4Var.c(e, e, z2, od4.l(c12Var.r));
                        c12Var.e();
                        nd4Var = c12Var.G;
                        if (nd4Var != null) {
                            nd4Var.a.b(z);
                            c12Var.G.a.c();
                        }
                        if (!c12Var.x || c12Var.e.size() > 0 || c12Var.h.b != null || ((nd4Var2 = c12Var.G) != null && !nd4Var2.a.c.isEmpty())) {
                            c12Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController z32 = MediaController.z();
                xd4Var = c12Var.h;
                if (xd4Var.b == null) {
                }
                pa7Var = c12Var.s;
                z2 = pa7Var != null ? false : false;
                xd4Var.c(e, e, z2, od4.l(c12Var.r));
                c12Var.e();
                nd4Var = c12Var.G;
                if (nd4Var != null) {
                }
                if (!c12Var.x) {
                }
                c12Var.h(!z ? 100L : 400L);
                break;
            case 23:
                ((o22) obj).a0.E2.f();
                break;
            case 24:
                z32 z32Var = (z32) obj;
                z32Var.R = z32Var.r;
                break;
            case 25:
                l52 l52Var = (l52) ((uk) obj).b;
                try {
                    File file = l52Var.d0;
                    if (file == null) {
                        l52Var.g0();
                    } else {
                        l52Var.f0(file);
                    }
                    l52Var.n0();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 26:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((e72) obj).b;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.I0(-1, true);
                break;
            case 27:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((c72) obj).c;
                l72 l72Var = chatAttachAlertPhotoLayout2.e0;
                if (l72Var != null && !chatAttachAlertPhotoLayout2.d.N) {
                    l72Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 28:
                y72 y72Var = (y72) obj;
                f32 f32Var = y72Var.d;
                if (y72Var.f0) {
                    t22 t22Var = f32Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = f32Var.p1;
                    if (t22Var == y72Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.r1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(kh6.M0(2131753741, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            default:
                x82 x82Var = (x82) obj;
                x82Var.y1 = -1;
                x82Var.w1 = null;
                break;
        }
    }
}
