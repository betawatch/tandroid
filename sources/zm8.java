// default package

import android.graphics.RectF;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.b0;
import org.telegram.ui.z;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zm8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = ((gm8) obj).b;
                Runnable runnable = photoViewer.o4;
                if (runnable != null) {
                    runnable.run();
                    photoViewer.o4 = null;
                    break;
                }
                break;
            case 1:
                ((hn8) obj).y.e(true);
                break;
            case 2:
                ((ln8) obj).d = true;
                break;
            case 3:
                z zVar = (z) obj;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) zVar.a.O0.getLayoutParams();
                ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                int E = vu8.E(34.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer2 = zVar.a;
                int i = E + (!photoViewer2.s ? bm.m : 0);
                if (i != layoutParams.topMargin) {
                    layoutParams.topMargin = i;
                    photoViewer2.O0.setLayoutParams(layoutParams);
                }
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) zVar.a.P0.getLayoutParams();
                int E2 = vu8.E(40.0f, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), 2);
                PhotoViewer photoViewer3 = zVar.a;
                int i2 = E2 + (photoViewer3.s ? 0 : bm.m);
                if (layoutParams2.topMargin != i2) {
                    layoutParams2.topMargin = i2;
                    photoViewer3.P0.setLayoutParams(layoutParams2);
                    break;
                }
                break;
            case 4:
                ((xn8) obj).h = null;
                break;
            case 5:
                xn8 xn8Var = (xn8) ((xq4) obj).c;
                xn8Var.d.p0(xn8Var.e, false);
                break;
            case 6:
                ym8 ym8Var = (ym8) obj;
                if (ym8Var.y) {
                    ym8Var.h("pollPosition();");
                }
                if (ym8Var.H) {
                    bm.h3(ym8Var.M, 500L);
                    break;
                }
                break;
            case 7:
                xe3 xe3Var = (xe3) obj;
                ArrayList arrayList = (ArrayList) xe3Var.c;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    zo8 zo8Var = (zo8) arrayList.get(i3);
                    tp4 tp4Var = zo8Var.e;
                    if (tp4Var != null && zo8Var.c == 1 && tp4Var.h && !tp4Var.N) {
                        if ((!tp4Var.d && tp4Var.b.C() && Settings.canDrawOverlays(tp4Var.c)) != tp4Var.g) {
                            tp4Var.m();
                            tp4Var.a();
                        }
                    }
                }
                xe3Var.d();
                break;
            case 8:
                ((wo8) obj).g0();
                break;
            case 9:
                zo8 zo8Var2 = (zo8) obj;
                if (zo8Var2.c == 1) {
                    zo8Var2.a.k0();
                    break;
                }
                break;
            case 10:
                ((kq8) obj).m--;
                break;
            case 11:
                ((cr8) obj).f();
                break;
            case 12:
                bm.I3(((kr8) obj).a);
                break;
            case 13:
                ((lv8) ((iv8) obj).c).z0();
                break;
            case 14:
                PremiumPreviewFragment premiumPreviewFragment = ((b0) obj).c;
                premiumPreviewFragment.showDialog(new uk5(premiumPreviewFragment.getParentActivity(), premiumPreviewFragment.getResourceProvider(), (y0) null));
                break;
            case 15:
                tw8 tw8Var = (tw8) obj;
                int size = 1073741823 - (1073741823 % tw8Var.f3.size());
                cc6 cc6Var = tw8Var.g3;
                tw8Var.t3 = size;
                cc6Var.g1(size, (tw8Var.getMeasuredHeight() - tw8Var.getChildAt(0).getMeasuredHeight()) >> 1);
                tw8Var.H1(null, false);
                break;
            case 16:
                ((nnb) obj).r();
                break;
            case 17:
                dz8 dz8Var = (dz8) obj;
                oa6 oa6Var = dz8Var.f;
                if (dz8Var.b == 0) {
                    dz8Var.c = true;
                    oa6Var.e(ca6.ON_PAUSE);
                }
                if (dz8Var.a == 0 && dz8Var.c) {
                    oa6Var.e(ca6.ON_STOP);
                    dz8Var.d = true;
                    break;
                }
                break;
            case 18:
                RectF rectF = ProfileActivity.g7;
                ((pz8) obj).a(0);
                break;
            case 19:
                o09 o09Var = (o09) obj;
                o09Var.Z0(o09Var.getTabProgress());
                break;
            case 20:
                r09 r09Var = (r09) obj;
                r09Var.G.getNotificationCenter().j(r09Var.F);
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) ((k9a) obj).c;
                if (profileActivity.u5 != 1.0f) {
                    a19 a19Var = profileActivity.o0;
                    while (a19Var.E0.k(r2) != a19Var.getRealCount() - 1) {
                        r2++;
                    }
                    a19Var.x(r2, true);
                    break;
                }
                break;
            case 22:
                ProfileActivity profileActivity2 = ((t19) obj).b;
                RectF rectF2 = ProfileActivity.g7;
                profileActivity2.getMessagesController().u5(profileActivity2.e1, 0, true, new xq2(profileActivity2, true, b2));
                break;
            case 23:
                ((q29) obj).c();
                break;
            case 24:
                ((g39) obj).a();
                break;
            case 25:
                d39 d39Var = (d39) obj;
                d39Var.f.add(d39Var.c);
                d39Var.a();
                break;
            case 26:
                Runnable[] runnableArr = (Runnable[]) obj;
                runnableArr[0].run();
                runnableArr[0] = null;
                break;
            case 27:
                ((c69) obj).invalidate();
                break;
            case 28:
                d69 d69Var = (d69) obj;
                if (d69Var.getParent() instanceof bi9) {
                    ((bi9) d69Var.getParent()).getOnItemClickListener().e(RecyclerView.U(d69Var), d69Var);
                    break;
                } else {
                    d69Var.callOnClick();
                    break;
                }
            default:
                ((nhb) obj).f();
                break;
        }
    }
}
