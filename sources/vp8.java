// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.b0;
import org.telegram.ui.v;
import org.telegram.ui.z;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eu1 eu1Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wp8) obj).d0.P.f();
                break;
            case 1:
                ((ut8) obj).invalidate();
                break;
            case 2:
                m11 m11Var = (m11) obj;
                PhotoViewer photoViewer = (PhotoViewer) m11Var.d;
                long j = m11Var.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = m11Var.a;
                    photoViewer.h8 = j2;
                    if (photoViewer.g8 != j2) {
                        photoViewer.g8 = -1L;
                    }
                }
                m11Var.c = null;
                break;
            case 3:
                PhotoViewer photoViewer2 = (PhotoViewer) ((yl3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        an.A2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    break;
                }
                break;
            case 4:
                rx1 rx1Var = ((ms8) obj).V2.n4;
                if (rx1Var != null && (eu1Var = rx1Var.e0) != null) {
                    eu1Var.u1();
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) ((ah8) ((j58) obj).b).c;
                photoViewer3.K2 = false;
                rle rleVar = photoViewer3.J2;
                if (rleVar != null) {
                    rleVar.g0();
                }
                photoViewer3.L2 = null;
                break;
            case 6:
                PhotoViewer photoViewer4 = ((mr8) obj).a;
                photoViewer4.K2 = false;
                rle rleVar2 = photoViewer4.J2;
                if (rleVar2 != null) {
                    rleVar2.g0();
                }
                photoViewer4.L2 = null;
                break;
            case 7:
                PhotoViewer photoViewer5 = ((v) ((j58) obj).b).r;
                photoViewer5.u7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                break;
            case 8:
                PhotoViewer photoViewer6 = ((ps8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    break;
                }
                break;
            case 9:
                ((pt8) obj).y.e(true);
                break;
            case 10:
                ((tt8) obj).d = true;
                break;
            case 11:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = g19.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i = E + (!photoViewer7.s ? an.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.S0.getLayoutParams();
                int E2 = g19.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i2 = E2 + (photoViewer8.s ? 0 : an.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 12:
                ((fu8) obj).h = null;
                break;
            case 13:
                fu8 fu8Var = (fu8) ((us4) obj).c;
                fu8Var.d.p0(fu8Var.e, false);
                break;
            case 14:
                ht8 ht8Var = (ht8) obj;
                if (ht8Var.y) {
                    ht8Var.h("pollPosition();");
                }
                if (ht8Var.K) {
                    an.i3(ht8Var.P, 500L);
                    break;
                }
                break;
            case 15:
                rh3 rh3Var = (rh3) obj;
                ArrayList arrayList = (ArrayList) rh3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    hv8 hv8Var = (hv8) arrayList.get(i3);
                    mu4 mu4Var = hv8Var.e;
                    if (mu4Var != null && hv8Var.c == 1 && mu4Var.i && !mu4Var.O) {
                        if ((!mu4Var.d && mu4Var.b.y() && Settings.canDrawOverlays(mu4Var.c)) != mu4Var.h) {
                            mu4Var.m();
                            mu4Var.a();
                        }
                    }
                }
                rh3Var.d();
                break;
            case 16:
                ((ev8) obj).e0();
                break;
            case 17:
                hv8 hv8Var2 = (hv8) obj;
                if (hv8Var2.c == 1) {
                    hv8Var2.a.p0();
                    break;
                }
                break;
            case 18:
                ((tw8) obj).u--;
                break;
            case 19:
                ((lx8) obj).f();
                break;
            case 20:
                an.J3(((tx8) obj).a);
                break;
            case 21:
                ((w19) ((t19) obj).c).z0();
                break;
            case 22:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new zp5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                break;
            case 23:
                d39 d39Var = (d39) obj;
                int size = 1073741823 - (1073741823 % d39Var.i3.size());
                xh6 xh6Var = d39Var.j3;
                d39Var.w3 = size;
                xh6Var.g1(size, (d39Var.getMeasuredHeight() - d39Var.getChildAt(0).getMeasuredHeight()) >> 1);
                d39Var.I1(null, false);
                break;
            case 24:
                q59 q59Var = (q59) obj;
                hg6 hg6Var = q59Var.f;
                if (q59Var.b == 0) {
                    q59Var.c = true;
                    hg6Var.e(vf6.ON_PAUSE);
                }
                if (q59Var.a == 0 && q59Var.c) {
                    hg6Var.e(vf6.ON_STOP);
                    q59Var.d = true;
                    break;
                }
                break;
            case 25:
                RectF rectF = ProfileActivity.o7;
                ((z69) obj).a(0);
                break;
            case 26:
                a79 a79Var = (a79) obj;
                a79Var.Z0(a79Var.getTabProgress());
                break;
            case 27:
                e79 e79Var = (e79) obj;
                e79Var.G.getNotificationCenter().j(e79Var.F);
                break;
            case 28:
                ProfileActivity profileActivity = (ProfileActivity) ((pga) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    o79 o79Var = profileActivity.r0;
                    while (o79Var.H0.k(r1) != o79Var.getRealCount() - 1) {
                        r1++;
                    }
                    o79Var.x(r1, true);
                    break;
                }
                break;
            default:
                ProfileActivity profileActivity2 = ((i89) obj).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getMessagesController().y5(profileActivity2.h1, 0, true, new at2(profileActivity2, true, b2));
                break;
        }
    }
}
