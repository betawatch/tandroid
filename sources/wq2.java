// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq2 implements vmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ir2 b;

    public /* synthetic */ wq2(ir2 ir2Var, byte b) {
        this.a = b;
        this.b = ir2Var;
    }

    @Override // vmc
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 2;
        int i = 0;
        ir2 ir2Var = this.b;
        switch (b) {
            case 0:
                ir2Var.z0((ArrayList) obj, true);
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    ft8.v((FrameLayout) ir2Var.b, ir2Var.H0, tL_error, false);
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ir2Var.n1.setLoading(false);
                if (tL_error2 == null) {
                    if (arrayList != null) {
                        ir2Var.G1 = arrayList;
                        if (!arrayList.isEmpty()) {
                            ir2Var.s1.d.h3.O(false);
                            ir2Var.j1.E(2);
                            break;
                        } else {
                            zu2.u(null, 2131751864, new m41((FrameLayout) ir2Var.b, ir2Var.H0), R.raw.info, 36);
                            break;
                        }
                    }
                } else {
                    ft8.v((FrameLayout) ir2Var.b, ir2Var.H0, tL_error2, false);
                    break;
                }
                break;
            case 3:
                int i2 = ir2.L1;
                ir2Var.z0((ArrayList) obj, false);
                break;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                int i3 = ir2.L1;
                arrayList2.add(kic.G(99, Math.min(bm.M(176.0f) + bm.m, (int) (bm.q.y * 0.25f))));
                arrayList2.add(kic.G(0, bm.M(56.0f)));
                String M0 = ki6.M0(2131751808, null);
                kic kicVar = new kic(39);
                kicVar.d = 101;
                kicVar.m = M0;
                kicVar.A = 0;
                kicVar.N(ir2Var.m1);
                arrayList2.add(kicVar);
                arrayList2.add(kic.D(2, ki6.M0(2131751807, null)));
                qr2 qr2Var = ir2Var.C1;
                if (qr2Var.n && qr2Var.l == 1 && qr2Var.j.size() == 1) {
                    arrayList2.add(kic.u(3, ki6.M0(2131751863, null)));
                    qr2Var.c(arrayList2);
                    arrayList2.add(kic.G(5, bm.M(14.33f)));
                } else {
                    int i4 = qr2Var.l;
                    if (i4 > 0) {
                        int i5 = qr2Var.p;
                        String M02 = i4 == i5 ? ki6.M0(2131751854, null) : ki6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        String num = i5 > 0 ? Integer.toString(i5) : null;
                        int i6 = uq2.b;
                        kic M = kic.M(uq2.class);
                        M.d = 100;
                        M.k = R.drawable.filled_requests_24;
                        M.m = M02;
                        M.o = num;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(kic.G(5, bm.M(14.33f)));
                    }
                }
                cia v = oj7.s1(ir2Var.a).v(ir2Var.k1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (arrayList6.isEmpty()) {
                    z = false;
                } else {
                    arrayList2.add(kic.u(21, ki6.M0(2131751837, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(mr2.i((si7) obj3, ir2Var));
                    }
                    z = true;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(kic.G(22, bm.M(12.0f)));
                    }
                    arrayList2.add(kic.u(23, ki6.M0(2131751834, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(mr2.i((si7) obj4, ir2Var));
                    }
                    z = true;
                }
                if (arrayList4.isEmpty()) {
                    z2 = z;
                } else {
                    if (z) {
                        arrayList2.add(kic.G(24, bm.M(12.0f)));
                    }
                    arrayList2.add(kic.u(25, ki6.M0(2131751835, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(mr2.i((si7) obj5, ir2Var));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(kic.G(26, bm.M(12.0f)));
                    }
                    arrayList2.add(kic.u(27, ki6.M0(2131751832, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(mr2.i((si7) obj6, ir2Var));
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                int i10 = ir2.L1;
                qr2 qr2Var2 = ir2Var.C1;
                arrayList7.add(kic.G(99, (int) (bm.q.y * 0.35f)));
                arrayList7.add(kic.G(0, bm.M(48.0f)));
                if (bf2.w(2, ir2Var.l1)) {
                    arrayList7.add(kic.D(1, bm.G2(bm.Q2(ki6.M0(2131751853, null), -1, 0, new yq2(ir2Var, b2), null), true)));
                } else {
                    arrayList7.add(kic.D(1, ki6.M0(2131751852, null)));
                }
                arrayList7.add(kic.j(2, ir2Var.B1));
                arrayList7.add(kic.u(3, ki6.G(qr2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                qr2Var2.c(arrayList7);
                break;
        }
    }
}
