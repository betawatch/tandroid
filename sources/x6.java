// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        ui7 ui7Var;
        byte b = this.a;
        byte b2 = 3;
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
                        o7Var.g(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                float f = ChatActivityEnterView.j9;
                ox1 ox1Var = chatActivityEnterView.r6;
                chatActivityEnterView.Q0 = System.currentTimeMillis();
                boolean G1 = chatActivityEnterView.G1();
                if (!z && (ui7Var = chatActivityEnterView.P0) != null) {
                    ui7Var.f(!G1);
                    chatActivityEnterView.P0 = null;
                    break;
                } else {
                    chatActivityEnterView.q6 = !G1;
                    cm.r(ox1Var);
                    cm.g3(ox1Var, 500L);
                    break;
                }
            case 2:
                d42 d42Var = (d42) obj;
                e eVar = d42Var.n1;
                if (d42Var.c2 != 0) {
                    d42Var.g3.n0();
                    d42Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    ap8 ap8Var = new ap8(hashMap, arrayList, 0, true, (zw1) eVar);
                    p32 p32Var = new p32(d42Var, hashMap, arrayList);
                    so8 so8Var = ap8Var.a;
                    so8Var.w0 = p32Var;
                    so8 so8Var2 = ap8Var.b;
                    so8Var2.w0 = p32Var;
                    so8Var.x0 = new kn4(ap8Var);
                    so8Var2.x0 = new kf8(ap8Var, b2);
                    int i = d42Var.Z2;
                    boolean z2 = d42Var.a3;
                    so8Var.r0(i, z2);
                    so8Var2.r0(i, z2);
                    if (z) {
                        eVar.showAsSheet(ap8Var);
                    } else {
                        eVar.presentFragment(ap8Var);
                    }
                    d42Var.dismiss();
                    break;
                }
            case 3:
                y6c y6cVar = (y6c) obj;
                for (int i2 = 0; i2 < 2; i2++) {
                    ud2 ud2Var = ((ud2[]) y6cVar.b)[i2];
                    ((td2) ud2Var.d).a(ud2Var == view, true);
                }
                hwa.l1 = z;
                SharedPreferences.Editor edit = ep7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", hwa.l1);
                edit.apply();
                v18.e().k(3, Boolean.TRUE);
                break;
            case 4:
                th6 th6Var = (th6) obj;
                if (!z) {
                    f3c f3cVar = th6Var.n;
                    if (f3cVar == null || !f3cVar.e.h) {
                        f3c f3cVar2 = (f3c) view;
                        boolean z3 = f3cVar2.e.h;
                        f3cVar2.setChecked(!z3);
                        th6Var.l0(z3);
                        f3c f3cVar3 = th6Var.n;
                        if (f3cVar3 != null) {
                            if (f3cVar2.e.h) {
                                f3cVar3.setChecked(false);
                                th6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                th6Var.r.setVisibility(8);
                                break;
                            } else if (th6Var.e == null) {
                                f3cVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i3 = -th6Var.Q;
                        th6Var.Q = i3;
                        cm.D3(i3, f3cVar, null);
                        break;
                    }
                }
                break;
            case 5:
                xl8 xl8Var = (xl8) obj;
                boolean z4 = !z;
                ep7 s1 = ep7.s1(xl8Var.g2);
                if (s1.W3 != z4) {
                    SharedPreferences.Editor edit2 = s1.d4.edit();
                    s1.W3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(v18.p3, new Object[0]);
                }
                new d51(xl8Var.G0, xl8Var.f0).I(R.raw.chats_infotip, on6.M0(!z ? 2131744028 : 2131744031, null), on6.M0(!z ? 2131744029 : 2131744032, null)).j();
                sl8 sl8Var = xl8Var.X0;
                if (sl8Var != null) {
                    sl8Var.a();
                    break;
                }
                break;
            default:
                sl8 sl8Var2 = (sl8) obj;
                wl6 wl6Var = wl6.Q;
                if (wl6Var != null) {
                    wl6Var.D(!z);
                }
                sl8 sl8Var3 = sl8Var2.x.X0;
                if (sl8Var3 != null) {
                    sl8Var3.a();
                    break;
                }
                break;
        }
    }
}
