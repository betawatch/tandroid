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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class xfa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ tga b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ db7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLObject s;

    public /* synthetic */ xfa(tga tgaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, db7 db7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = tgaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = db7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0695  */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v91 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        TLRPC.Message message2;
        db7 db7Var;
        TLRPC.Message message3;
        int i;
        ?? r6;
        TLRPC.TL_error tL_error;
        boolean z;
        tga tgaVar;
        String str;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        ?? r62;
        TLRPC.Updates updates;
        int i5;
        boolean z4;
        tga tgaVar2;
        boolean z5;
        String str2;
        ArrayList<TLRPC.Update> arrayList;
        ArrayList arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        int i6;
        ArrayList<TLRPC.Update> arrayList3;
        tga tgaVar3;
        TLRPC.TL_error tL_error2;
        ArrayList arrayList4;
        boolean z6;
        switch (this.a) {
            case 0:
                tga tgaVar4 = this.b;
                TLRPC.TL_error tL_error3 = this.d;
                TLRPC.Message message4 = this.e;
                TLObject tLObject = this.f;
                db7 db7Var2 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z7 = this.c;
                TLObject tLObject2 = this.s;
                if (tL_error3 != null) {
                    dk.c0(tgaVar4.currentAccount, tL_error3, null, tLObject2, new Object[0]);
                    tgaVar4.h0(message4.id, z7);
                    tgaVar4.k0(db7Var2);
                    break;
                } else {
                    String str4 = message4.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList5 = updates2.updates;
                    for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                        TLRPC.Update update = arrayList5.get(i7);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            message2 = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            message2 = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                            message2 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                            ga9.f(tgaVar4.currentAccount).j(update, db7.K1(message4), db7.J1(message4));
                            message2 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                        }
                        message = message2;
                        if (message != null) {
                            ut5.S(message);
                            tgaVar4.y0(db7Var2, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new fea(tgaVar4, updates2, message4, z7, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new fea(tgaVar4, updates2, message4, z7, (byte) 1));
                }
            default:
                tga tgaVar5 = this.b;
                boolean z8 = this.c;
                TLRPC.TL_error tL_error4 = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject3 = this.f;
                db7 db7Var3 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLObject tLObject4 = this.s;
                if (tL_error4 == null) {
                    int i8 = message5.id;
                    ArrayList arrayList6 = new ArrayList();
                    boolean z9 = message5.date == 2147483646;
                    if (tLObject3 instanceof TLRPC.TL_updateShortSentMessage) {
                        TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) tLObject3;
                        i2 = i8;
                        tgaVar5.y0(db7Var3, null, tL_updateShortSentMessage.id, Collections.singletonList(null), false, -1, hashMap2);
                        tga tgaVar6 = tgaVar5;
                        int p1 = db7Var3.p1();
                        int i9 = tL_updateShortSentMessage.id;
                        message5.id = i9;
                        message5.local_id = i9;
                        message5.date = tL_updateShortSentMessage.date;
                        message5.entities = tL_updateShortSentMessage.entities;
                        message5.out = tL_updateShortSentMessage.out;
                        if ((tL_updateShortSentMessage.flags & 33554432) != 0) {
                            message5.ttl_period = tL_updateShortSentMessage.ttl_period;
                            message5.flags |= 33554432;
                        }
                        TLRPC.MessageMedia messageMedia = tL_updateShortSentMessage.media;
                        if (messageMedia != null) {
                            message5.media = messageMedia;
                            message5.flags |= 512;
                            ut5.S(message5);
                        }
                        TLRPC.MessageMedia messageMedia2 = tL_updateShortSentMessage.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(tL_updateShortSentMessage.message)) {
                            message5.message = tL_updateShortSentMessage.message;
                        }
                        if (!message5.entities.isEmpty()) {
                            message5.flags |= 128;
                        }
                        Integer num = (Integer) tgaVar6.getMessagesController().S.get(Long.valueOf(message5.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(tgaVar6.getMessagesStorage().U(message5.dialog_id, message5.out));
                            tgaVar6.getMessagesController().S.put(Long.valueOf(message5.dialog_id), num);
                        }
                        message5.unread = num.intValue() < message5.id;
                        Utilities.d.b(new wy9(tgaVar6, tL_updateShortSentMessage, (byte) 18));
                        arrayList6.add(message5);
                        i4 = p1;
                        db7Var = db7Var3;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        tgaVar3 = tgaVar6;
                    } else {
                        i2 = i8;
                        tga tgaVar7 = tgaVar5;
                        if (tLObject3 instanceof TLRPC.Updates) {
                            TLRPC.Updates updates3 = (TLRPC.Updates) tLObject3;
                            ArrayList<TLRPC.Update> arrayList7 = updates3.updates;
                            ArrayList arrayList8 = new ArrayList();
                            boolean z10 = z8;
                            wo6 wo6Var = null;
                            TLRPC.Message message6 = null;
                            int i10 = 0;
                            while (i10 < arrayList7.size()) {
                                TLRPC.Update update2 = arrayList7.get(i10);
                                TLRPC.Updates updates4 = updates3;
                                if (update2 instanceof TL_update.TL_updateNewMessage) {
                                    TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update2;
                                    TLRPC.Message message7 = tL_updateNewMessage.message;
                                    z5 = z10;
                                    if (message7.action != null) {
                                        arrayList = arrayList7;
                                        arrayList2 = arrayList8;
                                        str2 = str5;
                                        z10 = z5;
                                        i10++;
                                        arrayList7 = arrayList;
                                        updates3 = updates4;
                                        arrayList8 = arrayList2;
                                        str5 = str2;
                                    } else {
                                        arrayList6.add(message7);
                                        str2 = str5;
                                        Utilities.d.b(new iea(tgaVar7, tL_updateNewMessage, (byte) 0));
                                        arrayList7.remove(i10);
                                        i10--;
                                        arrayList = arrayList7;
                                        z10 = z5;
                                        message6 = message7;
                                        arrayList2 = arrayList8;
                                        i10++;
                                        arrayList7 = arrayList;
                                        updates3 = updates4;
                                        arrayList8 = arrayList2;
                                        str5 = str2;
                                    }
                                } else {
                                    z5 = z10;
                                    str2 = str5;
                                    if (update2 instanceof TL_update.TL_updateNewEphemeralMessage) {
                                        TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update2;
                                        TLRPC.TL_message b = o74.b(tL_updateNewEphemeralMessage.message);
                                        arrayList6.add(b);
                                        arrayList8.add(tL_updateNewEphemeralMessage.message);
                                        arrayList7.remove(i10);
                                        i10--;
                                        message6 = b;
                                        arrayList = arrayList7;
                                        arrayList2 = arrayList8;
                                    } else {
                                        if (update2 instanceof TL_update.TL_updateNewChannelMessage) {
                                            TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update2;
                                            ArrayList arrayList9 = arrayList8;
                                            long S1 = oj7.S1(tL_updateNewChannelMessage);
                                            TLRPC.Chat M0 = tgaVar7.getMessagesController().M0(Long.valueOf(S1));
                                            if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = S1;
                                            } else {
                                                if (wo6Var == null) {
                                                    wo6Var = new wo6();
                                                }
                                                j = S1;
                                                long B0 = db7.B0(tL_updateNewChannelMessage.message);
                                                SparseArray sparseArray = (SparseArray) wo6Var.f(B0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    wo6Var.k(B0, sparseArray);
                                                }
                                                TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                                int i11 = messageReplyHeader2.reply_to_top_id;
                                                if (i11 == 0) {
                                                    i11 = messageReplyHeader2.reply_to_msg_id;
                                                }
                                                TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray.get(i11);
                                                if (messageReplies == null) {
                                                    messageReplies = new TLRPC.TL_messageReplies();
                                                    sparseArray.put(i11, messageReplies);
                                                }
                                                TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                                if (peer != null) {
                                                    messageReplies.recent_repliers.add(0, peer);
                                                }
                                                messageReplies.replies++;
                                            }
                                            wo6 wo6Var2 = wo6Var;
                                            TLRPC.Message message8 = tL_updateNewChannelMessage.message;
                                            arrayList6.add(message8);
                                            Utilities.d.b(new jea(tgaVar7, tL_updateNewChannelMessage, (byte) 0));
                                            arrayList7.remove(i10);
                                            int i12 = i10 - 1;
                                            if (tL_updateNewChannelMessage.message.pinned) {
                                                arrayList3 = arrayList7;
                                                long j2 = j;
                                                i6 = i12;
                                                arrayList2 = arrayList9;
                                                message6 = message8;
                                                Utilities.d.b(new kea(tgaVar7, tL_updateNewChannelMessage, j2, (byte) 0));
                                            } else {
                                                i6 = i12;
                                                arrayList3 = arrayList7;
                                                arrayList2 = arrayList9;
                                                message6 = message8;
                                            }
                                            arrayList = arrayList3;
                                            wo6Var = wo6Var2;
                                            i10 = i6;
                                        } else {
                                            arrayList = arrayList7;
                                            arrayList2 = arrayList8;
                                            if (update2 instanceof TL_update.TL_updateNewScheduledMessage) {
                                                TL_update.TL_updateNewScheduledMessage tL_updateNewScheduledMessage = (TL_update.TL_updateNewScheduledMessage) update2;
                                                int i13 = 0;
                                                while (true) {
                                                    if (i13 < arrayList6.size()) {
                                                        if (((TLRPC.Message) arrayList6.get(i13)).id == tL_updateNewScheduledMessage.message.id) {
                                                            arrayList6.remove(i13);
                                                        } else {
                                                            i13++;
                                                        }
                                                    }
                                                }
                                                TLRPC.Message message9 = tL_updateNewScheduledMessage.message;
                                                arrayList6.add(message9);
                                                arrayList.remove(i10);
                                                i10--;
                                                z10 = true;
                                                message6 = message9;
                                                i10++;
                                                arrayList7 = arrayList;
                                                updates3 = updates4;
                                                arrayList8 = arrayList2;
                                                str5 = str2;
                                            } else if (update2 instanceof TL_update.TL_updateQuickReplyMessage) {
                                                ga9.f(tgaVar7.currentAccount).j(update2, db7.K1(db7Var3.k), db7.J1(db7Var3.k));
                                                TLRPC.Message message10 = ((TL_update.TL_updateQuickReplyMessage) update2).message;
                                                arrayList6.add(message10);
                                                arrayList.remove(i10);
                                                i10--;
                                                message6 = message10;
                                            } else if (update2 instanceof TL_update.TL_updateDeleteScheduledMessages) {
                                                TL_update.TL_updateDeleteScheduledMessages tL_updateDeleteScheduledMessages = (TL_update.TL_updateDeleteScheduledMessages) update2;
                                                if (db7.B0(db7Var3.k) == si3.n(tL_updateDeleteScheduledMessages.peer)) {
                                                    ArrayList<Integer> arrayList10 = tL_updateDeleteScheduledMessages.messages;
                                                    int size = arrayList10.size();
                                                    int i14 = 0;
                                                    while (i14 < size) {
                                                        Integer num2 = arrayList10.get(i14);
                                                        i14++;
                                                        int intValue = num2.intValue();
                                                        ArrayList<Integer> arrayList11 = arrayList10;
                                                        int i15 = 0;
                                                        while (true) {
                                                            if (i15 >= arrayList6.size()) {
                                                                break;
                                                            } else if (((TLRPC.Message) arrayList6.get(i15)).id == intValue) {
                                                                arrayList6.remove(i15);
                                                            } else {
                                                                i15++;
                                                            }
                                                        }
                                                        arrayList10 = arrayList11;
                                                    }
                                                    arrayList.remove(i10);
                                                    i10--;
                                                }
                                            }
                                        }
                                        z10 = false;
                                        i10++;
                                        arrayList7 = arrayList;
                                        updates3 = updates4;
                                        arrayList8 = arrayList2;
                                        str5 = str2;
                                    }
                                    z10 = z5;
                                    i10++;
                                    arrayList7 = arrayList;
                                    updates3 = updates4;
                                    arrayList8 = arrayList2;
                                    str5 = str2;
                                }
                            }
                            TLRPC.Updates updates5 = updates3;
                            ArrayList<TLRPC.Update> arrayList12 = arrayList7;
                            ArrayList arrayList13 = arrayList8;
                            boolean z11 = z10;
                            String str6 = str5;
                            if (arrayList13.isEmpty()) {
                                r62 = 1;
                            } else {
                                r62 = 1;
                                tgaVar7.getMessagesStorage().j1(arrayList13, true);
                            }
                            if (wo6Var != null) {
                                tgaVar7.getMessagesStorage().e1(null, null, wo6Var, r62);
                                uv7 notificationCenter = tgaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r62] = null;
                                i3 = 2;
                                objArr[2] = wo6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i3 = 2;
                            }
                            TLRPC.Message message11 = message6;
                            if (message11 != null) {
                                db7.B0(message11);
                                if (z9 && message11.date != 2147483646) {
                                    z11 = false;
                                }
                                ut5.S(message11);
                                if (!z11) {
                                    Integer num3 = (Integer) tgaVar7.getMessagesController().S.get(Long.valueOf(message11.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(tgaVar7.getMessagesStorage().U(message11.dialog_id, message11.out));
                                        tgaVar7.getMessagesController().S.put(Long.valueOf(message11.dialog_id), num3);
                                    }
                                    message11.unread = num3.intValue() < message11.id;
                                }
                                TLRPC.Message message12 = db7Var3.k;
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
                                updates = updates5;
                                tgaVar7.y0(db7Var3, message11, message11.id, Collections.singletonList(str6), false, -1, hashMap2);
                                db7Var = db7Var3;
                                tgaVar2 = tgaVar7;
                                i5 = db7Var.p1();
                                message5.id = message11.id;
                                z4 = false;
                            } else {
                                db7Var = db7Var3;
                                updates = updates5;
                                if (o21.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i17 = 0; i17 < arrayList12.size(); i17++) {
                                        sb.append(arrayList12.get(i17).getClass().getSimpleName());
                                        sb.append(", ");
                                    }
                                    cg4.b("can't find message in updates " + ((Object) sb));
                                }
                                i5 = 0;
                                z4 = true;
                                tgaVar2 = tgaVar7;
                            }
                            z2 = z11;
                            Utilities.d.b(new lea(tgaVar2, updates, (byte) 0));
                            i4 = i5;
                            z3 = z4;
                            tgaVar3 = tgaVar2;
                        } else {
                            db7Var = db7Var3;
                            i3 = 2;
                            z2 = z8;
                            z3 = false;
                            i4 = 0;
                            tgaVar3 = tgaVar7;
                        }
                    }
                    i = i3;
                    if ((db7.o1(message5) instanceof TLRPC.TL_messageMediaGeoLive) && message5.via_bot_id == 0 && TextUtils.isEmpty(message5.via_bot_name)) {
                        ek6 locationController = tgaVar3.getLocationController();
                        ArrayList arrayList14 = locationController.b;
                        wo6 wo6Var3 = locationController.a;
                        dk6 dk6Var = new dk6();
                        dk6Var.a = message5.dialog_id;
                        dk6Var.b = message5.id;
                        TLRPC.MessageMedia messageMedia3 = message5.media;
                        dk6Var.d = messageMedia3.period;
                        int i18 = messageMedia3.proximity_notification_radius;
                        dk6Var.f = i18;
                        dk6Var.g = i18;
                        int i19 = locationController.currentAccount;
                        dk6Var.e = i19;
                        dk6Var.h = new db7(i19, message5, false, false);
                        if (dk6Var.d == Integer.MAX_VALUE) {
                            dk6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            dk6Var.c = locationController.getConnectionsManager().getCurrentTime() + dk6Var.d;
                        }
                        dk6 dk6Var2 = (dk6) wo6Var3.f(dk6Var.a);
                        tL_error2 = tL_error4;
                        arrayList4 = arrayList6;
                        wo6Var3.k(dk6Var.a, dk6Var);
                        if (dk6Var2 != null) {
                            arrayList14.remove(dk6Var2);
                        }
                        arrayList14.add(dk6Var);
                        locationController.l(dk6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        bm.f3(new uz5(locationController, dk6Var2, dk6Var, (byte) 21));
                    } else {
                        tL_error2 = tL_error4;
                        arrayList4 = arrayList6;
                    }
                    if (z3) {
                        z6 = z8;
                        message3 = message5;
                    } else {
                        tgaVar3.getStatsController().i(a.f(), 1, 1);
                        message5.send_state = 0;
                        message5.errorNewPriceStars = 0L;
                        message5.errorAllowedPriceStars = 0L;
                        if (z8 != z2) {
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(Integer.valueOf(i2));
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(new db7(db7Var.K1, db7Var.k, true, true));
                            tr3 tr3Var = tgaVar3.getMessagesStorage().a;
                            yf1 yf1Var = new yf1(tgaVar3, arrayList4, z8, z2, message5, arrayList15, arrayList16, i2);
                            z6 = z8;
                            message3 = message5;
                            tr3Var.b(yf1Var);
                        } else {
                            boolean z12 = z8;
                            ArrayList arrayList17 = arrayList4;
                            message3 = message5;
                            int i20 = i2;
                            uv7 notificationCenter2 = tgaVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i20);
                            Integer valueOf2 = Integer.valueOf(message3.id);
                            Long valueOf3 = Long.valueOf(message3.dialog_id);
                            Integer valueOf4 = Integer.valueOf(i4);
                            Boolean valueOf5 = Boolean.valueOf(z12);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[i] = message3;
                            objArr2[3] = valueOf3;
                            objArr2[4] = 0L;
                            objArr2[5] = valueOf4;
                            objArr2[6] = valueOf5;
                            notificationCenter2.k(21, objArr2);
                            uv7 notificationCenter3 = tgaVar3.getNotificationCenter();
                            Integer valueOf6 = Integer.valueOf(i20);
                            Integer valueOf7 = Integer.valueOf(message3.id);
                            Long valueOf8 = Long.valueOf(message3.dialog_id);
                            Integer valueOf9 = Integer.valueOf(i4);
                            Boolean valueOf10 = Boolean.valueOf(z12);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf6;
                            objArr3[1] = valueOf7;
                            objArr3[i] = message3;
                            objArr3[3] = valueOf8;
                            objArr3[4] = 0L;
                            objArr3[5] = valueOf9;
                            objArr3[6] = valueOf10;
                            notificationCenter3.k(22, objArr3);
                            tgaVar3.getMessagesStorage().a.b(new mea(tgaVar3, z12, message3, i20, arrayList17, i4));
                            z6 = z12;
                        }
                    }
                    z = z3;
                    tL_error = tL_error2;
                    tgaVar = tgaVar3;
                    r6 = z6;
                } else {
                    db7Var = db7Var3;
                    tga tgaVar8 = tgaVar5;
                    message3 = message5;
                    i = 2;
                    r6 = z8;
                    tL_error = tL_error4;
                    dk.c0(tgaVar8.currentAccount, tL_error, null, tLObject4, new Object[0]);
                    z = true;
                    tgaVar = tgaVar8;
                }
                if (z) {
                    tgaVar.getMessagesStorage().Q0(r6, message3);
                    message3.send_state = i;
                    if (tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        g7b.v(tgaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = g7b.l(tLObject4);
                        message3.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                        g7b.v(tgaVar.currentAccount, false).e0(Arrays.asList(db7Var));
                        tgaVar.getMessagesStorage().c2(db7.B0(message3), message3);
                    }
                    tgaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    tgaVar.c0(message3.id);
                    tgaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xfa(tga tgaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, db7 db7Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = tgaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = db7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
