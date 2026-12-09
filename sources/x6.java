// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        pc7 pc7Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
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
                    s6Var.o(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    o7 o7Var = t7Var.Q;
                    if (o7Var != null) {
                        o7Var.k(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.W7;
                xw1 xw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z && (pc7Var = chatActivityEnterView.M0) != null) {
                    pc7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.n6 = !D1;
                    bm.r(xw1Var);
                    bm.g3(xw1Var, 500L);
                    break;
                }
                break;
            case 2:
                f32 f32Var = (f32) obj;
                e eVar = f32Var.k1;
                if (f32Var.Z1 != 0) {
                    f32Var.d3.H();
                    f32Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    mh8 mh8Var = new mh8(hashMap, arrayList, 0, true, (kw1) eVar);
                    r22 r22Var = new r22(f32Var, hashMap, arrayList);
                    eh8 eh8Var = mh8Var.a;
                    eh8Var.t0 = r22Var;
                    eh8 eh8Var2 = mh8Var.b;
                    eh8Var2.t0 = r22Var;
                    eh8Var.u0 = new wr3((Object) mh8Var, (byte) 28);
                    eh8Var2.u0 = new so4((Object) mh8Var, (byte) 25);
                    int i2 = f32Var.W2;
                    boolean z2 = f32Var.X2;
                    eh8Var.k0(i2, z2);
                    eh8Var2.k0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(mh8Var);
                    } else {
                        eVar.presentFragment(mh8Var);
                    }
                    f32Var.dismiss();
                    break;
                }
            case 3:
                bxb bxbVar = (bxb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    oc2 oc2Var = ((oc2[]) bxbVar.b)[i3];
                    ((nc2) oc2Var.d).a(oc2Var == view, true);
                }
                bna.k1 = z;
                SharedPreferences.Editor edit = xi7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", bna.k1);
                edit.apply();
                dv7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                pb6 pb6Var = (pb6) obj;
                if (!z) {
                    ktb ktbVar = pb6Var.n;
                    if (ktbVar == null || !ktbVar.e.h) {
                        ktb ktbVar2 = (ktb) view;
                        boolean z3 = ktbVar2.e.h;
                        ktbVar2.setChecked(!z3);
                        pb6Var.e0(z3);
                        ktb ktbVar3 = pb6Var.n;
                        if (ktbVar3 != null) {
                            if (ktbVar2.e.h) {
                                ktbVar3.setChecked(false);
                                pb6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                pb6Var.r.setVisibility(8);
                                break;
                            } else if (pb6Var.e == null) {
                                ktbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -pb6Var.N;
                        pb6Var.N = i4;
                        bm.D3(i4, ktbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                ie8 ie8Var = (ie8) obj;
                boolean z4 = !z;
                xi7 s1 = xi7.s1(ie8Var.c2);
                if (s1.T3 != z4) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(dv7.p3, new Object[0]);
                }
                new m41(ie8Var.C0, ie8Var.b0).I(R.raw.chats_infotip, kh6.M0(!z ? 2131744094 : 2131744097, null), kh6.M0(!z ? 2131744095 : 2131744098, null)).j();
                de8 de8Var = ie8Var.T0;
                if (de8Var != null) {
                    de8Var.a();
                    break;
                }
                break;
            default:
                de8 de8Var2 = (de8) obj;
                sf6 sf6Var = sf6.N;
                if (sf6Var != null) {
                    sf6Var.D(!z);
                }
                de8 de8Var3 = de8Var2.x.T0;
                if (de8Var3 != null) {
                    de8Var3.a();
                    break;
                }
                break;
        }
    }
}
