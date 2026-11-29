// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v6(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        r87 r87Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (r7Var.y() && z) {
                    if (!r7Var.U) {
                        r7Var.U = true;
                        r7Var.r();
                    }
                }
                r6 r6Var = r7Var.c;
                if (r6Var != null) {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    m7 m7Var = r7Var.Q;
                    if (m7Var != null) {
                        m7Var.j(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.f8;
                ow1 ow1Var = chatActivityEnterView.p6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean G1 = chatActivityEnterView.G1();
                if (!z && (r87Var = chatActivityEnterView.M0) != null) {
                    r87Var.f(!G1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.o6 = !G1;
                    hm.r(ow1Var);
                    hm.d3(ow1Var, 500L);
                    break;
                }
                break;
            case 2:
                o22 o22Var = (o22) obj;
                e eVar = o22Var.Z1;
                if (o22Var.N2 != 0) {
                    o22Var.W3.f0();
                    o22Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    ac8 ac8Var = new ac8(hashMap, arrayList, 0, true, (zv1) eVar);
                    d22 d22Var = new d22(o22Var, hashMap, arrayList);
                    sb8 sb8Var = ac8Var.a;
                    sb8Var.t0 = d22Var;
                    sb8 sb8Var2 = ac8Var.b;
                    sb8Var2.t0 = d22Var;
                    sb8Var.u0 = new ci4((Object) ac8Var, (byte) 24);
                    sb8Var2.u0 = new dj4((Object) ac8Var, (byte) 26);
                    int i2 = o22Var.P3;
                    boolean z2 = o22Var.Q3;
                    sb8Var.k0(i2, z2);
                    sb8Var2.k0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(ac8Var);
                    } else {
                        eVar.presentFragment(ac8Var);
                    }
                    o22Var.dismiss();
                    break;
                }
            case 3:
                qrb qrbVar = (qrb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    tb2 tb2Var = ((tb2[]) qrbVar.b)[i3];
                    ((sb2) tb2Var.d).a(tb2Var == view, true);
                }
                rha.l1 = z;
                SharedPreferences.Editor edit = ye7.f1().edit();
                edit.putBoolean("useThreeLinesLayout", rha.l1);
                edit.apply();
                op7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                t76 t76Var = (t76) obj;
                if (!z) {
                    xnb xnbVar = t76Var.n;
                    if (xnbVar == null || !xnbVar.e.h) {
                        xnb xnbVar2 = (xnb) view;
                        boolean z3 = xnbVar2.e.h;
                        xnbVar2.setChecked(!z3);
                        t76Var.e0(z3);
                        xnb xnbVar3 = t76Var.n;
                        if (xnbVar3 != null) {
                            if (xnbVar2.e.h) {
                                xnbVar3.setChecked(false);
                                t76Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                t76Var.r.setVisibility(8);
                                break;
                            } else if (t76Var.e == null) {
                                xnbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -t76Var.N;
                        t76Var.N = i4;
                        hm.A3(i4, xnbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                x88 x88Var = (x88) obj;
                boolean z4 = !z;
                ye7 t1 = ye7.t1(x88Var.s2);
                if (t1.R3 != z4) {
                    SharedPreferences.Editor edit2 = t1.Y3.edit();
                    t1.R3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    t1.getNotificationCenter().k(op7.n3, new Object[0]);
                }
                new d41(x88Var.S0, x88Var.r0).I(R.raw.chats_infotip, nd6.M0(!z ? 2131744129 : 2131744132, null), nd6.M0(!z ? 2131744130 : 2131744133, null)).j();
                r88 r88Var = x88Var.j1;
                if (r88Var != null) {
                    r88Var.a();
                    break;
                }
                break;
            default:
                r88 r88Var2 = (r88) obj;
                wb6 wb6Var = wb6.N;
                if (wb6Var != null) {
                    wb6Var.D(!z);
                }
                r88 r88Var3 = r88Var2.x.j1;
                if (r88Var3 != null) {
                    r88Var3.a();
                    break;
                }
                break;
        }
    }
}
