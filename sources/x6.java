// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        cd7 cd7Var;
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
                    s6Var.n(((Integer) view.getTag()).intValue());
                    break;
                } else {
                    o7 o7Var = t7Var.Q;
                    if (o7Var != null) {
                        o7Var.l(((Integer) view.getTag()).intValue());
                        break;
                    }
                }
                break;
            case 1:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                int i = ChatActivityEnterView.U7;
                vw1 vw1Var = chatActivityEnterView.o6;
                chatActivityEnterView.N0 = System.currentTimeMillis();
                boolean D1 = chatActivityEnterView.D1();
                if (!z && (cd7Var = chatActivityEnterView.M0) != null) {
                    cd7Var.f(!D1);
                    chatActivityEnterView.M0 = null;
                    break;
                } else {
                    chatActivityEnterView.n6 = !D1;
                    bm.r(vw1Var);
                    bm.g3(vw1Var, 500L);
                    break;
                }
                break;
            case 2:
                b32 b32Var = (b32) obj;
                e eVar = b32Var.k1;
                if (b32Var.Z1 != 0) {
                    b32Var.d3.B0();
                    b32Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    ii8 ii8Var = new ii8(hashMap, arrayList, 0, true, (gw1) eVar);
                    n22 n22Var = new n22(b32Var, hashMap, arrayList);
                    ai8 ai8Var = ii8Var.a;
                    ai8Var.t0 = n22Var;
                    ai8 ai8Var2 = ii8Var.b;
                    ai8Var2.t0 = n22Var;
                    ai8Var.u0 = new xl4((Object) ii8Var, (byte) 27);
                    ai8Var2.u0 = new yl4((Object) ii8Var, (byte) 26);
                    int i2 = b32Var.W2;
                    boolean z2 = b32Var.X2;
                    ai8Var.l0(i2, z2);
                    ai8Var2.l0(i2, z2);
                    if (z) {
                        eVar.showAsSheet(ii8Var);
                    } else {
                        eVar.presentFragment(ii8Var);
                    }
                    b32Var.dismiss();
                    break;
                }
            case 3:
                syb sybVar = (syb) obj;
                for (int i3 = 0; i3 < 2; i3++) {
                    rc2 rc2Var = ((rc2[]) sybVar.b)[i3];
                    ((qc2) rc2Var.d).a(rc2Var == view, true);
                }
                hoa.l1 = z;
                SharedPreferences.Editor edit = mj7.e1().edit();
                edit.putBoolean("useThreeLinesLayout", hoa.l1);
                edit.apply();
                sv7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                nc6 nc6Var = (nc6) obj;
                if (!z) {
                    cvb cvbVar = nc6Var.n;
                    if (cvbVar == null || !cvbVar.e.h) {
                        cvb cvbVar2 = (cvb) view;
                        boolean z3 = cvbVar2.e.h;
                        cvbVar2.setChecked(!z3);
                        nc6Var.f0(z3);
                        cvb cvbVar3 = nc6Var.n;
                        if (cvbVar3 != null) {
                            if (cvbVar2.e.h) {
                                cvbVar3.setChecked(false);
                                nc6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                nc6Var.r.setVisibility(8);
                                break;
                            } else if (nc6Var.e == null) {
                                cvbVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i4 = -nc6Var.N;
                        nc6Var.N = i4;
                        bm.D3(i4, cvbVar, null);
                        break;
                    }
                }
                break;
            case 5:
                ff8 ff8Var = (ff8) obj;
                boolean z4 = !z;
                mj7 s1 = mj7.s1(ff8Var.d2);
                if (s1.T3 != z4) {
                    SharedPreferences.Editor edit2 = s1.a4.edit();
                    s1.T3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    s1.getNotificationCenter().k(sv7.p3, new Object[0]);
                }
                new m41(ff8Var.D0, ff8Var.c0).I(R.raw.chats_infotip, ii6.M0(!z ? 2131744064 : 2131744067, null), ii6.M0(!z ? 2131744065 : 2131744068, null)).j();
                af8 af8Var = ff8Var.U0;
                if (af8Var != null) {
                    af8Var.a();
                    break;
                }
                break;
            default:
                af8 af8Var2 = (af8) obj;
                qg6 qg6Var = qg6.N;
                if (qg6Var != null) {
                    qg6Var.D(!z);
                }
                af8 af8Var3 = af8Var2.x.U0;
                if (af8Var3 != null) {
                    af8Var3.a();
                    break;
                }
                break;
        }
    }
}
