// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x6(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fe7 fe7Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (t7Var.y() && z) {
                    if (!t7Var.U) {
                        t7Var.U = true;
                        t7Var.r();
                    }
                }
                s6 s6Var = t7Var.c;
                if (s6Var != null) {
                    s6Var.n(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    o7 o7Var = t7Var.Q;
                    if (o7Var != null) {
                        o7Var.k(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.V7;
                ow1 ow1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z && (fe7Var = chatActivityEnterView.M0) != null) {
                    fe7Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.n6 = !E1;
                    bm.r(ow1Var);
                    bm.h3(ow1Var, 500L);
                    break;
                }
                break;
            case 2:
                u22 u22Var = (u22) obj;
                e eVar = u22Var.k1;
                if (u22Var.Z1 != 0) {
                    u22Var.d3.Q();
                    u22Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    zj8 zj8Var = new zj8(hashMap, arrayList, 0, true, (zv1) eVar);
                    g22 g22Var = new g22(u22Var, hashMap, arrayList);
                    rj8 rj8Var = zj8Var.a;
                    rj8Var.t0 = g22Var;
                    rj8 rj8Var2 = zj8Var.b;
                    rj8Var2.t0 = g22Var;
                    rj8Var.u0 = new pr4((Object) zj8Var, (byte) 25);
                    rj8Var2.u0 = new gm3((Object) zj8Var, (byte) 29);
                    int i2 = u22Var.W2;
                    boolean z2 = u22Var.X2;
                    rj8Var.k0(i2, z2);
                    rj8Var2.k0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(zj8Var);
                    } else {
                        eVar.presentFragment(zj8Var);
                    }
                    u22Var.dismiss();
                    break;
                }
            case 3:
                d1c d1cVar = (d1c) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    qc2 qc2Var = ((qc2[]) d1cVar.b)[i3];
                    ((pc2) qc2Var.d).a(qc2Var == view, true);
                }
                hqa.m1 = z;
                SharedPreferences.Editor edit = pk7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", hqa.m1);
                edit.apply();
                xw7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                bd6 bd6Var = (bd6) obj;
                if (!z) {
                    kxb kxbVar = bd6Var.n;
                    if (kxbVar == null || !kxbVar.e.h) {
                        kxb kxbVar2 = (kxb) view;
                        boolean z3 = kxbVar2.e.h;
                        kxbVar2.setChecked(!z3);
                        bd6Var.e0(z3);
                        kxb kxbVar3 = bd6Var.n;
                        if (kxbVar3 != null) {
                            if (kxbVar2.e.h) {
                                kxbVar3.setChecked(false);
                                bd6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                bd6Var.r.setVisibility(8);
                                break;
                            } else if (bd6Var.e == null) {
                                kxbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -bd6Var.N;
                        bd6Var.N = i4;
                        bm.E3(i4, kxbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                vg8 vg8Var = (vg8) obj;
                boolean z4 = !z;
                pk7 u1 = pk7.u1(vg8Var.d2);
                if (u1.T3 != z4) {
                    SharedPreferences.Editor edit2 = u1.a4.edit();
                    u1.T3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    u1.getNotificationCenter().k(xw7.s3, new Object[0]);
                }
                new j41(vg8Var.D0, vg8Var.c0).I(R.raw.chats_infotip, wi6.M0(!z ? 2131743985 : 2131743988, null), wi6.M0(!z ? 2131743986 : 2131743989, null)).j();
                qg8 qg8Var = vg8Var.U0;
                if (qg8Var != null) {
                    qg8Var.a();
                    break;
                }
                break;
            default:
                qg8 qg8Var2 = (qg8) obj;
                eh6 eh6Var = eh6.N;
                if (eh6Var != null) {
                    eh6Var.D(!z);
                }
                qg8 qg8Var3 = qg8Var2.x.U0;
                if (qg8Var3 != null) {
                    qg8Var3.a();
                    break;
                }
                break;
        }
    }
}
