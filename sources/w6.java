// default package

import android.content.SharedPreferences;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        vc7 vc7Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (r7Var.y() && z) {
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
                if (!z && (vc7Var = chatActivityEnterView.P0) != null) {
                    vc7Var.f(!K1);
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
                v22 v22Var = (v22) obj;
                e eVar = v22Var.n1;
                if (v22Var.c2 != 0) {
                    v22Var.g3.p0();
                    v22Var.dismiss();
                    break;
                } else {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    ai8 ai8Var = new ai8(hashMap, arrayList, 0, true, (yv1) eVar);
                    sm4 sm4Var = new sm4((uv7) v22Var, hashMap, arrayList, (byte) 5);
                    sh8 sh8Var = ai8Var.a;
                    sh8Var.w0 = sm4Var;
                    sh8 sh8Var2 = ai8Var.b;
                    sh8Var2.w0 = sm4Var;
                    sh8Var.x0 = new f98((Object) ai8Var, (byte) 4);
                    sh8Var2.x0 = new mk4(ai8Var);
                    int i = v22Var.Z2;
                    boolean z2 = v22Var.a3;
                    sh8Var.s0(i, z2);
                    sh8Var2.s0(i, z2);
                    if (z) {
                        eVar.showAsSheet(ai8Var);
                    } else {
                        eVar.presentFragment(ai8Var);
                    }
                    v22Var.dismiss();
                    break;
                }
            case 3:
                oje ojeVar = (oje) obj;
                for (int i2 = 0; i2 < 2; i2++) {
                    fc2 fc2Var = ((fc2[]) ojeVar.b)[i2];
                    ((ec2) fc2Var.d).a(fc2Var == view, true);
                }
                fna.l1 = z;
                SharedPreferences.Editor edit = gj7.g1().edit();
                edit.putBoolean("useThreeLinesLayout", fna.l1);
                edit.apply();
                yv7.e().k(3, Boolean.TRUE);
                break;
            case 4:
                sc6 sc6Var = (sc6) obj;
                if (!z) {
                    xfe xfeVar = sc6Var.n;
                    if (xfeVar == null || !xfeVar.e.h) {
                        xfe xfeVar2 = (xfe) view;
                        boolean z3 = xfeVar2.e.h;
                        xfeVar2.setChecked(!z3);
                        sc6Var.m0(z3);
                        xfe xfeVar3 = sc6Var.n;
                        if (xfeVar3 != null) {
                            if (xfeVar2.e.h) {
                                xfeVar3.setChecked(false);
                                sc6Var.n.setCheckBoxIcon(R.drawable.permission_locked);
                                sc6Var.r.setVisibility(8);
                                break;
                            } else if (sc6Var.e == null) {
                                xfeVar3.setCheckBoxIcon(0);
                                break;
                            }
                        }
                    } else {
                        int i3 = -sc6Var.Q;
                        sc6Var.Q = i3;
                        nm.F3(i3, xfeVar, null);
                        break;
                    }
                }
                break;
            case 5:
                bf8 bf8Var = (bf8) obj;
                boolean z4 = !z;
                gj7 w1 = gj7.w1(bf8Var.g2);
                if (w1.W3 != z4) {
                    SharedPreferences.Editor edit2 = w1.d4.edit();
                    w1.W3 = z4;
                    edit2.putBoolean("storyQualityFull", z4).apply();
                    w1.getNotificationCenter().k(yv7.s3, new Object[0]);
                }
                new u41(bf8Var.G0, bf8Var.f0).I(R.raw.chats_infotip, ki6.M0(!z ? 2131743957 : 2131743960, null), ki6.M0(!z ? 2131743958 : 2131743961, null)).j();
                we8 we8Var = bf8Var.X0;
                if (we8Var != null) {
                    we8Var.a();
                    break;
                }
                break;
            default:
                we8 we8Var2 = (we8) obj;
                sg6 sg6Var = sg6.Q;
                if (sg6Var != null) {
                    sg6Var.D(!z);
                }
                we8 we8Var3 = we8Var2.x.X0;
                if (we8Var3 != null) {
                    we8Var3.a();
                    break;
                }
                break;
        }
    }
}
