// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements v49 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ n57 d;

    public /* synthetic */ xm1(ku1 ku1Var, boolean z, n57 n57Var, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = z;
        this.d = n57Var;
    }

    @Override // v49
    public final void g(long j, lfc lfcVar) {
        byte b = this.a;
        byte b2 = 0;
        n57 n57Var = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                final ku1 ku1Var = this.b;
                ku1Var.getClass();
                if (lfcVar != null && lfcVar.reaction != null && j != ku1Var.getUserConfig().e() && z) {
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(n57Var);
                    TLObject f2 = ku1Var.getMessagesController().f2(j);
                    final ArrayList arrayList2 = new ArrayList(1);
                    arrayList2.add(f2);
                    final TLRPC.ChannelParticipant[] channelParticipantArr = new TLRPC.ChannelParticipant[1];
                    a3e a3eVar = new a3e();
                    a3eVar.channel = rd7.k1(ku1Var.e);
                    a3eVar.participant = rd7.r1(f2);
                    final byte b3 = 0;
                    ku1Var.getConnectionsManager().sendRequestTyped(a3eVar, new mc(b2), new qjf() { // from class: qo1
                        @Override // qjf
                        public final void a(Object obj, Object obj2) {
                            switch (b3) {
                                case 0:
                                    jhd jhdVar = (jhd) obj;
                                    ku1 ku1Var2 = ku1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr2 = channelParticipantArr;
                                    if (jhdVar != null) {
                                        ku1Var2.getMessagesController().o4(jhdVar.users, false);
                                        ku1Var2.getMessagesController().h4(jhdVar.chats, false);
                                        channelParticipantArr2[0] = jhdVar.participant;
                                    } else {
                                        ku1Var2.getClass();
                                    }
                                    new df3(ku1Var2, ku1Var2.e, arrayList, arrayList2, channelParticipantArr2, ku1Var2.i7, (int) ku1Var2.b(), ku1Var2.k4, true, new ud((byte) 10)).show();
                                    break;
                                default:
                                    jhd jhdVar2 = (jhd) obj;
                                    ku1 ku1Var3 = ku1Var;
                                    TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr;
                                    if (jhdVar2 != null) {
                                        ku1Var3.getMessagesController().o4(jhdVar2.users, false);
                                        ku1Var3.getMessagesController().h4(jhdVar2.chats, false);
                                        channelParticipantArr3[0] = jhdVar2.participant;
                                    }
                                    new df3(ku1Var3, ku1Var3.e, arrayList, arrayList2, channelParticipantArr3, ku1Var3.i7, (int) ku1Var3.b(), ku1Var3.k4, true, new ud((byte) 10)).show();
                                    break;
                            }
                        }
                    });
                    ku1Var.T5(true);
                    break;
                }
                break;
            default:
                if (lfcVar != null && lfcVar.reaction != null) {
                    final ku1 ku1Var2 = this.b;
                    if (j != ku1Var2.getUserConfig().e() && z) {
                        final ArrayList arrayList3 = new ArrayList(1);
                        arrayList3.add(n57Var);
                        TLObject f22 = ku1Var2.getMessagesController().f2(j);
                        final ArrayList arrayList4 = new ArrayList(1);
                        arrayList4.add(f22);
                        final TLRPC.ChannelParticipant[] channelParticipantArr2 = new TLRPC.ChannelParticipant[1];
                        a3e a3eVar2 = new a3e();
                        a3eVar2.channel = rd7.k1(ku1Var2.e);
                        a3eVar2.participant = rd7.r1(f22);
                        final byte b4 = 1;
                        ku1Var2.getConnectionsManager().sendRequestTyped(a3eVar2, new mc(b2), new qjf() { // from class: qo1
                            @Override // qjf
                            public final void a(Object obj, Object obj2) {
                                switch (b4) {
                                    case 0:
                                        jhd jhdVar = (jhd) obj;
                                        ku1 ku1Var22 = ku1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr22 = channelParticipantArr2;
                                        if (jhdVar != null) {
                                            ku1Var22.getMessagesController().o4(jhdVar.users, false);
                                            ku1Var22.getMessagesController().h4(jhdVar.chats, false);
                                            channelParticipantArr22[0] = jhdVar.participant;
                                        } else {
                                            ku1Var22.getClass();
                                        }
                                        new df3(ku1Var22, ku1Var22.e, arrayList3, arrayList4, channelParticipantArr22, ku1Var22.i7, (int) ku1Var22.b(), ku1Var22.k4, true, new ud((byte) 10)).show();
                                        break;
                                    default:
                                        jhd jhdVar2 = (jhd) obj;
                                        ku1 ku1Var3 = ku1Var2;
                                        TLRPC.ChannelParticipant[] channelParticipantArr3 = channelParticipantArr2;
                                        if (jhdVar2 != null) {
                                            ku1Var3.getMessagesController().o4(jhdVar2.users, false);
                                            ku1Var3.getMessagesController().h4(jhdVar2.chats, false);
                                            channelParticipantArr3[0] = jhdVar2.participant;
                                        }
                                        new df3(ku1Var3, ku1Var3.e, arrayList3, arrayList4, channelParticipantArr3, ku1Var3.i7, (int) ku1Var3.b(), ku1Var3.k4, true, new ud((byte) 10)).show();
                                        break;
                                }
                            }
                        });
                        ku1Var2.T5(true);
                        break;
                    }
                }
                break;
        }
    }
}
