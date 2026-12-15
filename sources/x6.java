// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        ed7 ed7Var;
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
                if (!z && (ed7Var = chatActivityEnterView.M0) != null) {
                    ed7Var.f(!D1);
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
                    ki8 ki8Var = new ki8(hashMap, arrayList, 0, true, (gw1) eVar);
                    n22 n22Var = new n22(b32Var, hashMap, arrayList);
                    ci8 ci8Var = ki8Var.a;
                    ci8Var.t0 = n22Var;
                    ci8 ci8Var2 = ki8Var.b;
                    ci8Var2.t0 = n22Var;
                    ci8Var.u0 = new xl4((Object) ki8Var, (byte) 27);
                    ci8Var2.u0 = new yl4((Object) ki8Var, (byte) 26);
                    int i2 = b32Var.W2;
                    boolean z2 = b32Var.X2;
                    ci8Var.l0(i2, z2);
                    ci8Var2.l0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(ki8Var);
                    } else {
                        eVar.presentFragment(ki8Var);
                    }
                    b32Var.dismiss();
                    break;
                }
            case 3:
                uyb uybVar = (uyb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    rc2 rc2Var = ((rc2[]) uybVar.b)[i3];
                    ((qc2) rc2Var.d).a(rc2Var == view, true);
                }
                joa.l1 = z;
                SharedPreferences.Editor edit = oj7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", joa.l1);
                edit.apply();
                uv7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                pc6 pc6Var = (pc6) obj;
                if (!z) {
                    evb evbVar = pc6Var.n;
                    if (evbVar == null || !evbVar.e.h) {
                        evb evbVar2 = (evb) view;
                        boolean z3 = evbVar2.e.h;
                        evbVar2.setChecked(!z3);
                        pc6Var.f0(z3);
                        evb evbVar3 = pc6Var.n;
                        if (evbVar3 != null) {
                            if (evbVar2.e.h) {
                                evbVar3.setChecked(false);
                                pc6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                pc6Var.r.setVisibility(8);
                                break;
                            } else if (pc6Var.e == null) {
                                evbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -pc6Var.N;
                        pc6Var.N = i4;
                        bm.D3(i4, evbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                hf8 hf8Var = (hf8) obj;
                boolean z4 = !z;
                oj7 s1 = oj7.s1(hf8Var.d2);
                if (s1.T3 != z4) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(uv7.p3, new Object[0]);
                }
                new m41(hf8Var.D0, hf8Var.c0).I(R.raw.chats_infotip, ki6.M0(!z ? 2131744064 : 2131744067, null), ki6.M0(!z ? 2131744065 : 2131744068, null)).j();
                cf8 cf8Var = hf8Var.U0;
                if (cf8Var != null) {
                    cf8Var.a();
                    break;
                }
                break;
            default:
                cf8 cf8Var2 = (cf8) obj;
                sg6 sg6Var = sg6.N;
                if (sg6Var != null) {
                    sg6Var.D(!z);
                }
                cf8 cf8Var3 = cf8Var2.x.U0;
                if (cf8Var3 != null) {
                    cf8Var3.a();
                    break;
                }
                break;
        }
    }
}
