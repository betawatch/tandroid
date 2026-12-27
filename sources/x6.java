// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        hj7 hj7Var;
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
                ey1 ey1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean K1 = chatActivityEnterView.K1();
                if (!z && (hj7Var = chatActivityEnterView.P0) != null) {
                    hj7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    break;
                } else {
                    chatActivityEnterView.q6 = !K1;
                    an.r(ey1Var);
                    an.i3(ey1Var, 500L);
                    break;
                }
                break;
            case 2:
                s42 s42Var = (s42) obj;
                e eVar = s42Var.n1;
                if (s42Var.c2 != 0) {
                    s42Var.g3.N();
                    s42Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    jp8 jp8Var = new jp8(hashMap, arrayList, 0, true, (qx1) eVar);
                    e42 e42Var = new e42(s42Var, hashMap, arrayList);
                    bp8 bp8Var = jp8Var.a;
                    bp8Var.w0 = e42Var;
                    bp8 bp8Var2 = jp8Var.b;
                    bp8Var2.w0 = e42Var;
                    bp8Var.x0 = new zk8(jp8Var, b2);
                    bp8Var2.x0 = new al3((Object) jp8Var, (byte) 29);
                    int i = s42Var.Z2;
                    boolean z2 = s42Var.a3;
                    bp8Var.s0(i, z2);
                    bp8Var2.s0(i, z2);
                    if (z) {
                        eVar.showAsSheet(jp8Var);
                    } else {
                        eVar.presentFragment(jp8Var);
                    }
                    s42Var.dismiss();
                    break;
                }
            case 3:
                tqd tqdVar = (tqd) obj;
                for (int i2 = 0; i2 < 2; i2++) {
                    me2 me2Var = ((me2[]) tqdVar.b)[i2];
                    ((le2) me2Var.d).a(me2Var == view, true);
                }
                pwa.l1 = z;
                SharedPreferences.Editor edit = wp7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", pwa.l1);
                edit.apply();
                q28.e().k(3, Boolean.TRUE);
                break;
            case 4:
                ui6 ui6Var = (ui6) obj;
                if (!z) {
                    cnd cndVar = ui6Var.n;
                    if (cndVar == null || !cndVar.e.h) {
                        cnd cndVar2 = (cnd) view;
                        boolean z3 = cndVar2.e.h;
                        cndVar2.setChecked(!z3);
                        ui6Var.m0(z3);
                        cnd cndVar3 = ui6Var.n;
                        if (cndVar3 != null) {
                            if (cndVar2.e.h) {
                                cndVar3.setChecked(false);
                                ui6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                ui6Var.r.setVisibility(8);
                                break;
                            } else if (ui6Var.e == null) {
                                cndVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i3 = -ui6Var.Q;
                        ui6Var.Q = i3;
                        an.F3(i3, cndVar, null);
                        break;
                    }
                }
                break;
            case 5:
                fm8 fm8Var = (fm8) obj;
                boolean z4 = !z;
                wp7 w1 = wp7.w1(fm8Var.g2);
                if (w1.W3 != z4) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    w1.getNotificationCenter().k(q28.s3, new Object[0]);
                }
                new w51(fm8Var.G0, fm8Var.f0).I(R.raw.chats_infotip, oo6.M0(!z ? 2131743957 : 2131743960, null), oo6.M0(!z ? 2131743958 : 2131743961, null)).j();
                am8 am8Var = fm8Var.X0;
                if (am8Var != null) {
                    am8Var.a();
                    break;
                }
                break;
            default:
                am8 am8Var2 = (am8) obj;
                wm6 wm6Var = wm6.Q;
                if (wm6Var != null) {
                    wm6Var.D(!z);
                }
                am8 am8Var3 = am8Var2.x.X0;
                if (am8Var3 != null) {
                    am8Var3.a();
                    break;
                }
                break;
        }
    }
}
