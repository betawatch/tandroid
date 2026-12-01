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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class zaa implements Runnable {
    public final /* synthetic */ byte a = 4;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ zaa(oh2 oh2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = oh2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = iArr;
        this.h = arrayList;
        this.e = z;
        this.n = user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        boolean z;
        oca ocaVar;
        ?? r3;
        String str;
        int i2;
        oca ocaVar2;
        boolean z2;
        TLRPC.Message message;
        char c;
        fl6 fl6Var;
        int i3;
        final z77 z77Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        oca ocaVar3;
        fl6 fl6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String J1;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        fl6 fl6Var3;
        SparseArray sparseArray2;
        fl6 fl6Var4;
        byte b;
        ArrayList arrayList5;
        int i6;
        int i7 = 1;
        switch (this.a) {
            case 0:
                oca ocaVar4 = (oca) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    fl6 fl6Var5 = new fl6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z5 = z4 ? 1 : 0;
                    int i8 = 0;
                    i = 2;
                    fl6 fl6Var6 = null;
                    boolean z6 = z4;
                    oca ocaVar5 = ocaVar4;
                    while (i8 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i8);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            fl6Var5.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i8);
                            i8--;
                            z3 = z6;
                            fl6Var2 = fl6Var5;
                            arrayList4 = arrayList8;
                            ocaVar3 = ocaVar5;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            oca ocaVar6 = ocaVar5;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z3 = z6;
                                Utilities.d.c(new daa(ocaVar6, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i8);
                                i8--;
                                fl6 fl6Var7 = fl6Var5;
                                ocaVar3 = ocaVar6;
                                fl6Var2 = fl6Var7;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z3 = z6;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = v54.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i8);
                                    i8--;
                                    fl6 fl6Var8 = fl6Var5;
                                    ocaVar3 = ocaVar6;
                                    fl6Var2 = fl6Var8;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    fl6 fl6Var9 = fl6Var6;
                                    long S1 = fg7.S1(tL_updateNewChannelMessage);
                                    fg7 messagesController = ocaVar6.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(S1));
                                    if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        fl6Var3 = fl6Var5;
                                        b = 1;
                                        fl6Var4 = fl6Var9;
                                    } else {
                                        fl6 fl6Var10 = fl6Var9 == null ? new fl6() : fl6Var9;
                                        long B0 = z77.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) fl6Var10.f(B0);
                                        fl6Var3 = fl6Var5;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            fl6Var10.k(B0, sparseArray2);
                                        } else {
                                            sparseArray2 = sparseArray4;
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i9 = messageReplyHeader2.reply_to_top_id;
                                        if (i9 == 0) {
                                            i9 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray2.get(i9);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray2.put(i9, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            fl6Var4 = fl6Var10;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            fl6Var4 = fl6Var10;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.c(new eaa(ocaVar6, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i8);
                                    int i10 = i8 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        ocaVar3 = ocaVar6;
                                        fl6Var2 = fl6Var3;
                                        Utilities.d.c(new faa(ocaVar3, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        ocaVar3 = ocaVar6;
                                        arrayList4 = arrayList8;
                                        fl6Var2 = fl6Var3;
                                    }
                                    i8 = i10;
                                    fl6Var6 = fl6Var4;
                                } else {
                                    fl6 fl6Var11 = fl6Var5;
                                    ocaVar3 = ocaVar6;
                                    fl6Var2 = fl6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    fl6 fl6Var12 = fl6Var6;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        fl6Var6 = fl6Var12;
                                        i5 = 1;
                                        z5 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        t59 f = t59.f(ocaVar3.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            J1 = null;
                                        } else {
                                            i4 = 0;
                                            J1 = z77.J1(((z77) arrayList6.get(0)).k);
                                        }
                                        f.j(update, J1, (arrayList6.isEmpty() ? null : Integer.valueOf(z77.I1(((z77) arrayList6.get(i4)).k))).intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        fl6Var6 = fl6Var12;
                                        z3 = z3;
                                    } else {
                                        arrayList4 = arrayList11;
                                        fl6Var6 = fl6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z5 = false;
                        }
                        i8 += i5;
                        i7 = i5;
                        ocaVar5 = ocaVar3;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        fl6Var5 = fl6Var2;
                        z6 = z3;
                    }
                    final boolean z7 = z6;
                    int i11 = i7;
                    fl6 fl6Var13 = fl6Var5;
                    ArrayList arrayList12 = arrayList9;
                    oca ocaVar7 = ocaVar5;
                    fl6 fl6Var14 = fl6Var6;
                    if (!arrayList12.isEmpty()) {
                        ocaVar7.getMessagesStorage().g1(arrayList12, i11);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (fl6Var14 != null) {
                        ocaVar7.getMessagesStorage().b1(null, null, fl6Var14, i11);
                        or7 notificationCenter = ocaVar7.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i11] = null;
                        objArr[2] = fl6Var14;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(78, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i11];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList13 = new ArrayList();
                    int i12 = 0;
                    while (i12 < arrayList6.size()) {
                        z77 z77Var2 = (z77) arrayList6.get(i12);
                        String str2 = (String) arrayList7.get(i12);
                        TLRPC.Message message8 = z77Var2.k;
                        final int i13 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final oca ocaVar8 = ocaVar7;
                        Integer num = (Integer) fl6Var13.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray3.get(num.intValue())) == null) {
                            ocaVar2 = ocaVar8;
                            z2 = z7;
                            z = true;
                            Utilities.d.c(new gaa(ocaVar2, updates, (byte) 1));
                            r3 = z2;
                            ocaVar = ocaVar2;
                        } else {
                            z77.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = z77Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                z77Var = z77Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                fl6Var = fl6Var13;
                                i3 = i12;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ocaVar8.y0((z77) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                fl6Var = fl6Var13;
                                i3 = i12;
                                z77Var = z77Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ocaVar8.y0(z77Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int o1 = z77Var.o1();
                            message2.id = message3.id;
                            int i14 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i14;
                            if (i14 != 0) {
                                message2.flags |= TLObject.FLAG_30;
                            }
                            final long j = message3.grouped_id;
                            if (!z7) {
                                Integer num2 = (Integer) ocaVar8.getMessagesController().Q.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(ocaVar8.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    ocaVar8.getMessagesController().Q.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                message3.unread = num2.intValue() < message3.id;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i13));
                            ocaVar8.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            or7 notificationCenter2 = ocaVar8.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i13);
                            Integer valueOf2 = Integer.valueOf(message2.id);
                            Long valueOf3 = Long.valueOf(message2.dialog_id);
                            Long valueOf4 = Long.valueOf(j);
                            Integer valueOf5 = Integer.valueOf(o1);
                            Boolean valueOf6 = Boolean.valueOf(z5);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[2] = message2;
                            objArr2[c4] = valueOf3;
                            objArr2[c] = valueOf4;
                            objArr2[5] = valueOf5;
                            objArr2[6] = valueOf6;
                            notificationCenter2.k(21, objArr2);
                            or7 notificationCenter3 = ocaVar8.getNotificationCenter();
                            Integer valueOf7 = Integer.valueOf(i13);
                            Integer valueOf8 = Integer.valueOf(message2.id);
                            Long valueOf9 = Long.valueOf(message2.dialog_id);
                            Long valueOf10 = Long.valueOf(j);
                            Integer valueOf11 = Integer.valueOf(o1);
                            Boolean valueOf12 = Boolean.valueOf(z5);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf7;
                            objArr3[1] = valueOf8;
                            objArr3[2] = message2;
                            objArr3[c4] = valueOf9;
                            objArr3[c] = valueOf10;
                            objArr3[5] = valueOf11;
                            objArr3[6] = valueOf12;
                            notificationCenter3.k(22, objArr3);
                            final TLRPC.Message message10 = message2;
                            arrayList13 = arrayList2;
                            ocaVar8.getMessagesStorage().a.c(new Runnable() { // from class: mba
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
                                    boolean z8;
                                    final TLRPC.Message message11 = message10;
                                    boolean c5 = z77.c5(message11);
                                    final boolean z9 = z5;
                                    if (c5) {
                                        r1 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z8 = z9;
                                            final oca ocaVar9 = oca.this;
                                            vi7 messagesStorage = ocaVar9.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long B1 = z77.B1(message11.peer_id);
                                            final int i15 = i13;
                                            boolean z10 = z8;
                                            messagesStorage.c2(j2, B1, Integer.valueOf(i15), message11.id, 0, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            ocaVar9.getMessagesStorage().k1(arrayList14, true, false, false, 0, false, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (z77.e3(message11)) {
                                                long B12 = z77.B1(message11.peer_id);
                                                ArrayList arrayList16 = new ArrayList(1);
                                                arrayList16.add(Integer.valueOf(message11.id));
                                                ocaVar9.getMessagesStorage().P0(B12, arrayList16, false, false, z10 ? 1 : 0, (int) z77.Z1(ocaVar9.currentAccount, message11, 0));
                                                ocaVar9.getMessagesStorage().T1(B12, -B12, arrayList16, null);
                                                gl.d3(new laa(ocaVar9, B12, arrayList16, (byte) 2));
                                            }
                                            final int[] iArr4 = iArr2;
                                            final int[] iArr5 = iArr3;
                                            final boolean z11 = z7;
                                            final z77 z77Var3 = z77Var;
                                            final SparseArray sparseArray5 = sparseArray;
                                            final ArrayList arrayList17 = arrayList13;
                                            final long j3 = j;
                                            final int i16 = o1;
                                            gl.d3(new Runnable() { // from class: z9a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z12;
                                                    int i17;
                                                    int[] iArr6 = iArr4;
                                                    int i18 = iArr6[0] + 1;
                                                    iArr6[0] = i18;
                                                    int i19 = iArr5[0];
                                                    oca ocaVar10 = oca.this;
                                                    boolean z13 = z11;
                                                    boolean z14 = z9;
                                                    if (i18 != i19 || z13 == z14) {
                                                        z12 = z14;
                                                    } else {
                                                        long B02 = z77.B0(z77Var3.k);
                                                        if (z14) {
                                                            SparseArray sparseArray6 = sparseArray5;
                                                            if (sparseArray6.size() > 1) {
                                                                i17 = sparseArray6.keyAt(0);
                                                                z12 = z14;
                                                                ocaVar10.getMessagesController().Z(arrayList17, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                            }
                                                        }
                                                        i17 = 0;
                                                        z12 = z14;
                                                        ocaVar10.getMessagesController().Z(arrayList17, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                    nv6 mediaDataController = ocaVar10.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.x0(message12.dialog_id);
                                                    or7 notificationCenter4 = ocaVar10.getNotificationCenter();
                                                    int i20 = i15;
                                                    Integer valueOf13 = Integer.valueOf(i20);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i21 = i16;
                                                    notificationCenter4.k(or7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    ocaVar10.getNotificationCenter().k(or7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    ocaVar10.c0(i20);
                                                    ocaVar10.h0(i20, z13);
                                                }
                                            });
                                        }
                                        r1 = 5;
                                    }
                                    z8 = r1;
                                    final oca ocaVar92 = oca.this;
                                    vi7 messagesStorage2 = ocaVar92.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long B13 = z77.B1(message11.peer_id);
                                    final int i152 = i13;
                                    boolean z102 = z8;
                                    messagesStorage2.c2(j22, B13, Integer.valueOf(i152), message11.id, 0, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    ocaVar92.getMessagesStorage().k1(arrayList14, true, false, false, 0, false, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (z77.e3(message11)) {
                                    }
                                    final int[] iArr42 = iArr2;
                                    final int[] iArr52 = iArr3;
                                    final boolean z112 = z7;
                                    final z77 z77Var32 = z77Var;
                                    final SparseArray sparseArray52 = sparseArray;
                                    final ArrayList arrayList172 = arrayList13;
                                    final long j32 = j;
                                    final int i162 = o1;
                                    gl.d3(new Runnable() { // from class: z9a
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z12;
                                            int i17;
                                            int[] iArr6 = iArr42;
                                            int i18 = iArr6[0] + 1;
                                            iArr6[0] = i18;
                                            int i19 = iArr52[0];
                                            oca ocaVar10 = oca.this;
                                            boolean z13 = z112;
                                            boolean z14 = z9;
                                            if (i18 != i19 || z13 == z14) {
                                                z12 = z14;
                                            } else {
                                                long B02 = z77.B0(z77Var32.k);
                                                if (z14) {
                                                    SparseArray sparseArray6 = sparseArray52;
                                                    if (sparseArray6.size() > 1) {
                                                        i17 = sparseArray6.keyAt(0);
                                                        z12 = z14;
                                                        ocaVar10.getMessagesController().Z(arrayList172, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                }
                                                i17 = 0;
                                                z12 = z14;
                                                ocaVar10.getMessagesController().Z(arrayList172, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                            }
                                            nv6 mediaDataController = ocaVar10.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.x0(message12.dialog_id);
                                            or7 notificationCenter4 = ocaVar10.getNotificationCenter();
                                            int i20 = i152;
                                            Integer valueOf13 = Integer.valueOf(i20);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i21 = i162;
                                            notificationCenter4.k(or7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                            ocaVar10.getNotificationCenter().k(or7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                            ocaVar10.c0(i20);
                                            ocaVar10.h0(i20, z13);
                                        }
                                    });
                                }
                            });
                            i12 = i3 + 1;
                            ocaVar7 = ocaVar8;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            fl6Var13 = fl6Var;
                            arrayList7 = arrayList;
                        }
                    }
                    ocaVar2 = ocaVar7;
                    z2 = z7;
                    z = false;
                    Utilities.d.c(new gaa(ocaVar2, updates, (byte) 1));
                    r3 = z2;
                    ocaVar = ocaVar2;
                } else {
                    i = 2;
                    ij.c0(ocaVar4.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z4;
                    ocaVar = ocaVar4;
                }
                if (z) {
                    int i15 = 0;
                    while (i15 < arrayList6.size()) {
                        z77 z77Var3 = (z77) arrayList6.get(i15);
                        TLRPC.Message message11 = z77Var3.k;
                        ocaVar.getMessagesStorage().N0(r3, message11);
                        int i16 = i;
                        message11.send_state = i16;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            j2b.v(ocaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = j2b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            j2b.v(ocaVar.currentAccount, false).e0(Arrays.asList(z77Var3));
                            ocaVar.getMessagesStorage().Z1(z77.B0(message11), message11);
                        }
                        ocaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        ocaVar.c0(message11.id);
                        ocaVar.h0(message11.id, r3);
                        i15++;
                        i = i16;
                    }
                    break;
                }
                break;
            case 1:
                oca ocaVar9 = (oca) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                z77 z77Var4 = (z77) this.n;
                boolean z8 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    ocaVar9.getMessagesStorage().k1(arrayList17, false, true, false, 0, false, 0, 0L);
                    x3c x3cVar = ocaVar9.getMessagesController().h4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) x3cVar.e.f(x3c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        x3cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.c(new aaa(ocaVar9, updates2, message12, z8, (byte) 0));
                    break;
                } else {
                    ij.c0(ocaVar9.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                    ocaVar9.h0(message12.id, z8);
                    ocaVar9.k0(z77Var4);
                    break;
                }
            case 2:
                ((oh2) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                break;
            case 3:
                nw4 nw4Var = (nw4) this.b;
                jw4 jw4Var = (jw4) this.c;
                boolean z9 = this.e;
                int[] iArr4 = (int[]) this.d;
                jw4 jw4Var2 = (jw4) this.f;
                mw4[] mw4VarArr = (mw4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = nw4Var.c;
                nw4Var.f = false;
                if (jw4Var != null && (z9 || iArr4.length > 0)) {
                    if (jw4Var2 != null) {
                        nw4Var.d = jw4Var;
                    }
                    for (int i17 = 0; i17 < mw4VarArr.length; i17++) {
                        if (arrayList18.contains(mw4VarArr[i17])) {
                            mw4 mw4Var = mw4VarArr[i17];
                            Object obj = objArr4[i17];
                            mw4Var.a(jw4Var, iArr4);
                        }
                    }
                    for (mw4 mw4Var2 : (mw4[]) arrayList18.toArray(new mw4[0])) {
                        int i18 = 0;
                        while (true) {
                            if (i18 >= mw4VarArr.length) {
                                i18 = -1;
                            } else if (mw4VarArr[i18] != mw4Var2) {
                                i18++;
                            }
                        }
                        if (i18 < 0 && arrayList18.contains(mw4Var2)) {
                            mw4Var2.a(jw4Var, iArr4);
                        }
                    }
                }
                nw4Var.e();
                break;
            case 4:
                i47 i47Var = (i47) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z10 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i19 = i47Var.k;
                ArrayList arrayList19 = i47Var.e;
                e eVar = i47Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        ij.c0(i19, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                        break;
                    } else {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            fg7.s1(i19).e3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i20 = 0;
                        while (true) {
                            if (i20 < arrayList19.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList19.get(i20)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList19.remove(i20);
                                } else {
                                    i20++;
                                }
                            }
                        }
                        b47 b47Var = i47Var.f;
                        i47 i47Var2 = b47Var.c;
                        int i21 = 0;
                        while (true) {
                            arrayList5 = i47Var2.c;
                            if (i21 >= arrayList5.size()) {
                                i6 = -1;
                            } else if (((TLRPC.TL_chatInviteImporter) arrayList5.get(i21)).user_id == tL_chatInviteImporter.user_id) {
                                i6 = i21;
                            } else {
                                i21++;
                            }
                        }
                        if (i6 >= 0) {
                            arrayList5.remove(i6);
                            b47Var.s((!b47Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                b47Var.s(1);
                            }
                        }
                        i47Var.f(i47Var.t, false, true);
                        if (z10) {
                            t21 t21Var = new t21(eVar.getParentActivity(), eVar.getResourceProvider());
                            ne0 ne0Var = t21Var.a;
                            ne0Var.setRoundRadius(gl.M(15.0f));
                            ne0Var.g(user, new bc0(0, user));
                            String k = rgc.k(user, true);
                            String a0 = i47Var.a ? ue6.a0("HasBeenAddedToChannel", null, 2131749110, k) : ue6.a0("HasBeenAddedToGroup", null, 2131749109, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new edc(gl.o()), indexOf, k.length() + indexOf, 18);
                            t21Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                h31.g(eVar, t21Var, 2750).j();
                            } else {
                                h31.f(i47Var.h, t21Var, 2750).j();
                            }
                        }
                        r6 x = eVar.getActionBar().x();
                        if (TextUtils.isEmpty(i47Var.t) && i47Var.l) {
                            x.j(0).setVisibility(arrayList19.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                File file = (File) this.b;
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                ov1 ov1Var = (ov1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                boolean z11 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new rr6(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new k9b(), ov1Var);
                PhotoViewer.r0().V(document, z11 ? document : null, false, null);
                vx2.e().T = z11 ? tL_messages_stickerSet : null;
                break;
            default:
                ((ucc) this.b).z0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                break;
        }
    }

    public /* synthetic */ zaa(nw4 nw4Var, jw4 jw4Var, boolean z, int[] iArr, jw4 jw4Var2, mw4[] mw4VarArr, jw4 jw4Var3, Object[] objArr) {
        this.b = nw4Var;
        this.c = jw4Var;
        this.e = z;
        this.d = iArr;
        this.f = jw4Var2;
        this.h = mw4VarArr;
        this.n = objArr;
    }

    public /* synthetic */ zaa(i47 i47Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = i47Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ zaa(oca ocaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = ocaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public /* synthetic */ zaa(oca ocaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, z77 z77Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ocaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = z77Var;
        this.e = z;
        this.f = tLObject2;
    }

    public /* synthetic */ zaa(ucc uccVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = uccVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public /* synthetic */ zaa(File file, ArrayList arrayList, e eVar, ov1 ov1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = ov1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
