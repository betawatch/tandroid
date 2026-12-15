// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        bd7 bd7Var;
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
                        o7Var.l(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.U7;
                vw1 vw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z && (bd7Var = chatActivityEnterView.M0) != null) {
                    bd7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.n6 = !D1;
                    bm.r(vw1Var);
                    bm.g3(vw1Var, 500L);
                    break;
                }
                break;
            case 2:
                b32 b32Var = (b32) obj;
                e eVar = b32Var.k1;
                if (b32Var.Z1 != 0) {
                    b32Var.d3.B0();
                    b32Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    hi8 hi8Var = new hi8(hashMap, arrayList, 0, true, (gw1) eVar);
                    n22 n22Var = new n22(b32Var, hashMap, arrayList);
                    zh8 zh8Var = hi8Var.a;
                    zh8Var.t0 = n22Var;
                    zh8 zh8Var2 = hi8Var.b;
                    zh8Var2.t0 = n22Var;
                    zh8Var.u0 = new wl4((Object) hi8Var, (byte) 27);
                    zh8Var2.u0 = new xl4((Object) hi8Var, (byte) 26);
                    int i2 = b32Var.W2;
                    boolean z2 = b32Var.X2;
                    zh8Var.l0(i2, z2);
                    zh8Var2.l0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(hi8Var);
                    } else {
                        eVar.presentFragment(hi8Var);
                    }
                    b32Var.dismiss();
                    break;
                }
            case 3:
                qyb qybVar = (qyb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    rc2 rc2Var = ((rc2[]) qybVar.b)[i3];
                    ((qc2) rc2Var.d).a(rc2Var == view, true);
                }
                goa.l1 = z;
                SharedPreferences.Editor edit = lj7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", goa.l1);
                edit.apply();
                rv7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                mc6 mc6Var = (mc6) obj;
                if (!z) {
                    avb avbVar = mc6Var.n;
                    if (avbVar == null || !avbVar.e.h) {
                        avb avbVar2 = (avb) view;
                        boolean z3 = avbVar2.e.h;
                        avbVar2.setChecked(!z3);
                        mc6Var.f0(z3);
                        avb avbVar3 = mc6Var.n;
                        if (avbVar3 != null) {
                            if (avbVar2.e.h) {
                                avbVar3.setChecked(false);
                                mc6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                mc6Var.r.setVisibility(8);
                                break;
                            } else if (mc6Var.e == null) {
                                avbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -mc6Var.N;
                        mc6Var.N = i4;
                        bm.D3(i4, avbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                ef8 ef8Var = (ef8) obj;
                boolean z4 = !z;
                lj7 s1 = lj7.s1(ef8Var.d2);
                if (s1.T3 != z4) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(rv7.p3, new Object[0]);
                }
                new m41(ef8Var.D0, ef8Var.c0).I(R.raw.chats_infotip, hi6.M0(!z ? 2131744064 : 2131744067, null), hi6.M0(!z ? 2131744065 : 2131744068, null)).j();
                ze8 ze8Var = ef8Var.U0;
                if (ze8Var != null) {
                    ze8Var.a();
                    break;
                }
                break;
            default:
                ze8 ze8Var2 = (ze8) obj;
                pg6 pg6Var = pg6.N;
                if (pg6Var != null) {
                    pg6Var.D(!z);
                }
                ze8 ze8Var3 = ze8Var2.x.U0;
                if (ze8Var3 != null) {
                    ze8Var3.a();
                    break;
                }
                break;
        }
    }
}
