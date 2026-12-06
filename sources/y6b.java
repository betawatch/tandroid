// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y6b extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        md9 md9Var;
        o1d o1dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                if (i == 0) {
                    ((jyb) obj).t0 = false;
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    ul.v1(((p0c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    ul.v1(((v4c) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                if (i == 1) {
                    ul.v1(((pjc) obj).Q1.getEditText());
                    break;
                }
                break;
            case 9:
                ujc ujcVar = (ujc) obj;
                j3a j3aVar = ujcVar.j1;
                if (i == 0 && ujcVar.w1) {
                    if (ul.M(13.0f) + ujcVar.t1 + ujcVar.r0 < (ul.m << 1) && j3aVar.canScrollVertically(1) && (md9Var = (md9) j3aVar.L(0)) != null) {
                        View view = md9Var.a;
                        if (view.getTop() > 0) {
                            j3aVar.A0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 10:
                if (i == 1) {
                    ul.v1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 12:
                if (i == 1 && (o1dVar = ((wyc) obj).o0) != null) {
                    o1dVar.a();
                    break;
                }
                break;
            case 15:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    ul.v1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r4.M() != false) goto L59;
     */
    @Override // ue9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ata ataVar;
        syc sycVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                z6b z6bVar = (z6b) obj;
                mhc mhcVar = z6bVar.a;
                if (mhcVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < mhcVar.getChildCount(); i3++) {
                        if (!(mhcVar.getChildAt(i3) instanceof wn4)) {
                        }
                    }
                    break;
                }
                z6bVar.h.run();
                break;
            case 1:
                l9b l9bVar = (l9b) obj;
                if (l9bVar.v0.size() != l9bVar.w0.size() && !l9bVar.A0 && l9bVar.U.M0() > l9bVar.X.d0 - 20) {
                    l9bVar.k0();
                    break;
                }
                break;
            case 2:
                ((icb) obj).P0();
                break;
            case 3:
                kpb kpbVar = (kpb) obj;
                in0 in0Var = kpbVar.Y;
                if (!kpbVar.c.canScrollVertically(-1)) {
                    ataVar = ((e) kpbVar).simpleActionBar;
                    break;
                }
                z = true;
                in0Var.a(z, true);
                break;
            case 4:
                jyb jybVar = (jyb) obj;
                jybVar.w0.m1();
                jybVar.t0 = true;
                break;
            case 7:
                h7c h7cVar = (h7c) obj;
                if (h7cVar.p0 && h7cVar.b0.M0() + 5 >= h7cVar.n0) {
                    h7cVar.L(h7cVar.e0);
                }
                l7c l7cVar = h7cVar.w0;
                if (l7cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        ul.v1(l7cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 9:
                ((ujc) obj).G0();
                break;
            case 11:
                ((sqc) obj).invalidate();
                break;
            case 12:
                wyc wycVar = (wyc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (sycVar = wycVar.y0) != null && sycVar.f) {
                    sycVar.d = true;
                }
                wycVar.b1();
                break;
            case 13:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 14:
                m2d m2dVar = (m2d) obj;
                if (m2dVar.a.J1) {
                    ul.v1(m2dVar.O);
                    break;
                }
                break;
            case 15:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.G.getAdapter() == wallpapersListActivity.I) {
                    int K0 = wallpapersListActivity.J.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.J.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.J.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            o4d o4dVar = wallpapersListActivity.I;
                            if (!o4dVar.f && o4dVar.s == 0) {
                                o4dVar.F(o4dVar.h, o4dVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
