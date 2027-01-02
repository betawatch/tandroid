// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class yn2 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo2 b;

    public /* synthetic */ yn2(jo2 jo2Var, byte b) {
        this.a = b;
        this.b = jo2Var;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 2;
        int i = 0;
        jo2 jo2Var = this.b;
        switch (b) {
            case 0:
                jo2Var.A0((ArrayList) obj, true);
                break;
            case 1:
                bvb bvbVar = (bvb) obj2;
                if (bvbVar != null) {
                    qm8.v((FrameLayout) jo2Var.b, jo2Var.K0, bvbVar, false);
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                bvb bvbVar2 = (bvb) obj2;
                jo2Var.q1.setLoading(false);
                if (bvbVar2 == null) {
                    if (arrayList != null) {
                        jo2Var.J1 = arrayList;
                        if (!arrayList.isEmpty()) {
                            jo2Var.v1.d.j3.O(false);
                            jo2Var.m1.E(2);
                            break;
                        } else {
                            sr2.u(null, 2131751828, new d41((FrameLayout) jo2Var.b, jo2Var.K0), R.raw.info, 36);
                            break;
                        }
                    }
                } else {
                    qm8.v((FrameLayout) jo2Var.b, jo2Var.K0, bvbVar2, false);
                    break;
                }
                break;
            case 3:
                int i2 = jo2.O1;
                jo2Var.A0((ArrayList) obj, false);
                break;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                int i3 = jo2.O1;
                arrayList2.add(zef.G(99, Math.min(pm.M(176.0f) + pm.m, (int) (pm.q.y * 0.25f))));
                arrayList2.add(zef.G(0, pm.M(56.0f)));
                String M0 = md6.M0(2131751772, null);
                zef zefVar = new zef(39);
                zefVar.d = 101;
                zefVar.m = M0;
                zefVar.A = 0;
                zefVar.N(jo2Var.p1);
                arrayList2.add(zefVar);
                arrayList2.add(zef.D(2, md6.M0(2131751771, null)));
                ro2 ro2Var = jo2Var.F1;
                if (ro2Var.n && ro2Var.l == 1 && ro2Var.j.size() == 1) {
                    arrayList2.add(zef.u(3, md6.M0(2131751827, null)));
                    ro2Var.c(arrayList2);
                    arrayList2.add(zef.G(5, pm.M(14.33f)));
                } else {
                    int i4 = ro2Var.l;
                    if (i4 > 0) {
                        int i5 = ro2Var.p;
                        String M02 = i4 == i5 ? md6.M0(2131751818, null) : md6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        String num = i5 > 0 ? Integer.toString(i5) : null;
                        int i6 = wn2.b;
                        zef M = zef.M(wn2.class);
                        M.d = 100;
                        M.k = R.drawable.filled_requests_24;
                        M.m = M02;
                        M.o = num;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(zef.G(5, pm.M(14.33f)));
                    }
                }
                m7g v = rd7.w1(jo2Var.a).v(jo2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (arrayList6.isEmpty()) {
                    z = false;
                } else {
                    arrayList2.add(zef.u(21, md6.M0(2131751801, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(no2.i((wc7) obj3, jo2Var));
                    }
                    z = true;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(zef.G(22, pm.M(12.0f)));
                    }
                    arrayList2.add(zef.u(23, md6.M0(2131751798, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(no2.i((wc7) obj4, jo2Var));
                    }
                    z = true;
                }
                if (arrayList4.isEmpty()) {
                    z2 = z;
                } else {
                    if (z) {
                        arrayList2.add(zef.G(24, pm.M(12.0f)));
                    }
                    arrayList2.add(zef.u(25, md6.M0(2131751799, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(no2.i((wc7) obj5, jo2Var));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(zef.G(26, pm.M(12.0f)));
                    }
                    arrayList2.add(zef.u(27, md6.M0(2131751796, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(no2.i((wc7) obj6, jo2Var));
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                int i10 = jo2.O1;
                ro2 ro2Var2 = jo2Var.F1;
                arrayList7.add(zef.G(99, (int) (pm.q.y * 0.35f)));
                arrayList7.add(zef.G(0, pm.M(48.0f)));
                if (lc2.w(2, jo2Var.o1)) {
                    arrayList7.add(zef.D(1, pm.I2(pm.S2(md6.M0(2131751817, null), -1, 0, new ao2(jo2Var, b2), null), true)));
                } else {
                    arrayList7.add(zef.D(1, md6.M0(2131751816, null)));
                }
                arrayList7.add(zef.j(2, jo2Var.E1));
                arrayList7.add(zef.u(3, md6.G(ro2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                ro2Var2.c(arrayList7);
                break;
        }
    }
}
