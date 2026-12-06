// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
        kb7 kb7Var;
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
                    s6Var.o(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    o7 o7Var = t7Var.Q;
                    if (o7Var != null) {
                        o7Var.g(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.W7;
                tw1 tw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z && (kb7Var = chatActivityEnterView.M0) != null) {
                    kb7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.n6 = !D1;
                    ul.r(tw1Var);
                    ul.f3(tw1Var, 500L);
                    break;
                }
                break;
            case 2:
                b32 b32Var = (b32) obj;
                e eVar = b32Var.k1;
                if (b32Var.Z1 != 0) {
                    b32Var.d3.Q();
                    b32Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    hg8 hg8Var = new hg8(hashMap, arrayList, 0, true, (gw1) eVar);
                    n22 n22Var = new n22(b32Var, hashMap, arrayList);
                    zf8 zf8Var = hg8Var.a;
                    zf8Var.t0 = n22Var;
                    zf8 zf8Var2 = hg8Var.b;
                    zf8Var2.t0 = n22Var;
                    zf8Var.u0 = new kt4((Object) hg8Var, (byte) 23);
                    zf8Var2.u0 = new xu4((Object) hg8Var, (byte) 22);
                    int i2 = b32Var.W2;
                    boolean z2 = b32Var.X2;
                    zf8Var.k0(i2, z2);
                    zf8Var2.k0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(hg8Var);
                    } else {
                        eVar.presentFragment(hg8Var);
                    }
                    b32Var.dismiss();
                    break;
                }
            case 3:
                gwb gwbVar = (gwb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    jc2 jc2Var = ((jc2[]) gwbVar.b)[i3];
                    ((ic2) jc2Var.d).a(jc2Var == view, true);
                }
                fma.k1 = z;
                SharedPreferences.Editor edit = qh7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", fma.k1);
                edit.apply();
                yt7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                ja6 ja6Var = (ja6) obj;
                if (!z) {
                    osb osbVar = ja6Var.n;
                    if (osbVar == null || !osbVar.e.h) {
                        osb osbVar2 = (osb) view;
                        boolean z3 = osbVar2.e.h;
                        osbVar2.setChecked(!z3);
                        ja6Var.e0(z3);
                        osb osbVar3 = ja6Var.n;
                        if (osbVar3 != null) {
                            if (osbVar2.e.h) {
                                osbVar3.setChecked(false);
                                ja6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                ja6Var.r.setVisibility(8);
                                break;
                            } else if (ja6Var.e == null) {
                                osbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -ja6Var.N;
                        ja6Var.N = i4;
                        ul.C3(i4, osbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                dd8 dd8Var = (dd8) obj;
                boolean z4 = !z;
                qh7 s1 = qh7.s1(dd8Var.c2);
                if (s1.T3 != z4) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(yt7.p3, new Object[0]);
                }
                new h41(dd8Var.C0, dd8Var.b0).I(R.raw.chats_infotip, fg6.M0(!z ? 2131744103 : 2131744106, null), fg6.M0(!z ? 2131744104 : 2131744107, null)).j();
                yc8 yc8Var = dd8Var.T0;
                if (yc8Var != null) {
                    yc8Var.a();
                    break;
                }
                break;
            default:
                yc8 yc8Var2 = (yc8) obj;
                ne6 ne6Var = ne6.N;
                if (ne6Var != null) {
                    ne6Var.D(!z);
                }
                yc8 yc8Var3 = yc8Var2.x.T0;
                if (yc8Var3 != null) {
                    yc8Var3.a();
                    break;
                }
                break;
        }
    }
}
