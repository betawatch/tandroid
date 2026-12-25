// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UsersSelectActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wbb extends lo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        en9 en9Var;
        ufd ufdVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                if (i == 0) {
                    ((y9c) obj).w0 = false;
                    break;
                }
                break;
            case 7:
                if (i == 1) {
                    cn.x1(((lcc) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                if (i == 1) {
                    cn.x1(((qgc) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 11:
                if (i == 1) {
                    cn.x1(((svc) obj).T1.getEditText());
                    break;
                }
                break;
            case 12:
                ewc ewcVar = (ewc) obj;
                if (i != 1) {
                    if (i == 0) {
                        if (!ewcVar.V1) {
                            un9 un9Var = ewcVar.m1;
                            vo9 N = un9Var.N(0);
                            vo9 N2 = un9Var.N(1);
                            if (N != null && N2 != null && !ewcVar.L) {
                                int top = N.a.getTop() - un9Var.getPaddingTop();
                                int top2 = (N2.a.getTop() + ((int) un9Var.getY())) - cn.m;
                                if (top < 0 && top2 > 0) {
                                    if (top2 <= (-top)) {
                                        top = top2;
                                    }
                                    if (un9Var.canScrollVertically(top)) {
                                        ewcVar.V1 = true;
                                        un9Var.C0(0, top, k93.h);
                                        break;
                                    }
                                }
                            }
                        } else {
                            ewcVar.V1 = false;
                            break;
                        }
                    }
                } else {
                    ewcVar.V1 = false;
                    break;
                }
                break;
            case 13:
                jwc jwcVar = (jwc) obj;
                bda bdaVar = jwcVar.m1;
                if (i == 0 && jwcVar.z1) {
                    if (cn.M(13.0f) + jwcVar.w1 + jwcVar.u0 < (cn.m << 1) && bdaVar.canScrollVertically(1) && (en9Var = (en9) bdaVar.N(0)) != null) {
                        View view = en9Var.a;
                        if (view.getTop() > 0) {
                            bdaVar.C0(0, view.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 14:
                if (i == 1) {
                    cn.x1(((UsersSelectActivity) obj).c);
                    break;
                }
                break;
            case 16:
                if (i == 1 && (ufdVar = ((ycd) obj).r0) != null) {
                    ufdVar.a();
                    break;
                }
                break;
            case 19:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (i == 1) {
                    cn.x1(wallpapersListActivity.getParentActivity().getCurrentFocus());
                }
                wallpapersListActivity.j0 = i != 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0144, code lost:
    
        if (r4.N() != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00dc, code lost:
    
        if (r4.N() != false) goto L63;
     */
    @Override // lo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        v3b v3bVar;
        v3b v3bVar2;
        tcd tcdVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ndb) obj).S1.c();
                break;
            case 1:
                eib eibVar = (eib) obj;
                ep0 ep0Var = eibVar.b0;
                if (!eibVar.c.canScrollVertically(-1)) {
                    v3bVar = ((e) eibVar).simpleActionBar;
                    break;
                }
                z = true;
                ep0Var.a(z, true);
                break;
            case 2:
                bib bibVar = (bib) obj;
                ptc ptcVar = bibVar.a;
                if (ptcVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < ptcVar.getChildCount(); i3++) {
                        if (!(ptcVar.getChildAt(i3) instanceof nt4)) {
                        }
                    }
                    break;
                }
                bibVar.h.run();
                break;
            case 3:
                mkb mkbVar = (mkb) obj;
                if (mkbVar.y0.size() != mkbVar.z0.size() && !mkbVar.D0 && mkbVar.X.M0() > mkbVar.a0.g0 - 20) {
                    mkbVar.r0();
                    break;
                }
                break;
            case 4:
                ((jnb) obj).Q0();
                break;
            case 5:
                x0c x0cVar = (x0c) obj;
                ep0 ep0Var2 = x0cVar.b0;
                if (!x0cVar.c.canScrollVertically(-1)) {
                    v3bVar2 = ((e) x0cVar).simpleActionBar;
                    break;
                }
                z2 = true;
                ep0Var2.a(z2, true);
                break;
            case 6:
                y9c y9cVar = (y9c) obj;
                y9cVar.z0.n1();
                y9cVar.w0 = true;
                break;
            case 9:
                cjc cjcVar = (cjc) obj;
                if (cjcVar.s0 && cjcVar.e0.M0() + 5 >= cjcVar.q0) {
                    cjcVar.L(cjcVar.h0);
                }
                gjc gjcVar = cjcVar.z0;
                if (gjcVar.w0) {
                    if (i != 0 || i2 != 0) {
                        cn.x1(gjcVar.t0.getSearchField());
                        break;
                    }
                }
                break;
            case 10:
                ((vtc) obj).U0();
                break;
            case 12:
                ((ewc) obj).U0();
                break;
            case 13:
                ((jwc) obj).H0();
                break;
            case 15:
                ((n4d) obj).invalidate();
                break;
            case 16:
                ycd ycdVar = (ycd) obj;
                if (i2 != 0 && recyclerView.getScrollState() == 1 && (tcdVar = ycdVar.B0) != null && tcdVar.f) {
                    tcdVar.d = true;
                }
                ycdVar.m1();
                break;
            case 17:
                int[] iArr = (int[]) obj;
                iArr[0] = iArr[0] + i2;
                break;
            case 18:
                tgd tgdVar = (tgd) obj;
                if (tgdVar.a.M1) {
                    cn.x1(tgdVar.R);
                    break;
                }
                break;
            case 19:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                if (wallpapersListActivity.J.getAdapter() == wallpapersListActivity.L) {
                    int K0 = wallpapersListActivity.M.K0();
                    int abs = K0 != -1 ? Math.abs(wallpapersListActivity.M.M0() - K0) + 1 : 0;
                    if (abs > 0) {
                        int A = wallpapersListActivity.M.A();
                        if (abs != 0 && K0 + abs > A - 2) {
                            tid tidVar = wallpapersListActivity.L;
                            if (!tidVar.f && tidVar.s == 0) {
                                tidVar.F(tidVar.h, tidVar.r, true);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
