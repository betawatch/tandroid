// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v6(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        z97 z97Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (r7Var.y() && z) {
                    if (!r7Var.U) {
                        r7Var.U = true;
                        r7Var.r();
                    }
                }
                r6 r6Var = r7Var.c;
                if (r6Var != null) {
                    r6Var.o(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    m7 m7Var = r7Var.Q;
                    if (m7Var != null) {
                        m7Var.k(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.X7;
                bw1 bw1Var = chatActivityEnterView.p6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean E1 = chatActivityEnterView.E1();
                if (!z && (z97Var = chatActivityEnterView.M0) != null) {
                    z97Var.f(!E1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.o6 = !E1;
                    gl.r(bw1Var);
                    gl.e3(bw1Var, 500L);
                    break;
                }
                break;
            case 2:
                j22 j22Var = (j22) obj;
                e eVar = j22Var.k1;
                if (j22Var.Z1 != 0) {
                    j22Var.d3.L();
                    j22Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    ce8 ce8Var = new ce8(hashMap, arrayList, 0, true, (ov1) eVar);
                    v12 v12Var = new v12(j22Var, hashMap, arrayList);
                    ud8 ud8Var = ce8Var.a;
                    ud8Var.t0 = v12Var;
                    ud8 ud8Var2 = ce8Var.b;
                    ud8Var2.t0 = v12Var;
                    ud8Var.u0 = new sq3(ce8Var);
                    ud8Var2.u0 = new th4((Object) ce8Var, (byte) 28);
                    int i2 = j22Var.W2;
                    boolean z2 = j22Var.X2;
                    ud8Var.k0(i2, z2);
                    ud8Var2.k0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(ce8Var);
                    } else {
                        eVar.presentFragment(ce8Var);
                    }
                    j22Var.dismiss();
                    break;
                }
            case 3:
                stb stbVar = (stb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    rb2 rb2Var = ((rb2[]) stbVar.b)[i3];
                    ((qb2) rb2Var.d).a(rb2Var == view, true);
                }
                wja.l1 = z;
                SharedPreferences.Editor edit = fg7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", wja.l1);
                edit.apply();
                or7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                y86 y86Var = (y86) obj;
                if (!z) {
                    bqb bqbVar = y86Var.n;
                    if (bqbVar == null || !bqbVar.e.h) {
                        bqb bqbVar2 = (bqb) view;
                        boolean z3 = bqbVar2.e.h;
                        bqbVar2.setChecked(!z3);
                        y86Var.e0(z3);
                        bqb bqbVar3 = y86Var.n;
                        if (bqbVar3 != null) {
                            if (bqbVar2.e.h) {
                                bqbVar3.setChecked(false);
                                y86Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                y86Var.r.setVisibility(8);
                                break;
                            } else if (y86Var.e == null) {
                                bqbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -y86Var.N;
                        y86Var.N = i4;
                        gl.B3(i4, bqbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                ya8 ya8Var = (ya8) obj;
                boolean z4 = !z;
                fg7 s1 = fg7.s1(ya8Var.s2);
                if (s1.R3 != z4) {
                    SharedPreferences.Editor edit2 = s1.Y3.edit();
                    s1.R3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(or7.n3, new Object[0]);
                }
                new p31(ya8Var.S0, ya8Var.r0).I(R.raw.chats_infotip, ue6.M0(!z ? 2131744151 : 2131744154, null), ue6.M0(!z ? 2131744152 : 2131744155, null)).j();
                sa8 sa8Var = ya8Var.j1;
                if (sa8Var != null) {
                    sa8Var.a();
                    break;
                }
                break;
            default:
                sa8 sa8Var2 = (sa8) obj;
                cd6 cd6Var = cd6.N;
                if (cd6Var != null) {
                    cd6Var.D(!z);
                }
                sa8 sa8Var3 = sa8Var2.x.j1;
                if (sa8Var3 != null) {
                    sa8Var3.a();
                    break;
                }
                break;
        }
    }
}
