// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xk7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xk7(b96 b96Var, long j, boolean z, n7d n7dVar) {
        this.a = (byte) 2;
        this.d = b96Var;
        this.c = j;
        this.b = z;
        this.e = n7dVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ArrayList arrayList;
        TLRPC.MessageAction tL_messageActionChatAddUser;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) tLObject;
                if (tL_channels_channelParticipant != null) {
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant instanceof TLRPC.TL_channelParticipantSelf) {
                        TLRPC.TL_channelParticipantSelf tL_channelParticipantSelf = (TLRPC.TL_channelParticipantSelf) channelParticipant;
                        if (chat.megagroup) {
                            ms7 messagesStorage = wp7Var.getMessagesStorage();
                            long j = chat.id;
                            messagesStorage.getClass();
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            boolean[] zArr = new boolean[1];
                            messagesStorage.a.b(new lq7(messagesStorage, j, zArr, countDownLatch, (byte) 0));
                            try {
                                countDownLatch.await();
                            } catch (Exception e) {
                                messagesStorage.p(e, true);
                            }
                            if (zArr[0]) {
                            }
                        }
                        an.h3(new md7(wp7Var, tL_channels_channelParticipant, (byte) 16));
                        wp7Var.getMessagesStorage().r1(tL_channels_channelParticipant.users, tL_channels_channelParticipant.chats, true, true);
                        long j2 = this.c;
                        if (z && Math.abs(wp7Var.getConnectionsManager().getCurrentTime() - tL_channels_channelParticipant.participant.date) < 86400) {
                            ms7 messagesStorage2 = wp7Var.getMessagesStorage();
                            messagesStorage2.getClass();
                            CountDownLatch countDownLatch2 = new CountDownLatch(1);
                            boolean[] zArr2 = new boolean[1];
                            messagesStorage2.a.b(new lq7(messagesStorage2, j2, zArr2, countDownLatch2, (byte) 1));
                            try {
                                countDownLatch2.await();
                            } catch (Exception e2) {
                                messagesStorage2.p(e2, true);
                            }
                            if (!zArr2[0]) {
                                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                                tL_messageService.flags = 256;
                                int i = wp7Var.getUserConfig().i();
                                tL_messageService.id = i;
                                tL_messageService.local_id = i;
                                tL_messageService.date = tL_channels_channelParticipant.participant.date;
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_messageService.from_id = tL_peerUser;
                                tL_peerUser.user_id = tL_channels_channelParticipant.participant.inviter_id;
                                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                                tL_messageService.peer_id = tL_peerChannel;
                                tL_peerChannel.channel_id = j2;
                                tL_messageService.media_unread = true;
                                tL_messageService.unread = true;
                                tL_messageService.post = true;
                                if (tL_channelParticipantSelf.via_invite && tL_channelParticipantSelf.inviter_id == wp7Var.getUserConfig().e()) {
                                    tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatJoinedByRequest();
                                    tL_messageService.action = tL_messageActionChatAddUser;
                                } else {
                                    tL_messageActionChatAddUser = new TLRPC.TL_messageActionChatAddUser();
                                    tL_messageService.action = tL_messageActionChatAddUser;
                                }
                                tL_messageActionChatAddUser.users.add(Long.valueOf(wp7Var.getUserConfig().e()));
                                tL_messageService.dialog_id = -j2;
                                wp7Var.getUserConfig().u(false);
                                arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                                for (int i2 = 0; i2 < tL_channels_channelParticipant.users.size(); i2++) {
                                    TLRPC.User user = tL_channels_channelParticipant.users.get(i2);
                                    concurrentHashMap.put(Long.valueOf(user.id), user);
                                }
                                arrayList2.add(tL_messageService);
                                arrayList.add(new hh7(wp7Var.currentAccount, (TLRPC.Message) tL_messageService, (AbstractMap) concurrentHashMap, (AbstractMap) null, true, false));
                                if (tL_messageService.from_id.user_id != wp7Var.getUserConfig().e()) {
                                    wp7Var.getMessagesStorage().a.b(new dk7(wp7Var, arrayList, (byte) 2));
                                }
                                wp7Var.getMessagesStorage().o1(arrayList2, true, true, false, 0, false, 0, 0L);
                                ArrayList arrayList3 = arrayList;
                                ms7 messagesStorage3 = wp7Var.getMessagesStorage();
                                messagesStorage3.a.b(new pq7(messagesStorage3, tL_channels_channelParticipant.participant.inviter_id, j2, (byte) 1));
                                an.h3(new dn7((Object) wp7Var, j2, (Object) arrayList3, (Object) tL_channels_channelParticipant, (byte) 15));
                                break;
                            }
                        }
                        arrayList = null;
                        ArrayList arrayList32 = arrayList;
                        ms7 messagesStorage32 = wp7Var.getMessagesStorage();
                        messagesStorage32.a.b(new pq7(messagesStorage32, tL_channels_channelParticipant.participant.inviter_id, j2, (byte) 1));
                        an.h3(new dn7((Object) wp7Var, j2, (Object) arrayList32, (Object) tL_channels_channelParticipant, (byte) 15));
                    }
                }
                break;
            case 1:
                rv0 rv0Var = (rv0) obj2;
                rv0Var.getClass();
                an.h3(new mv0(rv0Var, tL_error, tLObject, (TwoStepVerificationActivity) obj, this.b, this.c));
                break;
            case 2:
                b96 b96Var = (b96) obj2;
                n7d n7dVar = (n7d) obj;
                if (tLObject instanceof wjc) {
                    wp7.w1(b96Var.a).f4(((wjc) tLObject).updates, false);
                } else if (tLObject instanceof xjc) {
                    an.h3(new w86(b96Var, (xjc) tLObject, this.c, (byte) 0));
                }
                an.h3(new fi(b96Var, tL_error, this.b, n7dVar, (byte) 22));
                break;
            case 3:
                an.h3(new mv0((cj6) obj2, tLObject, this.c, (String) obj, this.b, tL_error));
                break;
            default:
                wp7 wp7Var2 = (wp7) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.Updates) {
                        wp7Var2.f4((TLRPC.Updates) tLObject, false);
                    }
                    if (z && !nee.D(user2)) {
                        an.i3(new mk7(wp7Var2, this.c, (byte) 14), 1000L);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xk7(byte b, long j, m28 m28Var, Object obj, boolean z) {
        this.a = b;
        this.d = m28Var;
        this.e = obj;
        this.b = z;
        this.c = j;
    }

    public /* synthetic */ xk7(cj6 cj6Var, long j, String str, boolean z) {
        this.a = (byte) 3;
        this.d = cj6Var;
        this.c = j;
        this.e = str;
        this.b = z;
    }

    public /* synthetic */ xk7(wp7 wp7Var, boolean z, TLRPC.User user, long j) {
        this.a = (byte) 4;
        this.d = wp7Var;
        this.b = z;
        this.e = user;
        this.c = j;
    }
}
