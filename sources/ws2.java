// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ws2 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht2 b;

    public /* synthetic */ ws2(ht2 ht2Var, byte b) {
        this.a = b;
        this.b = ht2Var;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 2;
        int i = 0;
        ht2 ht2Var = this.b;
        switch (b) {
            case 0:
                ht2Var.A0((ArrayList) obj, true);
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    g09.v((FrameLayout) ht2Var.b, ht2Var.K0, tL_error, false);
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ht2Var.q1.setLoading(false);
                if (tL_error2 == null) {
                    if (arrayList != null) {
                        ht2Var.J1 = arrayList;
                        if (!arrayList.isEmpty()) {
                            ht2Var.v1.d.j3.O(false);
                            ht2Var.m1.E(2);
                            break;
                        } else {
                            rw2.v(null, 2131751828, new w51((FrameLayout) ht2Var.b, ht2Var.K0), R.raw.info, 36);
                            break;
                        }
                    }
                } else {
                    g09.v((FrameLayout) ht2Var.b, ht2Var.K0, tL_error2, false);
                    break;
                }
                break;
            case 3:
                int i2 = ht2.O1;
                ht2Var.A0((ArrayList) obj, false);
                break;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                int i3 = ht2.O1;
                arrayList2.add(zae.G(99, Math.min(an.M(176.0f) + an.m, (int) (an.q.y * 0.25f))));
                arrayList2.add(zae.G(0, an.M(56.0f)));
                String M0 = oo6.M0(2131751772, null);
                zae zaeVar = new zae(39);
                zaeVar.d = 101;
                zaeVar.m = M0;
                zaeVar.A = 0;
                zaeVar.N(ht2Var.p1);
                arrayList2.add(zaeVar);
                arrayList2.add(zae.D(2, oo6.M0(2131751771, null)));
                pt2 pt2Var = ht2Var.F1;
                if (pt2Var.n && pt2Var.l == 1 && pt2Var.j.size() == 1) {
                    arrayList2.add(zae.u(3, oo6.M0(2131751827, null)));
                    pt2Var.c(arrayList2);
                    arrayList2.add(zae.G(5, an.M(14.33f)));
                } else {
                    int i4 = pt2Var.l;
                    if (i4 > 0) {
                        int i5 = pt2Var.p;
                        String M02 = i4 == i5 ? oo6.M0(2131751818, null) : oo6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        String num = i5 > 0 ? Integer.toString(i5) : null;
                        int i6 = us2.b;
                        zae M = zae.M(us2.class);
                        M.d = 100;
                        M.k = R.drawable.filled_requests_24;
                        M.m = M02;
                        M.o = num;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(zae.G(5, an.M(14.33f)));
                    }
                }
                e4f v = wp7.w1(ht2Var.a).v(ht2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (arrayList6.isEmpty()) {
                    z = false;
                } else {
                    arrayList2.add(zae.u(21, oo6.M0(2131751801, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(lt2.i((bp7) obj3, ht2Var));
                    }
                    z = true;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(zae.G(22, an.M(12.0f)));
                    }
                    arrayList2.add(zae.u(23, oo6.M0(2131751798, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(lt2.i((bp7) obj4, ht2Var));
                    }
                    z = true;
                }
                if (arrayList4.isEmpty()) {
                    z2 = z;
                } else {
                    if (z) {
                        arrayList2.add(zae.G(24, an.M(12.0f)));
                    }
                    arrayList2.add(zae.u(25, oo6.M0(2131751799, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(lt2.i((bp7) obj5, ht2Var));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(zae.G(26, an.M(12.0f)));
                    }
                    arrayList2.add(zae.u(27, oo6.M0(2131751796, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(lt2.i((bp7) obj6, ht2Var));
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                int i10 = ht2.O1;
                pt2 pt2Var2 = ht2Var.F1;
                arrayList7.add(zae.G(99, (int) (an.q.y * 0.35f)));
                arrayList7.add(zae.G(0, an.M(48.0f)));
                if (xg2.w(2, ht2Var.o1)) {
                    arrayList7.add(zae.D(1, an.I2(an.S2(oo6.M0(2131751817, null), -1, 0, new ys2(ht2Var, b2), null), true)));
                } else {
                    arrayList7.add(zae.D(1, oo6.M0(2131751816, null)));
                }
                arrayList7.add(zae.j(2, ht2Var.E1));
                arrayList7.add(zae.u(3, oo6.G(pt2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                pt2Var2.c(arrayList7);
                break;
        }
    }
}
