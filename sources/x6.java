// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        yc7 yc7Var;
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
                uw1 uw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z && (yc7Var = chatActivityEnterView.M0) != null) {
                    yc7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.n6 = !D1;
                    bm.r(uw1Var);
                    bm.g3(uw1Var, 500L);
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
                    ei8 ei8Var = new ei8(hashMap, arrayList, 0, true, (gw1) eVar);
                    n22 n22Var = new n22(b32Var, hashMap, arrayList);
                    wh8 wh8Var = ei8Var.a;
                    wh8Var.t0 = n22Var;
                    wh8 wh8Var2 = ei8Var.b;
                    wh8Var2.t0 = n22Var;
                    wh8Var.u0 = new ul4((Object) ei8Var, (byte) 27);
                    wh8Var2.u0 = new vl4((Object) ei8Var, (byte) 26);
                    int i2 = b32Var.W2;
                    boolean z2 = b32Var.X2;
                    wh8Var.l0(i2, z2);
                    wh8Var2.l0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(ei8Var);
                    } else {
                        eVar.presentFragment(ei8Var);
                    }
                    b32Var.dismiss();
                    break;
                }
            case 3:
                jyb jybVar = (jyb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    rc2 rc2Var = ((rc2[]) jybVar.b)[i3];
                    ((qc2) rc2Var.d).a(rc2Var == view, true);
                }
                doa.l1 = z;
                SharedPreferences.Editor edit = ij7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", doa.l1);
                edit.apply();
                ov7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                kc6 kc6Var = (kc6) obj;
                if (!z) {
                    tub tubVar = kc6Var.n;
                    if (tubVar == null || !tubVar.e.h) {
                        tub tubVar2 = (tub) view;
                        boolean z3 = tubVar2.e.h;
                        tubVar2.setChecked(!z3);
                        kc6Var.f0(z3);
                        tub tubVar3 = kc6Var.n;
                        if (tubVar3 != null) {
                            if (tubVar2.e.h) {
                                tubVar3.setChecked(false);
                                kc6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                kc6Var.r.setVisibility(8);
                                break;
                            } else if (kc6Var.e == null) {
                                tubVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -kc6Var.N;
                        kc6Var.N = i4;
                        bm.D3(i4, tubVar, null);
                        break;
                    }
                }
                break;
            case 5:
                bf8 bf8Var = (bf8) obj;
                boolean z4 = !z;
                ij7 s1 = ij7.s1(bf8Var.d2);
                if (s1.T3 != z4) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(ov7.p3, new Object[0]);
                }
                new m41(bf8Var.D0, bf8Var.c0).I(R.raw.chats_infotip, fi6.M0(!z ? 2131744064 : 2131744067, null), fi6.M0(!z ? 2131744065 : 2131744068, null)).j();
                we8 we8Var = bf8Var.U0;
                if (we8Var != null) {
                    we8Var.a();
                    break;
                }
                break;
            default:
                we8 we8Var2 = (we8) obj;
                ng6 ng6Var = ng6.N;
                if (ng6Var != null) {
                    ng6Var.D(!z);
                }
                we8 we8Var3 = we8Var2.x.U0;
                if (we8Var3 != null) {
                    we8Var3.a();
                    break;
                }
                break;
        }
    }
}
