// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yja implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cka b;

    public /* synthetic */ yja(cka ckaVar, byte b) {
        this.a = b;
        this.b = ckaVar;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                cka ckaVar = this.b;
                kq7 kq7Var = ckaVar.Y1;
                sucVar.J = true;
                int M = cn.M(64.0f);
                arrayList.add(htc.F(cn.M(64.0f)));
                if (ckaVar.T1 || ckaVar.b2) {
                    M += ckaVar.U0(true, arrayList, xo6.M0(2131753859, null), ckaVar.V1, false, false, -1);
                }
                if (!ckaVar.T1) {
                    if (TextUtils.isEmpty(ckaVar.k2) && !ckaVar.b2) {
                        sucVar.V();
                        htc c = htc.c(1, R.drawable.msg2_folder, xo6.M0(2131744056, null));
                        c.r = true;
                        arrayList.add(c);
                        sucVar.U();
                        M += cn.M(50.0f);
                    }
                    if (!ckaVar.b2 && kq7Var != null) {
                        M += ckaVar.U0(true, arrayList, xo6.M0(2131753858, null), kq7Var.c, kq7Var.f, !kq7Var.e, 2);
                    }
                    M = M + ckaVar.U0(false, arrayList, xo6.M0(2131753861, null), ckaVar.W1, ckaVar.o2 || ckaVar.n2, ckaVar.m2, 3) + ckaVar.U0(false, arrayList, xo6.M0(2131753860, null), ckaVar.X1, ckaVar.v2 || ckaVar.u2, ckaVar.t2, 4);
                }
                if (arrayList.size() <= ((ckaVar.T1 || !TextUtils.isEmpty(ckaVar.k2) || ckaVar.b2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(ckaVar.k2)) {
                        arrayList.add(i52.i(xo6.M0(2131747810, null), xo6.M0(2131747809, null)));
                    } else {
                        arrayList.add(i52.i(cn.W2(xo6.a0(null, null, ckaVar.k2.length() >= 3 ? 2131747807 : 2131747808, ckaVar.k2)), xo6.M0(2131747809, null)));
                    }
                }
                arrayList.add(htc.E(null));
                arrayList.add(htc.F(Math.max(0, cn.M(24.0f) + (((cn.q.y - (cn.M(12.0f) + M)) - cn.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                cka ckaVar2 = this.b;
                ArrayList arrayList2 = ckaVar2.X1;
                ckaVar2.u2 = false;
                ckaVar2.v2 = false;
                if (messages_botresults == null) {
                    ckaVar2.i2.O(true);
                    break;
                } else {
                    pq7.v1(ckaVar2.a).o4(messages_botresults.users, false);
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
                                int i2 = ckaVar2.B2;
                                ckaVar2.B2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = hwc.h(ckaVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new fi7(ckaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    ckaVar2.s2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(ckaVar2.s2)) {
                        z = true;
                    }
                    ckaVar2.t2 = z;
                    ckaVar2.i2.O(true);
                    break;
                }
                break;
        }
    }
}
