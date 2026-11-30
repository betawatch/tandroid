// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v6b extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v6b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        v89 v89Var;
        hwc hwcVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                if (i == 0) {
                    ((ftb) obj).t0 = false;
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    gl.u1(((mvb) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    gl.u1(((rzb) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    gl.u1(((jec) obj).U1.getEditText());
                    break;
                }
                break;
            case 7:
                oec oecVar = (oec) obj;
                ry9 ry9Var = oecVar.n1;
                if (i == 0 && oecVar.A1) {
                    if (gl.M(13.0f) + oecVar.x1 + oecVar.t0 < (gl.m << 1) && ry9Var.canScrollVertically(1) && (v89Var = (v89) ry9Var.L(0)) != null) {
                        View view = v89Var.a;
                        if (view.getTop() > 0) {
                            ry9Var.z0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 8:
                if (i == 1) {
                    gl.u1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 10:
                if (i == 1 && (hwcVar = ((otc) obj).j0) != null) {
                    hwcVar.a();
                    break;
                }
                break;
            case 13:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    gl.u1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.g0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d0, code lost:
    
        if (r4.z() != false) goto L59;
     */
    @Override // da9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vna vnaVar;
        ktc ktcVar;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((i7b) obj).V0();
                break;
            case 1:
                ikb ikbVar = (ikb) obj;
                fm0 fm0Var = ikbVar.Y;
                if (!ikbVar.c.canScrollVertically(-1)) {
                    vnaVar = ((e) ikbVar).simpleActionBar;
                    break;
                }
                z = true;
                fm0Var.a(z, true);
                break;
            case 2:
                ftb ftbVar = (ftb) obj;
                ftbVar.w0.k1();
                ftbVar.t0 = true;
                break;
            case 5:
                f2c f2cVar = (f2c) obj;
                if (f2cVar.p0 && f2cVar.b0.M0() + 5 >= f2cVar.n0) {
                    f2cVar.M(f2cVar.e0);
                }
                k2c k2cVar = f2cVar.w0;
                if (k2cVar.t0) {
                    if (i != 0 || i2 != 0) {
                        gl.u1(k2cVar.q0.getSearchField());
                        break;
                    }
                }
                break;
            case 7:
                ((oec) obj).M0();
                break;
            case 9:
                ((llc) obj).invalidate();
                break;
            case 10:
                otc otcVar = (otc) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (ktcVar = otcVar.t0) != null && ktcVar.f) {
                    ktcVar.d = true;
                }
                otcVar.W0();
                break;
            case 11:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 12:
                hxc hxcVar = (hxc) obj;
                if (hxcVar.a.J1) {
                    gl.u1(hxcVar.O);
                    break;
                }
                break;
            case 13:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.G.getAdapter() == wallpapersListActivity.I) {
                    int K0 = wallpapersListActivity.J.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.J.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.J.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            yyc yycVar = wallpapersListActivity.I;
                            if (!yycVar.f && yycVar.s == 0) {
                                yycVar.F(yycVar.h, yycVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
