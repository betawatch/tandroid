// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        aa7 aa7Var;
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
                bw1 bw1Var = chatActivityEnterView.p6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z && (aa7Var = chatActivityEnterView.M0) != null) {
                    aa7Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.o6 = !E1;
                    gl.r(bw1Var);
                    gl.e3(bw1Var, 500L);
                    break;
                }
                break;
            case 2:
                j22 j22Var = (j22) obj;
                e eVar = j22Var.k1;
                if (j22Var.Z1 != 0) {
                    j22Var.d3.L();
                    j22Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    be8 be8Var = new be8(hashMap, arrayList, 0, true, (ov1) eVar);
                    v12 v12Var = new v12(j22Var, hashMap, arrayList);
                    td8 td8Var = be8Var.a;
                    td8Var.t0 = v12Var;
                    td8 td8Var2 = be8Var.b;
                    td8Var2.t0 = v12Var;
                    td8Var.u0 = new tq3(be8Var);
                    td8Var2.u0 = new uh4((Object) be8Var, (byte) 28);
                    int i2 = j22Var.W2;
                    boolean z2 = j22Var.X2;
                    td8Var.j0(i2, z2);
                    td8Var2.j0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(be8Var);
                    } else {
                        eVar.presentFragment(be8Var);
                    }
                    j22Var.dismiss();
                    break;
                }
            case 3:
                qtb qtbVar = (qtb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    rb2 rb2Var = ((rb2[]) qtbVar.b)[i3];
                    ((qb2) rb2Var.d).a(rb2Var == view, true);
                }
                vja.l1 = z;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", vja.l1);
                edit.apply();
                nr7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                z86 z86Var = (z86) obj;
                if (!z) {
                    zpb zpbVar = z86Var.n;
                    if (zpbVar == null || !zpbVar.e.h) {
                        zpb zpbVar2 = (zpb) view;
                        boolean z3 = zpbVar2.e.h;
                        zpbVar2.setChecked(!z3);
                        z86Var.d0(z3);
                        zpb zpbVar3 = z86Var.n;
                        if (zpbVar3 != null) {
                            if (zpbVar2.e.h) {
                                zpbVar3.setChecked(false);
                                z86Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                z86Var.r.setVisibility(8);
                                break;
                            } else if (z86Var.e == null) {
                                zpbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -z86Var.N;
                        z86Var.N = i4;
                        gl.B3(i4, zpbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                xa8 xa8Var = (xa8) obj;
                boolean z4 = !z;
                fg7 s1 = fg7.s1(xa8Var.s2);
                if (s1.R3 != z4) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(nr7.n3, new Object[0]);
                }
                new p31(xa8Var.S0, xa8Var.r0).I(R.raw.chats_infotip, ve6.M0(!z ? 2131744153 : 2131744156, null), ve6.M0(!z ? 2131744154 : 2131744157, null)).j();
                ra8 ra8Var = xa8Var.j1;
                if (ra8Var != null) {
                    ra8Var.a();
                    break;
                }
                break;
            default:
                ra8 ra8Var2 = (ra8) obj;
                dd6 dd6Var = dd6.N;
                if (dd6Var != null) {
                    dd6Var.D(!z);
                }
                ra8 ra8Var3 = ra8Var2.x.j1;
                if (ra8Var3 != null) {
                    ra8Var3.a();
                    break;
                }
                break;
        }
    }
}
