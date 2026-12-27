// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        vj7 vj7Var;
        byte b = this.a;
        byte b2 = 2;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (t7Var.y() && z) {
                    if (!t7Var.a0) {
                        t7Var.a0 = true;
                        t7Var.r();
                    }
                }
                s6 s6Var = t7Var.c;
                if (s6Var != null) {
                    s6Var.n(((Integer) view.getTag()).intValue());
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
                fy1 fy1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean K1 = chatActivityEnterView.K1();
                if (!z && (vj7Var = chatActivityEnterView.P0) != null) {
                    vj7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    break;
                } else {
                    chatActivityEnterView.q6 = !K1;
                    an.r(fy1Var);
                    an.i3(fy1Var, 500L);
                    break;
                }
                break;
            case 2:
                t42 t42Var = (t42) obj;
                e eVar = t42Var.n1;
                if (t42Var.c2 != 0) {
                    t42Var.g3.N();
                    t42Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    jq8 jq8Var = new jq8(hashMap, arrayList, 0, true, (rx1) eVar);
                    f42 f42Var = new f42(t42Var, hashMap, arrayList);
                    bq8 bq8Var = jq8Var.a;
                    bq8Var.w0 = f42Var;
                    bq8 bq8Var2 = jq8Var.b;
                    bq8Var2.w0 = f42Var;
                    bq8Var.x0 = new zl8(jq8Var, b2);
                    bq8Var2.x0 = new bl3((Object) jq8Var, (byte) 29);
                    int i = t42Var.Z2;
                    boolean z2 = t42Var.a3;
                    bq8Var.s0(i, z2);
                    bq8Var2.s0(i, z2);
                    if (z) {
                        eVar.showAsSheet(jq8Var);
                    } else {
                        eVar.presentFragment(jq8Var);
                    }
                    t42Var.dismiss();
                    break;
                }
            case 3:
                csd csdVar = (csd) obj;
                for (int i2 = 0; i2 < 2; i2++) {
                    ne2 ne2Var = ((ne2[]) csdVar.b)[i2];
                    ((me2) ne2Var.d).a(ne2Var == view, true);
                }
                pxa.l1 = z;
                SharedPreferences.Editor edit = kq7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", pxa.l1);
                edit.apply();
                e38.e().k(3, Boolean.TRUE);
                break;
            case 4:
                wi6 wi6Var = (wi6) obj;
                if (!z) {
                    lod lodVar = wi6Var.n;
                    if (lodVar == null || !lodVar.e.h) {
                        lod lodVar2 = (lod) view;
                        boolean z3 = lodVar2.e.h;
                        lodVar2.setChecked(!z3);
                        wi6Var.m0(z3);
                        lod lodVar3 = wi6Var.n;
                        if (lodVar3 != null) {
                            if (lodVar2.e.h) {
                                lodVar3.setChecked(false);
                                wi6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                wi6Var.r.setVisibility(8);
                                break;
                            } else if (wi6Var.e == null) {
                                lodVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i3 = -wi6Var.Q;
                        wi6Var.Q = i3;
                        an.F3(i3, lodVar, null);
                        break;
                    }
                }
                break;
            case 5:
                fn8 fn8Var = (fn8) obj;
                boolean z4 = !z;
                kq7 w1 = kq7.w1(fn8Var.g2);
                if (w1.W3 != z4) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    w1.getNotificationCenter().k(e38.s3, new Object[0]);
                }
                new x51(fn8Var.G0, fn8Var.f0).I(R.raw.chats_infotip, qo6.M0(!z ? 2131743957 : 2131743960, null), qo6.M0(!z ? 2131743958 : 2131743961, null)).j();
                an8 an8Var = fn8Var.X0;
                if (an8Var != null) {
                    an8Var.a();
                    break;
                }
                break;
            default:
                an8 an8Var2 = (an8) obj;
                ym6 ym6Var = ym6.Q;
                if (ym6Var != null) {
                    ym6Var.D(!z);
                }
                an8 an8Var3 = an8Var2.x.X0;
                if (an8Var3 != null) {
                    an8Var3.a();
                    break;
                }
                break;
        }
    }
}
