// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x22 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e32 b;
    public final /* synthetic */ pk7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ x22(e32 e32Var, pk7 pk7Var, int i, byte b) {
        this.a = b;
        this.b = e32Var;
        this.c = pk7Var;
        this.d = i;
    }

    @Override // vpc
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        pk7 pk7Var = this.c;
        e32 e32Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                e32Var.p0 = -1;
                e32Var.y0 = false;
                if (messages_botresults != null) {
                    pk7Var.m4(messages_botresults.users, false);
                    ArrayList<TLRPC.BotInlineResult> arrayList = messages_botresults.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.BotInlineResult botInlineResult = arrayList.get(i2);
                        i2++;
                        TLRPC.BotInlineResult botInlineResult2 = botInlineResult;
                        if (botInlineResult2 instanceof TLRPC.TL_botInlineMediaResult) {
                            TLRPC.TL_botInlineMediaResult tL_botInlineMediaResult = (TLRPC.TL_botInlineMediaResult) botInlineResult2;
                            if (tL_botInlineMediaResult.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i3 = e32Var.x0;
                                e32Var.x0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = znc.h(i).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                nv6 nv6Var = new nv6();
                                fc7 fc7Var = new fc7(i, tL_message, false, true);
                                nv6Var.e = fc7Var;
                                TLRPC.Document I0 = fc7Var.I0();
                                if (I0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= I0.attributes.size()) {
                                            tL_documentAttributeAudio = null;
                                        } else if (I0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                            tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) I0.attributes.get(i4);
                                        } else {
                                            i4++;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        nv6Var.a = tL_documentAttributeAudio.performer;
                                        nv6Var.b = tL_documentAttributeAudio.title;
                                        nv6Var.c = (int) tL_documentAttributeAudio.duration;
                                        e32Var.b0.add(nv6Var);
                                    }
                                }
                            }
                        }
                    }
                    e32Var.w0 = messages_botresults.next_offset;
                    e32Var.s0 = !TextUtils.isEmpty(r13);
                    e32Var.g0();
                    break;
                }
                break;
            default:
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ArrayList arrayList2 = e32Var.a0;
                e32Var.j0 = -1;
                e32Var.l0 = false;
                if (messages_messages != null) {
                    pk7Var.m4(messages_messages.users, false);
                    pk7Var.f4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        nv6 nv6Var2 = new nv6();
                        fc7 fc7Var2 = new fc7(i, message, false, true);
                        nv6Var2.e = fc7Var2;
                        TLRPC.Document I02 = fc7Var2.I0();
                        if (I02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= I02.attributes.size()) {
                                    tL_documentAttributeAudio2 = null;
                                } else if (I02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                    tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) I02.attributes.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                nv6Var2.a = tL_documentAttributeAudio2.performer;
                                nv6Var2.b = tL_documentAttributeAudio2.title;
                                nv6Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(nv6Var2);
                            }
                        }
                    }
                    int i7 = messages_messages.next_rate;
                    e32Var.n0 = i7;
                    if (i7 != 0 || (messages_messages.count > 0 && arrayList2.size() < messages_messages.count)) {
                        z = true;
                    }
                    e32Var.o0 = z;
                    e32Var.g0();
                    break;
                }
                break;
        }
    }
}
