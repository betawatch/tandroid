// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
        fk7 fk7Var;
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
                my1 my1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean K1 = chatActivityEnterView.K1();
                if (!z && (fk7Var = chatActivityEnterView.P0) != null) {
                    fk7Var.f(!K1);
                    chatActivityEnterView.P0 = null;
                    break;
                } else {
                    chatActivityEnterView.q6 = !K1;
                    cn.r(my1Var);
                    cn.h3(my1Var, 500L);
                    break;
                }
                break;
            case 2:
                a52 a52Var = (a52) obj;
                e eVar = a52Var.n1;
                if (a52Var.c2 != 0) {
                    a52Var.g3.h0();
                    a52Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    oq8 oq8Var = new oq8(hashMap, arrayList, 0, true, (yx1) eVar);
                    m42 m42Var = new m42(a52Var, hashMap, arrayList);
                    gq8 gq8Var = oq8Var.a;
                    gq8Var.w0 = m42Var;
                    gq8 gq8Var2 = oq8Var.b;
                    gq8Var2.w0 = m42Var;
                    gq8Var.x0 = new oo4((Object) oq8Var, (byte) 26);
                    gq8Var2.x0 = new zp8(oq8Var, b2);
                    int i = a52Var.Z2;
                    boolean z2 = a52Var.a3;
                    gq8Var.r0(i, z2);
                    gq8Var2.r0(i, z2);
                    if (z) {
                        eVar.showAsSheet(oq8Var);
                    } else {
                        eVar.presentFragment(oq8Var);
                    }
                    a52Var.dismiss();
                    break;
                }
            case 3:
                z8c z8cVar = (z8c) obj;
                for (int i2 = 0; i2 < 2; i2++) {
                    ve2 ve2Var = ((ve2[]) z8cVar.b)[i2];
                    ((ue2) ve2Var.d).a(ve2Var == view, true);
                }
                yxa.l1 = z;
                SharedPreferences.Editor edit = pq7.f1().edit();
                edit.putBoolean("useThreeLinesLayout", yxa.l1);
                edit.apply();
                j38.e().k(3, Boolean.TRUE);
                break;
            case 4:
                cj6 cj6Var = (cj6) obj;
                if (!z) {
                    g5c g5cVar = cj6Var.n;
                    if (g5cVar == null || !g5cVar.e.h) {
                        g5c g5cVar2 = (g5c) view;
                        boolean z3 = g5cVar2.e.h;
                        g5cVar2.setChecked(!z3);
                        cj6Var.l0(z3);
                        g5c g5cVar3 = cj6Var.n;
                        if (g5cVar3 != null) {
                            if (g5cVar2.e.h) {
                                g5cVar3.setChecked(false);
                                cj6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                cj6Var.r.setVisibility(8);
                                break;
                            } else if (cj6Var.e == null) {
                                g5cVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i3 = -cj6Var.Q;
                        cj6Var.Q = i3;
                        cn.E3(i3, g5cVar, null);
                        break;
                    }
                }
                break;
            case 5:
                jn8 jn8Var = (jn8) obj;
                boolean z4 = !z;
                pq7 v1 = pq7.v1(jn8Var.g2);
                if (v1.W3 != z4) {
                    SharedPreferences.Editor edit2 = v1.d4.edit();
                    v1.W3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    v1.getNotificationCenter().k(j38.s3, new Object[0]);
                }
                new d61(jn8Var.G0, jn8Var.f0).I(R.raw.chats_infotip, xo6.M0(!z ? 2131743954 : 2131743957, null), xo6.M0(!z ? 2131743955 : 2131743958, null)).j();
                en8 en8Var = jn8Var.X0;
                if (en8Var != null) {
                    en8Var.a();
                    break;
                }
                break;
            default:
                en8 en8Var2 = (en8) obj;
                fn6 fn6Var = fn6.Q;
                if (fn6Var != null) {
                    fn6Var.D(!z);
                }
                en8 en8Var3 = en8Var2.x.X0;
                if (en8Var3 != null) {
                    en8Var3.a();
                    break;
                }
                break;
        }
    }
}
