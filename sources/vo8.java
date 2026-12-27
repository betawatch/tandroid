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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vo8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        du1 du1Var;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wo8) obj).d0.P.f();
                break;
            case 1:
                ((us8) obj).invalidate();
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
                PhotoViewer photoViewer2 = (PhotoViewer) ((xl3) obj).b;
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
                qx1 qx1Var = ((mr8) obj).V2.n4;
                if (qx1Var != null && (du1Var = qx1Var.e0) != null) {
                    du1Var.u1();
                    break;
                }
                break;
            case 5:
                PhotoViewer photoViewer3 = (PhotoViewer) ((ag8) ((v48) obj).b).c;
                photoViewer3.K2 = false;
                cke ckeVar = photoViewer3.J2;
                if (ckeVar != null) {
                    ckeVar.g0();
                }
                photoViewer3.L2 = null;
                break;
            case 6:
                PhotoViewer photoViewer4 = ((mq8) obj).a;
                photoViewer4.K2 = false;
                cke ckeVar2 = photoViewer4.J2;
                if (ckeVar2 != null) {
                    ckeVar2.g0();
                }
                photoViewer4.L2 = null;
                break;
            case 7:
                PhotoViewer photoViewer5 = ((v) ((v48) obj).b).r;
                photoViewer5.u7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                break;
            case 8:
                PhotoViewer photoViewer6 = ((pr8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    break;
                }
                break;
            case 9:
                ((ps8) obj).y.e(true);
                break;
            case 10:
                ((ts8) obj).d = true;
                break;
            case 11:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = g09.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = zVar.a;
                int i = E + (!photoViewer7.s ? an.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.S0.getLayoutParams();
                int E2 = g09.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = zVar.a;
                int i2 = E2 + (photoViewer8.s ? 0 : an.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 12:
                ((ft8) obj).h = null;
                break;
            case 13:
                ft8 ft8Var = (ft8) ((ts4) obj).c;
                ft8Var.d.p0(ft8Var.e, false);
                break;
            case 14:
                hs8 hs8Var = (hs8) obj;
                if (hs8Var.y) {
                    hs8Var.h("pollPosition();");
                }
                if (hs8Var.K) {
                    an.i3(hs8Var.P, 500L);
                    break;
                }
                break;
            case 15:
                qh3 qh3Var = (qh3) obj;
                ArrayList arrayList = (ArrayList) qh3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    hu8 hu8Var = (hu8) arrayList.get(i3);
                    lu4 lu4Var = hu8Var.e;
                    if (lu4Var != null && hu8Var.c == 1 && lu4Var.i && !lu4Var.O) {
                        if ((!lu4Var.d && lu4Var.b.y() && Settings.canDrawOverlays(lu4Var.c)) != lu4Var.h) {
                            lu4Var.m();
                            lu4Var.a();
                        }
                    }
                }
                qh3Var.d();
                break;
            case 16:
                ((eu8) obj).e0();
                break;
            case 17:
                hu8 hu8Var2 = (hu8) obj;
                if (hu8Var2.c == 1) {
                    hu8Var2.a.p0();
                    break;
                }
                break;
            case 18:
                ((tv8) obj).u--;
                break;
            case 19:
                ((lw8) obj).f();
                break;
            case 20:
                an.J3(((tw8) obj).a);
                break;
            case 21:
                ((w09) ((t09) obj).c).z0();
                break;
            case 22:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new xp5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                break;
            case 23:
                d29 d29Var = (d29) obj;
                int size = 1073741823 - (1073741823 % d29Var.i3.size());
                vh6 vh6Var = d29Var.j3;
                d29Var.w3 = size;
                vh6Var.g1(size, (d29Var.getMeasuredHeight() - d29Var.getChildAt(0).getMeasuredHeight()) >> 1);
                d29Var.I1(null, false);
                break;
            case 24:
                r49 r49Var = (r49) obj;
                fg6 fg6Var = r49Var.f;
                if (r49Var.b == 0) {
                    r49Var.c = true;
                    fg6Var.e(tf6.ON_PAUSE);
                }
                if (r49Var.a == 0 && r49Var.c) {
                    fg6Var.e(tf6.ON_STOP);
                    r49Var.d = true;
                    break;
                }
                break;
            case 25:
                RectF rectF = ProfileActivity.o7;
                ((a69) obj).a(0);
                break;
            case 26:
                b69 b69Var = (b69) obj;
                b69Var.Z0(b69Var.getTabProgress());
                break;
            case 27:
                f69 f69Var = (f69) obj;
                f69Var.G.getNotificationCenter().j(f69Var.F);
                break;
            case 28:
                ProfileActivity profileActivity = (ProfileActivity) ((qfa) obj).c;
                if (profileActivity.C5 != 1.0f) {
                    p69 p69Var = profileActivity.r0;
                    while (p69Var.H0.k(r1) != p69Var.getRealCount() - 1) {
                        r1++;
                    }
                    p69Var.x(r1, true);
                    break;
                }
                break;
            default:
                ProfileActivity profileActivity2 = ((j79) obj).b;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity2.getMessagesController().y5(profileActivity2.h1, 0, true, new zs2(profileActivity2, true, b2));
                break;
        }
    }
}
