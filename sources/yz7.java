// default package

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;

    public /* synthetic */ yz7(y08 y08Var, byte b) {
        this.a = b;
        this.b = y08Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.view.View, android.view.ViewGroup, t08] */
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
        lw6 lw6Var;
        boolean z;
        z08 ad;
        byte b = this.a;
        boolean z2 = false;
        boolean z3 = true;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.E0();
                break;
            case 1:
                y08Var.V = null;
                y08Var.y1(2, true);
                break;
            case 2:
                LaunchActivity launchActivity = LaunchActivity.N1;
                u8f u8fVar = launchActivity != null ? launchActivity.j1 : null;
                if ((u8fVar == null || u8fVar.c <= 0) && y08Var.S != (i = y08Var.T)) {
                    y08Var.S = i;
                    y08Var.h2(false);
                    break;
                }
                break;
            case 3:
                y08Var.m2();
                y08Var.d2(1);
                y08Var.j2(1, true);
                y08Var.J1(1);
                y08Var.H1(1);
                break;
            case 4:
                y08Var.a2();
                break;
            case 5:
                y08Var.r1();
                break;
            case 6:
                y08Var.getClass();
                y08Var.showDialog(new w19((e) y08Var, 3, true));
                break;
            case 7:
                y08Var.O0();
                break;
            case 8:
                u08[] u08VarArr = y08Var.b;
                if (y08Var.C0) {
                    y08Var.C0 = false;
                    y08Var.g2(u08VarArr[0]);
                    y08Var.g2(u08VarArr[1]);
                    break;
                }
                break;
            case 9:
                y08Var.t1();
                break;
            case 10:
                y08Var.t0(false);
                break;
            case 11:
                if (y08Var.w0) {
                    y08Var.w0 = false;
                    y08Var.v0 = false;
                    y08Var.g2(y08Var.b[0]);
                    break;
                }
                break;
            case 12:
                xi4 xi4Var = y08Var.e0;
                u08[] u08VarArr2 = y08Var.b;
                mi4[] mi4VarArr = y08Var.c0;
                if (y08Var.getParentLayout() != null) {
                    lw6Var = null;
                    for (e eVar : y08Var.getParentLayout().getFragmentStack()) {
                        if (eVar instanceof lw6) {
                            lw6Var = (lw6) eVar;
                        }
                    }
                } else {
                    lw6Var = null;
                }
                boolean z4 = lw6Var != null && lw6Var.k0() == y08Var;
                boolean z5 = ni4.e(lw6Var) && !ni4.b(y08Var);
                boolean z6 = z4 && z5;
                xi4Var.c(z5, z6, PhotoViewer.D0() && PhotoViewer.s0().W0(), ni4.l(y08Var));
                if (!z4 && y08Var.g0) {
                    xi4Var.b();
                }
                if (z4 && !y08Var.g0) {
                    for (a18 a18Var : y08Var.y0) {
                        if (a18Var != null) {
                            a18Var.h = false;
                        }
                    }
                }
                y08Var.g0 = z4;
                int i2 = 0;
                boolean z7 = false;
                while (i2 < mi4VarArr.length) {
                    boolean z8 = (z5 && ni4.d(u08VarArr2[i2].h)) ? z3 : z2;
                    z7 |= z8;
                    if (z8) {
                        a18 o0 = y08Var.o0(i2);
                        ?? r12 = u08VarArr2[i2].h;
                        if (o0 != null && r12 != 0) {
                            int paddingTop = r12.getPaddingTop();
                            int height = r12.getHeight() - r12.getPaddingBottom();
                            boolean z9 = z2;
                            z = z9;
                            for (?? r15 = z9; r15 < r12.getChildCount(); r15++) {
                                View childAt = r12.getChildAt(r15);
                                if ((childAt instanceof zg4) && childAt.getHeight() > 0) {
                                    zg4 zg4Var = (zg4) childAt;
                                    boolean z10 = z3;
                                    if (!zg4Var.S && ((Math.min(height, childAt.getBottom()) - Math.max(paddingTop, childAt.getTop())) << 1) >= childAt.getHeight() && (ad = zg4Var.getAd()) != null && !ad.k) {
                                        ad.k = z10;
                                        ocd ocdVar = new ocd();
                                        ocdVar.random_id = ad.b.random_id;
                                        ConnectionsManager.getInstance(o0.a).sendRequest(ocdVar, null);
                                    }
                                }
                                z3 = true;
                            }
                            if (i2 != 0) {
                                boolean z11 = y08Var.j0;
                                if (z8) {
                                    if (!z11) {
                                        y08Var.j0 = true;
                                        y08Var.G1();
                                    }
                                    if (y08.X0(u08VarArr2[z])) {
                                        y08Var.i0 = System.currentTimeMillis();
                                    }
                                } else if (z11) {
                                    y08Var.j0 = z;
                                    y08Var.R1();
                                }
                            }
                            y08Var.l2(i2);
                            mi4VarArr[i2].a.b(z8);
                            mi4VarArr[i2].a.c();
                            i2++;
                            z2 = false;
                            z3 = true;
                        }
                    }
                    z = z2;
                    if (i2 != 0) {
                    }
                    y08Var.l2(i2);
                    mi4VarArr[i2].a.b(z8);
                    mi4VarArr[i2].a.c();
                    i2++;
                    z2 = false;
                    z3 = true;
                }
                an.i3(y08Var.d0, (z7 || z6) ? 100L : 400L);
                break;
            case 13:
                y08Var.getClass();
                y08Var.presentFragment(new w18(new bl3((Object) y08Var, (byte) 23)));
                break;
            case 14:
                y08Var.s0(true);
                break;
            case 15:
                y08Var.s0(false);
                break;
            case 16:
                u08[] u08VarArr3 = y08Var.b;
                if (y08Var.n0 != 0) {
                    y08Var.n0 = (byte) 0;
                    y08Var.g2(u08VarArr3[1]);
                    HashSet hashSet = y08Var.s0;
                    if (hashSet != null) {
                        if (hashSet.equals(y08Var.c2())) {
                            y08Var.s0 = null;
                            break;
                        } else {
                            t08 t08Var = u08VarArr3[1].h;
                            if (t08Var == null) {
                                y08Var.s0 = null;
                                break;
                            } else {
                                t08Var.animate().cancel();
                                t08Var.animate().alpha(0.0f).setDuration(160L).setInterpolator(d93.g).withEndAction(new vq7(y08Var, t08Var, (byte) 24)).start();
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                y08Var.L.setVisibility(8);
                break;
        }
    }
}
