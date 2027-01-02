// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class z5a implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ u6a b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ bvb d;
    public final /* synthetic */ a9c e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ n57 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLMethod s;

    public /* synthetic */ z5a(u6a u6aVar, bvb bvbVar, a9c a9cVar, TLObject tLObject, n57 n57Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = u6aVar;
        this.d = bvbVar;
        this.e = a9cVar;
        this.f = tLObject;
        this.h = n57Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06bb  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v87 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        a9c a9cVar;
        a9c a9cVar2;
        ?? r6;
        n57 n57Var;
        a9c a9cVar3;
        int i;
        TLMethod tLMethod;
        boolean z;
        u6a u6aVar;
        String str;
        int i2;
        TLMethod tLMethod2;
        char c;
        n57 n57Var2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        ?? r10;
        int i5;
        boolean z4;
        int i6;
        u6a u6aVar2;
        String str2;
        ArrayList arrayList;
        boolean z5;
        k8d k8dVar;
        TLMethod tLMethod3;
        ArrayList<e2d> arrayList2;
        agc agcVar;
        long j;
        boolean z6;
        a9c a9cVar4;
        u6a u6aVar3;
        ArrayList arrayList3;
        boolean z7;
        switch (this.a) {
            case 0:
                u6a u6aVar4 = this.b;
                bvb bvbVar = this.d;
                a9c a9cVar5 = this.e;
                TLObject tLObject = this.f;
                n57 n57Var3 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z8 = this.c;
                TLMethod tLMethod4 = this.s;
                if (bvbVar != null) {
                    sk.c0(u6aVar4.currentAccount, bvbVar, null, tLMethod4, new Object[0]);
                    u6aVar4.h0(a9cVar5.id, z8);
                    u6aVar4.k0(n57Var3);
                    break;
                } else {
                    String str4 = a9cVar5.attachPath;
                    k8d k8dVar2 = (k8d) tLObject;
                    ArrayList<e2d> arrayList4 = k8dVar2.updates;
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        e2d e2dVar = arrayList4.get(i7);
                        if (e2dVar instanceof c4d) {
                            a9cVar2 = ((c4d) e2dVar).message;
                        } else if (e2dVar instanceof z3d) {
                            a9cVar2 = ((z3d) e2dVar).message;
                        } else if (e2dVar instanceof n5d) {
                            a9cVar2 = ((n5d) e2dVar).message;
                        } else if (e2dVar instanceof i6d) {
                            p29.f(u6aVar4.currentAccount).j(e2dVar, n57.O1(a9cVar5), n57.N1(a9cVar5));
                            a9cVar2 = ((i6d) e2dVar).message;
                        }
                        a9cVar = a9cVar2;
                        if (a9cVar != null) {
                            uo5.S(a9cVar);
                            u6aVar4.y0(n57Var3, a9cVar, a9cVar.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new u4a(u6aVar4, k8dVar2, a9cVar5, z8, (byte) 0));
                        break;
                    }
                    a9cVar = null;
                    if (a9cVar != null) {
                    }
                    Utilities.d.b(new u4a(u6aVar4, k8dVar2, a9cVar5, z8, (byte) 0));
                }
            default:
                u6a u6aVar5 = this.b;
                boolean z9 = this.c;
                bvb bvbVar2 = this.d;
                a9c a9cVar6 = this.e;
                TLObject tLObject2 = this.f;
                n57 n57Var4 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLMethod tLMethod5 = this.s;
                if (bvbVar2 == null) {
                    int i8 = a9cVar6.id;
                    ArrayList arrayList5 = new ArrayList();
                    boolean z10 = a9cVar6.date == 2147483646;
                    if (tLObject2 instanceof o8d) {
                        o8d o8dVar = (o8d) tLObject2;
                        i2 = i8;
                        u6aVar5.y0(n57Var4, null, o8dVar.id, Collections.singletonList(null), false, -1, hashMap2);
                        u6a u6aVar6 = u6aVar5;
                        int t1 = n57Var4.t1();
                        int i9 = o8dVar.id;
                        a9cVar6.id = i9;
                        a9cVar6.local_id = i9;
                        a9cVar6.date = o8dVar.date;
                        a9cVar6.entities = o8dVar.entities;
                        a9cVar6.out = o8dVar.out;
                        if ((o8dVar.flags & 33554432) != 0) {
                            a9cVar6.ttl_period = o8dVar.ttl_period;
                            a9cVar6.flags |= 33554432;
                        }
                        fec fecVar = o8dVar.media;
                        if (fecVar != null) {
                            a9cVar6.media = fecVar;
                            a9cVar6.flags |= 512;
                            uo5.S(a9cVar6);
                        }
                        fec fecVar2 = o8dVar.media;
                        if (((fecVar2 instanceof oec) || (fecVar2 instanceof wec)) && !TextUtils.isEmpty(o8dVar.message)) {
                            a9cVar6.message = o8dVar.message;
                        }
                        if (!a9cVar6.entities.isEmpty()) {
                            a9cVar6.flags |= 128;
                        }
                        Integer num = (Integer) u6aVar6.getMessagesController().V.get(Long.valueOf(a9cVar6.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(u6aVar6.getMessagesStorage().W(a9cVar6.dialog_id, a9cVar6.out));
                            u6aVar6.getMessagesController().V.put(Long.valueOf(a9cVar6.dialog_id), num);
                        }
                        a9cVar6.unread = num.intValue() < a9cVar6.id;
                        Utilities.d.b(new iy9(u6aVar6, o8dVar, (byte) 5));
                        arrayList5.add(a9cVar6);
                        tLMethod2 = tLMethod5;
                        c = 5;
                        i4 = t1;
                        n57Var2 = n57Var4;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        u6aVar3 = u6aVar6;
                    } else {
                        i2 = i8;
                        u6a u6aVar7 = u6aVar5;
                        if (tLObject2 instanceof k8d) {
                            k8d k8dVar3 = (k8d) tLObject2;
                            ArrayList<e2d> arrayList6 = k8dVar3.updates;
                            ArrayList arrayList7 = new ArrayList();
                            boolean z11 = z9;
                            c = 5;
                            k8d k8dVar4 = k8dVar3;
                            a9c a9cVar7 = null;
                            xj6 xj6Var = null;
                            int i10 = 0;
                            while (i10 < arrayList6.size()) {
                                e2d e2dVar2 = arrayList6.get(i10);
                                boolean z12 = z11;
                                if (e2dVar2 instanceof l5d) {
                                    l5d l5dVar = (l5d) e2dVar2;
                                    a9c a9cVar8 = l5dVar.message;
                                    str2 = str5;
                                    if (a9cVar8.action != null) {
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        k8dVar = k8dVar4;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                        z11 = z12;
                                        i10++;
                                        arrayList6 = arrayList2;
                                        tLMethod5 = tLMethod3;
                                        str5 = str2;
                                        arrayList7 = arrayList;
                                        k8dVar4 = k8dVar;
                                        z10 = z5;
                                    } else {
                                        arrayList5.add(a9cVar8);
                                        Utilities.d.b(new p4a(u6aVar7, l5dVar, (byte) 0));
                                        arrayList6.remove(i10);
                                        i10--;
                                        z5 = z10;
                                        k8dVar = k8dVar4;
                                        z11 = z12;
                                        a9cVar7 = a9cVar8;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                        arrayList = arrayList7;
                                        i10++;
                                        arrayList6 = arrayList2;
                                        tLMethod5 = tLMethod3;
                                        str5 = str2;
                                        arrayList7 = arrayList;
                                        k8dVar4 = k8dVar;
                                        z10 = z5;
                                    }
                                } else {
                                    str2 = str5;
                                    if (e2dVar2 instanceof k5d) {
                                        k5d k5dVar = (k5d) e2dVar2;
                                        a9cVar7 = d44.b(k5dVar.message);
                                        arrayList5.add(a9cVar7);
                                        arrayList7.add(k5dVar.message);
                                        arrayList6.remove(i10);
                                        i10--;
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        k8dVar = k8dVar4;
                                        z11 = z12;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                    } else {
                                        if (e2dVar2 instanceof i5d) {
                                            i5d i5dVar = (i5d) e2dVar2;
                                            ArrayList arrayList8 = arrayList7;
                                            long W1 = rd7.W1(i5dVar);
                                            jlb O0 = u6aVar7.getMessagesController().O0(Long.valueOf(W1));
                                            if (!(O0 == null || O0.megagroup) || (agcVar = i5dVar.message.reply_to) == null || (agcVar.reply_to_top_id == 0 && agcVar.reply_to_msg_id == 0)) {
                                                j = W1;
                                                z6 = true;
                                            } else {
                                                if (xj6Var == null) {
                                                    xj6Var = new xj6();
                                                }
                                                j = W1;
                                                long E0 = n57.E0(i5dVar.message);
                                                SparseArray sparseArray = (SparseArray) xj6Var.f(E0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    xj6Var.k(E0, sparseArray);
                                                }
                                                agc agcVar2 = i5dVar.message.reply_to;
                                                int i11 = agcVar2.reply_to_top_id;
                                                if (i11 == 0) {
                                                    i11 = agcVar2.reply_to_msg_id;
                                                }
                                                xfc xfcVar = (xfc) sparseArray.get(i11);
                                                if (xfcVar == null) {
                                                    xfcVar = new yfc();
                                                    sparseArray.put(i11, xfcVar);
                                                }
                                                ylc ylcVar = i5dVar.message.from_id;
                                                if (ylcVar != null) {
                                                    xfcVar.recent_repliers.add(0, ylcVar);
                                                }
                                                z6 = true;
                                                xfcVar.replies++;
                                            }
                                            xj6 xj6Var2 = xj6Var;
                                            a9c a9cVar9 = i5dVar.message;
                                            arrayList5.add(a9cVar9);
                                            Utilities.d.b(new q4a(u6aVar7, i5dVar, (byte) 0));
                                            arrayList6.remove(i10);
                                            i10--;
                                            if (i5dVar.message.pinned) {
                                                z5 = z10;
                                                k8dVar = k8dVar4;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                a9cVar4 = a9cVar9;
                                                long j2 = j;
                                                arrayList = arrayList8;
                                                Utilities.d.b(new r4a(u6aVar7, i5dVar, j2, (byte) 0));
                                            } else {
                                                z5 = z10;
                                                k8dVar = k8dVar4;
                                                arrayList = arrayList8;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                a9cVar4 = a9cVar9;
                                            }
                                            xj6Var = xj6Var2;
                                            a9cVar7 = a9cVar4;
                                        } else {
                                            arrayList = arrayList7;
                                            z5 = z10;
                                            k8dVar = k8dVar4;
                                            tLMethod3 = tLMethod5;
                                            arrayList2 = arrayList6;
                                            if (e2dVar2 instanceof n5d) {
                                                n5d n5dVar = (n5d) e2dVar2;
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 < arrayList5.size()) {
                                                        if (((a9c) arrayList5.get(i12)).id == n5dVar.message.id) {
                                                            arrayList5.remove(i12);
                                                        } else {
                                                            i12++;
                                                        }
                                                    }
                                                }
                                                a9cVar7 = n5dVar.message;
                                                arrayList5.add(a9cVar7);
                                                arrayList2.remove(i10);
                                                i10--;
                                                z11 = true;
                                            } else {
                                                if (e2dVar2 instanceof i6d) {
                                                    p29.f(u6aVar7.currentAccount).j(e2dVar2, n57.O1(n57Var4.k), n57.N1(n57Var4.k));
                                                    a9cVar7 = ((i6d) e2dVar2).message;
                                                    arrayList5.add(a9cVar7);
                                                    arrayList2.remove(i10);
                                                    i10--;
                                                } else if (e2dVar2 instanceof s3d) {
                                                    s3d s3dVar = (s3d) e2dVar2;
                                                    if (n57.E0(n57Var4.k) == pth.n(s3dVar.peer)) {
                                                        ArrayList<Integer> arrayList9 = s3dVar.messages;
                                                        int size = arrayList9.size();
                                                        int i13 = 0;
                                                        while (i13 < size) {
                                                            Integer num2 = arrayList9.get(i13);
                                                            i13++;
                                                            int intValue = num2.intValue();
                                                            ArrayList<Integer> arrayList10 = arrayList9;
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= arrayList5.size()) {
                                                                    break;
                                                                } else if (((a9c) arrayList5.get(i14)).id == intValue) {
                                                                    arrayList5.remove(i14);
                                                                } else {
                                                                    i14++;
                                                                }
                                                            }
                                                            arrayList9 = arrayList10;
                                                        }
                                                        arrayList2.remove(i10);
                                                        i10--;
                                                    }
                                                }
                                                z11 = z12;
                                            }
                                        }
                                        z11 = false;
                                    }
                                    i10++;
                                    arrayList6 = arrayList2;
                                    tLMethod5 = tLMethod3;
                                    str5 = str2;
                                    arrayList7 = arrayList;
                                    k8dVar4 = k8dVar;
                                    z10 = z5;
                                }
                            }
                            ArrayList arrayList11 = arrayList7;
                            boolean z13 = z11;
                            String str6 = str5;
                            boolean z14 = z10;
                            k8d k8dVar5 = k8dVar4;
                            tLMethod2 = tLMethod5;
                            ArrayList<e2d> arrayList12 = arrayList6;
                            if (arrayList11.isEmpty()) {
                                r10 = 1;
                            } else {
                                r10 = 1;
                                u6aVar7.getMessagesStorage().l1(arrayList11, true);
                            }
                            if (xj6Var != null) {
                                u6aVar7.getMessagesStorage().g1(null, null, xj6Var, r10);
                                jq7 notificationCenter = u6aVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r10] = null;
                                i5 = 2;
                                objArr[2] = xj6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i5 = 2;
                            }
                            if (a9cVar7 != null) {
                                n57.E0(a9cVar7);
                                if (z14 && a9cVar7.date != 2147483646) {
                                    z13 = false;
                                }
                                uo5.S(a9cVar7);
                                if (!z13) {
                                    Integer num3 = (Integer) u6aVar7.getMessagesController().V.get(Long.valueOf(a9cVar7.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(u6aVar7.getMessagesStorage().W(a9cVar7.dialog_id, a9cVar7.out));
                                        u6aVar7.getMessagesController().V.put(Long.valueOf(a9cVar7.dialog_id), num3);
                                    }
                                    a9cVar7.unread = num3.intValue() < a9cVar7.id ? r10 : false;
                                }
                                a9c a9cVar10 = n57Var4.k;
                                a9cVar10.post_author = a9cVar7.post_author;
                                if ((a9cVar7.flags & 33554432) != 0) {
                                    a9cVar10.ttl_period = a9cVar7.ttl_period;
                                    a9cVar10.flags |= 33554432;
                                }
                                a9cVar10.entities = a9cVar7.entities;
                                int i15 = a9cVar7.quick_reply_shortcut_id;
                                a9cVar10.quick_reply_shortcut_id = i15;
                                if (i15 != 0) {
                                    a9cVar10.flags |= TLObject.FLAG_30;
                                }
                                a9c a9cVar11 = a9cVar7;
                                i3 = i5;
                                u6aVar7.y0(n57Var4, a9cVar11, a9cVar7.id, Collections.singletonList(str6), false, -1, hashMap2);
                                u6aVar2 = u6aVar7;
                                n57Var2 = n57Var4;
                                i6 = n57Var2.t1();
                                a9cVar6.id = a9cVar11.id;
                                z4 = false;
                            } else {
                                boolean z15 = r10;
                                n57Var2 = n57Var4;
                                i3 = i5;
                                if (i21.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i16 = 0; i16 < arrayList12.size(); i16++) {
                                        sb.append(arrayList12.get(i16).getName());
                                        sb.append(", ");
                                    }
                                    xc4.b("can't find message in updates " + ((Object) sb));
                                }
                                z4 = z15;
                                i6 = 0;
                                u6aVar2 = u6aVar7;
                            }
                            z2 = z13;
                            Utilities.d.b(new s4a(u6aVar2, k8dVar5, (byte) 0));
                            i4 = i6;
                            z3 = z4;
                            u6aVar3 = u6aVar2;
                        } else {
                            tLMethod2 = tLMethod5;
                            c = 5;
                            n57Var2 = n57Var4;
                            i3 = 2;
                            z2 = z9;
                            z3 = false;
                            i4 = 0;
                            u6aVar3 = u6aVar7;
                        }
                    }
                    if ((n57.s1(a9cVar6) instanceof qec) && a9cVar6.via_bot_id == 0 && TextUtils.isEmpty(a9cVar6.via_bot_name)) {
                        df6 locationController = u6aVar3.getLocationController();
                        ArrayList arrayList13 = locationController.b;
                        xj6 xj6Var3 = locationController.a;
                        cf6 cf6Var = new cf6();
                        i = i3;
                        cf6Var.a = a9cVar6.dialog_id;
                        cf6Var.b = a9cVar6.id;
                        fec fecVar3 = a9cVar6.media;
                        cf6Var.d = fecVar3.period;
                        int i17 = fecVar3.proximity_notification_radius;
                        cf6Var.f = i17;
                        cf6Var.g = i17;
                        int i18 = locationController.currentAccount;
                        cf6Var.e = i18;
                        cf6Var.h = new n57(i18, a9cVar6, false, false);
                        if (cf6Var.d == Integer.MAX_VALUE) {
                            cf6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            cf6Var.c = locationController.getConnectionsManager().getCurrentTime() + cf6Var.d;
                        }
                        cf6 cf6Var2 = (cf6) xj6Var3.f(cf6Var.a);
                        arrayList3 = arrayList5;
                        xj6Var3.k(cf6Var.a, cf6Var);
                        if (cf6Var2 != null) {
                            arrayList13.remove(cf6Var2);
                        }
                        arrayList13.add(cf6Var);
                        locationController.l(cf6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        pm.h3(new vt5(locationController, cf6Var2, cf6Var, (byte) 25));
                    } else {
                        i = i3;
                        arrayList3 = arrayList5;
                    }
                    if (z3) {
                        z7 = z9;
                        n57Var = n57Var2;
                        a9cVar3 = a9cVar6;
                    } else {
                        u6aVar3.getStatsController().i(a.f(), 1, 1);
                        a9cVar6.send_state = 0;
                        a9cVar6.errorNewPriceStars = 0L;
                        a9cVar6.errorAllowedPriceStars = 0L;
                        if (z9 != z2) {
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(Integer.valueOf(i2));
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(new n57(n57Var2.K1, n57Var2.k, true, true));
                            n57Var = n57Var2;
                            z7 = z9;
                            a9cVar3 = a9cVar6;
                            u6aVar3.getMessagesStorage().a.b(new jf1(u6aVar3, arrayList3, z9, z2, a9cVar6, arrayList14, arrayList15, i2));
                        } else {
                            boolean z16 = z9;
                            n57Var = n57Var2;
                            a9cVar3 = a9cVar6;
                            int i19 = i2;
                            jq7 notificationCenter2 = u6aVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i19);
                            Integer valueOf2 = Integer.valueOf(a9cVar3.id);
                            Long valueOf3 = Long.valueOf(a9cVar3.dialog_id);
                            Integer valueOf4 = Integer.valueOf(i4);
                            Boolean valueOf5 = Boolean.valueOf(z16);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[i] = a9cVar3;
                            objArr2[3] = valueOf3;
                            objArr2[4] = 0L;
                            objArr2[c] = valueOf4;
                            objArr2[6] = valueOf5;
                            notificationCenter2.k(21, objArr2);
                            jq7 notificationCenter3 = u6aVar3.getNotificationCenter();
                            Integer valueOf6 = Integer.valueOf(i19);
                            Integer valueOf7 = Integer.valueOf(a9cVar3.id);
                            Long valueOf8 = Long.valueOf(a9cVar3.dialog_id);
                            Integer valueOf9 = Integer.valueOf(i4);
                            Boolean valueOf10 = Boolean.valueOf(z16);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf6;
                            objArr3[1] = valueOf7;
                            objArr3[i] = a9cVar3;
                            objArr3[3] = valueOf8;
                            objArr3[4] = 0L;
                            objArr3[c] = valueOf9;
                            objArr3[6] = valueOf10;
                            notificationCenter3.k(22, objArr3);
                            u6aVar3.getMessagesStorage().a.b(new t4a(u6aVar3, z16, a9cVar3, i19, arrayList3, i4));
                            z7 = z16;
                        }
                    }
                    z = z3;
                    tLMethod = tLMethod2;
                    u6aVar = u6aVar3;
                    r6 = z7;
                } else {
                    r6 = z9;
                    n57Var = n57Var4;
                    u6a u6aVar8 = u6aVar5;
                    a9cVar3 = a9cVar6;
                    i = 2;
                    tLMethod = tLMethod5;
                    sk.c0(u6aVar8.currentAccount, bvbVar2, null, tLMethod, new Object[0]);
                    z = true;
                    u6aVar = u6aVar8;
                }
                if (z) {
                    u6aVar.getMessagesStorage().S0(r6, a9cVar3);
                    a9cVar3.send_state = i;
                    if (bvbVar2 != null && (str = bvbVar2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        nva.v(u6aVar.currentAccount, false);
                        a9cVar3.errorAllowedPriceStars = nva.l(tLMethod);
                        a9cVar3.errorNewPriceStars = Long.parseLong(bvbVar2.text.substring(23));
                        nva.v(u6aVar.currentAccount, false).e0(Arrays.asList(n57Var));
                        u6aVar.getMessagesStorage().e2(n57.E0(a9cVar3), a9cVar3);
                    }
                    u6aVar.getNotificationCenter().k(23, Integer.valueOf(a9cVar3.id));
                    u6aVar.c0(a9cVar3.id);
                    u6aVar.h0(a9cVar3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ z5a(u6a u6aVar, boolean z, bvb bvbVar, a9c a9cVar, TLObject tLObject, n57 n57Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = u6aVar;
        this.c = z;
        this.d = bvbVar;
        this.e = a9cVar;
        this.f = tLObject;
        this.h = n57Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
