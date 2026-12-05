// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w6(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        eb7 eb7Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                s7 s7Var = (s7) obj;
                if (s7Var.y() && z) {
                    if (!s7Var.U) {
                        s7Var.U = true;
                        s7Var.r();
                    }
                }
                r6 r6Var = s7Var.c;
                if (r6Var != null) {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    n7 n7Var = s7Var.Q;
                    if (n7Var != null) {
                        n7Var.h(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.Y7;
                ow1 ow1Var = chatActivityEnterView.q6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z && (eb7Var = chatActivityEnterView.M0) != null) {
                    eb7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.p6 = !D1;
                    pl.r(ow1Var);
                    pl.f3(ow1Var, 500L);
                    break;
                }
                break;
            case 2:
                w22 w22Var = (w22) obj;
                e eVar = w22Var.k1;
                if (w22Var.Z1 != 0) {
                    w22Var.d3.L();
                    w22Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    ag8 ag8Var = new ag8(hashMap, arrayList, 0, true, (bw1) eVar);
                    i22 i22Var = new i22(w22Var, hashMap, arrayList);
                    sf8 sf8Var = ag8Var.a;
                    sf8Var.t0 = i22Var;
                    sf8 sf8Var2 = ag8Var.b;
                    sf8Var2.t0 = i22Var;
                    sf8Var.u0 = new yi4((Object) ag8Var, (byte) 27);
                    sf8Var2.u0 = new qj4((Object) ag8Var, (byte) 25);
                    int i2 = w22Var.W2;
                    boolean z2 = w22Var.X2;
                    sf8Var.k0(i2, z2);
                    sf8Var2.k0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(ag8Var);
                    } else {
                        eVar.presentFragment(ag8Var);
                    }
                    w22Var.dismiss();
                    break;
                }
            case 3:
                zvb zvbVar = (zvb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    ec2 ec2Var = ((ec2[]) zvbVar.b)[i3];
                    ((dc2) ec2Var.d).a(ec2Var == view, true);
                }
                tla.k1 = z;
                SharedPreferences.Editor edit = kh7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", tla.k1);
                edit.apply();
                rt7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                ea6 ea6Var = (ea6) obj;
                if (!z) {
                    hsb hsbVar = ea6Var.n;
                    if (hsbVar == null || !hsbVar.e.h) {
                        hsb hsbVar2 = (hsb) view;
                        boolean z3 = hsbVar2.e.h;
                        hsbVar2.setChecked(!z3);
                        ea6Var.e0(z3);
                        hsb hsbVar3 = ea6Var.n;
                        if (hsbVar3 != null) {
                            if (hsbVar2.e.h) {
                                hsbVar3.setChecked(false);
                                ea6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                ea6Var.r.setVisibility(8);
                                break;
                            } else if (ea6Var.e == null) {
                                hsbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -ea6Var.N;
                        ea6Var.N = i4;
                        pl.C3(i4, hsbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                wc8 wc8Var = (wc8) obj;
                boolean z4 = !z;
                kh7 s1 = kh7.s1(wc8Var.w2);
                if (s1.T3 != z4) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(rt7.p3, new Object[0]);
                }
                new c41(wc8Var.W0, wc8Var.v0).I(R.raw.chats_infotip, ag6.M0(!z ? 2131744102 : 2131744105, null), ag6.M0(!z ? 2131744103 : 2131744106, null)).j();
                rc8 rc8Var = wc8Var.n1;
                if (rc8Var != null) {
                    rc8Var.a();
                    break;
                }
                break;
            default:
                rc8 rc8Var2 = (rc8) obj;
                ie6 ie6Var = ie6.N;
                if (ie6Var != null) {
                    ie6Var.D(!z);
                }
                rc8 rc8Var3 = rc8Var2.x.n1;
                if (rc8Var3 != null) {
                    rc8Var3.a();
                    break;
                }
                break;
        }
    }
}
