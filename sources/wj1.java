// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wj1(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        byte b = this.a;
        int i = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                hm.c3(new zc7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 6));
                break;
            case 1:
                hm.c3(new lh(obj2, this.b, (Object) tLObject, obj, (byte) 12));
                break;
            case 2:
                hm.c3(new zc7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 8));
                break;
            case 3:
                hm.c3(new lh(obj2, (Object) tLObject, obj, this.b, (byte) 16));
                break;
            case 4:
                hm.c3(new lh(obj2, (Object) tLObject, obj, this.b, (byte) 20));
                break;
            case 5:
                cm6 cm6Var = (cm6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                hm.c3(new rl6(cm6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                hm.c3(new rl6(cm6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
            case 6:
                hm.c3(new lh((iu6) obj2, tL_error, tLObject, (String) obj, this.b));
                break;
            case 7:
                hm.c3(new lh(obj2, (Object) tLObject, obj, this.b, (byte) 27));
                break;
            case 8:
                ye7 ye7Var = (ye7) obj2;
                ye7Var.getClass();
                hm.c3(new lh((Object) ye7Var, (Object) tLObject, this.b, obj, (byte) 29));
                break;
            case 9:
                hm.c3(new pd7(obj2, obj, (Object) tLObject, this.b, (byte) 1));
                break;
            case 10:
                hm.c3(new zc7(obj2, (Object) tL_error, this.b, (Object) tLObject, obj, (byte) 16));
                break;
            case 11:
                ky9 ky9Var = (ky9) obj2;
                String str = (String) obj;
                zj6 zj6Var = ky9Var.h;
                ArrayList arrayList = ky9Var.g;
                int i2 = ky9Var.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    ky9Var.n = str.toLowerCase();
                    ye7.t1(i2).k4(tL_channels_channelParticipants.users, false);
                    ye7.t1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    zj6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = aec.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long B1 = s67.B1(channelParticipant.peer);
                        if (this.b || B1 != e) {
                            zj6Var.k(B1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 12:
                hm.c3(new pd7(obj2, obj, (Object) tLObject, this.b, (byte) 14));
                break;
            default:
                hm.c3(new pd7(obj2, (Object) tLObject, this.b, obj, (byte) 15));
                break;
        }
    }

    public /* synthetic */ wj1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
