// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class v74 extends ph0 {
    public static volatile v74[] a = new v74[4];

    public static TLRPC.TL_message b(k2c k2cVar) {
        int i;
        int i2;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.out = k2cVar.out;
        tL_message.id = (k2cVar.id & (-1879048193)) | 1610612736;
        ukc ukcVar = k2cVar.from_id;
        if (ukcVar != null) {
            tL_message.from_id = ukcVar;
            tL_message.flags |= 256;
        }
        tL_message.peer_id = k2cVar.peer_id;
        int i3 = k2cVar.anchor_msg_id;
        tL_message.ephemeralAnchorMsgId = i3;
        if (k2cVar.welcome || i3 != 0) {
            tL_message.ephemeralReceiverBotId = -1L;
        } else {
            tL_message.ephemeralReceiverBotId = k2cVar.receiver_id;
        }
        tL_message.date = k2cVar.date;
        tL_message.message = k2cVar.message;
        tL_message.transcribed = k2cVar.transcribed;
        tL_message.transcription_timestamps = k2cVar.transcription_timestamps;
        if (k2cVar.noforwards) {
            tL_message.noforwards = true;
            tL_message.flags |= 67108864;
        }
        if (k2cVar.invert_media) {
            tL_message.invert_media = true;
            tL_message.flags |= TLObject.FLAG_27;
        }
        qoc qocVar = k2cVar.rich_message;
        if (qocVar != null) {
            tL_message.rich_message = qocVar;
            tL_message.flags2 |= TLObject.FLAG_13;
        }
        ArrayList<TLRPC.MessageEntity> arrayList = k2cVar.entities;
        if (arrayList != null && !arrayList.isEmpty()) {
            tL_message.entities = k2cVar.entities;
            tL_message.flags |= 128;
        }
        TLRPC.MessageMedia messageMedia = k2cVar.media;
        if (messageMedia != null && k2cVar.rich_message == null) {
            tL_message.media = messageMedia;
            tL_message.flags |= 512;
        }
        TLRPC.ReplyMarkup replyMarkup = k2cVar.reply_markup;
        if (replyMarkup != null) {
            tL_message.reply_markup = replyMarkup;
            tL_message.flags |= 64;
        }
        long j = k2cVar.via_bot_id;
        if (j != 0) {
            tL_message.via_bot_id = j;
            tL_message.flags |= 2048;
        }
        TLRPC.MessageReplyHeader messageReplyHeader = k2cVar.reply_to;
        if (messageReplyHeader != null) {
            TLRPC.MessageReplyHeader messageReplyHeader2 = (TLRPC.MessageReplyHeader) TLObject.deepCopy(messageReplyHeader, new bs3((byte) 14));
            tL_message.reply_to = messageReplyHeader2;
            if (k2cVar.reply_to.reply_to_ephemeral && (i2 = messageReplyHeader2.reply_to_msg_id) != 0) {
                messageReplyHeader2.reply_to_msg_id = (i2 & (-1879048193)) | 1610612752;
            }
            if (messageReplyHeader2.reply_to_top_id == 0 && (i = k2cVar.top_msg_id) != 0) {
                messageReplyHeader2.reply_to_top_id = i;
                messageReplyHeader2.forum_topic = true;
                messageReplyHeader2.flags |= 2;
            }
            tL_message.flags |= 8;
        } else if (k2cVar.top_msg_id != 0) {
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.reply_to_top_id = k2cVar.top_msg_id;
            tL_messageReplyHeader.forum_topic = true;
            tL_messageReplyHeader.flags |= 2;
            tL_message.flags |= 8;
        }
        dc7.E0(tL_message);
        return tL_message;
    }

    public static l2c c(int i, TLRPC.Message message) {
        l2c l2cVar = new l2c();
        l2cVar.out = message.out;
        l2cVar.invert_media = message.invert_media;
        l2cVar.noforwards = message.noforwards;
        l2cVar.id = dc7.T(message.id);
        l2cVar.from_id = message.from_id;
        l2cVar.peer_id = message.peer_id;
        l2cVar.receiver_id = message.ephemeralReceiverBotId;
        if (i != 0) {
            l2cVar.top_msg_id = i;
            l2cVar.flags |= 2;
        }
        l2cVar.date = message.date;
        l2cVar.message = message.message;
        l2cVar.transcribed = message.transcribed;
        l2cVar.transcription_timestamps = message.transcription_timestamps;
        l2cVar.entities = message.entities;
        l2cVar.media = message.media;
        l2cVar.reply_markup = message.reply_markup;
        l2cVar.reply_to = message.reply_to;
        l2cVar.rich_message = message.rich_message;
        l2cVar.via_bot_id = message.via_bot_id;
        l2cVar.anchor_msg_id = message.ephemeralAnchorMsgId;
        return l2cVar;
    }

    public static v74 g(int i) {
        v74 v74Var;
        v74 v74Var2 = a[i];
        if (v74Var2 != null) {
            return v74Var2;
        }
        synchronized (v74.class) {
            v74Var = a[i];
            if (v74Var == null) {
                v74[] v74VarArr = a;
                v74 v74Var3 = new v74(i);
                v74VarArr[i] = v74Var3;
                v74Var = v74Var3;
            }
        }
        return v74Var;
    }

    public final boolean a(TLMethod tLMethod, List list, ubf ubfVar) {
        dxb P0;
        dxb P02;
        if (list == null || list.isEmpty() || (tLMethod instanceof wwd)) {
            return true;
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
            TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod;
            if (tL_messages_sendMessage.ephemeralReceiverBotId != 0) {
                wwd wwdVar = new wwd();
                wwdVar.peer = tL_messages_sendMessage.peer;
                if (tL_messages_sendMessage.ephemeralReceiverBotId == -1) {
                    wwdVar.receiver_id = new ubc();
                    wwdVar.welcome = true;
                } else {
                    wwdVar.receiver_id = getMessagesController().s1(tL_messages_sendMessage.ephemeralReceiverBotId);
                }
                wwdVar.query_id = 0L;
                wwdVar.message = tL_messages_sendMessage.message;
                wwdVar.entities = tL_messages_sendMessage.entities;
                wwdVar.media = null;
                wwdVar.reply_markup = tL_messages_sendMessage.reply_markup;
                wwdVar.rich_message = tL_messages_sendMessage.rich_message;
                wwdVar.random_id = tL_messages_sendMessage.random_id;
                k9c k9cVar = tL_messages_sendMessage.reply_to;
                boolean z = k9cVar instanceof m9c;
                k9c k9cVar2 = k9cVar;
                if (z) {
                    m9c m9cVar = (m9c) k9cVar;
                    k9cVar2 = k9cVar;
                    if (dc7.t3(m9cVar.reply_to_msg_id)) {
                        l9c l9cVar = new l9c();
                        l9cVar.id = dc7.T(m9cVar.reply_to_msg_id);
                        k9cVar2 = l9cVar;
                    }
                }
                wwdVar.reply_to = k9cVar2;
                wwdVar.rich_message = tL_messages_sendMessage.rich_message;
                wwdVar.invert_media = tL_messages_sendMessage.invert_media;
                ubfVar.a(wwdVar);
                return false;
            }
            long m = gj3.m(tL_messages_sendMessage.peer);
            if (m < 0 && (P02 = getMessagesController().P0(-m)) != null) {
                long f = f(tL_messages_sendMessage.message, P02.bot_info);
                if (f != 0) {
                    tL_messages_sendMessage.ephemeralReceiverBotId = f;
                    return a(tLMethod, list, ubfVar);
                }
            }
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            if (tL_messages_sendMedia.ephemeralReceiverBotId != 0) {
                wwd wwdVar2 = new wwd();
                wwdVar2.peer = tL_messages_sendMedia.peer;
                if (tL_messages_sendMedia.ephemeralReceiverBotId == -1) {
                    wwdVar2.receiver_id = new ubc();
                    wwdVar2.welcome = true;
                } else {
                    wwdVar2.receiver_id = getMessagesController().s1(tL_messages_sendMedia.ephemeralReceiverBotId);
                }
                wwdVar2.query_id = 0L;
                wwdVar2.message = tL_messages_sendMedia.message;
                wwdVar2.entities = tL_messages_sendMedia.entities;
                wwdVar2.media = tL_messages_sendMedia.media;
                if (tL_messages_sendMedia.transcribed && !wwdVar2.welcome) {
                    wwdVar2.transcribed = true;
                    wwdVar2.transcription_timestamps = tL_messages_sendMedia.transcription_timestamps;
                }
                wwdVar2.reply_markup = tL_messages_sendMedia.reply_markup;
                wwdVar2.rich_message = null;
                wwdVar2.random_id = tL_messages_sendMedia.random_id;
                k9c k9cVar3 = tL_messages_sendMedia.reply_to;
                boolean z2 = k9cVar3 instanceof m9c;
                k9c k9cVar4 = k9cVar3;
                if (z2) {
                    m9c m9cVar2 = (m9c) k9cVar3;
                    k9cVar4 = k9cVar3;
                    if (dc7.t3(m9cVar2.reply_to_msg_id)) {
                        l9c l9cVar2 = new l9c();
                        l9cVar2.id = dc7.T(m9cVar2.reply_to_msg_id);
                        k9cVar4 = l9cVar2;
                    }
                }
                wwdVar2.reply_to = k9cVar4;
                wwdVar2.invert_media = tL_messages_sendMedia.invert_media;
                ubfVar.a(wwdVar2);
                return false;
            }
            long m2 = gj3.m(tL_messages_sendMedia.peer);
            if (m2 < 0 && (P0 = getMessagesController().P0(-m2)) != null) {
                long f2 = f(tL_messages_sendMedia.message, P0.bot_info);
                if (f2 != 0) {
                    tL_messages_sendMedia.ephemeralReceiverBotId = f2;
                    return a(tLMethod, list, ubfVar);
                }
            }
        }
        return true;
    }

    public final long d(long j, String str) {
        dxb P0;
        if (j >= 0 || (P0 = getMessagesController().P0(-j)) == null) {
            return 0L;
        }
        return f(str, P0.bot_info);
    }

    public final long e(String str, sp6 sp6Var) {
        String str2;
        if (str != null && sp6Var != null && !sp6Var.i() && str.startsWith("/") && str.length() >= 2) {
            int indexOf = str.indexOf(32);
            String substring = indexOf != -1 ? str.substring(1, indexOf) : str.substring(1);
            int indexOf2 = substring.indexOf(64);
            if (indexOf2 != -1) {
                String substring2 = substring.substring(0, indexOf2);
                str2 = substring.substring(indexOf2 + 1);
                substring = substring2;
            } else {
                str2 = null;
            }
            if (substring.isEmpty()) {
                return 0L;
            }
            if (str2 != null) {
                for (int i = 0; i < sp6Var.m(); i++) {
                    wsb wsbVar = (wsb) sp6Var.n(i);
                    if (faf.t(getMessagesController().b2(Long.valueOf(wsbVar.user_id)), str2)) {
                        ArrayList<tsb> arrayList = wsbVar.commands;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            tsb tsbVar = arrayList.get(i2);
                            i2++;
                            tsb tsbVar2 = tsbVar;
                            if (tsbVar2.command.equalsIgnoreCase(substring)) {
                                if (tsbVar2.ephemeral) {
                                    return wsbVar.user_id;
                                }
                                return 0L;
                            }
                        }
                    }
                }
                return 0L;
            }
            long j = 0;
            boolean z = false;
            for (int i3 = 0; i3 < sp6Var.m(); i3++) {
                wsb wsbVar2 = (wsb) sp6Var.n(i3);
                ArrayList<tsb> arrayList2 = wsbVar2.commands;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    tsb tsbVar3 = arrayList2.get(i4);
                    i4++;
                    tsb tsbVar4 = tsbVar3;
                    if (tsbVar4.command.equalsIgnoreCase(substring)) {
                        if (j != 0) {
                            return 0L;
                        }
                        j = wsbVar2.user_id;
                        z = tsbVar4.ephemeral;
                    }
                }
            }
            if (z) {
                return j;
            }
        }
        return 0L;
    }

    public final long f(String str, ArrayList arrayList) {
        if (str == null || arrayList == null || arrayList.isEmpty() || !str.startsWith("/") || str.length() < 2) {
            return 0L;
        }
        sp6 sp6Var = new sp6(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wsb wsbVar = (wsb) obj;
            sp6Var.k(wsbVar.user_id, wsbVar);
        }
        return e(str, sp6Var);
    }
}
