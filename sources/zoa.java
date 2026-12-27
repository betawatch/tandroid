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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class zoa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ vh7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLMethod s;

    public /* synthetic */ zoa(wpa wpaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, vh7 vh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = wpaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = vh7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06bd  */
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
        TLRPC.Message message;
        TLRPC.Message message2;
        ?? r6;
        vh7 vh7Var;
        TLRPC.Message message3;
        int i;
        TLMethod tLMethod;
        boolean z;
        wpa wpaVar;
        String str;
        int i2;
        TLMethod tLMethod2;
        char c;
        vh7 vh7Var2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        ?? r10;
        int i5;
        boolean z4;
        int i6;
        wpa wpaVar2;
        String str2;
        ArrayList arrayList;
        boolean z5;
        TLRPC.Updates updates;
        TLMethod tLMethod3;
        ArrayList<x9c> arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        boolean z6;
        TLRPC.Message message4;
        wpa wpaVar3;
        ArrayList arrayList3;
        boolean z7;
        wpa wpaVar4;
        switch (this.a) {
            case 0:
                wpa wpaVar5 = this.b;
                TLRPC.TL_error tL_error = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject = this.f;
                vh7 vh7Var3 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z8 = this.c;
                TLMethod tLMethod4 = this.s;
                if (tL_error != null) {
                    dl.c0(wpaVar5.currentAccount, tL_error, null, tLMethod4, new Object[0]);
                    wpaVar5.h0(message5.id, z8);
                    wpaVar5.k0(vh7Var3);
                    break;
                } else {
                    String str4 = message5.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    ArrayList<x9c> arrayList4 = updates2.updates;
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        x9c x9cVar = arrayList4.get(i7);
                        if (x9cVar instanceof vbc) {
                            message2 = ((vbc) x9cVar).message;
                        } else if (x9cVar instanceof sbc) {
                            message2 = ((sbc) x9cVar).message;
                        } else if (x9cVar instanceof gdc) {
                            message2 = ((gdc) x9cVar).message;
                        } else if (x9cVar instanceof bec) {
                            pi9.f(wpaVar5.currentAccount).j(x9cVar, vh7.N1(message5), vh7.M1(message5));
                            message2 = ((bec) x9cVar).message;
                        }
                        message = message2;
                        if (message != null) {
                            nz5.S(message);
                            wpaVar5.y0(vh7Var3, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new fpa(wpaVar5, updates2, message5, z8, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new fpa(wpaVar5, updates2, message5, z8, (byte) 1));
                }
            default:
                wpa wpaVar6 = this.b;
                boolean z9 = this.c;
                TLRPC.TL_error tL_error2 = this.d;
                TLRPC.Message message6 = this.e;
                TLObject tLObject2 = this.f;
                vh7 vh7Var4 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLMethod tLMethod5 = this.s;
                if (tL_error2 == null) {
                    int i8 = message6.id;
                    ArrayList arrayList5 = new ArrayList();
                    boolean z10 = message6.date == 2147483646;
                    if (tLObject2 instanceof TLRPC.TL_updateShortSentMessage) {
                        TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) tLObject2;
                        i2 = i8;
                        wpaVar6.y0(vh7Var4, null, tL_updateShortSentMessage.id, Collections.singletonList(null), false, -1, hashMap2);
                        wpa wpaVar7 = wpaVar6;
                        int s1 = vh7Var4.s1();
                        int i9 = tL_updateShortSentMessage.id;
                        message6.id = i9;
                        message6.local_id = i9;
                        message6.date = tL_updateShortSentMessage.date;
                        message6.entities = tL_updateShortSentMessage.entities;
                        message6.out = tL_updateShortSentMessage.out;
                        if ((tL_updateShortSentMessage.flags & 33554432) != 0) {
                            message6.ttl_period = tL_updateShortSentMessage.ttl_period;
                            message6.flags |= 33554432;
                        }
                        TLRPC.MessageMedia messageMedia = tL_updateShortSentMessage.media;
                        if (messageMedia != null) {
                            message6.media = messageMedia;
                            message6.flags |= 512;
                            nz5.S(message6);
                        }
                        TLRPC.MessageMedia messageMedia2 = tL_updateShortSentMessage.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(tL_updateShortSentMessage.message)) {
                            message6.message = tL_updateShortSentMessage.message;
                        }
                        if (!message6.entities.isEmpty()) {
                            message6.flags |= 128;
                        }
                        Integer num = (Integer) wpaVar7.getMessagesController().V.get(Long.valueOf(message6.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(wpaVar7.getMessagesStorage().V(message6.dialog_id, message6.out));
                            wpaVar7.getMessagesController().V.put(Long.valueOf(message6.dialog_id), num);
                        }
                        message6.unread = num.intValue() < message6.id;
                        Utilities.d.b(new tja(wpaVar7, tL_updateShortSentMessage, (byte) 3));
                        arrayList5.add(message6);
                        tLMethod2 = tLMethod5;
                        c = 3;
                        i4 = s1;
                        vh7Var2 = vh7Var4;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        wpaVar3 = wpaVar7;
                    } else {
                        i2 = i8;
                        wpa wpaVar8 = wpaVar6;
                        if (tLObject2 instanceof TLRPC.Updates) {
                            TLRPC.Updates updates3 = (TLRPC.Updates) tLObject2;
                            ArrayList<x9c> arrayList6 = updates3.updates;
                            ArrayList arrayList7 = new ArrayList();
                            boolean z11 = z9;
                            c = 3;
                            TLRPC.Updates updates4 = updates3;
                            TLRPC.Message message7 = null;
                            fv6 fv6Var = null;
                            int i10 = 0;
                            while (i10 < arrayList6.size()) {
                                x9c x9cVar2 = arrayList6.get(i10);
                                boolean z12 = z11;
                                if (x9cVar2 instanceof edc) {
                                    edc edcVar = (edc) x9cVar2;
                                    TLRPC.Message message8 = edcVar.message;
                                    str2 = str5;
                                    if (message8.action != null) {
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        updates = updates4;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                        z11 = z12;
                                        i10++;
                                        arrayList6 = arrayList2;
                                        tLMethod5 = tLMethod3;
                                        str5 = str2;
                                        arrayList7 = arrayList;
                                        updates4 = updates;
                                        z10 = z5;
                                    } else {
                                        arrayList5.add(message8);
                                        Utilities.d.b(new ona(wpaVar8, edcVar, (byte) 0));
                                        arrayList6.remove(i10);
                                        i10--;
                                        z5 = z10;
                                        updates = updates4;
                                        z11 = z12;
                                        message7 = message8;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                        arrayList = arrayList7;
                                        i10++;
                                        arrayList6 = arrayList2;
                                        tLMethod5 = tLMethod3;
                                        str5 = str2;
                                        arrayList7 = arrayList;
                                        updates4 = updates;
                                        z10 = z5;
                                    }
                                } else {
                                    str2 = str5;
                                    if (x9cVar2 instanceof ddc) {
                                        ddc ddcVar = (ddc) x9cVar2;
                                        message7 = kb4.b(ddcVar.message);
                                        arrayList5.add(message7);
                                        arrayList7.add(ddcVar.message);
                                        arrayList6.remove(i10);
                                        i10--;
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        updates = updates4;
                                        z11 = z12;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                    } else {
                                        if (x9cVar2 instanceof bdc) {
                                            bdc bdcVar = (bdc) x9cVar2;
                                            ArrayList arrayList8 = arrayList7;
                                            long W1 = kq7.W1(bdcVar);
                                            TLRPC.Chat O0 = wpaVar8.getMessagesController().O0(Long.valueOf(W1));
                                            if (!(O0 == null || O0.megagroup) || (messageReplyHeader = bdcVar.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = W1;
                                                z6 = true;
                                            } else {
                                                if (fv6Var == null) {
                                                    fv6Var = new fv6();
                                                }
                                                j = W1;
                                                long E0 = vh7.E0(bdcVar.message);
                                                SparseArray sparseArray = (SparseArray) fv6Var.f(E0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    fv6Var.k(E0, sparseArray);
                                                }
                                                TLRPC.MessageReplyHeader messageReplyHeader2 = bdcVar.message.reply_to;
                                                int i11 = messageReplyHeader2.reply_to_top_id;
                                                if (i11 == 0) {
                                                    i11 = messageReplyHeader2.reply_to_msg_id;
                                                }
                                                TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray.get(i11);
                                                if (messageReplies == null) {
                                                    messageReplies = new TLRPC.TL_messageReplies();
                                                    sparseArray.put(i11, messageReplies);
                                                }
                                                TLRPC.Peer peer = bdcVar.message.from_id;
                                                if (peer != null) {
                                                    messageReplies.recent_repliers.add(0, peer);
                                                }
                                                z6 = true;
                                                messageReplies.replies++;
                                            }
                                            fv6 fv6Var2 = fv6Var;
                                            TLRPC.Message message9 = bdcVar.message;
                                            arrayList5.add(message9);
                                            Utilities.d.b(new pna(wpaVar8, bdcVar, (byte) 0));
                                            arrayList6.remove(i10);
                                            i10--;
                                            if (bdcVar.message.pinned) {
                                                z5 = z10;
                                                updates = updates4;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                message4 = message9;
                                                long j2 = j;
                                                arrayList = arrayList8;
                                                Utilities.d.b(new qna(wpaVar8, bdcVar, j2, (byte) 0));
                                            } else {
                                                z5 = z10;
                                                updates = updates4;
                                                arrayList = arrayList8;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                message4 = message9;
                                            }
                                            fv6Var = fv6Var2;
                                            message7 = message4;
                                        } else {
                                            arrayList = arrayList7;
                                            z5 = z10;
                                            updates = updates4;
                                            tLMethod3 = tLMethod5;
                                            arrayList2 = arrayList6;
                                            if (x9cVar2 instanceof gdc) {
                                                gdc gdcVar = (gdc) x9cVar2;
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 < arrayList5.size()) {
                                                        if (((TLRPC.Message) arrayList5.get(i12)).id == gdcVar.message.id) {
                                                            arrayList5.remove(i12);
                                                        } else {
                                                            i12++;
                                                        }
                                                    }
                                                }
                                                message7 = gdcVar.message;
                                                arrayList5.add(message7);
                                                arrayList2.remove(i10);
                                                i10--;
                                                z11 = true;
                                            } else {
                                                if (x9cVar2 instanceof bec) {
                                                    pi9.f(wpaVar8.currentAccount).j(x9cVar2, vh7.N1(vh7Var4.k), vh7.M1(vh7Var4.k));
                                                    message7 = ((bec) x9cVar2).message;
                                                    arrayList5.add(message7);
                                                    arrayList2.remove(i10);
                                                    i10--;
                                                } else if (x9cVar2 instanceof lbc) {
                                                    lbc lbcVar = (lbc) x9cVar2;
                                                    if (vh7.E0(vh7Var4.k) == dm3.n(lbcVar.peer)) {
                                                        ArrayList<Integer> arrayList9 = lbcVar.messages;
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
                                                                } else if (((TLRPC.Message) arrayList5.get(i14)).id == intValue) {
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
                                    updates4 = updates;
                                    z10 = z5;
                                }
                            }
                            ArrayList arrayList11 = arrayList7;
                            boolean z13 = z11;
                            String str6 = str5;
                            boolean z14 = z10;
                            TLRPC.Updates updates5 = updates4;
                            tLMethod2 = tLMethod5;
                            ArrayList<x9c> arrayList12 = arrayList6;
                            if (arrayList11.isEmpty()) {
                                r10 = 1;
                            } else {
                                r10 = 1;
                                wpaVar8.getMessagesStorage().k1(arrayList11, true);
                            }
                            if (fv6Var != null) {
                                wpaVar8.getMessagesStorage().f1(null, null, fv6Var, r10);
                                e38 notificationCenter = wpaVar8.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r10] = null;
                                i5 = 2;
                                objArr[2] = fv6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i5 = 2;
                            }
                            if (message7 != null) {
                                vh7.E0(message7);
                                if (z14 && message7.date != 2147483646) {
                                    z13 = false;
                                }
                                nz5.S(message7);
                                if (!z13) {
                                    Integer num3 = (Integer) wpaVar8.getMessagesController().V.get(Long.valueOf(message7.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(wpaVar8.getMessagesStorage().V(message7.dialog_id, message7.out));
                                        wpaVar8.getMessagesController().V.put(Long.valueOf(message7.dialog_id), num3);
                                    }
                                    message7.unread = num3.intValue() < message7.id ? r10 : false;
                                }
                                TLRPC.Message message10 = vh7Var4.k;
                                message10.post_author = message7.post_author;
                                if ((message7.flags & 33554432) != 0) {
                                    message10.ttl_period = message7.ttl_period;
                                    message10.flags |= 33554432;
                                }
                                message10.entities = message7.entities;
                                int i15 = message7.quick_reply_shortcut_id;
                                message10.quick_reply_shortcut_id = i15;
                                if (i15 != 0) {
                                    message10.flags |= TLObject.FLAG_30;
                                }
                                TLRPC.Message message11 = message7;
                                i3 = i5;
                                wpaVar8.y0(vh7Var4, message11, message7.id, Collections.singletonList(str6), false, -1, hashMap2);
                                wpaVar2 = wpaVar8;
                                vh7Var2 = vh7Var4;
                                i6 = vh7Var2.s1();
                                message6.id = message11.id;
                                z4 = false;
                            } else {
                                boolean z15 = r10;
                                vh7Var2 = vh7Var4;
                                i3 = i5;
                                if (a41.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i16 = 0; i16 < arrayList12.size(); i16++) {
                                        sb.append(arrayList12.get(i16).getName());
                                        sb.append(", ");
                                    }
                                    mk4.b("can't find message in updates " + ((Object) sb));
                                }
                                z4 = z15;
                                i6 = 0;
                                wpaVar2 = wpaVar8;
                            }
                            z2 = z13;
                            Utilities.d.b(new rna(wpaVar2, updates5, (byte) 0));
                            i4 = i6;
                            z3 = z4;
                            wpaVar3 = wpaVar2;
                        } else {
                            tLMethod2 = tLMethod5;
                            c = 3;
                            vh7Var2 = vh7Var4;
                            i3 = 2;
                            z2 = z9;
                            z3 = false;
                            i4 = 0;
                            wpaVar3 = wpaVar8;
                        }
                    }
                    if ((vh7.r1(message6) instanceof TLRPC.TL_messageMediaGeoLive) && message6.via_bot_id == 0 && TextUtils.isEmpty(message6.via_bot_name)) {
                        lq6 locationController = wpaVar3.getLocationController();
                        ArrayList arrayList13 = locationController.b;
                        fv6 fv6Var3 = locationController.a;
                        kq6 kq6Var = new kq6();
                        i = i3;
                        kq6Var.a = message6.dialog_id;
                        kq6Var.b = message6.id;
                        TLRPC.MessageMedia messageMedia3 = message6.media;
                        kq6Var.d = messageMedia3.period;
                        int i17 = messageMedia3.proximity_notification_radius;
                        kq6Var.f = i17;
                        kq6Var.g = i17;
                        int i18 = locationController.currentAccount;
                        kq6Var.e = i18;
                        kq6Var.h = new vh7(i18, message6, false, false);
                        if (kq6Var.d == Integer.MAX_VALUE) {
                            kq6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            kq6Var.c = locationController.getConnectionsManager().getCurrentTime() + kq6Var.d;
                        }
                        kq6 kq6Var2 = (kq6) fv6Var3.f(kq6Var.a);
                        arrayList3 = arrayList5;
                        fv6Var3.k(kq6Var.a, kq6Var);
                        if (kq6Var2 != null) {
                            arrayList13.remove(kq6Var2);
                        }
                        arrayList13.add(kq6Var);
                        locationController.l(kq6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        an.h3(new c56(locationController, kq6Var2, kq6Var, (byte) 24));
                    } else {
                        i = i3;
                        arrayList3 = arrayList5;
                    }
                    if (z3) {
                        z7 = z9;
                        vh7Var = vh7Var2;
                        message3 = message6;
                        wpaVar4 = wpaVar3;
                    } else {
                        wpaVar3.getStatsController().i(a.f(), 1, 1);
                        message6.send_state = 0;
                        message6.errorNewPriceStars = 0L;
                        message6.errorAllowedPriceStars = 0L;
                        if (z9 != z2) {
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(Integer.valueOf(i2));
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(new vh7(vh7Var2.K1, vh7Var2.k, true, true));
                            vh7Var = vh7Var2;
                            z7 = z9;
                            message3 = message6;
                            wpaVar3.getMessagesStorage().a.b(new lh1(wpaVar3, arrayList3, z9, z2, message6, arrayList14, arrayList15, i2));
                            wpaVar4 = wpaVar3;
                        } else {
                            boolean z16 = z9;
                            vh7Var = vh7Var2;
                            message3 = message6;
                            int i19 = i2;
                            e38 notificationCenter2 = wpaVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i19);
                            Integer valueOf2 = Integer.valueOf(message3.id);
                            Long valueOf3 = Long.valueOf(message3.dialog_id);
                            Integer valueOf4 = Integer.valueOf(i4);
                            Boolean valueOf5 = Boolean.valueOf(z16);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[i] = message3;
                            objArr2[c] = valueOf3;
                            objArr2[4] = 0L;
                            objArr2[5] = valueOf4;
                            objArr2[6] = valueOf5;
                            notificationCenter2.k(21, objArr2);
                            e38 notificationCenter3 = wpaVar3.getNotificationCenter();
                            Integer valueOf6 = Integer.valueOf(i19);
                            Integer valueOf7 = Integer.valueOf(message3.id);
                            wpa wpaVar9 = wpaVar3;
                            Long valueOf8 = Long.valueOf(message3.dialog_id);
                            Integer valueOf9 = Integer.valueOf(i4);
                            Boolean valueOf10 = Boolean.valueOf(z16);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf6;
                            objArr3[1] = valueOf7;
                            objArr3[i] = message3;
                            objArr3[c] = valueOf8;
                            objArr3[4] = 0L;
                            objArr3[5] = valueOf9;
                            objArr3[6] = valueOf10;
                            notificationCenter3.k(22, objArr3);
                            wpa wpaVar10 = wpaVar9;
                            wpaVar9.getMessagesStorage().a.b(new sna(wpaVar10, z16, message3, i19, arrayList3, i4));
                            wpaVar4 = wpaVar10;
                            z7 = z16;
                        }
                    }
                    z = z3;
                    tLMethod = tLMethod2;
                    wpaVar = wpaVar4;
                    r6 = z7;
                } else {
                    r6 = z9;
                    vh7Var = vh7Var4;
                    wpa wpaVar11 = wpaVar6;
                    message3 = message6;
                    i = 2;
                    tLMethod = tLMethod5;
                    dl.c0(wpaVar11.currentAccount, tL_error2, null, tLMethod, new Object[0]);
                    z = true;
                    wpaVar = wpaVar11;
                }
                if (z) {
                    wpaVar.getMessagesStorage().R0(r6, message3);
                    message3.send_state = i;
                    if (tL_error2 != null && (str = tL_error2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        sgb.v(wpaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = sgb.l(tLMethod);
                        message3.errorNewPriceStars = Long.parseLong(tL_error2.text.substring(23));
                        sgb.v(wpaVar.currentAccount, false).e0(Arrays.asList(vh7Var));
                        wpaVar.getMessagesStorage().d2(vh7.E0(message3), message3);
                    }
                    wpaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    wpaVar.c0(message3.id);
                    wpaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zoa(wpa wpaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, vh7 vh7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = wpaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = vh7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
