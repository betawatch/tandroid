// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x14 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y14 b;

    public /* synthetic */ x14(y14 y14Var, byte b) {
        this.a = b;
        this.b = y14Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x01bd, code lost:
    
        if (r7.charAt(r10) <= 57343) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d7, code lost:
    
        if (r7.charAt(r10) != 9794) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.CharSequence] */
    @Override // xjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        LongSparseArray longSparseArray;
        int C1;
        int C12;
        byte b = this.a;
        int i = 0;
        y14 y14Var = this.b;
        switch (b) {
            case 0:
                y14Var.a((Runnable) obj, true);
                break;
            case 1:
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList = y14Var.s;
                LongSparseArray longSparseArray2 = y14Var.w;
                z14 z14Var = y14Var.x;
                d24 d24Var = z14Var.U;
                HashMap hashMap = ut6.e0(d24Var.g1).h0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (ArrayList arrayList3 : hashMap.values()) {
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList3.get(i2);
                        i2++;
                        dsb dsbVar = (dsb) obj2;
                        if (!hashSet.contains(Long.valueOf(dsbVar.id)) && n57.k4(dsbVar)) {
                            hashSet.add(Long.valueOf(dsbVar.id));
                            arrayList2.add(dsbVar);
                            longSparseArray2.put(dsbVar.id, dsbVar);
                        }
                    }
                }
                ArrayList arrayList4 = ut6.e0(d24Var.g1).w0[0];
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj3 = arrayList4.get(i3);
                    i3++;
                    vzc vzcVar = (vzc) obj3;
                    dsb dsbVar2 = vzcVar.cover;
                    if (dsbVar2 != null && !hashSet.contains(Long.valueOf(dsbVar2.id)) && n57.k4(vzcVar.cover)) {
                        hashSet.add(Long.valueOf(vzcVar.cover.id));
                        arrayList2.add(vzcVar.cover);
                        dsb dsbVar3 = vzcVar.cover;
                        longSparseArray2.put(dsbVar3.id, dsbVar3);
                    }
                    ArrayList<dsb> arrayList5 = vzcVar.covers;
                    if (arrayList5 != null) {
                        int size3 = arrayList5.size();
                        int i4 = i;
                        while (i4 < size3) {
                            dsb dsbVar4 = arrayList5.get(i4);
                            i4++;
                            dsb dsbVar5 = dsbVar4;
                            LongSparseArray longSparseArray3 = longSparseArray2;
                            if (hashSet.contains(Long.valueOf(dsbVar5.id)) || !n57.k4(dsbVar5)) {
                                longSparseArray = longSparseArray3;
                            } else {
                                hashSet.add(Long.valueOf(dsbVar5.id));
                                arrayList2.add(dsbVar5);
                                longSparseArray = longSparseArray3;
                                longSparseArray.put(dsbVar5.id, dsbVar5);
                            }
                            longSparseArray2 = longSparseArray;
                        }
                    }
                    longSparseArray2 = longSparseArray2;
                    i = 0;
                }
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                    y14Var.f.put(arrayList, z14Var.R);
                    y14Var.h.add(arrayList);
                }
                runnable.run();
                break;
            case 2:
                y14Var.a((Runnable) obj, false);
                break;
            case 3:
                ut6.e0(y14Var.x.U.g1).c2(false, y14Var.a, new aw1(y14Var, (Runnable) obj, (byte) 22));
                break;
            case 4:
                Runnable runnable2 = (Runnable) obj;
                z14 z14Var2 = y14Var.x;
                ArrayList arrayList6 = y14Var.s;
                if (y14Var.a.length() <= 14) {
                    HashMap hashMap2 = ut6.e0(z14Var2.U.g1).h0;
                    String str = y14Var.a;
                    int length = str.length();
                    int i5 = 0;
                    String str2 = str;
                    while (i5 < length) {
                        if (i5 < length - 1) {
                            if (str2.charAt(i5) == 55356) {
                                int i6 = i5 + 1;
                                if (str2.charAt(i6) >= 57339) {
                                    break;
                                }
                            }
                            if (str2.charAt(i5) == 8205) {
                                int i7 = i5 + 1;
                                if (str2.charAt(i7) != 9792) {
                                    break;
                                }
                                length -= 2;
                                str2 = TextUtils.concat(str2.subSequence(0, i5), str2.subSequence(i5 + 2, str2.length()));
                                i5--;
                                i5++;
                                str2 = str2;
                            }
                        }
                        if (str2.charAt(i5) == 65039) {
                            length--;
                            str2 = TextUtils.concat(str2.subSequence(0, i5), str2.subSequence(i5 + 1, str2.length()));
                            i5--;
                            i5++;
                            str2 = str2;
                        } else {
                            i5++;
                            str2 = str2;
                        }
                    }
                    ArrayList arrayList7 = hashMap2 != null ? (ArrayList) hashMap2.get(str2.toString()) : null;
                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                        arrayList6.addAll(arrayList7);
                        int size4 = arrayList7.size();
                        while (i < size4) {
                            dsb dsbVar6 = (dsb) arrayList7.get(i);
                            y14Var.w.put(dsbVar6.id, dsbVar6);
                            i++;
                        }
                        y14Var.f.put(arrayList6, z14Var2.R);
                        y14Var.h.add(arrayList6);
                    }
                }
                runnable2.run();
                break;
            case 5:
                Runnable runnable3 = (Runnable) obj;
                z14 z14Var3 = y14Var.x;
                d24 d24Var2 = z14Var3.U;
                int i8 = d24Var2.g1;
                HashMap hashMap3 = ut6.e0(d24Var2.g1).h0;
                if (hashMap3 != null && !hashMap3.isEmpty() && y14Var.a.length() > 1) {
                    String[] H0 = pm.H0();
                    if (!Arrays.equals(d24Var2.a1, H0)) {
                        ut6.e0(i8).P(H0, false);
                    }
                    d24Var2.a1 = H0;
                    ut6.e0(i8).X(d24Var2.a1, z14Var3.R, true, new st2((Object) y14Var, (Object) hashMap3, (Object) runnable3, (byte) 10), false);
                    break;
                } else {
                    runnable3.run();
                    break;
                }
                break;
            case 6:
                Runnable runnable4 = (Runnable) obj;
                HashMap hashMap4 = y14Var.d;
                HashMap hashMap5 = y14Var.e;
                ArrayList arrayList8 = y14Var.c;
                z14 z14Var4 = y14Var.x;
                d24 d24Var3 = z14Var4.U;
                ArrayList u0 = ut6.e0(d24Var3.g1).u0(0);
                int i9 = d24Var3.g1;
                rd7.w1(i9).y0(u0);
                int size5 = u0.size();
                for (int i10 = 0; i10 < size5; i10++) {
                    jpd jpdVar = (jpd) u0.get(i10);
                    int C13 = pm.C1(jpdVar.set.title, z14Var4.R);
                    if (C13 < 0) {
                        String str3 = jpdVar.set.short_name;
                        if (str3 != null && (C12 = pm.C1(str3, z14Var4.R)) >= 0 && (C12 == 0 || jpdVar.set.short_name.charAt(C12 - 1) == ' ')) {
                            arrayList8.add(jpdVar);
                            hashMap4.put(jpdVar, Boolean.TRUE);
                        }
                    } else if (C13 == 0 || jpdVar.set.title.charAt(C13 - 1) == ' ') {
                        arrayList8.add(jpdVar);
                        hashMap5.put(jpdVar, Integer.valueOf(C13));
                    }
                }
                ArrayList u02 = ut6.e0(i9).u0(3);
                rd7.w1(i9).y0(u02);
                int size6 = u02.size();
                while (i < size6) {
                    jpd jpdVar2 = (jpd) u02.get(i);
                    int C14 = pm.C1(jpdVar2.set.title, z14Var4.R);
                    if (C14 < 0) {
                        String str4 = jpdVar2.set.short_name;
                        if (str4 != null && (C1 = pm.C1(str4, z14Var4.R)) >= 0 && (C1 == 0 || jpdVar2.set.short_name.charAt(C1 - 1) == ' ')) {
                            arrayList8.add(jpdVar2);
                            hashMap4.put(jpdVar2, Boolean.TRUE);
                        }
                    } else if (C14 == 0 || jpdVar2.set.title.charAt(C14 - 1) == ' ') {
                        arrayList8.add(jpdVar2);
                        hashMap5.put(jpdVar2, Integer.valueOf(C14));
                    }
                    i++;
                }
                runnable4.run();
                break;
            default:
                Runnable runnable5 = (Runnable) obj;
                z14 z14Var5 = y14Var.x;
                if (lw3.d(z14Var5.R)) {
                    mce mceVar = new mce();
                    mceVar.emoticon = y14Var.a;
                    mceVar.hash = 0L;
                    z14Var5.P = ConnectionsManager.getInstance(z14Var5.U.g1).sendRequest(mceVar, new to0((Object) y14Var, (Object) mceVar, (Object) runnable5, (byte) 24));
                    break;
                } else {
                    runnable5.run();
                    break;
                }
        }
    }
}
