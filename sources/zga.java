// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_hideChatJoinRequest;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zga implements Runnable {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ zga(wi2 wi2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = wi2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v71 */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r3;
        int i;
        boolean z;
        pia piaVar;
        String str;
        int i2;
        boolean z2;
        pia piaVar2;
        TLRPC.Message message;
        final int i3;
        int i4;
        final fc7 fc7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        pia piaVar3;
        kp6 kp6Var;
        ArrayList<TLRPC.Update> arrayList3;
        ArrayList arrayList4;
        int i5;
        String N1;
        int i6;
        TLRPC.MessageReplyHeader messageReplyHeader;
        kp6 kp6Var2;
        byte b;
        ArrayList<TLRPC.Update> arrayList5;
        ArrayList arrayList6;
        int i7;
        byte b2 = 6;
        int i8 = 1;
        switch (this.a) {
            case 0:
                pia piaVar4 = (pia) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.e;
                ArrayList arrayList7 = (ArrayList) this.h;
                ArrayList arrayList8 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    kp6 kp6Var3 = new kp6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList9 = updates.updates;
                    ArrayList arrayList10 = new ArrayList();
                    final boolean z5 = z4;
                    int i9 = 0;
                    kp6 kp6Var4 = null;
                    pia piaVar5 = piaVar4;
                    while (i9 < arrayList9.size()) {
                        TLRPC.Update update = arrayList9.get(i9);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            kp6Var3.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList9.remove(i9);
                            i9--;
                            z3 = z4;
                            kp6Var = kp6Var3;
                            arrayList3 = arrayList9;
                            piaVar3 = piaVar5;
                            i6 = 1;
                            arrayList4 = arrayList10;
                        } else {
                            pia piaVar6 = piaVar5;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray2.put(message4.id, message4);
                                z3 = z4;
                                Utilities.d.b(new gga(piaVar6, tL_updateNewMessage, (byte) 1));
                                arrayList9.remove(i9);
                                i9--;
                                piaVar3 = piaVar6;
                                kp6Var = kp6Var3;
                                arrayList3 = arrayList9;
                                arrayList4 = arrayList10;
                            } else {
                                z3 = z4;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b3 = l74.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray2.put(b3.id, b3);
                                    arrayList10.add(tL_updateNewEphemeralMessage.message);
                                    arrayList9.remove(i9);
                                    i9--;
                                    piaVar3 = piaVar6;
                                    kp6Var = kp6Var3;
                                    arrayList3 = arrayList9;
                                    arrayList4 = arrayList10;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    long U1 = pk7.U1(tL_updateNewChannelMessage);
                                    TLRPC.Chat M0 = piaVar6.getMessagesController().M0(Long.valueOf(U1));
                                    if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        kp6Var2 = kp6Var3;
                                        b = 1;
                                    } else {
                                        if (kp6Var4 == null) {
                                            kp6Var4 = new kp6();
                                        }
                                        long E0 = fc7.E0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray3 = (SparseArray) kp6Var4.f(E0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            kp6Var4.k(E0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i10 = messageReplyHeader2.reply_to_top_id;
                                        if (i10 == 0) {
                                            i10 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray3.get(i10);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray3.put(i10, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            kp6Var2 = kp6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            kp6Var2 = kp6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    }
                                    kp6 kp6Var5 = kp6Var4;
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray2.put(message5.id, message5);
                                    Utilities.d.b(new hga(piaVar6, tL_updateNewChannelMessage, b));
                                    arrayList9.remove(i9);
                                    int i11 = i9 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList5 = arrayList9;
                                        kp6Var = kp6Var2;
                                        arrayList4 = arrayList10;
                                        piaVar3 = piaVar6;
                                        Utilities.d.b(new iga(piaVar6, tL_updateNewChannelMessage, U1, (byte) 1));
                                    } else {
                                        piaVar3 = piaVar6;
                                        arrayList5 = arrayList9;
                                        kp6Var = kp6Var2;
                                        arrayList4 = arrayList10;
                                    }
                                    kp6Var4 = kp6Var5;
                                    i9 = i11;
                                    i6 = 1;
                                    arrayList3 = arrayList5;
                                } else {
                                    piaVar3 = piaVar6;
                                    kp6Var = kp6Var3;
                                    arrayList3 = arrayList9;
                                    arrayList4 = arrayList10;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray2.put(message6.id, message6);
                                        arrayList3.remove(i9);
                                        i9--;
                                        i6 = 1;
                                        z5 = true;
                                    } else {
                                        piaVar3 = piaVar3;
                                        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                            bc9 f = bc9.f(piaVar3.currentAccount);
                                            if (arrayList7.isEmpty()) {
                                                i5 = 0;
                                                N1 = null;
                                            } else {
                                                i5 = 0;
                                                N1 = fc7.N1(((fc7) arrayList7.get(0)).k);
                                            }
                                            f.j(update, N1, (arrayList7.isEmpty() ? null : Integer.valueOf(fc7.M1(((fc7) arrayList7.get(i5)).k))).intValue());
                                            TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                            sparseArray2.put(message7.id, message7);
                                            arrayList3.remove(i9);
                                            i9--;
                                            piaVar3 = piaVar3;
                                        }
                                    }
                                }
                                i6 = 1;
                            }
                            i6 = 1;
                            z5 = false;
                        }
                        i9 += i6;
                        kp6Var3 = kp6Var;
                        arrayList9 = arrayList3;
                        i8 = i6;
                        arrayList10 = arrayList4;
                        z4 = z3;
                        piaVar5 = piaVar3;
                    }
                    final boolean z6 = z4;
                    int i12 = i8;
                    kp6 kp6Var6 = kp6Var3;
                    ArrayList arrayList11 = arrayList10;
                    i = 2;
                    if (!arrayList11.isEmpty()) {
                        piaVar5.getMessagesStorage().j1(arrayList11, i12);
                    }
                    char c = 3;
                    char c2 = 4;
                    if (kp6Var4 != null) {
                        piaVar5.getMessagesStorage().e1(null, null, kp6Var4, i12);
                        xw7 notificationCenter = piaVar5.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = kp6Var4;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i12];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList12 = new ArrayList();
                    int i13 = 0;
                    pia piaVar7 = piaVar5;
                    while (i13 < arrayList7.size()) {
                        fc7 fc7Var2 = (fc7) arrayList7.get(i13);
                        String str2 = (String) arrayList8.get(i13);
                        TLRPC.Message message8 = fc7Var2.k;
                        char c3 = c;
                        int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList13 = new ArrayList();
                        final pia piaVar8 = piaVar7;
                        final int[] iArr3 = iArr;
                        Integer num = (Integer) kp6Var6.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray2.get(num.intValue())) == null) {
                            piaVar2 = piaVar8;
                            z2 = z6;
                            z = true;
                            Utilities.d.b(new jga(piaVar2, updates, (byte) 1));
                            r3 = z2;
                            piaVar = piaVar2;
                        } else {
                            fc7.E0(message);
                            arrayList13.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = fc7Var2.k;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                fc7Var = fc7Var2;
                                ArrayList arrayList14 = arrayList8;
                                sparseArray = sparseArray2;
                                i3 = i14;
                                i4 = i13;
                                message2 = message8;
                                arrayList2 = arrayList12;
                                message3 = message;
                                piaVar8.y0((fc7) arrayList7.get(0), message3, message.id, arrayList14, false, -1, message.params);
                                arrayList = arrayList14;
                            } else {
                                i3 = i14;
                                i4 = i13;
                                fc7Var = fc7Var2;
                                message2 = message8;
                                arrayList = arrayList8;
                                sparseArray = sparseArray2;
                                arrayList2 = arrayList12;
                                message3 = message;
                                piaVar8.y0(fc7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int s1 = fc7Var.s1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= TLObject.FLAG_30;
                            }
                            final long j = message3.grouped_id;
                            if (!z6) {
                                Integer num2 = (Integer) piaVar8.getMessagesController().S.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(piaVar8.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    piaVar8.getMessagesController().S.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                message3.unread = num2.intValue() < message3.id;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i3));
                            piaVar8.getStatsController().i(a.f(), 1, 1);
                            arrayList12 = arrayList2;
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            xw7 notificationCenter2 = piaVar8.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i3);
                            Integer valueOf2 = Integer.valueOf(message2.id);
                            Long valueOf3 = Long.valueOf(message2.dialog_id);
                            Long valueOf4 = Long.valueOf(j);
                            Integer valueOf5 = Integer.valueOf(s1);
                            Boolean valueOf6 = Boolean.valueOf(z5);
                            kp6 kp6Var7 = kp6Var6;
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[2] = message2;
                            objArr2[c3] = valueOf3;
                            objArr2[c4] = valueOf4;
                            objArr2[5] = valueOf5;
                            objArr2[6] = valueOf6;
                            notificationCenter2.k(21, objArr2);
                            xw7 notificationCenter3 = piaVar8.getNotificationCenter();
                            Integer valueOf7 = Integer.valueOf(i3);
                            Integer valueOf8 = Integer.valueOf(message2.id);
                            Long valueOf9 = Long.valueOf(message2.dialog_id);
                            Long valueOf10 = Long.valueOf(j);
                            Integer valueOf11 = Integer.valueOf(s1);
                            Boolean valueOf12 = Boolean.valueOf(z5);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf7;
                            objArr3[1] = valueOf8;
                            objArr3[2] = message2;
                            objArr3[c3] = valueOf9;
                            objArr3[c4] = valueOf10;
                            objArr3[5] = valueOf11;
                            objArr3[6] = valueOf12;
                            notificationCenter3.k(22, objArr3);
                            wr3 wr3Var = piaVar8.getMessagesStorage().a;
                            final TLRPC.Message message10 = message2;
                            Runnable runnable = new Runnable() { // from class: tha
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:7:0x0061  */
                                /* JADX WARN: Type inference failed for: r1v2 */
                                /* JADX WARN: Type inference failed for: r1v5 */
                                /* JADX WARN: Type inference failed for: r1v6 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    ?? r1;
                                    boolean z7;
                                    final TLRPC.Message message11 = message10;
                                    boolean n5 = fc7.n5(message11);
                                    final boolean z8 = z5;
                                    if (n5) {
                                        r1 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z7 = z8;
                                            final pia piaVar9 = pia.this;
                                            en7 messagesStorage = piaVar9.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long F1 = fc7.F1(message11.peer_id);
                                            final int i16 = i3;
                                            boolean z9 = z7;
                                            messagesStorage.f2(j2, F1, Integer.valueOf(i16), message11.id, 0, z9 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            piaVar9.getMessagesStorage().n1(arrayList13, true, false, false, 0, false, z9 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (fc7.o3(message11)) {
                                                long F12 = fc7.F1(message11.peer_id);
                                                ArrayList arrayList15 = new ArrayList(1);
                                                arrayList15.add(Integer.valueOf(message11.id));
                                                piaVar9.getMessagesStorage().S0(F12, arrayList15, false, false, z9 ? 1 : 0, (int) fc7.d2(piaVar9.currentAccount, message11, 0));
                                                piaVar9.getMessagesStorage().W1(F12, -F12, arrayList15, null);
                                                bm.g3(new aga(piaVar9, F12, arrayList15, (byte) 0));
                                            }
                                            final int[] iArr4 = iArr2;
                                            final int[] iArr5 = iArr3;
                                            final boolean z10 = z6;
                                            final fc7 fc7Var3 = fc7Var;
                                            final SparseArray sparseArray4 = sparseArray;
                                            final ArrayList arrayList16 = arrayList12;
                                            final long j3 = j;
                                            final int i17 = s1;
                                            bm.g3(new Runnable() { // from class: bga
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11;
                                                    int i18;
                                                    int[] iArr6 = iArr4;
                                                    int i19 = iArr6[0] + 1;
                                                    iArr6[0] = i19;
                                                    int i20 = iArr5[0];
                                                    pia piaVar10 = pia.this;
                                                    boolean z12 = z10;
                                                    boolean z13 = z8;
                                                    if (i19 != i20 || z12 == z13) {
                                                        z11 = z13;
                                                    } else {
                                                        long E02 = fc7.E0(fc7Var3.k);
                                                        if (z13) {
                                                            SparseArray sparseArray5 = sparseArray4;
                                                            if (sparseArray5.size() > 1) {
                                                                i18 = sparseArray5.keyAt(0);
                                                                z11 = z13;
                                                                piaVar10.getMessagesController().Z(arrayList16, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                            }
                                                        }
                                                        i18 = 0;
                                                        z11 = z13;
                                                        piaVar10.getMessagesController().Z(arrayList16, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                    }
                                                    uz6 mediaDataController = piaVar10.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.y0(message12.dialog_id);
                                                    xw7 notificationCenter4 = piaVar10.getNotificationCenter();
                                                    int i21 = i16;
                                                    Integer valueOf13 = Integer.valueOf(i21);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i22 = i17;
                                                    notificationCenter4.k(xw7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z11));
                                                    piaVar10.getNotificationCenter().k(xw7.K, Integer.valueOf(i21), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i22), Boolean.valueOf(z11));
                                                    piaVar10.c0(i21);
                                                    piaVar10.h0(i21, z12);
                                                }
                                            });
                                        }
                                        r1 = 5;
                                    }
                                    z7 = r1;
                                    final pia piaVar92 = pia.this;
                                    en7 messagesStorage2 = piaVar92.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long F13 = fc7.F1(message11.peer_id);
                                    final int i162 = i3;
                                    boolean z92 = z7;
                                    messagesStorage2.f2(j22, F13, Integer.valueOf(i162), message11.id, 0, z92 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    piaVar92.getMessagesStorage().n1(arrayList13, true, false, false, 0, false, z92 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (fc7.o3(message11)) {
                                    }
                                    final int[] iArr42 = iArr2;
                                    final int[] iArr52 = iArr3;
                                    final boolean z102 = z6;
                                    final fc7 fc7Var32 = fc7Var;
                                    final SparseArray sparseArray42 = sparseArray;
                                    final ArrayList arrayList162 = arrayList12;
                                    final long j32 = j;
                                    final int i172 = s1;
                                    bm.g3(new Runnable() { // from class: bga
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z11;
                                            int i18;
                                            int[] iArr6 = iArr42;
                                            int i19 = iArr6[0] + 1;
                                            iArr6[0] = i19;
                                            int i20 = iArr52[0];
                                            pia piaVar10 = pia.this;
                                            boolean z12 = z102;
                                            boolean z13 = z8;
                                            if (i19 != i20 || z12 == z13) {
                                                z11 = z13;
                                            } else {
                                                long E02 = fc7.E0(fc7Var32.k);
                                                if (z13) {
                                                    SparseArray sparseArray5 = sparseArray42;
                                                    if (sparseArray5.size() > 1) {
                                                        i18 = sparseArray5.keyAt(0);
                                                        z11 = z13;
                                                        piaVar10.getMessagesController().Z(arrayList162, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                    }
                                                }
                                                i18 = 0;
                                                z11 = z13;
                                                piaVar10.getMessagesController().Z(arrayList162, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                            }
                                            uz6 mediaDataController = piaVar10.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.y0(message12.dialog_id);
                                            xw7 notificationCenter4 = piaVar10.getNotificationCenter();
                                            int i21 = i162;
                                            Integer valueOf13 = Integer.valueOf(i21);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i22 = i172;
                                            notificationCenter4.k(xw7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z11));
                                            piaVar10.getNotificationCenter().k(xw7.K, Integer.valueOf(i21), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i22), Boolean.valueOf(z11));
                                            piaVar10.c0(i21);
                                            piaVar10.h0(i21, z12);
                                        }
                                    });
                                }
                            };
                            piaVar7 = piaVar8;
                            wr3Var.b(runnable);
                            i13 = i4 + 1;
                            c = c3;
                            iArr = iArr3;
                            sparseArray2 = sparseArray;
                            c2 = c4;
                            arrayList8 = arrayList;
                            kp6Var6 = kp6Var7;
                        }
                    }
                    z2 = z6;
                    z = false;
                    piaVar2 = piaVar7;
                    Utilities.d.b(new jga(piaVar2, updates, (byte) 1));
                    r3 = z2;
                    piaVar = piaVar2;
                } else {
                    r3 = z4;
                    i = 2;
                    dk.c0(piaVar4.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                    piaVar = piaVar4;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList7.size()) {
                        fc7 fc7Var3 = (fc7) arrayList7.get(i16);
                        TLRPC.Message message11 = fc7Var3.k;
                        piaVar.getMessagesStorage().Q0(r3, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            a9b.v(piaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = a9b.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            a9b.v(piaVar.currentAccount, false).e0(Arrays.asList(fc7Var3));
                            piaVar.getMessagesStorage().c2(fc7.E0(message11), message11);
                        }
                        piaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        piaVar.c0(message11.id);
                        piaVar.h0(message11.id, r3);
                        i16++;
                        i = i17;
                    }
                    break;
                }
                break;
            case 1:
                pia piaVar9 = (pia) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                fc7 fc7Var4 = (fc7) this.n;
                boolean z7 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject2;
                    ArrayList<TLRPC.Update> arrayList15 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(message12);
                    piaVar9.getMessagesStorage().n1(arrayList16, false, true, false, 0, false, 0, 0L);
                    sbc sbcVar = piaVar9.getMessagesController().j4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) sbcVar.e.f(sbc.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        sbcVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new xha(piaVar9, updates2, message12, z7, (byte) 0));
                    break;
                } else {
                    dk.c0(piaVar9.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                    piaVar9.h0(message12.id, z7);
                    piaVar9.k0(fc7Var4);
                    break;
                }
            case 2:
                ((wi2) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (TLRPC.User) this.f);
                break;
            case 3:
                wy4 wy4Var = (wy4) this.b;
                sy4 sy4Var = (sy4) this.c;
                boolean z8 = this.e;
                int[] iArr4 = (int[]) this.d;
                sy4 sy4Var2 = (sy4) this.h;
                vy4[] vy4VarArr = (vy4[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList17 = wy4Var.c;
                wy4Var.f = false;
                if (sy4Var != null && (z8 || iArr4.length > 0)) {
                    if (sy4Var2 != null) {
                        wy4Var.d = sy4Var;
                    }
                    for (int i18 = 0; i18 < vy4VarArr.length; i18++) {
                        if (arrayList17.contains(vy4VarArr[i18])) {
                            vy4 vy4Var = vy4VarArr[i18];
                            Object obj = objArr4[i18];
                            vy4Var.a(sy4Var, iArr4);
                        }
                    }
                    for (vy4 vy4Var2 : (vy4[]) arrayList17.toArray(new vy4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 >= vy4VarArr.length) {
                                i19 = -1;
                            } else if (vy4VarArr[i19] != vy4Var2) {
                                i19++;
                            }
                        }
                        if (i19 < 0 && arrayList17.contains(vy4Var2)) {
                            vy4Var2.a(sy4Var, iArr4);
                        }
                    }
                }
                wy4Var.e();
                break;
            case 4:
                p87 p87Var = (p87) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.h;
                boolean z9 = this.e;
                TLRPC.User user = (TLRPC.User) this.n;
                TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = (TLMethod_messages_hideChatJoinRequest) this.f;
                int i20 = p87Var.k;
                ArrayList arrayList18 = p87Var.e;
                e eVar = p87Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        dk.c0(i20, tL_error3, eVar, tLMethod_messages_hideChatJoinRequest, new Object[0]);
                        break;
                    } else {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject3;
                        if (!tL_updates.chats.isEmpty()) {
                            pk7.u1(i20).g3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i21 = 0;
                        while (true) {
                            if (i21 < arrayList18.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList18.get(i21)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList18.remove(i21);
                                } else {
                                    i21++;
                                }
                            }
                        }
                        i87 i87Var = p87Var.f;
                        p87 p87Var2 = i87Var.c;
                        int i22 = 0;
                        while (true) {
                            arrayList6 = p87Var2.c;
                            if (i22 >= arrayList6.size()) {
                                i7 = -1;
                            } else if (((TLRPC.TL_chatInviteImporter) arrayList6.get(i22)).user_id == tL_chatInviteImporter.user_id) {
                                i7 = i22;
                            } else {
                                i22++;
                            }
                        }
                        if (i7 >= 0) {
                            arrayList6.remove(i7);
                            i87Var.s((!i87Var.c.B ? 1 : 0) + i7);
                            if (arrayList6.isEmpty()) {
                                i87Var.s(1);
                            }
                        }
                        p87Var.f(p87Var.t, false, true);
                        if (z9) {
                            n31 n31Var = new n31(eVar.getParentActivity(), eVar.getResourceProvider());
                            mf0 mf0Var = n31Var.a;
                            mf0Var.setRoundRadius(bm.M(15.0f));
                            mf0Var.g(user, new ad0(0, user));
                            String k = moc.k(user, true);
                            String a0 = p87Var.a ? wi6.a0("HasBeenAddedToChannel", null, 2131749036, k) : wi6.a0("HasBeenAddedToGroup", null, 2131749035, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new vkc(bm.o()), indexOf, k.length() + indexOf, 18);
                            n31Var.b.setText(spannableStringBuilder);
                            if (arrayList18.isEmpty()) {
                                b41.g(eVar, n31Var, 2750).j();
                            } else {
                                b41.f(p87Var.h, n31Var, 2750).j();
                            }
                        }
                        s6 w = eVar.getActionBar().w();
                        if (TextUtils.isEmpty(p87Var.t) && p87Var.l) {
                            w.i(0).setVisibility(arrayList18.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                swa swaVar = (swa) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.h;
                gr9 gr9Var = (gr9) this.n;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean z10 = this.e;
                String str4 = (String) this.f;
                String str5 = "none";
                if (tLObject4 instanceof TLRPC.Updates) {
                    Utilities.d.b(new aqa((Object) swaVar, inputsimstatus.matched_subscription_id, tLObject4, (Object) str5, (byte) 5));
                    gr9Var.a("ok");
                    break;
                } else {
                    String str6 = tL_error4 != null ? tL_error4.text : null;
                    swaVar.v("confirmSimBindNative error " + str6);
                    Utilities.d.b(new dra(swaVar, tL_error4, str5, b2));
                    if (!"SIM_BIND_STORE_FAILED".equals(str6) || !z10) {
                        if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str6)) {
                            gr9Var.a("strong_primary");
                            break;
                        } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str6) && !"SIM_BIND_UNAVAILABLE".equals(str6)) {
                            if (str6 == null) {
                                str6 = "error";
                            }
                            gr9Var.a(str6);
                            break;
                        } else {
                            gr9Var.a("fallback");
                            break;
                        }
                    } else {
                        swaVar.u(null);
                        Utilities.d.c(new zz8((Object) swaVar, (Object) str4, (Object) inputsimstatus, (Object) gr9Var, (byte) 27), 2000L);
                        break;
                    }
                }
                break;
            case 6:
                File file = (File) this.b;
                ArrayList arrayList19 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                zv1 zv1Var = (zv1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.n;
                boolean z11 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList19.add(new xv6(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.s0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.s0().p1(arrayList19, 0, 11, false, new dgb(), zv1Var);
                PhotoViewer.s0().V(document, z11 ? document : null, false, null);
                fz2.e().T = z11 ? tL_messages_stickerSet : null;
                break;
            default:
                ((lkc) this.b).u0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (TL_account.passwordInputSettings) this.f);
                break;
        }
    }

    public /* synthetic */ zga(wy4 wy4Var, sy4 sy4Var, boolean z, int[] iArr, sy4 sy4Var2, vy4[] vy4VarArr, sy4 sy4Var3, Object[] objArr) {
        this.b = wy4Var;
        this.c = sy4Var;
        this.e = z;
        this.d = iArr;
        this.h = sy4Var2;
        this.n = vy4VarArr;
        this.f = objArr;
    }

    public /* synthetic */ zga(p87 p87Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest) {
        this.b = p87Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = tL_chatInviteImporter;
        this.e = z;
        this.n = user;
        this.f = tLMethod_messages_hideChatJoinRequest;
    }

    public /* synthetic */ zga(pia piaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = piaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public /* synthetic */ zga(pia piaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fc7 fc7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = piaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = fc7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public /* synthetic */ zga(swa swaVar, TLObject tLObject, TL_account.inputSimStatus inputsimstatus, gr9 gr9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = swaVar;
        this.d = tLObject;
        this.h = inputsimstatus;
        this.n = gr9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public /* synthetic */ zga(lkc lkcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = lkcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = passwordinputsettings;
    }

    public /* synthetic */ zga(File file, ArrayList arrayList, e eVar, zv1 zv1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = zv1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
