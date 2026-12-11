// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        dc7 dc7Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        byte b2 = 1;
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
                        o7Var.j(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.W7;
                uw1 uw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z && (dc7Var = chatActivityEnterView.M0) != null) {
                    dc7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.n6 = !D1;
                    am.r(uw1Var);
                    am.g3(uw1Var, 500L);
                    break;
                }
                break;
            case 2:
                b32 b32Var = (b32) obj;
                e eVar = b32Var.k1;
                if (b32Var.Z1 != 0) {
                    b32Var.d3.a0();
                    b32Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    dh8 dh8Var = new dh8(hashMap, arrayList, 0, true, (hw1) eVar);
                    n22 n22Var = new n22(b32Var, hashMap, arrayList);
                    vg8 vg8Var = dh8Var.a;
                    vg8Var.t0 = n22Var;
                    vg8 vg8Var2 = dh8Var.b;
                    vg8Var2.t0 = n22Var;
                    vg8Var.u0 = new tf8(dh8Var, b2);
                    vg8Var2.u0 = new fj4((Object) dh8Var, (byte) 27);
                    int i2 = b32Var.W2;
                    boolean z2 = b32Var.X2;
                    vg8Var.l0(i2, z2);
                    vg8Var2.l0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(dh8Var);
                    } else {
                        eVar.presentFragment(dh8Var);
                    }
                    b32Var.dismiss();
                    break;
                }
            case 3:
                xwb xwbVar = (xwb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    mc2 mc2Var = ((mc2[]) xwbVar.b)[i3];
                    ((lc2) mc2Var.d).a(mc2Var == view, true);
                }
                uma.k1 = z;
                SharedPreferences.Editor edit = li7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", uma.k1);
                edit.apply();
                ru7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                ob6 ob6Var = (ob6) obj;
                if (!z) {
                    ftb ftbVar = ob6Var.n;
                    if (ftbVar == null || !ftbVar.e.h) {
                        ftb ftbVar2 = (ftb) view;
                        boolean z3 = ftbVar2.e.h;
                        ftbVar2.setChecked(!z3);
                        ob6Var.f0(z3);
                        ftb ftbVar3 = ob6Var.n;
                        if (ftbVar3 != null) {
                            if (ftbVar2.e.h) {
                                ftbVar3.setChecked(false);
                                ob6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                ob6Var.r.setVisibility(8);
                                break;
                            } else if (ob6Var.e == null) {
                                ftbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -ob6Var.N;
                        ob6Var.N = i4;
                        am.D3(i4, ftbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                zd8 zd8Var = (zd8) obj;
                boolean z4 = !z;
                li7 s1 = li7.s1(zd8Var.c2);
                if (s1.T3 != z4) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(ru7.p3, new Object[0]);
                }
                new m41(zd8Var.C0, zd8Var.b0).I(R.raw.chats_infotip, jh6.M0(!z ? 2131744080 : 2131744083, null), jh6.M0(!z ? 2131744081 : 2131744084, null)).j();
                ud8 ud8Var = zd8Var.T0;
                if (ud8Var != null) {
                    ud8Var.a();
                    break;
                }
                break;
            default:
                ud8 ud8Var2 = (ud8) obj;
                rf6 rf6Var = rf6.N;
                if (rf6Var != null) {
                    rf6Var.D(!z);
                }
                ud8 ud8Var3 = ud8Var2.x.T0;
                if (ud8Var3 != null) {
                    ud8Var3.a();
                    break;
                }
                break;
        }
    }
}
