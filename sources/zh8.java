// default package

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
import org.telegram.ui.s;
import org.telegram.ui.w;
import org.telegram.ui.y;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zh8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ts1 ts1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ei8) obj).a.invalidate();
                break;
            case 1:
                mk4 mk4Var = ((yi8) obj).c.p0;
                if (mk4Var != null) {
                    mk4Var.b(false, true, false);
                    break;
                }
                break;
            case 2:
                aj8 aj8Var = (aj8) obj;
                aj8Var.r = false;
                aj8Var.invalidate();
                break;
            case 3:
                kj8 kj8Var = (kj8) ((co0) obj).c;
                kj8Var.o0(kj8Var.T.getSearchField());
                break;
            case 4:
                ((fj8) obj).d0.P.f();
                break;
            case 5:
                ((bn8) obj).invalidate();
                break;
            case 6:
                l01 l01Var = (l01) obj;
                PhotoViewer photoViewer = (PhotoViewer) l01Var.e;
                long j = l01Var.c;
                Drawable[] drawableArr = PhotoViewer.m9;
                photoViewer.D1(j);
                if (photoViewer.g2 == 1) {
                    long j2 = l01Var.c;
                    photoViewer.l8 = j2;
                    if (photoViewer.k8 != j2) {
                        photoViewer.k8 = -1L;
                    }
                }
                l01Var.d = null;
                break;
            case 7:
                PhotoViewer photoViewer2 = (PhotoViewer) ((bj3) obj).b;
                ImageView imageView = photoViewer2.H3;
                if (imageView != null && imageView.getParent() != null) {
                    ((ViewGroup) photoViewer2.H3.getParent()).removeView(photoViewer2.H3);
                    if (photoViewer2.G3 != null) {
                        ImageView imageView2 = photoViewer2.H3;
                        if (imageView2 != null) {
                            imageView2.setBackground(null);
                        }
                        nm.A2(photoViewer2.G3);
                        photoViewer2.G3 = null;
                    }
                    photoViewer2.H3 = null;
                    break;
                }
                break;
            case 8:
                yv1 yv1Var = ((vl8) obj).V2.n4;
                if (yv1Var != null && (ts1Var = yv1Var.e0) != null) {
                    ts1Var.u1();
                    break;
                }
                break;
            case 9:
                PhotoViewer photoViewer3 = (PhotoViewer) ((wa8) ((my7) obj).b).c;
                photoViewer3.K2 = false;
                yff yffVar = photoViewer3.J2;
                if (yffVar != null) {
                    yffVar.g0();
                }
                photoViewer3.L2 = null;
                break;
            case 10:
                PhotoViewer photoViewer4 = ((vk8) obj).a;
                photoViewer4.K2 = false;
                yff yffVar2 = photoViewer4.J2;
                if (yffVar2 != null) {
                    yffVar2.g0();
                }
                photoViewer4.L2 = null;
                break;
            case 11:
                PhotoViewer photoViewer5 = ((s) ((my7) obj).b).r;
                photoViewer5.y7.e();
                Runnable runnable = photoViewer5.r4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer5.r4 = null;
                }
                photoViewer5.I1(true);
                break;
            case 12:
                PhotoViewer photoViewer6 = ((yl8) obj).b;
                Runnable runnable2 = photoViewer6.r4;
                if (runnable2 != null) {
                    runnable2.run();
                    photoViewer6.r4 = null;
                    break;
                }
                break;
            case 13:
                ((xm8) obj).y.e(true);
                break;
            case 14:
                ((an8) obj).d = true;
                break;
            case 15:
                w wVar = (w) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) wVar.a.R0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = nu8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer7 = wVar.a;
                int i = E + (!photoViewer7.s ? nm.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer7.R0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) wVar.a.S0.getLayoutParams();
                int E2 = nu8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer8 = wVar.a;
                int i2 = E2 + (photoViewer8.s ? 0 : nm.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer8.S0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 16:
                ((mn8) obj).h = null;
                break;
            case 17:
                mn8 mn8Var = (mn8) ((ey3) obj).c;
                mn8Var.d.p0(mn8Var.e, false);
                break;
            case 18:
                pm8 pm8Var = (pm8) obj;
                if (pm8Var.y) {
                    pm8Var.g("pollPosition();");
                }
                if (pm8Var.K) {
                    nm.i3(pm8Var.P, 500L);
                    break;
                }
                break;
            case 19:
                xe3 xe3Var = (xe3) obj;
                ArrayList arrayList = (ArrayList) xe3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    po8 po8Var = (po8) arrayList.get(i3);
                    pq4 pq4Var = po8Var.e;
                    if (pq4Var != null && po8Var.c == 1 && pq4Var.i && !pq4Var.O) {
                        if ((!pq4Var.d && pq4Var.b.u() && Settings.canDrawOverlays(pq4Var.c)) != pq4Var.h) {
                            pq4Var.m();
                            pq4Var.a();
                        }
                    }
                }
                xe3Var.d();
                break;
            case 20:
                ((mo8) obj).U();
                break;
            case 21:
                po8 po8Var2 = (po8) obj;
                if (po8Var2.c == 1) {
                    po8Var2.a.Y();
                    break;
                }
                break;
            case 22:
                ((bq8) obj).u--;
                break;
            case 23:
                ((tq8) obj).f();
                break;
            case 24:
                nm.J3(((br8) obj).a);
                break;
            case 25:
                ((dv8) ((av8) obj).c).z0();
                break;
            case 26:
                PremiumPreviewFragment premiumPreviewFragment = ((y) obj).c;
                premiumPreviewFragment.showDialog(new nk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (x0) null));
                break;
            case 27:
                jw8 jw8Var = (jw8) obj;
                int size = 1073741823 - (1073741823 % jw8Var.i3.size());
                xb6 xb6Var = jw8Var.j3;
                jw8Var.w3 = size;
                xb6Var.g1(size, (jw8Var.getMeasuredHeight() - jw8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                jw8Var.I1(null, false);
                break;
            case 28:
                ((hlb) obj).r();
                break;
            default:
                ty8 ty8Var = (ty8) obj;
                ja6 ja6Var = ty8Var.f;
                if (ty8Var.b == 0) {
                    ty8Var.c = true;
                    ja6Var.e(x96.ON_PAUSE);
                }
                if (ty8Var.a == 0 && ty8Var.c) {
                    ja6Var.e(x96.ON_STOP);
                    ty8Var.d = true;
                    break;
                }
                break;
        }
    }
}
