// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xi1(Object obj, Object obj2, boolean z, byte b) {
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
                hl.d3(new fd7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 6));
                break;
            case 1:
                hl.d3(new lg(obj2, this.b, (Object) tLObject, obj, (byte) 12));
                break;
            case 2:
                hl.d3(new fd7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 8));
                break;
            case 3:
                hl.d3(new lg(obj2, (Object) tLObject, obj, this.b, (byte) 16));
                break;
            case 4:
                hl.d3(new lg(obj2, (Object) tLObject, obj, this.b, (byte) 20));
                break;
            case 5:
                lm6 lm6Var = (lm6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                hl.d3(new am6(lm6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                hl.d3(new am6(lm6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
            case 6:
                hl.d3(new lg((qu6) obj2, tL_error, tLObject, (String) obj, this.b));
                break;
            case 7:
                hl.d3(new lg(obj2, (Object) tLObject, obj, this.b, (byte) 27));
                break;
            case 8:
                ef7 ef7Var = (ef7) obj2;
                ef7Var.getClass();
                hl.d3(new lg((Object) ef7Var, (Object) tLObject, this.b, obj, (byte) 29));
                break;
            case 9:
                hl.d3(new vd7(obj2, obj, (Object) tLObject, this.b, (byte) 1));
                break;
            case 10:
                np7 np7Var = (np7) obj2;
                np7Var.getClass();
                hl.d3(new vd7((Object) np7Var, (Object) tLObject, obj, this.b, (byte) 3));
                break;
            case 11:
                hl.d3(new fd7(obj2, (Object) tL_error, this.b, (Object) tLObject, obj, (byte) 16));
                break;
            case 12:
                jz9 jz9Var = (jz9) obj2;
                String str = (String) obj;
                ik6 ik6Var = jz9Var.h;
                ArrayList arrayList = jz9Var.g;
                int i2 = jz9Var.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    jz9Var.n = str.toLowerCase();
                    ef7.s1(i2).j4(tL_channels_channelParticipants.users, false);
                    ef7.s1(i2).c4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    ik6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = wec.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long B1 = a77.B1(channelParticipant.peer);
                        if (this.b || B1 != e) {
                            ik6Var.k(B1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 13:
                hl.d3(new vd7(obj2, obj, (Object) tLObject, this.b, (byte) 15));
                break;
            default:
                hl.d3(new vd7(obj2, (Object) tLObject, this.b, obj, (byte) 16));
                break;
        }
    }

    public /* synthetic */ xi1(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
