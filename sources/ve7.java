// default package

import android.app.Activity;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.view.View;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Serializable c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ ve7(h64 h64Var, boolean z, String str, boolean z2, p3c p3cVar, k3c k3cVar, byte[] bArr, byte[] bArr2, hi4 hi4Var) {
        this.e = h64Var;
        this.b = z;
        this.c = str;
        this.d = z2;
        this.f = p3cVar;
        this.h = k3cVar;
        this.n = bArr;
        this.r = bArr2;
        this.s = hi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hi4 hi4Var;
        hi4 hi4Var2;
        String str;
        pmc pmcVar;
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.e;
                e eVar = (e) this.f;
                d21 d21Var = (d21) this.h;
                boolean[] zArr = (boolean[]) this.n;
                qzc qzcVar = (qzc) this.r;
                String str2 = (String) this.c;
                boolean z = this.b;
                boolean z2 = this.d;
                oqb[] oqbVarArr = (oqb[]) this.s;
                if (eVar == null) {
                    eVar = LaunchActivity.T();
                }
                if (eVar != null) {
                    if (d21Var != null) {
                        d21Var.b();
                    }
                    if (!zArr[0]) {
                        String I1 = gj7Var.I1(qzcVar.restriction_reason);
                        if (!TextUtils.isEmpty(I1)) {
                            gj7.m5(I1, eVar);
                            break;
                        } else if (!qzcVar.bot_has_main_app) {
                            oqb oqbVar = oqbVarArr[0];
                            if (oqbVar != null && (oqbVar.menu_button instanceof krb)) {
                                if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                    eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                                }
                                krb krbVar = (krb) oqbVarArr[0].menu_button;
                                nm.x1(eVar.getFragmentView());
                                int i = gj7Var.currentAccount;
                                long j = qzcVar.id;
                                zwf b = zwf.b(i, j, j, krbVar.text, krbVar.url, 2, 0, 0L, null, false, str2, qzcVar, 0, z, z2);
                                LaunchActivity launchActivity = LaunchActivity.N1;
                                if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().m(b) == null) {
                                    ny0 ny0Var = new ny0(eVar.getContext(), eVar.getResourceProvider());
                                    ny0Var.B(false);
                                    ny0Var.F0 = true;
                                    ny0Var.p0 = eVar.getParentActivity();
                                    ny0Var.x(eVar, b);
                                    ny0Var.show();
                                    break;
                                }
                            } else {
                                eVar.presentFragment(yv1.ra(qzcVar.id));
                                break;
                            }
                        } else {
                            long j2 = qzcVar.id;
                            if (eVar instanceof yv1) {
                                j2 = ((yv1) eVar).a();
                            } else if (eVar instanceof ProfileActivity) {
                                j2 = ((ProfileActivity) eVar).a();
                            }
                            if (eVar.getParentLayout() instanceof ActionBarLayout) {
                                eVar = ((ActionBarLayout) eVar.getParentLayout()).getSheetFragment();
                            }
                            nm.x1(eVar.getFragmentView());
                            zwf b2 = zwf.b(gj7Var.currentAccount, j2, qzcVar.id, null, null, 4, 0, 0L, null, false, str2, qzcVar, 0, z, z2);
                            LaunchActivity launchActivity2 = LaunchActivity.N1;
                            if (launchActivity2 == null || launchActivity2.P() == null || LaunchActivity.N1.P().m(b2) == null) {
                                ny0 ny0Var2 = new ny0(eVar.getContext(), eVar.getResourceProvider());
                                ny0Var2.B(true);
                                ny0Var2.F0 = false;
                                ny0Var2.p0 = eVar.getParentActivity();
                                ny0Var2.x(eVar, b2);
                                ny0Var2.show();
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                h64 h64Var = (h64) this.e;
                boolean z3 = this.b;
                String str3 = (String) this.c;
                boolean z4 = this.d;
                p3c p3cVar = (p3c) this.f;
                k3c k3cVar = (k3c) this.h;
                byte[] bArr = (byte[]) this.n;
                byte[] bArr2 = (byte[]) this.r;
                hi4 hi4Var3 = (hi4) this.s;
                og4 og4Var = (og4) h64Var.e;
                if (z3) {
                    og4Var.n.remove(str3);
                } else {
                    og4Var.h.remove(str3);
                }
                og4 og4Var2 = (og4) h64Var.e;
                if (z4) {
                    int i2 = og4Var2.s - 1;
                    og4Var2.s = i2;
                    if (i2 < 1 && (hi4Var2 = (hi4) og4Var2.f.poll()) != null) {
                        ((og4) h64Var.e).s++;
                        hi4Var2.c();
                    }
                } else {
                    int i3 = og4Var2.r - 1;
                    og4Var2.r = i3;
                    if (i3 < 1 && (hi4Var = (hi4) og4Var2.e.poll()) != null) {
                        ((og4) h64Var.e).r++;
                        hi4Var.c();
                    }
                }
                ne neVar = ((og4) h64Var.e).I;
                if (neVar != null) {
                    Utilities.d.b(new tt0(neVar, neVar.b, str3, p3cVar, k3cVar, bArr, bArr2, hi4Var3.t));
                    break;
                }
                break;
            case 2:
                gu7 gu7Var = (gu7) this.e;
                boolean z5 = this.b;
                boolean z6 = this.d;
                jg7 jg7Var = (jg7) this.f;
                String str4 = (String) this.c;
                xa7 xa7Var = (xa7) this.h;
                CharacterStyle characterStyle = (CharacterStyle) this.n;
                kd6 kd6Var = (kd6) this.r;
                ArrayList arrayList = (ArrayList) this.s;
                if (z5 && !z6) {
                    jg7Var.run();
                    e21.p(str4);
                    break;
                } else if (!gu7Var.c(xa7Var, characterStyle)) {
                    gu7Var.f(kd6Var, xa7Var, arrayList, characterStyle, true);
                    break;
                }
                break;
            default:
                u98 u98Var = (u98) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                p88 p88Var = (p88) this.h;
                boolean z7 = this.b;
                cnc cncVar = (cnc) this.n;
                cnc cncVar2 = (cnc) this.r;
                boolean z8 = this.d;
                ArrayList arrayList2 = (ArrayList) this.c;
                m88 m88Var = (m88) this.s;
                String str5 = null;
                if (tL_error == null) {
                    if (!z7) {
                        if (z8) {
                            u98Var.S1(cncVar2);
                        }
                        u98Var.S1(cncVar);
                    } else if (cncVar != null) {
                        u98Var.S1(cncVar);
                    } else {
                        u98Var.S1(cncVar2);
                    }
                    if (u98Var.b == 8) {
                        t98 t98Var = (t98) u98Var.u1.remove(cncVar2);
                        if (t98Var != null) {
                            u98Var.g0.removeView(t98Var);
                            View childAt = u98Var.g0.getChildAt(r1.getChildCount() - 6);
                            if (childAt instanceof t98) {
                                ((t98) childAt).setNeedDivider(false);
                            }
                        }
                        u98Var.c2();
                    } else {
                        if (cncVar == null || arrayList2 == null || arrayList2.size() <= 1) {
                            str = null;
                        } else {
                            int size = arrayList2.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    str = null;
                                } else {
                                    cnc cncVar3 = (cnc) arrayList2.get(i4);
                                    fnc t1 = u98Var.t1(cncVar3, false);
                                    if (t1 != null) {
                                        pmc pmcVar2 = t1.data;
                                        str = pmcVar2 != null ? u98.i1(pmcVar2.data, u98Var.j1(pmcVar2.secret, pmcVar2.data_hash), t1.data.data_hash) : null;
                                        cncVar = cncVar3;
                                    } else {
                                        i4++;
                                    }
                                }
                            }
                            if (cncVar == null) {
                                cncVar = (cnc) arrayList2.get(0);
                            }
                        }
                        if (z8) {
                            u98Var.W1(cncVar2, null, null, cncVar, str, z7, arrayList2 != null ? arrayList2.size() : 0);
                        } else {
                            String str6 = str;
                            cnc cncVar4 = cncVar;
                            fnc t12 = u98Var.t1(cncVar2, false);
                            if (t12 != null && (pmcVar = t12.data) != null) {
                                str5 = u98.i1(pmcVar.data, u98Var.j1(pmcVar.secret, pmcVar.data_hash), t12.data.data_hash);
                            }
                            u98Var.W1(cncVar2, null, str5, cncVar4, str6, z7, arrayList2 != null ? arrayList2.size() : 0);
                        }
                    }
                    if (m88Var != null) {
                        m88Var.run();
                        break;
                    }
                } else {
                    if (p88Var != null) {
                        String str7 = tL_error.text;
                        p88Var.b.I1();
                    }
                    u98Var.X1(ki6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ve7(gj7 gj7Var, e eVar, d21 d21Var, boolean[] zArr, qzc qzcVar, String str, boolean z, boolean z2, oqb[] oqbVarArr) {
        this.e = gj7Var;
        this.f = eVar;
        this.h = d21Var;
        this.n = zArr;
        this.r = qzcVar;
        this.c = str;
        this.b = z;
        this.d = z2;
        this.s = oqbVarArr;
    }

    public /* synthetic */ ve7(gu7 gu7Var, boolean z, boolean z2, jg7 jg7Var, Activity activity, String str, xa7 xa7Var, CharacterStyle characterStyle, kd6 kd6Var, ArrayList arrayList) {
        this.e = gu7Var;
        this.b = z;
        this.d = z2;
        this.f = jg7Var;
        this.c = str;
        this.h = xa7Var;
        this.n = characterStyle;
        this.r = kd6Var;
        this.s = arrayList;
    }

    public /* synthetic */ ve7(u98 u98Var, TLRPC.TL_error tL_error, p88 p88Var, boolean z, cnc cncVar, cnc cncVar2, boolean z2, ArrayList arrayList, m88 m88Var) {
        this.e = u98Var;
        this.f = tL_error;
        this.h = p88Var;
        this.b = z;
        this.n = cncVar;
        this.r = cncVar2;
        this.d = z2;
        this.c = arrayList;
        this.s = m88Var;
    }
}
