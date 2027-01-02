// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        h77 h77Var;
        byte b = this.a;
        byte b2 = 3;
        boolean z = this.b;
        Object obj = this.c;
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
                        o7Var.o(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                xu1 xu1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean L1 = chatActivityEnterView.L1();
                if (!z && (h77Var = chatActivityEnterView.P0) != null) {
                    h77Var.f(!L1);
                    chatActivityEnterView.P0 = null;
                    break;
                } else {
                    chatActivityEnterView.q6 = !L1;
                    pm.r(xu1Var);
                    pm.i3(xu1Var, 500L);
                    break;
                }
                break;
            case 2:
                f12 f12Var = (f12) obj;
                e eVar = f12Var.n1;
                if (f12Var.c2 != 0) {
                    f12Var.g3.O0();
                    f12Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    ec8 ec8Var = new ec8(hashMap, arrayList, 0, true, (ku1) eVar);
                    mi4 mi4Var = new mi4((fq7) f12Var, (Object) hashMap, (Object) arrayList, (byte) 6);
                    wb8 wb8Var = ec8Var.a;
                    wb8Var.w0 = mi4Var;
                    wb8 wb8Var2 = ec8Var.b;
                    wb8Var2.w0 = mi4Var;
                    wb8Var.x0 = new mq6((Object) ec8Var, (byte) 9);
                    wb8Var2.x0 = new i88(ec8Var, b2);
                    int i = f12Var.Z2;
                    boolean z2 = f12Var.a3;
                    wb8Var.s0(i, z2);
                    wb8Var2.s0(i, z2);
                    if (z) {
                        eVar.showAsSheet(ec8Var);
                    } else {
                        eVar.presentFragment(ec8Var);
                    }
                    f12Var.dismiss();
                    break;
                }
            case 3:
                rve rveVar = (rve) obj;
                for (int i2 = 0; i2 < 2; i2++) {
                    da2 da2Var = ((da2[]) rveVar.b)[i2];
                    ((ca2) da2Var.d).a(da2Var == view, true);
                }
                yda.l1 = z;
                SharedPreferences.Editor edit = rd7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", yda.l1);
                edit.apply();
                jq7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                f76 f76Var = (f76) obj;
                if (!z) {
                    ase aseVar = f76Var.n;
                    if (aseVar == null || !aseVar.e.h) {
                        ase aseVar2 = (ase) view;
                        boolean z3 = aseVar2.e.h;
                        aseVar2.setChecked(!z3);
                        f76Var.k0(z3);
                        ase aseVar3 = f76Var.n;
                        if (aseVar3 != null) {
                            if (aseVar2.e.h) {
                                aseVar3.setChecked(false);
                                f76Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                f76Var.r.setVisibility(8);
                                break;
                            } else if (f76Var.e == null) {
                                aseVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i3 = -f76Var.Q;
                        f76Var.Q = i3;
                        pm.F3(i3, aseVar, null);
                        break;
                    }
                }
                break;
            case 5:
                f98 f98Var = (f98) obj;
                boolean z4 = !z;
                rd7 w1 = rd7.w1(f98Var.g2);
                if (w1.W3 != z4) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    w1.getNotificationCenter().k(jq7.s3, new Object[0]);
                }
                new d41(f98Var.G0, f98Var.f0).I(R.raw.chats_infotip, md6.M0(!z ? 2131743868 : 2131743871, null), md6.M0(!z ? 2131743869 : 2131743872, null)).j();
                a98 a98Var = f98Var.X0;
                if (a98Var != null) {
                    a98Var.a();
                    break;
                }
                break;
            default:
                a98 a98Var2 = (a98) obj;
                gb6 gb6Var = gb6.Q;
                if (gb6Var != null) {
                    gb6Var.D(!z);
                }
                a98 a98Var3 = a98Var2.x.X0;
                if (a98Var3 != null) {
                    a98Var3.a();
                    break;
                }
                break;
        }
    }
}
