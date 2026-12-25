// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        qj7 qj7Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        byte b2 = 1;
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
                        o7Var.h(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                ky1 ky1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean K1 = chatActivityEnterView.K1();
                if (!z && (qj7Var = chatActivityEnterView.P0) != null) {
                    qj7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    break;
                } else {
                    chatActivityEnterView.q6 = !K1;
                    cn.r(ky1Var);
                    cn.h3(ky1Var, 500L);
                    break;
                }
                break;
            case 2:
                y42 y42Var = (y42) obj;
                e eVar = y42Var.n1;
                if (y42Var.c2 != 0) {
                    y42Var.g3.g0();
                    y42Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    op8 op8Var = new op8(hashMap, arrayList, 0, true, (wx1) eVar);
                    k42 k42Var = new k42(y42Var, hashMap, arrayList);
                    gp8 gp8Var = op8Var.a;
                    gp8Var.w0 = k42Var;
                    gp8 gp8Var2 = op8Var.b;
                    gp8Var2.w0 = k42Var;
                    gp8Var.x0 = new mo4((Object) op8Var, (byte) 26);
                    gp8Var2.x0 = new ap8(op8Var, b2);
                    int i = y42Var.Z2;
                    boolean z2 = y42Var.a3;
                    gp8Var.r0(i, z2);
                    gp8Var2.r0(i, z2);
                    if (z) {
                        eVar.showAsSheet(op8Var);
                    } else {
                        eVar.presentFragment(op8Var);
                    }
                    y42Var.dismiss();
                    break;
                }
            case 3:
                r7c r7cVar = (r7c) obj;
                for (int i2 = 0; i2 < 2; i2++) {
                    ue2 ue2Var = ((ue2[]) r7cVar.b)[i2];
                    ((te2) ue2Var.d).a(ue2Var == view, true);
                }
                xwa.l1 = z;
                SharedPreferences.Editor edit = cq7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", xwa.l1);
                edit.apply();
                v28.e().k(3, Boolean.TRUE);
                break;
            case 4:
                aj6 aj6Var = (aj6) obj;
                if (!z) {
                    a4c a4cVar = aj6Var.n;
                    if (a4cVar == null || !a4cVar.e.h) {
                        a4c a4cVar2 = (a4c) view;
                        boolean z3 = a4cVar2.e.h;
                        a4cVar2.setChecked(!z3);
                        aj6Var.l0(z3);
                        a4c a4cVar3 = aj6Var.n;
                        if (a4cVar3 != null) {
                            if (a4cVar2.e.h) {
                                a4cVar3.setChecked(false);
                                aj6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                aj6Var.r.setVisibility(8);
                                break;
                            } else if (aj6Var.e == null) {
                                a4cVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i3 = -aj6Var.Q;
                        aj6Var.Q = i3;
                        cn.E3(i3, a4cVar, null);
                        break;
                    }
                }
                break;
            case 5:
                jm8 jm8Var = (jm8) obj;
                boolean z4 = !z;
                cq7 w1 = cq7.w1(jm8Var.g2);
                if (w1.W3 != z4) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    w1.getNotificationCenter().k(v28.s3, new Object[0]);
                }
                new b61(jm8Var.G0, jm8Var.f0).I(R.raw.chats_infotip, uo6.M0(!z ? 2131743957 : 2131743960, null), uo6.M0(!z ? 2131743958 : 2131743961, null)).j();
                em8 em8Var = jm8Var.X0;
                if (em8Var != null) {
                    em8Var.a();
                    break;
                }
                break;
            default:
                em8 em8Var2 = (em8) obj;
                cn6 cn6Var = cn6.Q;
                if (cn6Var != null) {
                    cn6Var.D(!z);
                }
                em8 em8Var3 = em8Var2.x.X0;
                if (em8Var3 != null) {
                    em8Var3.a();
                    break;
                }
                break;
        }
    }
}
