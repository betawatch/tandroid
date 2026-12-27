// default package

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class zl7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zl7(qgb qgbVar, kq7 kq7Var, long j) {
        this.a = (byte) 18;
        this.d = qgbVar;
        this.b = kq7Var;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x023c  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Integer num;
        Integer num2;
        Integer num3;
        long j;
        byte b = 1;
        boolean z = false;
        switch (this.a) {
            case 0:
                int i = 0;
                kq7 kq7Var = (kq7) this.b;
                long j2 = this.c;
                hq7 hq7Var = (hq7) this.d;
                kq7Var.getClass();
                Integer num4 = null;
                if (tLObject instanceof TLRPC.messages_SponsoredMessages) {
                    TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) tLObject;
                    if (messages_sponsoredmessages.messages.isEmpty()) {
                        num3 = null;
                    } else {
                        if ((messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) && (messages_sponsoredmessages.flags & 1) > 0) {
                            num4 = Integer.valueOf(messages_sponsoredmessages.posts_between);
                        }
                        ArrayList arrayList = new ArrayList();
                        an.h3(new xd7(kq7Var, messages_sponsoredmessages, (byte) 20));
                        fv6 fv6Var = new fv6();
                        fv6 fv6Var2 = new fv6();
                        for (int i2 = 0; i2 < messages_sponsoredmessages.users.size(); i2++) {
                            TLRPC.User user = messages_sponsoredmessages.users.get(i2);
                            fv6Var.k(user.id, user);
                        }
                        for (int i3 = 0; i3 < messages_sponsoredmessages.chats.size(); i3++) {
                            TLRPC.Chat chat = messages_sponsoredmessages.chats.get(i3);
                            fv6Var2.k(chat.id, chat);
                        }
                        int size = messages_sponsoredmessages.messages.size();
                        int i4 = -10000000;
                        fv6 fv6Var3 = fv6Var;
                        while (i < size) {
                            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = messages_sponsoredmessages.messages.get(i);
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            if (!tL_sponsoredMessage.entities.isEmpty()) {
                                tL_message.entities = tL_sponsoredMessage.entities;
                                tL_message.flags |= 128;
                            }
                            tL_message.peer_id = kq7Var.C1(j2);
                            tL_message.flags |= 256;
                            tL_message.date = kq7Var.getConnectionsManager().getCurrentTime();
                            int i5 = i4 - 1;
                            tL_message.id = i4;
                            tL_message.message = tL_sponsoredMessage.message;
                            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
                            if (messageMedia != null) {
                                tL_message.flags |= 512;
                            }
                            tL_message.media = messageMedia;
                            fv6 fv6Var4 = fv6Var3;
                            vh7 vh7Var = new vh7(kq7Var.currentAccount, (TLRPC.Message) tL_message, fv6Var4, fv6Var2, true, true);
                            vh7Var.R0 = tL_sponsoredMessage.random_id;
                            vh7Var.S0 = tL_sponsoredMessage.title;
                            vh7Var.T0 = tL_sponsoredMessage.url;
                            vh7Var.U0 = tL_sponsoredMessage.recommended;
                            vh7Var.V0 = tL_sponsoredMessage.photo;
                            vh7Var.W0 = tL_sponsoredMessage.sponsor_info;
                            vh7Var.X0 = tL_sponsoredMessage.additional_info;
                            vh7Var.Y0 = tL_sponsoredMessage.button_text;
                            vh7Var.b1 = tL_sponsoredMessage.can_report;
                            vh7Var.Z0 = tL_sponsoredMessage.color;
                            vh7Var.a1 = tL_sponsoredMessage.media;
                            vh7Var.Z5();
                            vh7Var.C2 = new ArrayList();
                            vh7Var.s0(true);
                            arrayList.add(vh7Var);
                            i++;
                            fv6Var3 = fv6Var4;
                            i4 = i5;
                        }
                        num3 = num4;
                        num4 = arrayList;
                    }
                    num2 = num3;
                    num = num4;
                } else {
                    num = null;
                    num2 = null;
                }
                an.h3(new un7((Object) kq7Var, (Object) num, j2, (Object) hq7Var, (Object) num2, (byte) 9));
                break;
            case 1:
                kq7 kq7Var2 = (kq7) this.b;
                long j3 = this.c;
                vka vkaVar = (vka) this.d;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    kq7Var2.j4(tL_contacts_found.chats, false);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < tL_contacts_found.chats.size(); i6++) {
                        TLRPC.Chat chat2 = tL_contacts_found.chats.get(i6);
                        TLRPC.InputPeer p1 = kq7.p1(chat2);
                        if (chat2.id != j3 && yg2.R(chat2)) {
                            arrayList2.add(p1);
                        }
                    }
                    an.h3(new y20(vkaVar, arrayList2, (byte) 12));
                    break;
                }
                break;
            case 2:
                ((ConferenceCall) this.b).lambda$requestLastBlock$3(this.c, (Runnable) this.d, tLObject, tL_error);
                break;
            case 3:
                kq7 kq7Var3 = (kq7) this.b;
                long j4 = this.c;
                c56 c56Var = (c56) this.d;
                String str = LaunchActivity.I1;
                an.h3(new sn7(tLObject, kq7Var3, j4, c56Var));
                break;
            case 4:
                q57 q57Var = (q57) this.b;
                long j5 = this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    q57.P1(messages_messages.messages);
                    if (!messages_messages.messages.isEmpty()) {
                        nz5.T(messages_messages.messages);
                        q57Var.n(messages_messages.messages, messages_messages.users, messages_messages.chats, false, false);
                        q57Var.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        if (!arrayList4.isEmpty()) {
                            q57Var.getMessagesStorage().a.b(new zo6((Object) q57Var, (Object) arrayList4, j5, (byte) 2));
                            break;
                        }
                    }
                }
                q57Var.getMessagesStorage().j2(j5, arrayList3, false, -1, 0, false, null);
                break;
            case 5:
                kq7 kq7Var4 = (kq7) this.b;
                long j6 = this.c;
                ibd ibdVar = (ibd) this.d;
                if (tLObject != null) {
                    kq7Var4.f4((TLRPC.Updates) tLObject, false);
                    TLRPC.ChatFull P0 = kq7Var4.P0(j6);
                    if (P0 != null) {
                        if (P0 instanceof TLRPC.TL_chatFull) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof TLRPC.TL_channelFull) {
                            P0.flags |= TLObject.FLAG_30;
                        }
                        P0.available_reactions = ibdVar.available_reactions;
                        kq7Var4.getMessagesStorage().T1(P0, false);
                    }
                    an.h3(new bl7(kq7Var4, j6, (byte) 16));
                    break;
                }
                break;
            case 6:
                kq7 kq7Var5 = (kq7) this.b;
                long j7 = this.c;
                e7d e7dVar = (e7d) this.d;
                if (tLObject != null) {
                    mmc mmcVar = (mmc) tLObject;
                    fv6 fv6Var5 = new fv6();
                    fv6 fv6Var6 = new fv6();
                    fv6 fv6Var7 = new fv6();
                    SparseIntArray sparseIntArray = (SparseIntArray) fv6Var5.f(j7);
                    SparseIntArray sparseIntArray2 = (SparseIntArray) fv6Var6.f(j7);
                    SparseArray sparseArray = (SparseArray) fv6Var7.f(j7);
                    for (int i7 = 0; i7 < e7dVar.id.size() && i7 < mmcVar.views.size(); i7++) {
                        TLRPC.TL_messageViews tL_messageViews = mmcVar.views.get(i7);
                        if ((tL_messageViews.flags & 1) != 0) {
                            if (sparseIntArray == null) {
                                sparseIntArray = new SparseIntArray();
                                fv6Var5.k(j7, sparseIntArray);
                            }
                            sparseIntArray.put(e7dVar.id.get(i7).intValue(), tL_messageViews.views);
                        }
                        if ((tL_messageViews.flags & 2) != 0) {
                            if (sparseIntArray2 == null) {
                                sparseIntArray2 = new SparseIntArray();
                                fv6Var6.k(j7, sparseIntArray2);
                            }
                            sparseIntArray2.put(e7dVar.id.get(i7).intValue(), tL_messageViews.forwards);
                        }
                        if ((tL_messageViews.flags & 4) != 0) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                                fv6Var7.k(j7, sparseArray);
                            }
                            sparseArray.put(e7dVar.id.get(i7).intValue(), tL_messageViews.replies);
                        }
                    }
                    kq7Var5.getMessagesStorage().r1(mmcVar.users, mmcVar.chats, true, true);
                    kq7Var5.getMessagesStorage().f1(fv6Var5, fv6Var6, fv6Var7, false);
                    an.h3(new j75((Object) kq7Var5, (Object) mmcVar, (Object) fv6Var5, (Object) fv6Var6, (Object) fv6Var7, (byte) 27));
                    break;
                }
                break;
            case 7:
                kq7 kq7Var6 = (kq7) this.b;
                yyc yycVar = (yyc) this.d;
                long j8 = this.c;
                if (tL_error != null) {
                    an.h3(new h57(kq7Var6, tL_error, yycVar, b));
                    break;
                } else if (tLObject instanceof kmc) {
                    kmc kmcVar = (kmc) tLObject;
                    kq7Var6.f4(kmcVar.updates, false);
                    an.h3(new zi2((Object) kq7Var6, (Object) kmcVar, j8, (byte) 4));
                    break;
                }
                break;
            case 8:
                kq7 kq7Var7 = (kq7) this.b;
                gi7 gi7Var = (gi7) this.d;
                long j9 = this.c;
                if (tLObject instanceof a3c) {
                    kq7Var7.V4 = (a3c) tLObject;
                    an.i3(new xd7(kq7Var7, gi7Var, (byte) 22), Math.max(0L, 0 - (System.currentTimeMillis() - j9)));
                    break;
                } else {
                    kq7Var7.U4 = false;
                    break;
                }
            case 9:
                an.h3(new un7(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 11));
                break;
            case 10:
                kq7 kq7Var8 = (kq7) this.b;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                long j10 = this.c;
                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                if (messages_messages2 != null) {
                    int i8 = messages_messages2.count;
                    if (i8 == 0) {
                        i8 = messages_messages2.messages.size();
                    }
                    int i9 = i8;
                    at7 messagesStorage = kq7Var8.getMessagesStorage();
                    messagesStorage.a.b(new qr7(messagesStorage, 0L, -inputPeer.channel_id, i9, (byte) 1));
                }
                if (j10 != 0) {
                    kq7Var8.getMessagesStorage().v1(j10);
                    break;
                }
                break;
            case 11:
                an.h3(new sn7(this.b, (Object) tLObject, this.c, this.d, (byte) 18));
                break;
            case 12:
                kq7 kq7Var9 = (kq7) this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                long j11 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages3 = (TLRPC.messages_Messages) tLObject;
                    kq7Var9.w4(messages_messages3.messages, dialog.id);
                    if (messages_messages3.messages.isEmpty()) {
                        an.h3(new po7(kq7Var9, dialog, false ? 1 : 0));
                    } else {
                        if (a41.a) {
                            mk4.b("checkLastDialogMessage for " + dialog.id + " has message");
                        }
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        TLRPC.Message message = messages_messages3.messages.get(0);
                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                        tL_dialog.flags = dialog.flags;
                        tL_dialog.top_message = message.id;
                        tL_dialog.last_message_date = message.date;
                        tL_dialog.notify_settings = dialog.notify_settings;
                        tL_dialog.pts = dialog.pts;
                        tL_dialog.unread_count = dialog.unread_count;
                        tL_dialog.unread_mark = dialog.unread_mark;
                        tL_dialog.unread_mentions_count = dialog.unread_mentions_count;
                        tL_dialog.unread_reactions_count = dialog.unread_reactions_count;
                        tL_dialog.unread_poll_votes_count = dialog.unread_poll_votes_count;
                        tL_dialog.read_inbox_max_id = dialog.read_inbox_max_id;
                        tL_dialog.read_outbox_max_id = dialog.read_outbox_max_id;
                        tL_dialog.pinned = dialog.pinned;
                        tL_dialog.pinnedNum = dialog.pinnedNum;
                        tL_dialog.folder_id = dialog.folder_id;
                        tL_dialog.spam = kq7Var9.v2(dialog.id);
                        long j12 = dialog.id;
                        tL_dialog.id = j12;
                        message.dialog_id = j12;
                        tL_messages_dialogs.users.addAll(messages_messages3.users);
                        tL_messages_dialogs.chats.addAll(messages_messages3.chats);
                        tL_messages_dialogs.dialogs.add(tL_dialog);
                        tL_messages_dialogs.messages.addAll(messages_messages3.messages);
                        tL_messages_dialogs.count = 1;
                        Utilities.d.b(new pn7((Object) kq7Var9, z, (Object) tL_messages_dialogs, (byte) (false ? 1 : 0)));
                        kq7Var9.getMessagesStorage().o1(messages_messages3.messages, true, true, false, kq7Var9.getDownloadController().l(), true, 0, 0L);
                    }
                }
                if (j11 != 0) {
                    kq7Var9.getMessagesStorage().v1(j11);
                }
                an.h3(new po7(kq7Var9, dialog, b));
                break;
            case 13:
                kq7 kq7Var10 = (kq7) this.b;
                long j13 = this.c;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.d;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (!tL_messages_peerDialogs.dialogs.isEmpty() && !tL_messages_peerDialogs.chats.isEmpty()) {
                        TLRPC.TL_dialog tL_dialog2 = (TLRPC.TL_dialog) tL_messages_peerDialogs.dialogs.get(0);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs2.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                        tL_messages_dialogs2.messages.addAll(tL_messages_peerDialogs.messages);
                        tL_messages_dialogs2.users.addAll(tL_messages_peerDialogs.users);
                        tL_messages_dialogs2.chats.addAll(tL_messages_peerDialogs.chats);
                        j = j13;
                        kq7Var10.a4(tL_messages_dialogs2, null, null, tL_dialog2.folder_id, 0, 1, kq7Var10.M4, false, false, false);
                        if (j != 0) {
                            kq7Var10.getMessagesStorage().v1(j);
                        }
                        kq7Var10.X0.e(chat3.id);
                        break;
                    }
                }
                j = j13;
                if (j != 0) {
                }
                kq7Var10.X0.e(chat3.id);
                break;
            case 14:
                final rk9 rk9Var = (rk9) this.b;
                long j14 = this.c;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.d;
                int i10 = rk9Var.f;
                if (tLObject instanceof Vector) {
                    final ArrayList arrayList5 = new ArrayList();
                    final ArrayList arrayList6 = new ArrayList();
                    ArrayList<T> arrayList7 = ((Vector) tLObject).objects;
                    int size2 = arrayList7.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj = arrayList7.get(i11);
                        i11++;
                        if (obj instanceof Long) {
                            Long l = (Long) obj;
                            if (j14 != l.longValue()) {
                                arrayList5.add(l);
                                arrayList6.add(0);
                            }
                        } else if (obj instanceof k7c) {
                            k7c k7cVar = (k7c) obj;
                            long j15 = k7cVar.user_id;
                            int i12 = k7cVar.date;
                            if (j14 != j15) {
                                arrayList5.add(Long.valueOf(j15));
                                arrayList6.add(Integer.valueOf(i12));
                            }
                        }
                    }
                    arrayList5.add(Long.valueOf(j14));
                    arrayList6.add(0);
                    final ArrayList arrayList8 = new ArrayList();
                    final wg9 wg9Var = new wg9(rk9Var, arrayList8, (byte) 13);
                    if (yg2.T(chat4)) {
                        wyc wycVar = new wyc();
                        wycVar.limit = kq7.w1(i10).r4.e1.f();
                        wycVar.offset = 0;
                        wycVar.filter = new TLRPC.TL_channelParticipantsRecent();
                        wycVar.channel = kq7.w1(i10).j1(chat4.id);
                        final byte b2 = 0;
                        ConnectionsManager.getInstance(i10).sendRequest(wycVar, new RequestDelegate() { // from class: ok9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b2) {
                                    case 0:
                                        final byte b3 = 0;
                                        final rk9 rk9Var2 = rk9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final wg9 wg9Var2 = wg9Var;
                                        an.h3(new Runnable() { // from class: pk9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b4 = b3;
                                                wg9 wg9Var3 = wg9Var2;
                                                ArrayList arrayList12 = arrayList11;
                                                ArrayList arrayList13 = arrayList10;
                                                ArrayList arrayList14 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                rk9 rk9Var3 = rk9Var2;
                                                switch (b4) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            pic picVar = (pic) tLObject3;
                                                            for (int i13 = 0; i13 < picVar.users.size(); i13++) {
                                                                TLRPC.User user2 = picVar.users.get(i13);
                                                                kq7.w1(rk9Var3.f).p4(user2, false, false);
                                                                int indexOf = arrayList14.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList13.add(new qk9(((Integer) arrayList12.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        wg9Var3.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            blc blcVar = (blc) tLObject3;
                                                            for (int i14 = 0; i14 < blcVar.users.size(); i14++) {
                                                                TLRPC.User user3 = blcVar.users.get(i14);
                                                                kq7.w1(rk9Var3.f).p4(user3, false, false);
                                                                int indexOf2 = arrayList14.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList13.add(new qk9(((Integer) arrayList12.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        wg9Var3.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final rk9 rk9Var3 = rk9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final wg9 wg9Var3 = wg9Var;
                                        an.h3(new Runnable() { // from class: pk9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                wg9 wg9Var32 = wg9Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                rk9 rk9Var32 = rk9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            pic picVar = (pic) tLObject3;
                                                            for (int i13 = 0; i13 < picVar.users.size(); i13++) {
                                                                TLRPC.User user2 = picVar.users.get(i13);
                                                                kq7.w1(rk9Var32.f).p4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new qk9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        wg9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            blc blcVar = (blc) tLObject3;
                                                            for (int i14 = 0; i14 < blcVar.users.size(); i14++) {
                                                                TLRPC.User user3 = blcVar.users.get(i14);
                                                                kq7.w1(rk9Var32.f).p4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new qk9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        wg9Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        s6d s6dVar = new s6d();
                        s6dVar.chat_id = chat4.id;
                        final byte b3 = 1;
                        ConnectionsManager.getInstance(i10).sendRequest(s6dVar, new RequestDelegate() { // from class: ok9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b3) {
                                    case 0:
                                        final byte b32 = 0;
                                        final rk9 rk9Var2 = rk9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final wg9 wg9Var2 = wg9Var;
                                        an.h3(new Runnable() { // from class: pk9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b32;
                                                wg9 wg9Var32 = wg9Var2;
                                                ArrayList arrayList122 = arrayList11;
                                                ArrayList arrayList132 = arrayList10;
                                                ArrayList arrayList142 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                rk9 rk9Var32 = rk9Var2;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            pic picVar = (pic) tLObject3;
                                                            for (int i13 = 0; i13 < picVar.users.size(); i13++) {
                                                                TLRPC.User user2 = picVar.users.get(i13);
                                                                kq7.w1(rk9Var32.f).p4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new qk9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        wg9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            blc blcVar = (blc) tLObject3;
                                                            for (int i14 = 0; i14 < blcVar.users.size(); i14++) {
                                                                TLRPC.User user3 = blcVar.users.get(i14);
                                                                kq7.w1(rk9Var32.f).p4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new qk9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        wg9Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final rk9 rk9Var3 = rk9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final wg9 wg9Var3 = wg9Var;
                                        an.h3(new Runnable() { // from class: pk9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                wg9 wg9Var32 = wg9Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                rk9 rk9Var32 = rk9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            pic picVar = (pic) tLObject3;
                                                            for (int i13 = 0; i13 < picVar.users.size(); i13++) {
                                                                TLRPC.User user2 = picVar.users.get(i13);
                                                                kq7.w1(rk9Var32.f).p4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new qk9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        wg9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            blc blcVar = (blc) tLObject3;
                                                            for (int i14 = 0; i14 < blcVar.users.size(); i14++) {
                                                                TLRPC.User user3 = blcVar.users.get(i14);
                                                                kq7.w1(rk9Var32.f).p4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new qk9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        wg9Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
                break;
            case 15:
                x7a x7aVar = (x7a) this.b;
                int[] iArr = (int[]) this.d;
                long j16 = this.c;
                int i13 = x7aVar.e;
                if (tLObject instanceof TL_phone.groupParticipants) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject;
                    kq7.w1(i13).q4(groupparticipants.users, false);
                    kq7.w1(i13).j4(groupparticipants.chats, false);
                    if (x7aVar.S != null) {
                        mfe.h(i13).e();
                        ArrayList arrayList9 = new ArrayList();
                        for (int i14 : iArr) {
                            ArrayList<TLRPC.GroupCallParticipant> arrayList10 = groupparticipants.participants;
                            int size3 = arrayList10.size();
                            int i15 = 0;
                            while (true) {
                                if (i15 < size3) {
                                    TLRPC.GroupCallParticipant groupCallParticipant = arrayList10.get(i15);
                                    i15++;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = groupCallParticipant;
                                    if (groupCallParticipant2.source == i14) {
                                        arrayList9.add(new VoIPService.RequestedParticipant(groupCallParticipant2, i14));
                                    }
                                }
                            }
                        }
                        x7aVar.S.onMediaDescriptionAvailable(j16, (VoIPService.RequestedParticipant[]) arrayList9.toArray(new VoIPService.RequestedParticipant[0]));
                        break;
                    }
                }
                break;
            case 16:
                an.h3(new un7(this.b, this.d, (Object) tLObject, this.c, (Object) tL_error, (byte) 16));
                break;
            case 17:
                an.h3(new ni9(this.b, (Object) tLObject, this.c, this.d, (byte) 9));
                break;
            case 18:
                qgb qgbVar = (qgb) this.d;
                kq7 kq7Var11 = (kq7) this.b;
                long j17 = this.c;
                qgbVar.getClass();
                an.h3(new un7(qgbVar, tLObject, kq7Var11, tL_error, j17));
                break;
            case 19:
                u2e u2eVar = (u2e) this.b;
                long j18 = this.c;
                c4e c4eVar = (c4e) this.d;
                u2eVar.getClass();
                an.h3(new ni9((Object) u2eVar, (Object) tLObject, j18, (Object) c4eVar, (byte) 16));
                break;
            case 20:
                an.h3(new un7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 23));
                break;
            default:
                an.h3(new un7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 22));
                break;
        }
    }

    public /* synthetic */ zl7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ zl7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
