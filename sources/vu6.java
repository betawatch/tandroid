// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class vu6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ vu6(as6 as6Var, boolean z, TLRPC.PhotoSize photoSize, z77 z77Var, TLRPC.Photo photo, boolean z2, TLRPC.Document document) {
        this.d = as6Var;
        this.b = z;
        this.e = photoSize;
        this.f = z77Var;
        this.h = photo;
        this.c = z2;
        this.n = document;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x02a5 A[LOOP:1: B:109:0x0235->B:117:0x02a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0436 A[LOOP:2: B:124:0x02c0->B:183:0x0436, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0516  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        boolean z;
        Runnable runnable;
        ArrayList[] arrayListArr;
        int i;
        String str2;
        cw6 cw6Var;
        String str3;
        ArrayList arrayList;
        int i2;
        int i3;
        String str4;
        int i4;
        int i5;
        lvb lvbVar;
        rzc rzcVar;
        String str5;
        int i6;
        int i7;
        dpd dpdVar;
        lvb lvbVar2;
        rzc rzcVar2;
        String str6;
        String str7;
        int i8;
        int i9;
        int i10;
        TLRPC.Document document;
        int i11;
        TLRPC.Document e;
        String W;
        dpd dpdVar2;
        b0b C;
        byte b = this.a;
        boolean z2 = true;
        Object obj = this.n;
        Object obj2 = this.h;
        boolean z3 = this.c;
        Object obj3 = this.f;
        boolean z4 = this.b;
        Object obj4 = this.e;
        Object obj5 = this.d;
        int i12 = 0;
        switch (b) {
            case 0:
                cw6 cw6Var2 = (cw6) obj5;
                Integer num = (Integer) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList[] arrayListArr2 = (ArrayList[]) obj2;
                Runnable runnable2 = (Runnable) obj;
                ArrayList arrayList3 = cw6Var2.w0[1];
                ArrayList arrayList4 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                int intValue = num == null ? arrayList2.size() > 5 ? 1 : arrayList2.size() > 2 ? 2 : 3 : num.intValue();
                int min = num == null ? Math.min(15, arrayList2.size()) : arrayList2.size();
                if (!zhf.h(cw6Var2.currentAccount).p() && !z4) {
                    z2 = false;
                }
                if (z3) {
                    str = zhf.h(cw6Var2.currentAccount).i0;
                    if (arrayListArr2[0] != null) {
                        if (str != null) {
                            dpdVar2 = cw6.e0(cw6Var2.currentAccount).r0(str);
                            if (dpdVar2 == null) {
                                dpdVar2 = cw6.e0(cw6Var2.currentAccount).p0(str);
                            }
                        } else {
                            dpdVar2 = null;
                        }
                        if (dpdVar2 != null) {
                            arrayListArr2[0].add(dpdVar2);
                        }
                    }
                } else {
                    str = null;
                }
                int i13 = 0;
                while (i13 < min) {
                    int i14 = i12;
                    String replace = ((yv6) arrayList2.get(i13)).a == null ? null : ((yv6) arrayList2.get(i13)).a.replace("️", "");
                    if (TextUtils.isEmpty(replace)) {
                        cw6Var = cw6Var2;
                        arrayList = arrayList3;
                        z = z2;
                        runnable = runnable2;
                        arrayListArr = arrayListArr2;
                        i = min;
                        str2 = str;
                    } else {
                        arrayList5.clear();
                        z = z2;
                        String str8 = "animated_";
                        if (wx3.i != null) {
                            runnable = runnable2;
                            arrayListArr = arrayListArr2;
                            int i15 = i14;
                            while (true) {
                                ArrayList arrayList6 = wx3.i;
                                i = min;
                                if (i15 < arrayList6.size()) {
                                    if (((String) arrayList6.get(i15)).startsWith("animated_")) {
                                        try {
                                            int i16 = i15;
                                            try {
                                                i11 = i16;
                                                try {
                                                    e = en.e(cw6Var2.currentAccount, Long.parseLong(((String) arrayList6.get(i15)).substring(9)));
                                                    W = z77.W(e, null, null);
                                                } catch (Exception unused) {
                                                }
                                            } catch (Exception unused2) {
                                                i11 = i16;
                                            }
                                        } catch (Exception unused3) {
                                        }
                                        if (e != null && W != null && W.replace("️", "").contains(replace) && (z || z77.A3(e))) {
                                            str2 = str;
                                            try {
                                                if (!hashSet.contains(Long.valueOf(e.id))) {
                                                    hashSet.add(Long.valueOf(e.id));
                                                    arrayList5.add(e);
                                                }
                                            } catch (Exception unused4) {
                                            }
                                            if (arrayList5.size() < intValue) {
                                                i15 = i11 + 1;
                                                str = str2;
                                                min = i;
                                            }
                                        }
                                        str2 = str;
                                        if (arrayList5.size() < intValue) {
                                        }
                                    }
                                    i11 = i15;
                                    str2 = str;
                                    if (arrayList5.size() < intValue) {
                                    }
                                }
                            }
                        } else {
                            runnable = runnable2;
                            arrayListArr = arrayListArr2;
                            i = min;
                        }
                        str2 = str;
                        if (arrayList5.size() < intValue && arrayListArr[i14] != null) {
                            int i17 = i14;
                            while (i17 < arrayListArr[i14].size()) {
                                dpd dpdVar3 = (dpd) arrayListArr[i14].get(i17);
                                if (dpdVar3 == null) {
                                    cw6Var = cw6Var2;
                                } else if (dpdVar3.packs != null) {
                                    int i18 = i14;
                                    cw6Var = cw6Var2;
                                    while (i18 < dpdVar3.packs.size()) {
                                        qzc qzcVar = dpdVar3.packs.get(i18);
                                        if (qzcVar != null) {
                                            i8 = i17;
                                            String str9 = qzcVar.emoticon;
                                            if (str9 == null || !str9.replace("️", "").contains(replace)) {
                                                str7 = str8;
                                            } else {
                                                int i19 = i14;
                                                i9 = i18;
                                                while (true) {
                                                    if (i19 < qzcVar.documents.size()) {
                                                        long longValue = qzcVar.documents.get(i19).longValue();
                                                        int i20 = i14;
                                                        qzc qzcVar2 = qzcVar;
                                                        while (true) {
                                                            if (i20 < dpdVar3.documents.size()) {
                                                                document = dpdVar3.documents.get(i20);
                                                                str7 = str8;
                                                                i10 = i19;
                                                                if (document == null || document.id != longValue) {
                                                                    i20++;
                                                                    str8 = str7;
                                                                    i19 = i10;
                                                                }
                                                            } else {
                                                                str7 = str8;
                                                                i10 = i19;
                                                                document = null;
                                                            }
                                                        }
                                                        if (document != null && document.attributes != null && !arrayList5.contains(document) && !hashSet.contains(Long.valueOf(document.id))) {
                                                            hashSet.add(Long.valueOf(document.id));
                                                            arrayList5.add(document);
                                                            if (arrayList5.size() < intValue) {
                                                            }
                                                        }
                                                        i19 = i10 + 1;
                                                        qzcVar = qzcVar2;
                                                        str8 = str7;
                                                    } else {
                                                        str7 = str8;
                                                    }
                                                }
                                                i18 = i9 + 1;
                                                i17 = i8;
                                                str8 = str7;
                                            }
                                        } else {
                                            str7 = str8;
                                            i8 = i17;
                                        }
                                        i9 = i18;
                                        i18 = i9 + 1;
                                        i17 = i8;
                                        str8 = str7;
                                    }
                                } else {
                                    cw6Var = cw6Var2;
                                    str3 = str8;
                                    i6 = i17;
                                    if (dpdVar3.documents != null) {
                                        int i21 = i14;
                                        while (i21 < dpdVar3.documents.size()) {
                                            TLRPC.Document document2 = dpdVar3.documents.get(i21);
                                            if (document2 == null || document2.attributes == null || arrayList5.contains(document2)) {
                                                i7 = i21;
                                            } else {
                                                int i22 = i14;
                                                while (true) {
                                                    if (i22 < document2.attributes.size()) {
                                                        jvb jvbVar = document2.attributes.get(i22);
                                                        i7 = i21;
                                                        if (jvbVar instanceof lvb) {
                                                            lvbVar2 = (lvb) jvbVar;
                                                        } else {
                                                            i22++;
                                                            i21 = i7;
                                                        }
                                                    } else {
                                                        i7 = i21;
                                                        lvbVar2 = null;
                                                    }
                                                }
                                                if (lvbVar2 != null && !TextUtils.isEmpty(lvbVar2.alt) && lvbVar2.alt.replace("️", "").contains(replace) && (z || lvbVar2.free || ((rzcVar2 = dpdVar3.set) != null && (str6 = rzcVar2.short_name) != null && str6.equals(str2)))) {
                                                    dpdVar = dpdVar3;
                                                    if (hashSet.contains(Long.valueOf(document2.id))) {
                                                        continue;
                                                    } else {
                                                        hashSet.add(Long.valueOf(document2.id));
                                                        arrayList5.add(document2);
                                                        if (arrayList5.size() >= intValue) {
                                                        }
                                                    }
                                                    dpdVar3 = dpdVar;
                                                    i21 = i7 + 1;
                                                }
                                            }
                                            dpdVar = dpdVar3;
                                            dpdVar3 = dpdVar;
                                            i21 = i7 + 1;
                                        }
                                    }
                                    if (arrayList5.size() >= intValue) {
                                        i17 = i6 + 1;
                                        cw6Var2 = cw6Var;
                                        str8 = str3;
                                    } else {
                                        if (arrayList5.size() < intValue && arrayList3 != null) {
                                            i4 = i14;
                                            while (i4 < arrayList3.size()) {
                                                szc szcVar = (szc) arrayList3.get(i4);
                                                if (szcVar != null) {
                                                    ArrayList<TLRPC.Document> arrayList7 = szcVar instanceof uzc ? ((uzc) szcVar).documents : szcVar.covers;
                                                    if (arrayList7 != null) {
                                                        int i23 = i14;
                                                        while (true) {
                                                            if (i23 < arrayList7.size()) {
                                                                TLRPC.Document document3 = arrayList7.get(i23);
                                                                i5 = i4;
                                                                if (document3 == null || document3.attributes == null || arrayList5.contains(document3)) {
                                                                    arrayList = arrayList3;
                                                                } else {
                                                                    int i24 = i14;
                                                                    arrayList = arrayList3;
                                                                    while (true) {
                                                                        if (i24 < document3.attributes.size()) {
                                                                            jvb jvbVar2 = document3.attributes.get(i24);
                                                                            int i25 = i24;
                                                                            if (jvbVar2 instanceof lvb) {
                                                                                lvbVar = (lvb) jvbVar2;
                                                                            } else {
                                                                                i24 = i25 + 1;
                                                                            }
                                                                        } else {
                                                                            lvbVar = null;
                                                                        }
                                                                    }
                                                                    if (lvbVar != null && !TextUtils.isEmpty(lvbVar.alt) && lvbVar.alt.replace("️", "").contains(replace) && ((z || lvbVar.free || ((rzcVar = szcVar.set) != null && (str5 = rzcVar.short_name) != null && str5.equals(str2))) && !hashSet.contains(Long.valueOf(document3.id)))) {
                                                                        hashSet.add(Long.valueOf(document3.id));
                                                                        arrayList5.add(document3);
                                                                        if (arrayList5.size() >= intValue) {
                                                                        }
                                                                    }
                                                                }
                                                                i23++;
                                                                i4 = i5;
                                                                arrayList3 = arrayList;
                                                            } else {
                                                                i5 = i4;
                                                                arrayList = arrayList3;
                                                            }
                                                        }
                                                        if (arrayList5.size() < intValue) {
                                                            i4 = i5 + 1;
                                                            arrayList3 = arrayList;
                                                        } else if (!arrayList5.isEmpty()) {
                                                            String str10 = ((yv6) arrayList2.get(i13)).b;
                                                            int i26 = i14;
                                                            while (i26 < arrayList5.size()) {
                                                                TLRPC.Document document4 = (TLRPC.Document) arrayList5.get(i26);
                                                                if (document4 != null) {
                                                                    yv6 yv6Var = new yv6();
                                                                    str4 = str3;
                                                                    StringBuilder sb = new StringBuilder(str4);
                                                                    i2 = i26;
                                                                    i3 = intValue;
                                                                    sb.append(document4.id);
                                                                    yv6Var.a = sb.toString();
                                                                    yv6Var.b = str10;
                                                                    arrayList4.add(yv6Var);
                                                                } else {
                                                                    i2 = i26;
                                                                    i3 = intValue;
                                                                    str4 = str3;
                                                                }
                                                                i26 = i2 + 1;
                                                                str3 = str4;
                                                                intValue = i3;
                                                            }
                                                        }
                                                    }
                                                }
                                                i5 = i4;
                                                arrayList = arrayList3;
                                                i4 = i5 + 1;
                                                arrayList3 = arrayList;
                                            }
                                        }
                                        arrayList = arrayList3;
                                        if (!arrayList5.isEmpty()) {
                                        }
                                    }
                                }
                                str3 = str8;
                                i6 = i17;
                                if (arrayList5.size() >= intValue) {
                                }
                            }
                        }
                        cw6Var = cw6Var2;
                        str3 = str8;
                        if (arrayList5.size() < intValue) {
                            i4 = i14;
                            while (i4 < arrayList3.size()) {
                            }
                        }
                        arrayList = arrayList3;
                        if (!arrayList5.isEmpty()) {
                        }
                    }
                    i13++;
                    i12 = i14;
                    intValue = intValue;
                    str = str2;
                    runnable2 = runnable;
                    z2 = z;
                    arrayListArr2 = arrayListArr;
                    min = i;
                    cw6Var2 = cw6Var;
                    arrayList3 = arrayList;
                }
                arrayList2.addAll(i12, arrayList4);
                runnable2.run();
                break;
            case 1:
                gg7 gg7Var = (gg7) obj5;
                jxb jxbVar = (jxb) obj3;
                e eVar = (e) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                if (((sf7) obj4).i(jxbVar)) {
                    sk.c0(gg7Var.currentAccount, jxbVar, eVar, tLMethod, Boolean.valueOf(z4 && !z3));
                    break;
                }
                break;
            case 2:
                as6 as6Var = (as6) obj5;
                TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) obj4;
                z77 z77Var = (z77) obj3;
                TLRPC.Photo photo = (TLRPC.Photo) obj2;
                TLRPC.Document document5 = (TLRPC.Document) obj;
                l5 l5Var = as6Var.a;
                HashMap hashMap = as6Var.d;
                if (z4) {
                    hashMap.put(le4.t(null, photoSize), z77Var);
                    le4.I(l5Var.a).Y(tq5.j(photoSize, photo), z77Var, "jpg", 3, 0);
                }
                if (z3) {
                    hashMap.put(le4.t(null, document5), z77Var);
                    le4.I(l5Var.a).a0(document5, z77Var, 3, 0);
                    break;
                }
                break;
            case 3:
                i47 i47Var = (i47) obj5;
                k47 k47Var = (k47) obj4;
                String str11 = (String) obj3;
                jxb jxbVar2 = (jxb) obj2;
                TLObject tLObject = (TLObject) obj;
                i47Var.w = false;
                i47Var.z = true;
                if (z4) {
                    pm.r(k47Var);
                }
                i47.l(i47Var.q, false, false);
                if (TextUtils.equals(str11, i47Var.t) && jxbVar2 == null) {
                    i47Var.z = true;
                    i47Var.h((rld) tLObject, str11, z3, false);
                    break;
                }
                break;
            default:
                zxa zxaVar = (zxa) obj5;
                TLObject tLObject2 = (TLObject) obj4;
                TLRPC.Document document6 = (TLRPC.Document) obj3;
                jxb jxbVar3 = (jxb) obj2;
                tie tieVar = (tie) obj;
                zxaVar.getClass();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (!loa.d(flb.b, tLObject2)) {
                        if (jxbVar3 != null) {
                            if (z4 && zxaVar.C2 != null && (C = l0b.v(zxaVar.a, false).C(zxaVar.R1, false)) != null) {
                                C.n(zxaVar.C2, !tieVar.unsave);
                            }
                            zxaVar.j().t(j41.W(jxbVar3.text), null).k(false);
                            break;
                        }
                    } else {
                        zxaVar.dismiss();
                        long q1 = zxaVar.q1();
                        if (!z4) {
                            l0b.v(zxaVar.a, false).M(q1);
                        }
                        if (q1 < 0) {
                            j41.b0(T).s(document6, rf6.M0(z3 ? 2131750138 : 2131750136, null), rf6.M0(z3 ? 2131750139 : 2131750137, null)).j();
                            break;
                        } else {
                            j41.b0(T).s(document6, rf6.M0(z3 ? 2131750001 : 2131749999, null), pm.S2(rf6.M0(z3 ? 2131750002 : 2131750000, null), -1, 0, T instanceof ProfileActivity ? null : new r99(q1, T), null)).k(true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ vu6(cw6 cw6Var, Integer num, ArrayList arrayList, boolean z, boolean z2, ArrayList[] arrayListArr, Runnable runnable) {
        this.d = cw6Var;
        this.e = num;
        this.f = arrayList;
        this.b = z;
        this.c = z2;
        this.h = arrayListArr;
        this.n = runnable;
    }

    public /* synthetic */ vu6(i47 i47Var, boolean z, k47 k47Var, String str, jxb jxbVar, TLObject tLObject, boolean z2) {
        this.d = i47Var;
        this.b = z;
        this.e = k47Var;
        this.f = str;
        this.h = jxbVar;
        this.n = tLObject;
        this.c = z2;
    }

    public /* synthetic */ vu6(gg7 gg7Var, sf7 sf7Var, jxb jxbVar, e eVar, TLMethod tLMethod, boolean z, boolean z2) {
        this.d = gg7Var;
        this.e = sf7Var;
        this.f = jxbVar;
        this.h = eVar;
        this.n = tLMethod;
        this.b = z;
        this.c = z2;
    }

    public /* synthetic */ vu6(zxa zxaVar, TLObject tLObject, boolean z, TLRPC.Document document, boolean z2, jxb jxbVar, tie tieVar) {
        this.d = zxaVar;
        this.e = tLObject;
        this.b = z;
        this.f = document;
        this.c = z2;
        this.h = jxbVar;
        this.n = tieVar;
    }
}
