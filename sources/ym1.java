// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym1 implements f89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ z77 d;

    public /* synthetic */ ym1(ov1 ov1Var, boolean z, z77 z77Var, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = z;
        this.d = z77Var;
    }

    @Override // f89
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        byte b2 = 0;
        z77 z77Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final ov1 ov1Var = this.b;
                ov1Var.getClass();
                if (messagePeerReaction != null && messagePeerReaction.reaction != null && j != ov1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(z77Var);
                    TLObject b22 = ov1Var.getMessagesController().b2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(b22);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                    tL_channels_getParticipant.channel = fg7.i1(ov1Var.e);
                    tL_channels_getParticipant.participant = fg7.k1(b22);
                    final byte b3 = 0;
                    ov1Var.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant, new hc(b2), new ohc() { // from class: vo1
                        @Override // ohc
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                    ov1 ov1Var2 = ov1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (tL_channels_channelParticipant != null) {
                                        ov1Var2.getMessagesController().j4(tL_channels_channelParticipant.users, false);
                                        ov1Var2.getMessagesController().c4(tL_channels_channelParticipant.chats, false);
                                        channelParticipantArr2[0] = tL_channels_channelParticipant.participant;
                                    } else {
                                        ov1Var2.getClass();
                                    }
                                    new sf3(ov1Var2, ov1Var2.e, arrayList, arrayList2, channelParticipantArr2, ov1Var2.d7, (int) ov1Var2.c(), ov1Var2.g4, true, new jc((byte) 10)).show();
                                    break;
                                default:
                                    TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                    ov1 ov1Var3 = ov1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (tL_channels_channelParticipant2 != null) {
                                        ov1Var3.getMessagesController().j4(tL_channels_channelParticipant2.users, false);
                                        ov1Var3.getMessagesController().c4(tL_channels_channelParticipant2.chats, false);
                                        channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                    }
                                    new sf3(ov1Var3, ov1Var3.e, arrayList, arrayList2, channelParticipantArr3, ov1Var3.d7, (int) ov1Var3.c(), ov1Var3.g4, true, new jc((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    ov1Var.M5(true);
                    break;
                }
                break;
            default:
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    final ov1 ov1Var2 = this.b;
                    if (j != ov1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(z77Var);
                        TLObject b23 = ov1Var2.getMessagesController().b2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(b23);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                        tL_channels_getParticipant2.channel = fg7.i1(ov1Var2.e);
                        tL_channels_getParticipant2.participant = fg7.k1(b23);
                        final byte b4 = 1;
                        ov1Var2.getConnectionsManager().sendRequestTyped(tL_channels_getParticipant2, new hc(b2), new ohc() { // from class: vo1
                            @Override // ohc
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                                        ov1 ov1Var22 = ov1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant != null) {
                                            ov1Var22.getMessagesController().j4(tL_channels_channelParticipant.users, false);
                                            ov1Var22.getMessagesController().c4(tL_channels_channelParticipant.chats, false);
                                            channelParticipantArr22[0] = tL_channels_channelParticipant.participant;
                                        } else {
                                            ov1Var22.getClass();
                                        }
                                        new sf3(ov1Var22, ov1Var22.e, arrayList3, arrayList4, channelParticipantArr22, ov1Var22.d7, (int) ov1Var22.c(), ov1Var22.g4, true, new jc((byte) 10)).show();
                                        break;
                                    default:
                                        TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant2 = (TLRPC.TL_channels_channelParticipant) obj;
                                        ov1 ov1Var3 = ov1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (tL_channels_channelParticipant2 != null) {
                                            ov1Var3.getMessagesController().j4(tL_channels_channelParticipant2.users, false);
                                            ov1Var3.getMessagesController().c4(tL_channels_channelParticipant2.chats, false);
                                            channelParticipantArr3[0] = tL_channels_channelParticipant2.participant;
                                        }
                                        new sf3(ov1Var3, ov1Var3.e, arrayList3, arrayList4, channelParticipantArr3, ov1Var3.d7, (int) ov1Var3.c(), ov1Var3.g4, true, new jc((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        ov1Var2.M5(true);
                        break;
                    }
                }
                break;
        }
    }
}
