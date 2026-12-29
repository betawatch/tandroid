// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn1 implements ud9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ dc7 d;

    public /* synthetic */ vn1(yv1 yv1Var, boolean z, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = z;
        this.d = dc7Var;
    }

    @Override // ud9
    public final void e(long j, cic cicVar) {
        byte b = this.a;
        byte b2 = 0;
        dc7 dc7Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final yv1 yv1Var = this.b;
                yv1Var.getClass();
                if (cicVar != null && cicVar.reaction != null && j != yv1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(dc7Var);
                    TLObject f2 = yv1Var.getMessagesController().f2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(f2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    ttd ttdVar = new ttd();
                    ttdVar.channel = mk7.k1(yv1Var.e);
                    ttdVar.participant = mk7.r1(f2);
                    final byte b3 = 0;
                    yv1Var.getConnectionsManager().sendRequestTyped(ttdVar, new lc(b2), new nbf() { // from class: pp1
                        @Override // nbf
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    e9d e9dVar = (e9d) obj;
                                    yv1 yv1Var2 = yv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (e9dVar != null) {
                                        yv1Var2.getMessagesController().o4(e9dVar.users, false);
                                        yv1Var2.getMessagesController().h4(e9dVar.chats, false);
                                        channelParticipantArr2[0] = e9dVar.participant;
                                    } else {
                                        yv1Var2.getClass();
                                    }
                                    new yh3(yv1Var2, yv1Var2.e, arrayList, arrayList2, channelParticipantArr2, yv1Var2.i7, (int) yv1Var2.b(), yv1Var2.k4, true, new sd((byte) 10)).show();
                                    break;
                                default:
                                    e9d e9dVar2 = (e9d) obj;
                                    yv1 yv1Var3 = yv1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (e9dVar2 != null) {
                                        yv1Var3.getMessagesController().o4(e9dVar2.users, false);
                                        yv1Var3.getMessagesController().h4(e9dVar2.chats, false);
                                        channelParticipantArr3[0] = e9dVar2.participant;
                                    }
                                    new yh3(yv1Var3, yv1Var3.e, arrayList, arrayList2, channelParticipantArr3, yv1Var3.i7, (int) yv1Var3.b(), yv1Var3.k4, true, new sd((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    yv1Var.T5(true);
                    break;
                }
                break;
            default:
                if (cicVar != null && cicVar.reaction != null) {
                    final yv1 yv1Var2 = this.b;
                    if (j != yv1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(dc7Var);
                        TLObject f22 = yv1Var2.getMessagesController().f2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(f22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        ttd ttdVar2 = new ttd();
                        ttdVar2.channel = mk7.k1(yv1Var2.e);
                        ttdVar2.participant = mk7.r1(f22);
                        final byte b4 = 1;
                        yv1Var2.getConnectionsManager().sendRequestTyped(ttdVar2, new lc(b2), new nbf() { // from class: pp1
                            @Override // nbf
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        e9d e9dVar = (e9d) obj;
                                        yv1 yv1Var22 = yv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (e9dVar != null) {
                                            yv1Var22.getMessagesController().o4(e9dVar.users, false);
                                            yv1Var22.getMessagesController().h4(e9dVar.chats, false);
                                            channelParticipantArr22[0] = e9dVar.participant;
                                        } else {
                                            yv1Var22.getClass();
                                        }
                                        new yh3(yv1Var22, yv1Var22.e, arrayList3, arrayList4, channelParticipantArr22, yv1Var22.i7, (int) yv1Var22.b(), yv1Var22.k4, true, new sd((byte) 10)).show();
                                        break;
                                    default:
                                        e9d e9dVar2 = (e9d) obj;
                                        yv1 yv1Var3 = yv1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (e9dVar2 != null) {
                                            yv1Var3.getMessagesController().o4(e9dVar2.users, false);
                                            yv1Var3.getMessagesController().h4(e9dVar2.chats, false);
                                            channelParticipantArr3[0] = e9dVar2.participant;
                                        }
                                        new yh3(yv1Var3, yv1Var3.e, arrayList3, arrayList4, channelParticipantArr3, yv1Var3.i7, (int) yv1Var3.b(), yv1Var3.k4, true, new sd((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        yv1Var2.T5(true);
                        break;
                    }
                }
                break;
        }
    }
}
