// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class x5b extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x5b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        eb9 eb9Var;
        yyc yycVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 0) {
                    ((uvb) obj).t0 = false;
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    gl.u1(((ayb) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    gl.u1(((h2c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    gl.u1(((ygc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 8:
                dhc dhcVar = (dhc) obj;
                c1a c1aVar = dhcVar.j1;
                if (i == 0 && dhcVar.w1) {
                    if (gl.M(13.0f) + dhcVar.t1 + dhcVar.r0 < (gl.m << 1) && c1aVar.canScrollVertically(1) && (eb9Var = (eb9) c1aVar.L(0)) != null) {
                        View view = eb9Var.a;
                        if (view.getTop() > 0) {
                            c1aVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                if (i == 1) {
                    gl.u1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 11:
                if (i == 1 && (yycVar = ((dwc) obj).o0) != null) {
                    yycVar.a();
                    break;
                }
                break;
            case 14:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    gl.u1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r4.N() != false) goto L59;
     */
    @Override // pc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lqa lqaVar;
        zvc zvcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                w6b w6bVar = (w6b) obj;
                if (w6bVar.v0.size() != w6bVar.w0.size() && !w6bVar.A0 && w6bVar.U.M0() > w6bVar.X.d0 - 20) {
                    w6bVar.k0();
                    break;
                }
                break;
            case 1:
                ((u9b) obj).P0();
                break;
            case 2:
                wmb wmbVar = (wmb) obj;
                qm0 qm0Var = wmbVar.Y;
                if (!wmbVar.c.canScrollVertically(-1)) {
                    lqaVar = ((e) wmbVar).simpleActionBar;
                    break;
                }
                z = true;
                qm0Var.a(z, true);
                break;
            case 3:
                uvb uvbVar = (uvb) obj;
                uvbVar.w0.l1();
                uvbVar.t0 = true;
                break;
            case 6:
                u4c u4cVar = (u4c) obj;
                if (u4cVar.p0 && u4cVar.b0.M0() + 5 >= u4cVar.n0) {
                    u4cVar.L(u4cVar.e0);
                }
                y4c y4cVar = u4cVar.w0;
                if (y4cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        gl.u1(y4cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 8:
                ((dhc) obj).G0();
                break;
            case 10:
                ((aoc) obj).invalidate();
                break;
            case 11:
                dwc dwcVar = (dwc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (zvcVar = dwcVar.y0) != null && zvcVar.f) {
                    zvcVar.d = true;
                }
                dwcVar.b1();
                break;
            case 12:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 13:
                xzc xzcVar = (xzc) obj;
                if (xzcVar.a.J1) {
                    gl.u1(xzcVar.O);
                    break;
                }
                break;
            case 14:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.G.getAdapter() == wallpapersListActivity.I) {
                    int K0 = wallpapersListActivity.J.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.J.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.J.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            t1d t1dVar = wallpapersListActivity.I;
                            if (!t1dVar.f && t1dVar.s == 0) {
                                t1dVar.F(t1dVar.h, t1dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
