// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                pl.e3(new kf7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 6));
                break;
            case 1:
                pl.e3(new tg(obj2, this.b, (Object) tLObject, obj, (byte) 12));
                break;
            case 2:
                pl.e3(new kf7(obj2, (Object) tL_error, (Object) tLObject, obj, this.b, (byte) 8));
                break;
            case 3:
                pl.e3(new tg(obj2, (Object) tLObject, obj, this.b, (byte) 16));
                break;
            case 4:
                pl.e3(new tg(obj2, (Object) tLObject, obj, this.b, (byte) 20));
                break;
            case 5:
                no6 no6Var = (no6) obj2;
                TLRPC.TL_chatInviteExported tL_chatInviteExported2 = (TLRPC.TL_chatInviteExported) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_exportedChatInvites tL_messages_exportedChatInvites = (TLRPC.TL_messages_exportedChatInvites) tLObject;
                    if (tL_messages_exportedChatInvites.invites.size() > 0 && tL_chatInviteExported2 != null) {
                        while (i < tL_messages_exportedChatInvites.invites.size()) {
                            if (((TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.get(i)).link.equals(tL_chatInviteExported2.link)) {
                                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tL_messages_exportedChatInvites.invites.remove(i);
                                pl.e3(new co6(no6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                tL_chatInviteExported = null;
                pl.e3(new co6(no6Var, tL_chatInviteExported, tL_error, tLObject, this.b, (byte) 0));
            case 6:
                pl.e3(new tg((sw6) obj2, tL_error, tLObject, (String) obj, this.b));
                break;
            case 7:
                pl.e3(new tg(obj2, (Object) tLObject, obj, this.b, (byte) 27));
                break;
            case 8:
                kh7 kh7Var = (kh7) obj2;
                kh7Var.getClass();
                pl.e3(new tg((Object) kh7Var, (Object) tLObject, this.b, obj, (byte) 29));
                break;
            case 9:
                pl.e3(new ag7(obj2, obj, (Object) tLObject, this.b, (byte) 1));
                break;
            case 10:
                pl.e3(new ag7(obj2, obj, (Object) tLObject, this.b, (byte) 3));
                break;
            case 11:
                bs7 bs7Var = (bs7) obj2;
                bs7Var.getClass();
                pl.e3(new ag7((Object) bs7Var, (Object) tLObject, obj, this.b, (byte) 5));
                break;
            case 12:
                pl.e3(new kf7(obj2, (Object) tL_error, this.b, (Object) tLObject, obj, (byte) 16));
                break;
            case 13:
                j2a j2aVar = (j2a) obj2;
                String str = (String) obj;
                lm6 lm6Var = j2aVar.h;
                ArrayList arrayList = j2aVar.g;
                int i2 = j2aVar.m;
                if (tL_error == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
                    j2aVar.n = str.toLowerCase();
                    kh7.s1(i2).k4(tL_channels_channelParticipants.users, false);
                    kh7.s1(i2).d4(tL_channels_channelParticipants.chats, false);
                    arrayList.clear();
                    lm6Var.b();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    long e = nic.h(i2).e();
                    int size = tL_channels_channelParticipants.participants.size();
                    while (i < size) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i);
                        long C1 = e97.C1(channelParticipant.peer);
                        if (this.b || C1 != e) {
                            lm6Var.k(C1, channelParticipant);
                        } else {
                            arrayList.remove(channelParticipant);
                        }
                        i++;
                    }
                    break;
                }
                break;
            case 14:
                pl.e3(new ag7(obj2, obj, (Object) tLObject, this.b, (byte) 17));
                break;
            default:
                pl.e3(new ag7(obj2, (Object) tLObject, this.b, obj, (byte) 18));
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
