// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        ta7 ta7Var;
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
                if (!z && (ta7Var = chatActivityEnterView.M0) != null) {
                    ta7Var.f(!E1);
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
                    se8 se8Var = new se8(hashMap, arrayList, 0, true, (bw1) eVar);
                    i22 i22Var = new i22(w22Var, hashMap, arrayList);
                    ke8 ke8Var = se8Var.a;
                    ke8Var.t0 = i22Var;
                    ke8 ke8Var2 = se8Var.b;
                    ke8Var2.t0 = i22Var;
                    ke8Var.u0 = new nz3((Object) se8Var, (byte) 27);
                    ke8Var2.u0 = new co4((Object) se8Var, (byte) 26);
                    int i2 = w22Var.W2;
                    boolean z2 = w22Var.X2;
                    ke8Var.k0(i2, z2);
                    ke8Var2.k0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(se8Var);
                    } else {
                        eVar.presentFragment(se8Var);
                    }
                    w22Var.dismiss();
                    break;
                }
            case 3:
                lub lubVar = (lub) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    ec2 ec2Var = ((ec2[]) lubVar.b)[i3];
                    ((dc2) ec2Var.d).a(ec2Var == view, true);
                }
                mka.k1 = z;
                SharedPreferences.Editor edit = zg7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", mka.k1);
                edit.apply();
                es7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                t96 t96Var = (t96) obj;
                if (!z) {
                    uqb uqbVar = t96Var.n;
                    if (uqbVar == null || !uqbVar.e.h) {
                        uqb uqbVar2 = (uqb) view;
                        boolean z3 = uqbVar2.e.h;
                        uqbVar2.setChecked(!z3);
                        t96Var.e0(z3);
                        uqb uqbVar3 = t96Var.n;
                        if (uqbVar3 != null) {
                            if (uqbVar2.e.h) {
                                uqbVar3.setChecked(false);
                                t96Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                t96Var.r.setVisibility(8);
                                break;
                            } else if (t96Var.e == null) {
                                uqbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -t96Var.N;
                        t96Var.N = i4;
                        ol.B3(i4, uqbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                ob8 ob8Var = (ob8) obj;
                boolean z4 = !z;
                zg7 s1 = zg7.s1(ob8Var.w2);
                if (s1.R3 != z4) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(es7.n3, new Object[0]);
                }
                new b41(ob8Var.W0, ob8Var.v0).I(R.raw.chats_infotip, pf6.M0(!z ? 2131744147 : 2131744150, null), pf6.M0(!z ? 2131744148 : 2131744151, null)).j();
                ib8 ib8Var = ob8Var.n1;
                if (ib8Var != null) {
                    ib8Var.a();
                    break;
                }
                break;
            default:
                ib8 ib8Var2 = (ib8) obj;
                xd6 xd6Var = xd6.N;
                if (xd6Var != null) {
                    xd6Var.D(!z);
                }
                ib8 ib8Var3 = ib8Var2.x.n1;
                if (ib8Var3 != null) {
                    ib8Var3.a();
                    break;
                }
                break;
        }
    }
}
