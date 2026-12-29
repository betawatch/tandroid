// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu7 b;

    public /* synthetic */ xt7(xu7 xu7Var, byte b) {
        this.a = b;
        this.b = xu7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, su7] */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        yq6 yq6Var;
        tu7[] tu7VarArr;
        boolean z;
        tu7[] tu7VarArr2;
        yu7 ad;
        byte b = this.a;
        byte b2 = 2;
        boolean z2 = false;
        boolean z3 = true;
        xu7 xu7Var = this.b;
        switch (b) {
            case 0:
                xu7Var.E0();
                break;
            case 1:
                xu7Var.V = null;
                xu7Var.y1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.N1;
                y2g y2gVar = launchActivity != null ? launchActivity.j1 : null;
                if ((y2gVar == null || y2gVar.c <= 0) && xu7Var.S != (i = xu7Var.T)) {
                    xu7Var.S = i;
                    xu7Var.h2(false);
                    break;
                }
                break;
            case 3:
                xu7Var.m2();
                xu7Var.d2(1);
                xu7Var.j2(1, true);
                xu7Var.J1(1);
                xu7Var.H1(1);
                break;
            case 4:
                xu7Var.a2();
                break;
            case 5:
                xu7Var.r1();
                break;
            case 6:
                xu7Var.getClass();
                xu7Var.showDialog(new dv8((e) xu7Var, 3, true));
                break;
            case 7:
                xu7Var.O0();
                break;
            case 8:
                tu7[] tu7VarArr3 = xu7Var.b;
                if (xu7Var.C0) {
                    xu7Var.C0 = false;
                    xu7Var.g2(tu7VarArr3[0]);
                    xu7Var.g2(tu7VarArr3[1]);
                    break;
                }
                break;
            case 9:
                xu7Var.t1();
                break;
            case 10:
                xu7Var.t0(false);
                break;
            case 11:
                if (xu7Var.w0) {
                    xu7Var.w0 = false;
                    xu7Var.v0 = false;
                    xu7Var.g2(xu7Var.b[0]);
                    break;
                }
                break;
            case 12:
                ff4 ff4Var = xu7Var.e0;
                tu7[] tu7VarArr4 = xu7Var.b;
                ue4[] ue4VarArr = xu7Var.c0;
                if (xu7Var.getParentLayout() != null) {
                    yq6Var = null;
                    for (e eVar : xu7Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof yq6) {
                            yq6Var = (yq6) eVar;
                        }
                    }
                } else {
                    yq6Var = null;
                }
                boolean z4 = yq6Var != null && yq6Var.k0() == xu7Var;
                boolean z5 = ve4.e(yq6Var) && !ve4.b(xu7Var);
                boolean z6 = z4 && z5;
                ff4Var.c(z5, z6, PhotoViewer.D0() && PhotoViewer.s0().W0(), ve4.l(xu7Var));
                if (!z4 && xu7Var.g0) {
                    ff4Var.b();
                }
                if (z4 && !xu7Var.g0) {
                    for (zu7 zu7Var : xu7Var.y0) {
                        if (zu7Var != null) {
                            zu7Var.h = false;
                        }
                    }
                }
                xu7Var.g0 = z4;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < ue4VarArr.length) {
                    boolean z8 = (z5 && ve4.d(tu7VarArr4[i2].h)) ? z3 : z2;
                    z7 |= z8;
                    if (z8) {
                        zu7 o0 = xu7Var.o0(i2);
                        ?? r12 = tu7VarArr4[i2].h;
                        if (o0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            boolean z9 = z2;
                            z = z9;
                            for (?? r15 = z9; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof hd4) && childAt.getHeight() > 0) {
                                    hd4 hd4Var = (hd4) childAt;
                                    boolean z10 = z3;
                                    if (!hd4Var.S) {
                                        tu7VarArr2 = tu7VarArr4;
                                        if (((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = hd4Var.getAd()) != null && !ad.k) {
                                            ad.k = z10;
                                            j7e j7eVar = new j7e();
                                            j7eVar.random_id = ad.b.random_id;
                                            ConnectionsManager.getInstance(o0.a).sendRequest(j7eVar, null);
                                        }
                                        z3 = true;
                                        tu7VarArr4 = tu7VarArr2;
                                    }
                                }
                                tu7VarArr2 = tu7VarArr4;
                                z3 = true;
                                tu7VarArr4 = tu7VarArr2;
                            }
                            tu7VarArr = tu7VarArr4;
                            if (i2 != 0) {
                                boolean z11 = xu7Var.j0;
                                if (z8) {
                                    if (!z11) {
                                        xu7Var.j0 = true;
                                        xu7Var.G1();
                                    }
                                    if (xu7.X0(tu7VarArr[z])) {
                                        xu7Var.i0 = System.currentTimeMillis();
                                    }
                                } else if (z11) {
                                    xu7Var.j0 = z;
                                    xu7Var.R1();
                                }
                            }
                            xu7Var.l2(i2);
                            ue4VarArr[i2].a.b(z8);
                            ue4VarArr[i2].a.c();
                            i2++;
                            tu7VarArr4 = tu7VarArr;
                            z2 = false;
                            z3 = true;
                        }
                    }
                    tu7VarArr = tu7VarArr4;
                    z = z2;
                    if (i2 != 0) {
                    }
                    xu7Var.l2(i2);
                    ue4VarArr[i2].a.b(z8);
                    ue4VarArr[i2].a.c();
                    i2++;
                    tu7VarArr4 = tu7VarArr;
                    z2 = false;
                    z3 = true;
                }
                nm.i3(xu7Var.d0, (z7 || z6) ? 100L : 400L);
                break;
            case 13:
                xu7Var.getClass();
                xu7Var.presentFragment(new yv7(new v87(xu7Var, b2)));
                break;
            case 14:
                xu7Var.s0(true);
                break;
            case 15:
                xu7Var.s0(false);
                break;
            case 16:
                tu7[] tu7VarArr5 = xu7Var.b;
                if (xu7Var.n0 != 0) {
                    xu7Var.n0 = (byte) 0;
                    xu7Var.g2(tu7VarArr5[1]);
                    HashSet hashSet = xu7Var.s0;
                    if (hashSet != null) {
                        if (hashSet.equals(xu7Var.c2())) {
                            xu7Var.s0 = null;
                            break;
                        } else {
                            su7 su7Var = tu7VarArr5[1].h;
                            if (su7Var == null) {
                                xu7Var.s0 = null;
                                break;
                            } else {
                                su7Var.animate().cancel();
                                su7Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(i63.g).withEndAction(new fk7(xu7Var, su7Var, (byte) 26)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                xu7Var.L.setVisibility(8);
                break;
        }
    }
}
