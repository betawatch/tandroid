// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        x77 x77Var;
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
                        m7Var.g(((Integer) view.getTag()).intValue());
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
                if (!z && (x77Var = chatActivityEnterView.M0) != null) {
                    x77Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.o6 = !E1;
                    gl.r(pv1Var);
                    gl.e3(pv1Var, 500L);
                    break;
                }
                break;
            case 2:
                s12 s12Var = (s12) obj;
                e eVar = s12Var.Z1;
                if (s12Var.N2 != 0) {
                    s12Var.W3.R();
                    s12Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    rb8 rb8Var = new rb8(hashMap, arrayList, 0, true, (cv1) eVar);
                    h12 h12Var = new h12(s12Var, hashMap, arrayList);
                    jb8 jb8Var = rb8Var.a;
                    jb8Var.t0 = h12Var;
                    jb8 jb8Var2 = rb8Var.b;
                    jb8Var2.t0 = h12Var;
                    jb8Var.u0 = new e44(rb8Var, (byte) 23);
                    jb8Var2.u0 = new hk4((Object) rb8Var, (byte) 26);
                    int i2 = s12Var.P3;
                    boolean z2 = s12Var.Q3;
                    jb8Var.i0(i2, z2);
                    jb8Var2.i0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(rb8Var);
                    } else {
                        eVar.presentFragment(rb8Var);
                    }
                    s12Var.dismiss();
                    break;
                }
            case 3:
                drb drbVar = (drb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    wa2 wa2Var = ((wa2[]) drbVar.b)[i3];
                    ((va2) wa2Var.d).a(wa2Var == view, true);
                }
                kha.l1 = z;
                SharedPreferences.Editor edit = ce7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", kha.l1);
                edit.apply();
                ep7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                y66 y66Var = (y66) obj;
                if (!z) {
                    lnb lnbVar = y66Var.n;
                    if (lnbVar == null || !lnbVar.e.h) {
                        lnb lnbVar2 = (lnb) view;
                        boolean z3 = lnbVar2.e.h;
                        lnbVar2.setChecked(!z3);
                        y66Var.c0(z3);
                        lnb lnbVar3 = y66Var.n;
                        if (lnbVar3 != null) {
                            if (lnbVar2.e.h) {
                                lnbVar3.setChecked(false);
                                y66Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                y66Var.r.setVisibility(8);
                                break;
                            } else if (y66Var.e == null) {
                                lnbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -y66Var.N;
                        y66Var.N = i4;
                        gl.B3(i4, lnbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                m88 m88Var = (m88) obj;
                boolean z4 = !z;
                ce7 s1 = ce7.s1(m88Var.m2);
                if (s1.R3 != z4) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(ep7.o3, new Object[0]);
                }
                new e31(m88Var.M0, m88Var.l0).I(R.raw.chats_infotip, sc6.M0(!z ? 2131744153 : 2131744156, null), sc6.M0(!z ? 2131744154 : 2131744157, null)).j();
                h88 h88Var = m88Var.d1;
                if (h88Var != null) {
                    h88Var.a();
                    break;
                }
                break;
            default:
                h88 h88Var2 = (h88) obj;
                ab6 ab6Var = ab6.N;
                if (ab6Var != null) {
                    ab6Var.D(!z);
                }
                h88 h88Var3 = h88Var2.x.d1;
                if (h88Var3 != null) {
                    h88Var3.a();
                    break;
                }
                break;
        }
    }
}
