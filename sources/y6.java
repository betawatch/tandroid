// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y6(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        w97 w97Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (t7Var.z() && z) {
                    if (!t7Var.a0) {
                        t7Var.a0 = true;
                        t7Var.r();
                    }
                }
                t6 t6Var = t7Var.c;
                if (t6Var != null) {
                    t6Var.n(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    o7 o7Var = t7Var.T;
                    if (o7Var != null) {
                        o7Var.l(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                jv1 jv1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean L1 = chatActivityEnterView.L1();
                if (!z && (w97Var = chatActivityEnterView.P0) != null) {
                    w97Var.f(!L1);
                    chatActivityEnterView.P0 = null;
                    break;
                } else {
                    chatActivityEnterView.q6 = !L1;
                    pm.r(jv1Var);
                    pm.i3(jv1Var, 500L);
                    break;
                }
                break;
            case 2:
                s12 s12Var = (s12) obj;
                e eVar = s12Var.n1;
                if (s12Var.c2 != 0) {
                    s12Var.g3.n0();
                    s12Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    xe8 xe8Var = new xe8(hashMap, arrayList, 0, true, (wu1) eVar);
                    gk4 gk4Var = new gk4((ss7) s12Var, hashMap, arrayList, (byte) 5);
                    pe8 pe8Var = xe8Var.a;
                    pe8Var.w0 = gk4Var;
                    pe8 pe8Var2 = xe8Var.b;
                    pe8Var2.w0 = gk4Var;
                    pe8Var.x0 = new je8(xe8Var, b2);
                    pe8Var2.x0 = new g88(xe8Var, (byte) 4);
                    int i = s12Var.Z2;
                    boolean z2 = s12Var.a3;
                    pe8Var.r0(i, z2);
                    pe8Var2.r0(i, z2);
                    if (z) {
                        eVar.showAsSheet(xe8Var);
                    } else {
                        eVar.presentFragment(xe8Var);
                    }
                    s12Var.dismiss();
                    break;
                }
            case 3:
                nve nveVar = (nve) obj;
                for (int i2 = 0; i2 < 2; i2++) {
                    ya2 ya2Var = ((ya2[]) nveVar.b)[i2];
                    ((xa2) ya2Var.d).a(ya2Var == view, true);
                }
                oia.l1 = z;
                SharedPreferences.Editor edit = gg7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", oia.l1);
                edit.apply();
                ws7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                i96 i96Var = (i96) obj;
                if (!z) {
                    vre vreVar = i96Var.n;
                    if (vreVar == null || !vreVar.e.h) {
                        vre vreVar2 = (vre) view;
                        boolean z3 = vreVar2.e.h;
                        vreVar2.setChecked(!z3);
                        i96Var.l0(z3);
                        vre vreVar3 = i96Var.n;
                        if (vreVar3 != null) {
                            if (vreVar2.e.h) {
                                vreVar3.setChecked(false);
                                i96Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                i96Var.r.setVisibility(8);
                                break;
                            } else if (i96Var.e == null) {
                                vreVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i3 = -i96Var.Q;
                        i96Var.Q = i3;
                        pm.F3(i3, vreVar, null);
                        break;
                    }
                }
                break;
            case 5:
                xb8 xb8Var = (xb8) obj;
                boolean z4 = !z;
                gg7 w1 = gg7.w1(xb8Var.g2);
                if (w1.W3 != z4) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    w1.getNotificationCenter().k(ws7.s3, new Object[0]);
                }
                new j41(xb8Var.G0, xb8Var.f0).I(R.raw.chats_infotip, rf6.M0(!z ? 2131743921 : 2131743924, null), rf6.M0(!z ? 2131743922 : 2131743925, null)).j();
                sb8 sb8Var = xb8Var.X0;
                if (sb8Var != null) {
                    sb8Var.a();
                    break;
                }
                break;
            default:
                sb8 sb8Var2 = (sb8) obj;
                id6 id6Var = id6.Q;
                if (id6Var != null) {
                    id6Var.D(!z);
                }
                sb8 sb8Var3 = sb8Var2.x.X0;
                if (sb8Var3 != null) {
                    sb8Var3.a();
                    break;
                }
                break;
        }
    }
}
