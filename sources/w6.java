// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class w6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w6(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        be7 be7Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (r7Var.z() && z) {
                    if (!r7Var.a0) {
                        r7Var.a0 = true;
                        r7Var.r();
                    }
                }
                r6 r6Var = r7Var.c;
                if (r6Var != null) {
                    r6Var.n(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    m7 m7Var = r7Var.T;
                    if (m7Var != null) {
                        m7Var.h(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.s9;
                lw1 lw1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean K1 = chatActivityEnterView.K1();
                if (!z && (be7Var = chatActivityEnterView.P0) != null) {
                    be7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    break;
                } else {
                    chatActivityEnterView.q6 = !K1;
                    nm.r(lw1Var);
                    nm.i3(lw1Var, 500L);
                    break;
                }
                break;
            case 2:
                w22 w22Var = (w22) obj;
                e eVar = w22Var.n1;
                if (w22Var.c2 != 0) {
                    w22Var.g3.o0();
                    w22Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    sj8 sj8Var = new sj8(hashMap, arrayList, 0, true, (yv1) eVar);
                    tm4 tm4Var = new tm4((ax7) w22Var, hashMap, arrayList, (byte) 5);
                    kj8 kj8Var = sj8Var.a;
                    kj8Var.w0 = tm4Var;
                    kj8 kj8Var2 = sj8Var.b;
                    kj8Var2.w0 = tm4Var;
                    kj8Var.x0 = new xa8((Object) sj8Var, (byte) 4);
                    kj8Var2.x0 = new nk4(sj8Var);
                    int i = w22Var.Z2;
                    boolean z2 = w22Var.a3;
                    kj8Var.s0(i, z2);
                    kj8Var2.s0(i, z2);
                    if (z) {
                        eVar.showAsSheet(sj8Var);
                    } else {
                        eVar.presentFragment(sj8Var);
                    }
                    w22Var.dismiss();
                    break;
                }
            case 3:
                mme mmeVar = (mme) obj;
                for (int i2 = 0; i2 < 2; i2++) {
                    gc2 gc2Var = ((gc2[]) mmeVar.b)[i2];
                    ((fc2) gc2Var.d).a(gc2Var == view, true);
                }
                apa.l1 = z;
                SharedPreferences.Editor edit = mk7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", apa.l1);
                edit.apply();
                ex7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                wc6 wc6Var = (wc6) obj;
                if (!z) {
                    tie tieVar = wc6Var.n;
                    if (tieVar == null || !tieVar.e.h) {
                        tie tieVar2 = (tie) view;
                        boolean z3 = tieVar2.e.h;
                        tieVar2.setChecked(!z3);
                        wc6Var.m0(z3);
                        tie tieVar3 = wc6Var.n;
                        if (tieVar3 != null) {
                            if (tieVar2.e.h) {
                                tieVar3.setChecked(false);
                                wc6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                wc6Var.r.setVisibility(8);
                                break;
                            } else if (wc6Var.e == null) {
                                tieVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i3 = -wc6Var.Q;
                        wc6Var.Q = i3;
                        nm.F3(i3, tieVar, null);
                        break;
                    }
                }
                break;
            case 5:
                tg8 tg8Var = (tg8) obj;
                boolean z4 = !z;
                mk7 w1 = mk7.w1(tg8Var.g2);
                if (w1.W3 != z4) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    w1.getNotificationCenter().k(ex7.s3, new Object[0]);
                }
                new v41(tg8Var.G0, tg8Var.f0).I(R.raw.chats_infotip, fj6.M0(!z ? 2131743923 : 2131743926, null), fj6.M0(!z ? 2131743924 : 2131743927, null)).j();
                og8 og8Var = tg8Var.X0;
                if (og8Var != null) {
                    og8Var.a();
                    break;
                }
                break;
            default:
                og8 og8Var2 = (og8) obj;
                wg6 wg6Var = wg6.Q;
                if (wg6Var != null) {
                    wg6Var.D(!z);
                }
                og8 og8Var3 = og8Var2.x.X0;
                if (og8Var3 != null) {
                    og8Var3.a();
                    break;
                }
                break;
        }
    }
}
