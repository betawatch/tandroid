// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w42 implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d52 b;
    public final /* synthetic */ kq7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ w42(d52 d52Var, kq7 kq7Var, int i, byte b) {
        this.a = b;
        this.b = d52Var;
        this.c = kq7Var;
        this.d = i;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        kq7 kq7Var = this.c;
        d52 d52Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                d52Var.s0 = -1;
                d52Var.B0 = false;
                if (messages_botresults != null) {
                    kq7Var.q4(messages_botresults.users, false);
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
                                int i3 = d52Var.A0;
                                d52Var.A0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = mfe.h(i).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                k17 k17Var = new k17();
                                vh7 vh7Var = new vh7(i, tL_message, false, true);
                                k17Var.e = vh7Var;
                                TLRPC.Document I0 = vh7Var.I0();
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
                                        k17Var.a = tL_documentAttributeAudio.performer;
                                        k17Var.b = tL_documentAttributeAudio.title;
                                        k17Var.c = (int) tL_documentAttributeAudio.duration;
                                        d52Var.e0.add(k17Var);
                                    }
                                }
                            }
                        }
                    }
                    d52Var.z0 = messages_botresults.next_offset;
                    d52Var.v0 = !TextUtils.isEmpty(r13);
                    d52Var.h0();
                    break;
                }
                break;
            default:
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ArrayList arrayList2 = d52Var.d0;
                d52Var.m0 = -1;
                d52Var.o0 = false;
                if (messages_messages != null) {
                    kq7Var.q4(messages_messages.users, false);
                    kq7Var.j4(messages_messages.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        k17 k17Var2 = new k17();
                        vh7 vh7Var2 = new vh7(i, message, false, true);
                        k17Var2.e = vh7Var2;
                        TLRPC.Document I02 = vh7Var2.I0();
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
                                k17Var2.a = tL_documentAttributeAudio2.performer;
                                k17Var2.b = tL_documentAttributeAudio2.title;
                                k17Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(k17Var2);
                            }
                        }
                    }
                    int i7 = messages_messages.next_rate;
                    d52Var.q0 = i7;
                    if (i7 != 0 || (messages_messages.count > 0 && arrayList2.size() < messages_messages.count)) {
                        z = true;
                    }
                    d52Var.r0 = z;
                    d52Var.h0();
                    break;
                }
                break;
        }
    }
}
