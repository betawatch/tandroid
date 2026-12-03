// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        sa7 sa7Var;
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
                        m7Var.k(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.Y7;
                ow1 ow1Var = chatActivityEnterView.q6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z && (sa7Var = chatActivityEnterView.M0) != null) {
                    sa7Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.p6 = !E1;
                    ol.r(ow1Var);
                    ol.e3(ow1Var, 500L);
                    break;
                }
                break;
            case 2:
                w22 w22Var = (w22) obj;
                e eVar = w22Var.k1;
                if (w22Var.Z1 != 0) {
                    w22Var.d3.R();
                    w22Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    re8 re8Var = new re8(hashMap, arrayList, 0, true, (bw1) eVar);
                    i22 i22Var = new i22(w22Var, hashMap, arrayList);
                    je8 je8Var = re8Var.a;
                    je8Var.t0 = i22Var;
                    je8 je8Var2 = re8Var.b;
                    je8Var2.t0 = i22Var;
                    je8Var.u0 = new nz3((Object) re8Var, (byte) 27);
                    je8Var2.u0 = new bo4((Object) re8Var, (byte) 26);
                    int i2 = w22Var.W2;
                    boolean z2 = w22Var.X2;
                    je8Var.k0(i2, z2);
                    je8Var2.k0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(re8Var);
                    } else {
                        eVar.presentFragment(re8Var);
                    }
                    w22Var.dismiss();
                    break;
                }
            case 3:
                kub kubVar = (kub) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    ec2 ec2Var = ((ec2[]) kubVar.b)[i3];
                    ((dc2) ec2Var.d).a(ec2Var == view, true);
                }
                lka.k1 = z;
                SharedPreferences.Editor edit = yg7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", lka.k1);
                edit.apply();
                ds7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                s96 s96Var = (s96) obj;
                if (!z) {
                    tqb tqbVar = s96Var.n;
                    if (tqbVar == null || !tqbVar.e.h) {
                        tqb tqbVar2 = (tqb) view;
                        boolean z3 = tqbVar2.e.h;
                        tqbVar2.setChecked(!z3);
                        s96Var.e0(z3);
                        tqb tqbVar3 = s96Var.n;
                        if (tqbVar3 != null) {
                            if (tqbVar2.e.h) {
                                tqbVar3.setChecked(false);
                                s96Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                s96Var.r.setVisibility(8);
                                break;
                            } else if (s96Var.e == null) {
                                tqbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -s96Var.N;
                        s96Var.N = i4;
                        ol.B3(i4, tqbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                nb8 nb8Var = (nb8) obj;
                boolean z4 = !z;
                yg7 s1 = yg7.s1(nb8Var.w2);
                if (s1.R3 != z4) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(ds7.n3, new Object[0]);
                }
                new b41(nb8Var.W0, nb8Var.v0).I(R.raw.chats_infotip, of6.M0(!z ? 2131744147 : 2131744150, null), of6.M0(!z ? 2131744148 : 2131744151, null)).j();
                hb8 hb8Var = nb8Var.n1;
                if (hb8Var != null) {
                    hb8Var.a();
                    break;
                }
                break;
            default:
                hb8 hb8Var2 = (hb8) obj;
                wd6 wd6Var = wd6.N;
                if (wd6Var != null) {
                    wd6Var.D(!z);
                }
                hb8 hb8Var3 = hb8Var2.x.n1;
                if (hb8Var3 != null) {
                    hb8Var3.a();
                    break;
                }
                break;
        }
    }
}
