// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        z87 z87Var;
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
                        m7Var.m(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.X7;
                pv1 pv1Var = chatActivityEnterView.p6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z && (z87Var = chatActivityEnterView.M0) != null) {
                    z87Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.o6 = !E1;
                    hl.r(pv1Var);
                    hl.e3(pv1Var, 500L);
                    break;
                }
                break;
            case 2:
                s12 s12Var = (s12) obj;
                e eVar = s12Var.Z1;
                if (s12Var.N2 != 0) {
                    s12Var.W3.f0();
                    s12Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    yc8 yc8Var = new yc8(hashMap, arrayList, 0, true, (cv1) eVar);
                    h12 h12Var = new h12(s12Var, hashMap, arrayList);
                    qc8 qc8Var = yc8Var.a;
                    qc8Var.t0 = h12Var;
                    qc8 qc8Var2 = yc8Var.b;
                    qc8Var2.t0 = h12Var;
                    qc8Var.u0 = new zh4((Object) yc8Var, (byte) 24);
                    qc8Var2.u0 = new bj4((Object) yc8Var, (byte) 26);
                    int i2 = s12Var.P3;
                    boolean z2 = s12Var.Q3;
                    qc8Var.j0(i2, z2);
                    qc8Var2.j0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(yc8Var);
                    } else {
                        eVar.presentFragment(yc8Var);
                    }
                    s12Var.dismiss();
                    break;
                }
            case 3:
                lsb lsbVar = (lsb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    xa2 xa2Var = ((xa2[]) lsbVar.b)[i3];
                    ((wa2) xa2Var.d).a(xa2Var == view, true);
                }
                qia.l1 = z;
                SharedPreferences.Editor edit = ef7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", qia.l1);
                edit.apply();
                lq7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                c86 c86Var = (c86) obj;
                if (!z) {
                    tob tobVar = c86Var.n;
                    if (tobVar == null || !tobVar.e.h) {
                        tob tobVar2 = (tob) view;
                        boolean z3 = tobVar2.e.h;
                        tobVar2.setChecked(!z3);
                        c86Var.d0(z3);
                        tob tobVar3 = c86Var.n;
                        if (tobVar3 != null) {
                            if (tobVar2.e.h) {
                                tobVar3.setChecked(false);
                                c86Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                c86Var.r.setVisibility(8);
                                break;
                            } else if (c86Var.e == null) {
                                tobVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -c86Var.N;
                        c86Var.N = i4;
                        hl.B3(i4, tobVar, null);
                        break;
                    }
                }
                break;
            case 5:
                t98 t98Var = (t98) obj;
                boolean z4 = !z;
                ef7 s1 = ef7.s1(t98Var.s2);
                if (s1.R3 != z4) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(lq7.n3, new Object[0]);
                }
                new e31(t98Var.S0, t98Var.r0).I(R.raw.chats_infotip, xd6.M0(!z ? 2131744153 : 2131744156, null), xd6.M0(!z ? 2131744154 : 2131744157, null)).j();
                o98 o98Var = t98Var.j1;
                if (o98Var != null) {
                    o98Var.a();
                    break;
                }
                break;
            default:
                o98 o98Var2 = (o98) obj;
                fc6 fc6Var = fc6.N;
                if (fc6Var != null) {
                    fc6Var.D(!z);
                }
                o98 o98Var3 = o98Var2.x.j1;
                if (o98Var3 != null) {
                    o98Var3.a();
                    break;
                }
                break;
        }
    }
}
