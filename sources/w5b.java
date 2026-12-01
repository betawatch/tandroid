// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w5b extends oc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w5b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        db9 db9Var;
        wyc wycVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 0) {
                    ((svb) obj).t0 = false;
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    gl.u1(((zxb) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    gl.u1(((f2c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    gl.u1(((vgc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 8:
                ahc ahcVar = (ahc) obj;
                b1a b1aVar = ahcVar.j1;
                if (i == 0 && ahcVar.w1) {
                    if (gl.M(13.0f) + ahcVar.t1 + ahcVar.r0 < (gl.m << 1) && b1aVar.canScrollVertically(1) && (db9Var = (db9) b1aVar.L(0)) != null) {
                        View view = db9Var.a;
                        if (view.getTop() > 0) {
                            b1aVar.A0(0, view.getTop(), null);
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
                if (i == 1 && (wycVar = ((cwc) obj).o0) != null) {
                    wycVar.a();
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
    @Override // oc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        kqa kqaVar;
        yvc yvcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                v6b v6bVar = (v6b) obj;
                if (v6bVar.v0.size() != v6bVar.w0.size() && !v6bVar.A0 && v6bVar.U.M0() > v6bVar.X.d0 - 20) {
                    v6bVar.j0();
                    break;
                }
                break;
            case 1:
                ((t9b) obj).P0();
                break;
            case 2:
                vmb vmbVar = (vmb) obj;
                qm0 qm0Var = vmbVar.Y;
                if (!vmbVar.c.canScrollVertically(-1)) {
                    kqaVar = ((e) vmbVar).simpleActionBar;
                    break;
                }
                z = true;
                qm0Var.a(z, true);
                break;
            case 3:
                svb svbVar = (svb) obj;
                svbVar.w0.l1();
                svbVar.t0 = true;
                break;
            case 6:
                s4c s4cVar = (s4c) obj;
                if (s4cVar.p0 && s4cVar.b0.M0() + 5 >= s4cVar.n0) {
                    s4cVar.L(s4cVar.e0);
                }
                w4c w4cVar = s4cVar.w0;
                if (w4cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        gl.u1(w4cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 8:
                ((ahc) obj).G0();
                break;
            case 10:
                ((wnc) obj).invalidate();
                break;
            case 11:
                cwc cwcVar = (cwc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (yvcVar = cwcVar.y0) != null && yvcVar.f) {
                    yvcVar.d = true;
                }
                cwcVar.a1();
                break;
            case 12:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 13:
                vzc vzcVar = (vzc) obj;
                if (vzcVar.a.J1) {
                    gl.u1(vzcVar.O);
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
                            s1d s1dVar = wallpapersListActivity.I;
                            if (!s1dVar.f && s1dVar.s == 0) {
                                s1dVar.F(s1dVar.h, s1dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
