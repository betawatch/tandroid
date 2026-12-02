// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                ol.d3(new ze7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 6));
                break;
            case 1:
                ol.d3(new sg(obj2, this.b, (Object) tLObject, obj, (byte) 12));
                break;
            case 2:
                ol.d3(new ze7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 8));
                break;
            case 3:
                ol.d3(new sg(obj2, (Object) tLObject, obj, this.b, (byte) 16));
                break;
            case 4:
                ol.d3(new sg(obj2, (Object) tLObject, obj, this.b, (byte) 20));
                break;
            case 5:
                co6 co6Var = (co6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                ol.d3(new rn6(co6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                ol.d3(new rn6(co6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
            case 6:
                ol.d3(new sg((hw6) obj2, tL_error, tLObject, (String) obj, this.b));
                break;
            case 7:
                ol.d3(new sg(obj2, (Object) tLObject, obj, this.b, (byte) 27));
                break;
            case 8:
                zg7 zg7Var = (zg7) obj2;
                zg7Var.getClass();
                ol.d3(new sg((Object) zg7Var, (Object) tLObject, this.b, obj, (byte) 29));
                break;
            case 9:
                ol.d3(new qf7(obj2, obj, (Object) tLObject, this.b, (byte) 1));
                break;
            case 10:
                gr7 gr7Var = (gr7) obj2;
                gr7Var.getClass();
                ol.d3(new qf7((Object) gr7Var, (Object) tLObject, obj, this.b, (byte) 3));
                break;
            case 11:
                ol.d3(new ze7(obj2, (Object) tL_error, this.b, (Object) tLObject, obj, (byte) 16));
                break;
            case 12:
                c1a c1aVar = (c1a) obj2;
                String str = (String) obj;
                am6 am6Var = c1aVar.h;
                ArrayList arrayList = c1aVar.g;
                int i2 = c1aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    c1aVar.n = str.toLowerCase();
                    zg7.s1(i2).i4(tL_channels_channelParticipants.users, false);
                    zg7.s1(i2).b4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    am6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = ygc.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long B1 = t87.B1(channelParticipant.peer);
                        if (this.b || B1 != e) {
                            am6Var.k(B1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 13:
                ol.d3(new qf7(obj2, obj, (Object) tLObject, this.b, (byte) 15));
                break;
            default:
                ol.d3(new qf7(obj2, (Object) tLObject, this.b, obj, (byte) 16));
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
