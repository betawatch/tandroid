// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ xs6(long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, ConferenceCall conferenceCall, TLObject tLObject, TLRPC.TL_error tL_error, TL_phone.getGroupCallChainBlocks getgroupcallchainblocks) {
        this.a = (byte) 1;
        this.c = conferenceCall;
        this.d = getgroupcallchainblocks;
        this.b = j;
        this.e = tLObject;
        this.f = tL_error;
        this.h = atomicBoolean;
        this.n = atomicInteger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // java.lang.Runnable
    public final void run() {
        ov6 ov6Var;
        boolean z;
        Runnable runnable;
        boolean z2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        byte b = this.a;
        long j = this.b;
        int i = 0;
        Object obj = this.n;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                ov6 ov6Var2 = (ov6) obj6;
                txb txbVar = (txb) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                gl6 gl6Var = (gl6) obj2;
                Runnable runnable2 = (Runnable) obj;
                txb.a((sxb) obj5);
                sxb d = txb.d(txbVar, "loadReplyMessagesForMessages: (encrypted) loading those messages from storage");
                try {
                    ArrayList arrayList2 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase = ov6Var2.getMessagesStorage().b;
                    Locale locale = Locale.US;
                    ?? r6 = 0;
                    SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT m.data, m.mid, m.date, r.random_id FROM randoms_v2 as r INNER JOIN messages_v2 as m ON r.mid = m.mid AND r.uid = m.uid WHERE r.random_id IN(" + TextUtils.join(",", arrayList) + ")", new Object[0]);
                    while (true) {
                        boolean next = queryFinalized.next();
                        long j2 = this.b;
                        if (!next) {
                            int i2 = r6;
                            Runnable runnable3 = runnable2;
                            queryFinalized.dispose();
                            if (gl6Var.m() != 0) {
                                int i3 = i2;
                                while (i3 < gl6Var.m()) {
                                    ArrayList arrayList3 = (ArrayList) gl6Var.n(i3);
                                    int i4 = i2;
                                    while (i4 < arrayList3.size()) {
                                        TLRPC.MessageReplyHeader messageReplyHeader = ((a87) arrayList3.get(i4)).k.reply_to;
                                        if (messageReplyHeader != null) {
                                            ov6Var = ov6Var2;
                                            messageReplyHeader.reply_to_random_id = 0L;
                                        } else {
                                            ov6Var = ov6Var2;
                                        }
                                        i4++;
                                        ov6Var2 = ov6Var;
                                    }
                                    i3++;
                                    i2 = 0;
                                }
                            }
                            txb.a(d);
                            gl.d3(new md7((Object) ov6Var2, (Object) txb.d(txbVar, "loadReplyMessagesForMessages (encrypted) runOnUIThread: posting notification"), j2, (Object) arrayList2, (byte) 14));
                            if (runnable3 != null) {
                                runnable3.run();
                                break;
                            }
                        } else {
                            NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                            if (byteBufferValue != 0) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                runnable = runnable2;
                                TLdeserialize.readAttachPath(byteBufferValue, ov6Var2.getUserConfig().n);
                                byteBufferValue.reuse();
                                TLdeserialize.id = queryFinalized.intValue(1);
                                TLdeserialize.date = queryFinalized.intValue(2);
                                TLdeserialize.dialog_id = j2;
                                long longValue = queryFinalized.longValue(3);
                                ArrayList arrayList4 = (ArrayList) gl6Var.f(longValue);
                                gl6Var.l(longValue);
                                if (arrayList4 != null) {
                                    z = false;
                                    a87 a87Var = new a87(ov6Var2.currentAccount, TLdeserialize, false, false);
                                    arrayList2.add(a87Var);
                                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                                        a87 a87Var2 = (a87) arrayList4.get(i5);
                                        a87Var2.C = a87Var;
                                        a87Var2.m();
                                        a87Var2.k.reply_to = new TLRPC.TL_messageReplyHeader();
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = a87Var2.k.reply_to;
                                        messageReplyHeader2.flags |= 16;
                                        messageReplyHeader2.reply_to_msg_id = a87Var.L1();
                                    }
                                } else {
                                    z = false;
                                }
                            } else {
                                z = r6;
                                runnable = runnable2;
                            }
                            runnable2 = runnable;
                            r6 = z;
                        }
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
                break;
            case 1:
                ((ConferenceCall) obj6).lambda$poll$7((TL_phone.getGroupCallChainBlocks) obj5, this.b, (TLObject) obj4, (TLRPC.TL_error) obj3, (AtomicBoolean) obj2, (AtomicInteger) obj);
                break;
            case 2:
                dw5 dw5Var = (dw5) obj6;
                ((hd) obj5).b(400L);
                dw5.B0((Context) obj4, dw5Var.a, -j, ((TLRPC.TL_chatInviteExported) obj3).subscription_pricing, (TLRPC.TL_chatInviteImporter) obj2, (TLRPC.ChannelParticipant) obj, dw5Var.H0);
                break;
            case 3:
                ov1 ov1Var = (ov1) obj5;
                TLObject tLObject = (TLObject) obj4;
                TLRPC.FileLocation[] fileLocationArr = (TLRPC.FileLocation[]) obj3;
                String str = (String) obj2;
                TLRPC.FileLocation[] fileLocationArr2 = (TLRPC.FileLocation[]) obj;
                if (((TLRPC.TL_error) obj6) == null) {
                    TLRPC.User X1 = ov1Var.getMessagesController().X1(Long.valueOf(ov1Var.getUserConfig().e()));
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    ArrayList<TLRPC.PhotoSize> arrayList5 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = vd4.x(arrayList5, nr7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = vd4.x(arrayList5, 800, false, null, false);
                    TLRPC.VideoSize y = tL_photos_photo.photo.video_sizes.isEmpty() ? null : vd4.y(1000, tL_photos_photo.photo.video_sizes);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    X1.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (x != null) {
                        tL_userProfilePhoto.photo_small = x.location;
                    }
                    if (x2 != null) {
                        tL_userProfilePhoto.photo_big = x2.location;
                    }
                    if (x == null || fileLocationArr[0] == null) {
                        z2 = true;
                    } else {
                        vd4.H(ov1Var.getCurrentAccount());
                        File L = vd4.L(x, null, true, true);
                        vd4.H(ov1Var.getCurrentAccount());
                        vd4.L(fileLocationArr[0], null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocationArr[0].volume_id);
                        sb.append("_");
                        String k = mm9.k(sb, fileLocationArr[0].local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        String k2 = mm9.k(sb2, x.location.local_id, "@50_50");
                        z2 = true;
                        iq5.z().O(k, k2, jq5.m(ov1Var.getCurrentAccount(), 1, X1));
                    }
                    if (y != null && str != null) {
                        vd4.H(ov1Var.getCurrentAccount());
                        new File(str).renameTo(vd4.L(y, "mp4", z2, z2));
                    } else if (x2 != null && fileLocationArr2[0] != null) {
                        vd4.H(ov1Var.getCurrentAccount());
                        File L2 = vd4.L(x2, null, true, true);
                        vd4.H(ov1Var.getCurrentAccount());
                        vd4.L(fileLocationArr2[0], null, true, true).renameTo(L2);
                    }
                    ov1Var.getMessagesController().U0(X1.id);
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(X1);
                    ov1Var.getMessagesStorage().n1(arrayList6, null, false, true);
                    TLRPC.UserFull Y1 = ov1Var.getMessagesController().Y1(j);
                    Y1.profile_photo = tL_photos_photo.photo;
                    ov1Var.getMessagesStorage().l2(Y1, false);
                    p31.b0(ov1Var).V(Collections.singletonList(X1), gl.T2(ve6.M0(2131754204, null)), gl.O2(ve6.M0(2131754205, null), -1, 0, new io0(j, ov1Var), null), null).j();
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj5;
                ysb ysbVar = (ysb) obj4;
                ig9 ig9Var = new ig9(activity, ysbVar, this.b, (byte[]) obj3);
                ig9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj6);
                ig9Var.q1 = new d4d((ov1) obj2, activity, ysbVar, (a87) obj, (byte) 13);
                ig9Var.show();
                break;
            case 5:
                v3c v3cVar = (v3c) obj6;
                TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) obj5;
                ArrayList arrayList7 = (ArrayList) obj3;
                HashSet hashSet = (HashSet) obj4;
                x30 x30Var = (x30) obj;
                v3cVar.getMessagesController().j4(tL_messages_savedDialogs.users, false);
                v3cVar.getMessagesController().c4(tL_messages_savedDialogs.chats, false);
                long j3 = this.b;
                v3cVar.u(j3, arrayList7, (gl6) obj2, false, 2, -1);
                long j4 = -j3;
                v3cVar.getMessagesStorage().D1(v3cVar.getConnectionsManager().getCurrentTime(), j4, (List) v3cVar.a.f(j3), true);
                v3cVar.getMessagesStorage().k1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 0, 0L);
                int size = arrayList7.size();
                while (i < size) {
                    Object obj7 = arrayList7.get(i);
                    i++;
                    hashSet.remove(Long.valueOf(bh3.n(((TLRPC.TL_forumTopic) obj7).from_id)));
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue2 = ((Long) it.next()).longValue();
                    vi7 messagesStorage = v3cVar.getMessagesStorage();
                    long j5 = j4;
                    j4 = j5;
                    messagesStorage.a.c(new kh7(messagesStorage, j5, longValue2, (byte) 2));
                    v3cVar.s(j3, longValue2);
                }
                if (x30Var != null) {
                    x30Var.run();
                    break;
                }
                break;
            default:
                final o6c o6cVar = (o6c) obj6;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                a8 a8Var = (a8) obj4;
                final ix5 ix5Var = (ix5) obj3;
                final TLRPC.User user = (TLRPC.User) obj2;
                final TLRPC.Chat chat = (TLRPC.Chat) obj;
                final boolean z3 = (channelParticipant instanceof TLRPC.TL_channelParticipantBanned) && (tL_chatBannedRights = channelParticipant.banned_rights) != null && tL_chatBannedRights.view_messages;
                a8Var.setVisibility(0);
                a8Var.setText(ve6.M0(z3 ? 2131743559 : 2131753711, null));
                final long j6 = this.b;
                a8Var.setOnClickListener(new View.OnClickListener() { // from class: a6c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        o6c o6cVar2 = o6c.this;
                        int i6 = o6cVar2.e;
                        ix5Var.v();
                        boolean z4 = z3;
                        TLRPC.User user2 = user;
                        if (!z4) {
                            fg7.s1(i6).e0(j6, user2, null, false, false);
                            return;
                        }
                        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
                        tL_channels_editBanned.participant = fg7.n1(user2);
                        tL_channels_editBanned.channel = fg7.i1(chat);
                        tL_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
                        ConnectionsManager.getInstance(i6).sendRequest(tL_channels_editBanned, new ru9(o6cVar2, (byte) 16));
                    }
                });
                break;
        }
    }

    public /* synthetic */ xs6(v3c v3cVar, TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs, long j, ArrayList arrayList, gl6 gl6Var, HashSet hashSet, x30 x30Var) {
        this.a = (byte) 5;
        this.c = v3cVar;
        this.d = tL_messages_savedDialogs;
        this.b = j;
        this.f = arrayList;
        this.h = gl6Var;
        this.e = hashSet;
        this.n = x30Var;
    }

    public /* synthetic */ xs6(Object obj, Object obj2, Object obj3, long j, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = obj4;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ xs6(Object obj, Object obj2, Object obj3, Object obj4, long j, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = j;
        this.h = obj5;
        this.n = obj6;
    }

    public /* synthetic */ xs6(TLRPC.TL_error tL_error, ov1 ov1Var, TLObject tLObject, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 3;
        this.c = tL_error;
        this.d = ov1Var;
        this.e = tLObject;
        this.f = fileLocationArr;
        this.h = str;
        this.n = fileLocationArr2;
        this.b = j;
    }
}
