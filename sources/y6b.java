// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y6b extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        ie9 ie9Var;
        y1d y1dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                if (i == 0) {
                    ((zyb) obj).t0 = false;
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    am.w1(((e1c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    am.w1(((j5c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                if (i == 1) {
                    am.w1(((yjc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 10:
                ekc ekcVar = (ekc) obj;
                k3a k3aVar = ekcVar.j1;
                if (i == 0 && ekcVar.w1) {
                    if (am.M(13.0f) + ekcVar.t1 + ekcVar.r0 < (am.m << 1) && k3aVar.canScrollVertically(1) && (ie9Var = (ie9) k3aVar.L(0)) != null) {
                        View view = ie9Var.a;
                        if (view.getTop() > 0) {
                            k3aVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 11:
                if (i == 1) {
                    am.w1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 13:
                if (i == 1 && (y1dVar = ((hzc) obj).o0) != null) {
                    y1dVar.a();
                    break;
                }
                break;
            case 16:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    am.w1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r4.M() != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0138, code lost:
    
        if (r4.M() != false) goto L85;
     */
    @Override // pf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        qta qtaVar;
        qta qtaVar2;
        dzc dzcVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7b t7bVar = (t7b) obj;
                on0 on0Var = t7bVar.Y;
                if (!t7bVar.c.canScrollVertically(-1)) {
                    qtaVar = ((e) t7bVar).simpleActionBar;
                    break;
                }
                z = true;
                on0Var.a(z, true);
                break;
            case 1:
                q7b q7bVar = (q7b) obj;
                whc whcVar = q7bVar.a;
                if (whcVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < whcVar.getChildCount(); i3++) {
                        if (!(whcVar.getChildAt(i3) instanceof ao4)) {
                        }
                    }
                    break;
                }
                q7bVar.h.run();
                break;
            case 2:
                cab cabVar = (cab) obj;
                if (cabVar.v0.size() != cabVar.w0.size() && !cabVar.A0 && cabVar.U.M0() > cabVar.X.d0 - 20) {
                    cabVar.l0();
                    break;
                }
                break;
            case 3:
                ((adb) obj).P0();
                break;
            case 4:
                cqb cqbVar = (cqb) obj;
                on0 on0Var2 = cqbVar.Y;
                if (!cqbVar.c.canScrollVertically(-1)) {
                    qtaVar2 = ((e) cqbVar).simpleActionBar;
                    break;
                }
                z2 = true;
                on0Var2.a(z2, true);
                break;
            case 5:
                zyb zybVar = (zyb) obj;
                zybVar.w0.m1();
                zybVar.t0 = true;
                break;
            case 8:
                v7c v7cVar = (v7c) obj;
                if (v7cVar.p0 && v7cVar.b0.M0() + 5 >= v7cVar.n0) {
                    v7cVar.K(v7cVar.e0);
                }
                z7c z7cVar = v7cVar.w0;
                if (z7cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        am.w1(z7cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((ekc) obj).G0();
                break;
            case 12:
                ((brc) obj).invalidate();
                break;
            case 13:
                hzc hzcVar = (hzc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (dzcVar = hzcVar.y0) != null && dzcVar.f) {
                    dzcVar.d = true;
                }
                hzcVar.c1();
                break;
            case 14:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 15:
                x2d x2dVar = (x2d) obj;
                if (x2dVar.a.J1) {
                    am.w1(x2dVar.O);
                    break;
                }
                break;
            case 16:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.G.getAdapter() == wallpapersListActivity.I) {
                    int K0 = wallpapersListActivity.J.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.J.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.J.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            z4d z4dVar = wallpapersListActivity.I;
                            if (!z4dVar.f && z4dVar.s == 0) {
                                z4dVar.F(z4dVar.h, z4dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
