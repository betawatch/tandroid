// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z22 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g32 b;
    public final /* synthetic */ yg7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ z22(g32 g32Var, yg7 yg7Var, int i, byte b) {
        this.a = b;
        this.b = g32Var;
        this.c = yg7Var;
        this.d = i;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        yg7 yg7Var = this.c;
        g32 g32Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                g32Var.p0 = -1;
                g32Var.y0 = false;
                if (messages_botresults != null) {
                    yg7Var.i4(messages_botresults.users, false);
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
                                int i3 = g32Var.x0;
                                g32Var.x0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = xgc.h(i).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                bs6 bs6Var = new bs6();
                                s87 s87Var = new s87(i, tL_message, false, true);
                                bs6Var.e = s87Var;
                                TLRPC.Document F0 = s87Var.F0();
                                if (F0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= F0.attributes.size()) {
                                            tL_documentAttributeAudio = null;
                                        } else if (F0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                            tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) F0.attributes.get(i4);
                                        } else {
                                            i4++;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        bs6Var.a = tL_documentAttributeAudio.performer;
                                        bs6Var.b = tL_documentAttributeAudio.title;
                                        bs6Var.c = (int) tL_documentAttributeAudio.duration;
                                        g32Var.b0.add(bs6Var);
                                    }
                                }
                            }
                        }
                    }
                    g32Var.w0 = messages_botresults.next_offset;
                    g32Var.s0 = !TextUtils.isEmpty(r13);
                    g32Var.g0();
                    break;
                }
                break;
            default:
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ArrayList arrayList2 = g32Var.a0;
                g32Var.j0 = -1;
                g32Var.l0 = false;
                if (messages_messages != null) {
                    yg7Var.i4(messages_messages.users, false);
                    yg7Var.b4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        bs6 bs6Var2 = new bs6();
                        s87 s87Var2 = new s87(i, message, false, true);
                        bs6Var2.e = s87Var2;
                        TLRPC.Document F02 = s87Var2.F0();
                        if (F02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= F02.attributes.size()) {
                                    tL_documentAttributeAudio2 = null;
                                } else if (F02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                    tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) F02.attributes.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                bs6Var2.a = tL_documentAttributeAudio2.performer;
                                bs6Var2.b = tL_documentAttributeAudio2.title;
                                bs6Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(bs6Var2);
                            }
                        }
                    }
                    int i7 = messages_messages.next_rate;
                    g32Var.n0 = i7;
                    if (i7 != 0 || (messages_messages.count > 0 && arrayList2.size() < messages_messages.count)) {
                        z = true;
                    }
                    g32Var.o0 = z;
                    g32Var.g0();
                    break;
                }
                break;
        }
    }
}
