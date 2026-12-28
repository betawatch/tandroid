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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class xea implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ xa7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLMethod s;

    public /* synthetic */ xea(vfa vfaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, xa7 xa7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = vfaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = xa7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0687  */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v81 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        TLRPC.Message message2;
        xa7 xa7Var;
        TLRPC.Message message3;
        int i;
        ?? r6;
        boolean z;
        vfa vfaVar;
        String str;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        ?? r62;
        ezc ezcVar;
        int i5;
        boolean z4;
        vfa vfaVar2;
        boolean z5;
        String str2;
        ArrayList<zsc> arrayList;
        ArrayList arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        int i6;
        ArrayList<zsc> arrayList3;
        vfa vfaVar3;
        boolean z6;
        boolean z7;
        switch (this.a) {
            case 0:
                vfa vfaVar4 = this.b;
                TLRPC.TL_error tL_error = this.d;
                TLRPC.Message message4 = this.e;
                TLObject tLObject = this.f;
                xa7 xa7Var2 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z8 = this.c;
                TLMethod tLMethod = this.s;
                if (tL_error != null) {
                    qk.c0(vfaVar4.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    vfaVar4.h0(message4.id, z8);
                    vfaVar4.k0(xa7Var2);
                    break;
                } else {
                    String str4 = message4.attachPath;
                    ezc ezcVar2 = (ezc) tLObject;
                    ArrayList<zsc> arrayList4 = ezcVar2.updates;
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        zsc zscVar = arrayList4.get(i7);
                        if (zscVar instanceof xuc) {
                            message2 = ((xuc) zscVar).message;
                        } else if (zscVar instanceof uuc) {
                            message2 = ((uuc) zscVar).message;
                        } else if (zscVar instanceof iwc) {
                            message2 = ((iwc) zscVar).message;
                        } else if (zscVar instanceof dxc) {
                            q99.f(vfaVar4.currentAccount).j(zscVar, xa7.O1(message4), xa7.N1(message4));
                            message2 = ((dxc) zscVar).message;
                        }
                        message = message2;
                        if (message != null) {
                            xt5.S(message);
                            vfaVar4.y0(xa7Var2, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new ffa(vfaVar4, ezcVar2, message4, z8, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new ffa(vfaVar4, ezcVar2, message4, z8, (byte) 1));
                }
            default:
                vfa vfaVar5 = this.b;
                boolean z9 = this.c;
                TLRPC.TL_error tL_error2 = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject2 = this.f;
                xa7 xa7Var3 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLMethod tLMethod2 = this.s;
                if (tL_error2 == null) {
                    int i8 = message5.id;
                    ArrayList arrayList5 = new ArrayList();
                    boolean z10 = message5.date == 2147483646;
                    if (tLObject2 instanceof izc) {
                        izc izcVar = (izc) tLObject2;
                        i2 = i8;
                        vfaVar5.y0(xa7Var3, null, izcVar.id, Collections.singletonList(null), false, -1, hashMap2);
                        vfa vfaVar6 = vfaVar5;
                        int t1 = xa7Var3.t1();
                        int i9 = izcVar.id;
                        message5.id = i9;
                        message5.local_id = i9;
                        message5.date = izcVar.date;
                        message5.entities = izcVar.entities;
                        message5.out = izcVar.out;
                        if ((izcVar.flags & 33554432) != 0) {
                            message5.ttl_period = izcVar.ttl_period;
                            message5.flags |= 33554432;
                        }
                        TLRPC.MessageMedia messageMedia = izcVar.media;
                        if (messageMedia != null) {
                            message5.media = messageMedia;
                            message5.flags |= 512;
                            xt5.S(message5);
                        }
                        TLRPC.MessageMedia messageMedia2 = izcVar.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(izcVar.message)) {
                            message5.message = izcVar.message;
                        }
                        if (!message5.entities.isEmpty()) {
                            message5.flags |= 128;
                        }
                        Integer num = (Integer) vfaVar6.getMessagesController().V.get(Long.valueOf(message5.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(vfaVar6.getMessagesStorage().V(message5.dialog_id, message5.out));
                            vfaVar6.getMessagesController().V.put(Long.valueOf(message5.dialog_id), num);
                        }
                        message5.unread = num.intValue() < message5.id;
                        Utilities.d.b(new mda(vfaVar6, izcVar, (byte) 0));
                        arrayList5.add(message5);
                        z3 = false;
                        z2 = false;
                        i4 = t1;
                        xa7Var = xa7Var3;
                        i3 = 2;
                        vfaVar3 = vfaVar6;
                    } else {
                        i2 = i8;
                        vfa vfaVar7 = vfaVar5;
                        if (tLObject2 instanceof ezc) {
                            ezc ezcVar3 = (ezc) tLObject2;
                            ArrayList<zsc> arrayList6 = ezcVar3.updates;
                            ArrayList arrayList7 = new ArrayList();
                            boolean z11 = z9;
                            int i10 = 0;
                            xo6 xo6Var = null;
                            TLRPC.Message message6 = null;
                            while (i10 < arrayList6.size()) {
                                zsc zscVar2 = arrayList6.get(i10);
                                ezc ezcVar4 = ezcVar3;
                                if (zscVar2 instanceof gwc) {
                                    gwc gwcVar = (gwc) zscVar2;
                                    TLRPC.Message message7 = gwcVar.message;
                                    z5 = z11;
                                    if (message7.action != null) {
                                        arrayList = arrayList6;
                                        arrayList2 = arrayList7;
                                        str2 = str5;
                                        z11 = z5;
                                        i10++;
                                        arrayList6 = arrayList;
                                        ezcVar3 = ezcVar4;
                                        arrayList7 = arrayList2;
                                        str5 = str2;
                                    } else {
                                        arrayList5.add(message7);
                                        str2 = str5;
                                        Utilities.d.b(new nda(vfaVar7, gwcVar, (byte) 0));
                                        arrayList6.remove(i10);
                                        i10--;
                                        arrayList = arrayList6;
                                        z11 = z5;
                                        message6 = message7;
                                        arrayList2 = arrayList7;
                                        i10++;
                                        arrayList6 = arrayList;
                                        ezcVar3 = ezcVar4;
                                        arrayList7 = arrayList2;
                                        str5 = str2;
                                    }
                                } else {
                                    z5 = z11;
                                    str2 = str5;
                                    if (zscVar2 instanceof fwc) {
                                        fwc fwcVar = (fwc) zscVar2;
                                        TLRPC.TL_message b = u74.b(fwcVar.message);
                                        arrayList5.add(b);
                                        arrayList7.add(fwcVar.message);
                                        arrayList6.remove(i10);
                                        i10--;
                                        message6 = b;
                                        arrayList = arrayList6;
                                        arrayList2 = arrayList7;
                                    } else {
                                        if (zscVar2 instanceof dwc) {
                                            dwc dwcVar = (dwc) zscVar2;
                                            ArrayList arrayList8 = arrayList7;
                                            long W1 = gj7.W1(dwcVar);
                                            tub O0 = vfaVar7.getMessagesController().O0(Long.valueOf(W1));
                                            if (!(O0 == null || O0.megagroup) || (messageReplyHeader = dwcVar.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = W1;
                                            } else {
                                                if (xo6Var == null) {
                                                    xo6Var = new xo6();
                                                }
                                                j = W1;
                                                long E0 = xa7.E0(dwcVar.message);
                                                SparseArray sparseArray = (SparseArray) xo6Var.f(E0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    xo6Var.k(E0, sparseArray);
                                                }
                                                TLRPC.MessageReplyHeader messageReplyHeader2 = dwcVar.message.reply_to;
                                                int i11 = messageReplyHeader2.reply_to_top_id;
                                                if (i11 == 0) {
                                                    i11 = messageReplyHeader2.reply_to_msg_id;
                                                }
                                                vfc vfcVar = (vfc) sparseArray.get(i11);
                                                if (vfcVar == null) {
                                                    vfcVar = new wfc();
                                                    sparseArray.put(i11, vfcVar);
                                                }
                                                cic cicVar = dwcVar.message.from_id;
                                                if (cicVar != null) {
                                                    vfcVar.recent_repliers.add(0, cicVar);
                                                }
                                                vfcVar.replies++;
                                            }
                                            xo6 xo6Var2 = xo6Var;
                                            TLRPC.Message message8 = dwcVar.message;
                                            arrayList5.add(message8);
                                            Utilities.d.b(new oda(vfaVar7, dwcVar, (byte) 0));
                                            arrayList6.remove(i10);
                                            int i12 = i10 - 1;
                                            if (dwcVar.message.pinned) {
                                                arrayList3 = arrayList6;
                                                long j2 = j;
                                                i6 = i12;
                                                arrayList2 = arrayList8;
                                                message6 = message8;
                                                Utilities.d.b(new pda(vfaVar7, dwcVar, j2, (byte) 0));
                                            } else {
                                                i6 = i12;
                                                arrayList3 = arrayList6;
                                                arrayList2 = arrayList8;
                                                message6 = message8;
                                            }
                                            arrayList = arrayList3;
                                            xo6Var = xo6Var2;
                                            i10 = i6;
                                        } else {
                                            arrayList = arrayList6;
                                            arrayList2 = arrayList7;
                                            if (zscVar2 instanceof iwc) {
                                                iwc iwcVar = (iwc) zscVar2;
                                                int i13 = 0;
                                                while (true) {
                                                    if (i13 < arrayList5.size()) {
                                                        if (((TLRPC.Message) arrayList5.get(i13)).id == iwcVar.message.id) {
                                                            arrayList5.remove(i13);
                                                        } else {
                                                            i13++;
                                                        }
                                                    }
                                                }
                                                TLRPC.Message message9 = iwcVar.message;
                                                arrayList5.add(message9);
                                                arrayList.remove(i10);
                                                i10--;
                                                z11 = true;
                                                message6 = message9;
                                                i10++;
                                                arrayList6 = arrayList;
                                                ezcVar3 = ezcVar4;
                                                arrayList7 = arrayList2;
                                                str5 = str2;
                                            } else if (zscVar2 instanceof dxc) {
                                                q99.f(vfaVar7.currentAccount).j(zscVar2, xa7.O1(xa7Var3.k), xa7.N1(xa7Var3.k));
                                                TLRPC.Message message10 = ((dxc) zscVar2).message;
                                                arrayList5.add(message10);
                                                arrayList.remove(i10);
                                                i10--;
                                                message6 = message10;
                                            } else if (zscVar2 instanceof nuc) {
                                                nuc nucVar = (nuc) zscVar2;
                                                if (xa7.E0(xa7Var3.k) == fj3.n(nucVar.peer)) {
                                                    ArrayList<Integer> arrayList9 = nucVar.messages;
                                                    int size = arrayList9.size();
                                                    int i14 = 0;
                                                    while (i14 < size) {
                                                        Integer num2 = arrayList9.get(i14);
                                                        i14++;
                                                        int intValue = num2.intValue();
                                                        ArrayList<Integer> arrayList10 = arrayList9;
                                                        int i15 = 0;
                                                        while (true) {
                                                            if (i15 >= arrayList5.size()) {
                                                                break;
                                                            } else if (((TLRPC.Message) arrayList5.get(i15)).id == intValue) {
                                                                arrayList5.remove(i15);
                                                            } else {
                                                                i15++;
                                                            }
                                                        }
                                                        arrayList9 = arrayList10;
                                                    }
                                                    arrayList.remove(i10);
                                                    i10--;
                                                }
                                            }
                                        }
                                        z11 = false;
                                        i10++;
                                        arrayList6 = arrayList;
                                        ezcVar3 = ezcVar4;
                                        arrayList7 = arrayList2;
                                        str5 = str2;
                                    }
                                    z11 = z5;
                                    i10++;
                                    arrayList6 = arrayList;
                                    ezcVar3 = ezcVar4;
                                    arrayList7 = arrayList2;
                                    str5 = str2;
                                }
                            }
                            ezc ezcVar5 = ezcVar3;
                            ArrayList<zsc> arrayList11 = arrayList6;
                            ArrayList arrayList12 = arrayList7;
                            boolean z12 = z11;
                            String str6 = str5;
                            if (arrayList12.isEmpty()) {
                                r62 = 1;
                            } else {
                                r62 = 1;
                                vfaVar7.getMessagesStorage().k1(arrayList12, true);
                            }
                            if (xo6Var != null) {
                                vfaVar7.getMessagesStorage().f1(null, null, xo6Var, r62);
                                yv7 notificationCenter = vfaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r62] = null;
                                i3 = 2;
                                objArr[2] = xo6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i3 = 2;
                            }
                            TLRPC.Message message11 = message6;
                            if (message11 != null) {
                                xa7.E0(message11);
                                if (z10 && message11.date != 2147483646) {
                                    z12 = false;
                                }
                                xt5.S(message11);
                                if (!z12) {
                                    Integer num3 = (Integer) vfaVar7.getMessagesController().V.get(Long.valueOf(message11.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(vfaVar7.getMessagesStorage().V(message11.dialog_id, message11.out));
                                        vfaVar7.getMessagesController().V.put(Long.valueOf(message11.dialog_id), num3);
                                    }
                                    message11.unread = num3.intValue() < message11.id;
                                }
                                TLRPC.Message message12 = xa7Var3.k;
                                message12.post_author = message11.post_author;
                                if ((message11.flags & 33554432) != 0) {
                                    message12.ttl_period = message11.ttl_period;
                                    message12.flags |= 33554432;
                                }
                                message12.entities = message11.entities;
                                int i16 = message11.quick_reply_shortcut_id;
                                message12.quick_reply_shortcut_id = i16;
                                if (i16 != 0) {
                                    message12.flags |= TLObject.FLAG_30;
                                }
                                ezcVar = ezcVar5;
                                vfaVar7.y0(xa7Var3, message11, message11.id, Collections.singletonList(str6), false, -1, hashMap2);
                                xa7Var = xa7Var3;
                                vfaVar2 = vfaVar7;
                                i5 = xa7Var.t1();
                                message5.id = message11.id;
                                z4 = false;
                            } else {
                                xa7Var = xa7Var3;
                                ezcVar = ezcVar5;
                                if (y21.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i17 = 0; i17 < arrayList11.size(); i17++) {
                                        sb.append(arrayList11.get(i17).getName());
                                        sb.append(", ");
                                    }
                                    tg4.b("can't find message in updates " + ((Object) sb));
                                }
                                i5 = 0;
                                z4 = true;
                                vfaVar2 = vfaVar7;
                            }
                            z2 = z12;
                            Utilities.d.b(new qda(vfaVar2, ezcVar, (byte) 0));
                            i4 = i5;
                            z3 = z4;
                            vfaVar3 = vfaVar2;
                        } else {
                            xa7Var = xa7Var3;
                            i3 = 2;
                            z2 = z9;
                            z3 = false;
                            i4 = 0;
                            vfaVar3 = vfaVar7;
                        }
                    }
                    if ((xa7.s1(message5) instanceof TLRPC.TL_messageMediaGeoLive) && message5.via_bot_id == 0 && TextUtils.isEmpty(message5.via_bot_name)) {
                        ek6 locationController = vfaVar3.getLocationController();
                        ArrayList arrayList13 = locationController.b;
                        xo6 xo6Var3 = locationController.a;
                        dk6 dk6Var = new dk6();
                        i = i3;
                        dk6Var.a = message5.dialog_id;
                        dk6Var.b = message5.id;
                        TLRPC.MessageMedia messageMedia3 = message5.media;
                        dk6Var.d = messageMedia3.period;
                        int i18 = messageMedia3.proximity_notification_radius;
                        dk6Var.f = i18;
                        dk6Var.g = i18;
                        int i19 = locationController.currentAccount;
                        dk6Var.e = i19;
                        z6 = z3;
                        dk6Var.h = new xa7(i19, message5, false, false);
                        if (dk6Var.d == Integer.MAX_VALUE) {
                            dk6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            dk6Var.c = locationController.getConnectionsManager().getCurrentTime() + dk6Var.d;
                        }
                        dk6 dk6Var2 = (dk6) xo6Var3.f(dk6Var.a);
                        xo6Var3.k(dk6Var.a, dk6Var);
                        if (dk6Var2 != null) {
                            arrayList13.remove(dk6Var2);
                        }
                        arrayList13.add(dk6Var);
                        locationController.l(dk6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        nm.h3(new oz5(locationController, dk6Var2, dk6Var, (byte) 24));
                    } else {
                        z6 = z3;
                        i = i3;
                    }
                    if (z6) {
                        z7 = z9;
                        message3 = message5;
                    } else {
                        vfaVar3.getStatsController().i(a.f(), 1, 1);
                        message5.send_state = 0;
                        message5.errorNewPriceStars = 0L;
                        message5.errorAllowedPriceStars = 0L;
                        if (z9 != z2) {
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(Integer.valueOf(i2));
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(new xa7(xa7Var.K1, xa7Var.k, true, true));
                            z7 = z9;
                            message3 = message5;
                            vfaVar3.getMessagesStorage().a.b(new dg1(vfaVar3, arrayList5, z9, z2, message5, arrayList14, arrayList15, i2));
                        } else {
                            boolean z13 = z9;
                            message3 = message5;
                            int i20 = i2;
                            yv7 notificationCenter2 = vfaVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i20);
                            Integer valueOf2 = Integer.valueOf(message3.id);
                            Long valueOf3 = Long.valueOf(message3.dialog_id);
                            Integer valueOf4 = Integer.valueOf(i4);
                            Boolean valueOf5 = Boolean.valueOf(z13);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[i] = message3;
                            objArr2[3] = valueOf3;
                            objArr2[4] = 0L;
                            objArr2[5] = valueOf4;
                            objArr2[6] = valueOf5;
                            notificationCenter2.k(21, objArr2);
                            yv7 notificationCenter3 = vfaVar3.getNotificationCenter();
                            Integer valueOf6 = Integer.valueOf(i20);
                            Integer valueOf7 = Integer.valueOf(message3.id);
                            Long valueOf8 = Long.valueOf(message3.dialog_id);
                            Integer valueOf9 = Integer.valueOf(i4);
                            Boolean valueOf10 = Boolean.valueOf(z13);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf6;
                            objArr3[1] = valueOf7;
                            objArr3[i] = message3;
                            objArr3[3] = valueOf8;
                            objArr3[4] = 0L;
                            objArr3[5] = valueOf9;
                            objArr3[6] = valueOf10;
                            notificationCenter3.k(22, objArr3);
                            vfaVar3.getMessagesStorage().a.b(new rda(vfaVar3, z13, message3, i20, arrayList5, i4));
                            z7 = z13;
                        }
                    }
                    z = z6;
                    vfaVar = vfaVar3;
                    r6 = z7;
                } else {
                    xa7Var = xa7Var3;
                    vfa vfaVar8 = vfaVar5;
                    message3 = message5;
                    i = 2;
                    r6 = z9;
                    qk.c0(vfaVar8.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                    z = true;
                    vfaVar = vfaVar8;
                }
                if (z) {
                    vfaVar.getMessagesStorage().R0(r6, message3);
                    message3.send_state = i;
                    if (tL_error2 != null && (str = tL_error2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        o5b.v(vfaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = o5b.l(tLMethod2);
                        message3.errorNewPriceStars = Long.parseLong(tL_error2.text.substring(23));
                        o5b.v(vfaVar.currentAccount, false).e0(Arrays.asList(xa7Var));
                        vfaVar.getMessagesStorage().d2(xa7.E0(message3), message3);
                    }
                    vfaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    vfaVar.c0(message3.id);
                    vfaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xea(vfa vfaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, xa7 xa7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = vfaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = xa7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
