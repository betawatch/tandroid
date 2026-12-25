// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yia implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cja b;

    public /* synthetic */ yia(cja cjaVar, byte b) {
        this.a = b;
        this.b = cjaVar;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                jtc jtcVar = (jtc) obj2;
                cja cjaVar = this.b;
                xp7 xp7Var = cjaVar.Y1;
                jtcVar.J = true;
                int M = cn.M(64.0f);
                arrayList.add(yrc.F(cn.M(64.0f)));
                if (cjaVar.T1 || cjaVar.b2) {
                    M += cjaVar.U0(true, arrayList, uo6.M0(2131753859, null), cjaVar.V1, false, false, -1);
                }
                if (!cjaVar.T1) {
                    if (TextUtils.isEmpty(cjaVar.k2) && !cjaVar.b2) {
                        jtcVar.V();
                        yrc c = yrc.c(1, R.drawable.msg2_folder, uo6.M0(2131744059, null));
                        c.r = true;
                        arrayList.add(c);
                        jtcVar.U();
                        M += cn.M(50.0f);
                    }
                    if (!cjaVar.b2 && xp7Var != null) {
                        M += cjaVar.U0(true, arrayList, uo6.M0(2131753858, null), xp7Var.c, xp7Var.f, !xp7Var.e, 2);
                    }
                    M = M + cjaVar.U0(false, arrayList, uo6.M0(2131753861, null), cjaVar.W1, cjaVar.o2 || cjaVar.n2, cjaVar.m2, 3) + cjaVar.U0(false, arrayList, uo6.M0(2131753860, null), cjaVar.X1, cjaVar.v2 || cjaVar.u2, cjaVar.t2, 4);
                }
                if (arrayList.size() <= ((cjaVar.T1 || !TextUtils.isEmpty(cjaVar.k2) || cjaVar.b2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(cjaVar.k2)) {
                        arrayList.add(g52.i(uo6.M0(2131747813, null), uo6.M0(2131747812, null)));
                    } else {
                        arrayList.add(g52.i(cn.W2(uo6.a0(null, null, cjaVar.k2.length() >= 3 ? 2131747810 : 2131747811, cjaVar.k2)), uo6.M0(2131747812, null)));
                    }
                }
                arrayList.add(yrc.E(null));
                arrayList.add(yrc.F(Math.max(0, cn.M(24.0f) + (((cn.q.y - (cn.M(12.0f) + M)) - cn.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                cja cjaVar2 = this.b;
                ArrayList arrayList2 = cjaVar2.X1;
                cjaVar2.u2 = false;
                cjaVar2.v2 = false;
                if (messages_botresults == null) {
                    cjaVar2.i2.O(true);
                    break;
                } else {
                    cq7.w1(cjaVar2.a).p4(messages_botresults.users, false);
                    ArrayList<TLRPC.BotInlineResult> arrayList3 = messages_botresults.results;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        TLRPC.BotInlineResult botInlineResult = arrayList3.get(i);
                        i++;
                        TLRPC.BotInlineResult botInlineResult2 = botInlineResult;
                        if (botInlineResult2 instanceof TLRPC.TL_botInlineMediaResult) {
                            TLRPC.TL_botInlineMediaResult tL_botInlineMediaResult = (TLRPC.TL_botInlineMediaResult) botInlineResult2;
                            if (tL_botInlineMediaResult.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i2 = cjaVar2.B2;
                                cjaVar2.B2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = yuc.h(cjaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new qh7(cjaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    cjaVar2.s2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(cjaVar2.s2)) {
                        z = true;
                    }
                    cjaVar2.t2 = z;
                    cjaVar2.i2.O(true);
                    break;
                }
                break;
        }
    }
}
