// default package

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wt0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ wt0(du0 du0Var, bvb bvbVar, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = du0Var;
        this.e = bvbVar;
        this.f = twoStepVerificationActivity;
        this.h = activity;
        this.b = z;
        this.c = j;
        this.n = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        ArrayList arrayList5;
        switch (this.a) {
            case 0:
                ((du0) this.d).B0((bvb) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                ut6 ut6Var = (ut6) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z2 = this.b;
                ArrayList arrayList7 = (ArrayList) this.f;
                ArrayList arrayList8 = (ArrayList) this.h;
                xj6 xj6Var = (xj6) this.n;
                long j = this.c;
                ut6Var.getMessagesController().o4(arrayList6, z2);
                ut6Var.getMessagesController().h4(arrayList7, z2);
                int size = arrayList8.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    n57 n57Var = (n57) arrayList8.get(i);
                    SparseArray sparseArray = (SparseArray) xj6Var.f(n57.E0(n57Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(n57Var.j1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            n57 n57Var2 = (n57) arrayList.get(i2);
                            n57Var2.C = n57Var;
                            n57Var2.m();
                            b9c b9cVar = n57Var2.k.action;
                            if (b9cVar instanceof mbc) {
                                n57Var2.r0(null, null);
                            } else if (b9cVar instanceof fac) {
                                n57Var2.n0(null);
                            } else if (b9cVar instanceof hbc) {
                                n57Var2.q0(null, false);
                            } else if (b9cVar instanceof ibc) {
                                n57Var2.q0(null, z);
                            }
                            i2++;
                            z = true;
                        }
                        z3 = true;
                    }
                    i++;
                    z = true;
                }
                if (z3) {
                    ut6Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList8, xj6Var);
                    return;
                }
                return;
            case 2:
                b27 b27Var = (b27) this.d;
                bvb bvbVar = (bvb) this.e;
                TLObject tLObject = (TLObject) this.n;
                inb inbVar = (inb) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                d27 d27Var = (d27) this.h;
                b27Var.getClass();
                if (bvbVar == null) {
                    vld vldVar = (vld) tLObject;
                    if (inbVar == null && z4) {
                        b27Var.a.put(j2, vldVar);
                    }
                }
                d27Var.run(tLObject, bvbVar);
                return;
            case 3:
                nva nvaVar = (nva) this.d;
                qjf qjfVar = (qjf) this.e;
                oqd oqdVar = (oqd) this.f;
                cwc cwcVar = (cwc) this.h;
                long j3 = this.c;
                h1d h1dVar = (h1d) this.n;
                boolean z5 = this.b;
                if (nvaVar.e) {
                    nvaVar.f(oqdVar, cwcVar, j3, h1dVar, z5, qjfVar);
                    return;
                } else {
                    nva.c("NO_BALANCE");
                    qjfVar.a(Boolean.FALSE, null);
                    return;
                }
            default:
                fcf fcfVar = (fcf) this.d;
                ccf ccfVar = (ccf) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                bvb bvbVar2 = (bvb) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (fcfVar) {
                    arrayList2 = ccfVar.b;
                    arrayList3 = ccfVar.d;
                    arrayList4 = ccfVar.c;
                    str = ccfVar.e;
                }
                if (tLObject2 instanceof vpd) {
                    ArrayList<h1d> arrayList9 = ((vpd) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList9.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((ujf) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), qaf.L0((h1d) arrayList4.get(i3), arrayList9.get(i3)), str);
                    }
                } else {
                    if (bvbVar2 == null) {
                        arrayList5 = arrayList3;
                    } else if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(bvbVar2.text)) {
                        int i4 = 0;
                        while (i4 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList2.get(i4)).intValue();
                            ujf ujfVar = (ujf) arrayList3.get(i4);
                            ArrayList arrayList10 = arrayList3;
                            String str2 = str;
                            qaf.z0(((h1d) arrayList4.get(i4)).text, null, str2, new mbf(fcfVar, ujfVar, z6, intValue, str2, j4, (byte) 1));
                            i4++;
                            arrayList3 = arrayList10;
                            str = str2;
                            arrayList4 = arrayList4;
                        }
                    } else {
                        arrayList5 = arrayList3;
                        if ("TO_LANG_INVALID".equals(bvbVar2.text)) {
                            fcfVar.U(j4, false);
                            jq7.e().k(jq7.Y4, 1, md6.M0(2131743297, null));
                        } else if ("QUOTA_EXCEEDED".equals(bvbVar2.text)) {
                            jq7.e().k(jq7.Y4, 1, md6.M0(2131743298, null));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((ujf) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, ccfVar.e);
                    }
                }
                synchronized (fcfVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public /* synthetic */ wt0(ut6 ut6Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, xj6 xj6Var, long j) {
        this.d = ut6Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = xj6Var;
        this.c = j;
    }

    public /* synthetic */ wt0(b27 b27Var, bvb bvbVar, TLObject tLObject, inb inbVar, boolean z, long j, d27 d27Var) {
        this.d = b27Var;
        this.e = bvbVar;
        this.n = tLObject;
        this.f = inbVar;
        this.b = z;
        this.c = j;
        this.h = d27Var;
    }

    public /* synthetic */ wt0(nva nvaVar, qjf qjfVar, oqd oqdVar, cwc cwcVar, long j, h1d h1dVar, boolean z) {
        this.d = nvaVar;
        this.e = qjfVar;
        this.f = oqdVar;
        this.h = cwcVar;
        this.c = j;
        this.n = h1dVar;
        this.b = z;
    }

    public /* synthetic */ wt0(fcf fcfVar, ccf ccfVar, TLObject tLObject, boolean z, bvb bvbVar, long j, HashSet hashSet) {
        this.d = fcfVar;
        this.f = ccfVar;
        this.n = tLObject;
        this.b = z;
        this.e = bvbVar;
        this.c = j;
        this.h = hashSet;
    }
}
