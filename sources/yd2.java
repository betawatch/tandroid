// default package

import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class yd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yd2(int i, long j, long j2, a8 a8Var, a8 a8Var2) {
        this.a = (byte) 0;
        this.d = i;
        this.b = j;
        this.c = j2;
        this.e = a8Var;
        this.f = a8Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.a) {
            case 0:
                int i2 = this.d;
                long j = this.b;
                long j2 = this.c;
                a8 a8Var = (a8) this.e;
                a8 a8Var2 = (a8) this.f;
                if (zg7.s1(i2).p2(j, j2, null)) {
                    a8Var.j(pf6.M0(2131743489, null), R.drawable.msg_unmute, null);
                    i = xtb.x6;
                    a8Var2.setVisibility(8);
                } else {
                    a8Var.j(pf6.M0(2131748049, null), R.drawable.msg_mute, null);
                    int i3 = xtb.q7;
                    a8Var2.setVisibility(0);
                    if (zg7.s1(i2).q2(j, j2)) {
                        a8Var2.j(pf6.M0(2131744992, null), R.drawable.msg_tone_off, null);
                    } else {
                        a8Var2.j(pf6.M0(2131744990, null), R.drawable.msg_tone_on, null);
                    }
                    i = i3;
                }
                ee2.c(a8Var, i);
                break;
            case 1:
                hw6 hw6Var = (hw6) this.e;
                long j3 = this.b;
                long j4 = this.c;
                fd7 fd7Var = (fd7) this.f;
                int i4 = this.d;
                try {
                    TL_bots.BotInfo K0 = hw6Var.K0(j3, j4);
                    if (K0 != null) {
                        ol.d3(new xd2(hw6Var, j3, j4, K0, fd7Var, i4));
                    } else if (fd7Var != null) {
                        ol.d3(new qc6(fd7Var, (byte) 20));
                    }
                    break;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 2:
                zg7 zg7Var = (zg7) this.e;
                long j5 = this.b;
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) this.f;
                int i5 = this.d;
                long j6 = this.c;
                LongSparseIntArray longSparseIntArray = zg7Var.x0;
                am6 am6Var = zg7Var.c1;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) am6Var.f(j5);
                if (chatFull != null) {
                    tL_messages_chatFull.full_chat.inviterId = chatFull.inviterId;
                }
                am6Var.k(j5, tL_messages_chatFull.full_chat);
                long j7 = -j5;
                zg7Var.j4.M(j7);
                TLRPC.PeerNotifySettings peerNotifySettings = tL_messages_chatFull.full_chat.notify_settings;
                uu7 uu7Var = zg7Var.getNotificationsController().h0;
                uu7Var.getClass();
                if (peerNotifySettings != null) {
                    uq3 uq3Var = Utilities.e;
                    k40 k40Var = new k40((Object) uu7Var, j7, 0L, (Object) peerNotifySettings, (byte) 12);
                    j7 = j7;
                    uq3Var.c(k40Var);
                }
                for (int i6 = 0; i6 < tL_messages_chatFull.full_chat.bot_info.size(); i6++) {
                    zg7Var.getMediaDataController().H1(j7, tL_messages_chatFull.full_chat.bot_info.get(i6));
                }
                int indexOfKey = longSparseIntArray.indexOfKey(j7);
                if (tL_messages_chatFull.full_chat.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(j7, 1);
                        zg7Var.getNotificationCenter().k(44, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    zg7Var.getNotificationCenter().k(44, new Object[0]);
                }
                zg7Var.r.k(j5, tL_messages_chatFull.full_chat.exported_invite);
                zg7Var.l1.remove(Long.valueOf(j5));
                zg7Var.p1.put(j5, System.currentTimeMillis());
                zg7Var.i4(tL_messages_chatFull.users, false);
                zg7Var.b4(tL_messages_chatFull.chats, false);
                if (tL_messages_chatFull.full_chat.stickerset != null) {
                    zg7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.stickerset);
                }
                if (tL_messages_chatFull.full_chat.emojiset != null) {
                    zg7Var.getMediaDataController().a0(tL_messages_chatFull.full_chat.emojiset);
                }
                zg7Var.getNotificationCenter().k(31, tL_messages_chatFull.full_chat, Integer.valueOf(i5), Boolean.FALSE, Boolean.TRUE);
                TLRPC.Dialog dialog = (TLRPC.Dialog) zg7Var.R.f(j7);
                if (dialog != null) {
                    TLRPC.ChatFull chatFull2 = tL_messages_chatFull.full_chat;
                    if ((chatFull2.flags & 2048) != 0) {
                        int i7 = dialog.folder_id;
                        int i8 = chatFull2.folder_id;
                        if (i7 != i8) {
                            dialog.folder_id = i8;
                            zg7Var.g5(null);
                            zg7Var.getNotificationCenter().k(3, new Object[0]);
                        }
                    }
                    int i9 = dialog.ttl_period;
                    int i10 = tL_messages_chatFull.full_chat.ttl_period;
                    if (i9 != i10) {
                        dialog.ttl_period = i10;
                        zg7Var.getNotificationCenter().k(3, new Object[0]);
                    }
                    boolean z = dialog.view_forum_as_messages;
                    boolean z2 = tL_messages_chatFull.full_chat.view_forum_as_messages;
                    if (z != z2) {
                        dialog.view_forum_as_messages = z2;
                        pj7 messagesStorage = zg7Var.getMessagesStorage();
                        messagesStorage.a.c(new li7(messagesStorage, j6, tL_messages_chatFull.full_chat.view_forum_as_messages, (byte) 1));
                        break;
                    }
                }
                break;
            default:
                ((pj7) this.e).getMessagesController().Y(null, null, null, this.b, true, 0, false, this.c, (TLMethod) this.f, this.d);
                break;
        }
    }

    public /* synthetic */ yd2(og0 og0Var, long j, long j2, Object obj, int i, byte b) {
        this.a = b;
        this.e = og0Var;
        this.b = j;
        this.c = j2;
        this.f = obj;
        this.d = i;
    }

    public /* synthetic */ yd2(zg7 zg7Var, long j, TLRPC.TL_messages_chatFull tL_messages_chatFull, int i, long j2) {
        this.a = (byte) 2;
        this.e = zg7Var;
        this.b = j;
        this.f = tL_messages_chatFull;
        this.d = i;
        this.c = j2;
    }
}
