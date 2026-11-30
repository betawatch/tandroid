// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z3a implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c4a b;

    public /* synthetic */ z3a(c4a c4aVar, byte b) {
        this.a = b;
        this.b = c4aVar;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ccc cccVar = (ccc) obj2;
                c4a c4aVar = this.b;
                xd7 xd7Var = c4aVar.Z1;
                cccVar.G = true;
                int M = gl.M(64.0f);
                arrayList.add(tac.D(gl.M(64.0f)));
                if (c4aVar.U1 || c4aVar.c2) {
                    M += c4aVar.Z0(true, arrayList, sc6.M0(2131753890, null), c4aVar.W1, false, false, -1);
                }
                if (!c4aVar.U1) {
                    if (TextUtils.isEmpty(c4aVar.l2) && !c4aVar.c2) {
                        cccVar.V();
                        tac c = tac.c(1, R.drawable.msg2_folder, sc6.M0(2131744255, null));
                        c.r = true;
                        arrayList.add(c);
                        cccVar.U();
                        M += gl.M(50.0f);
                    }
                    if (!c4aVar.c2 && xd7Var != null) {
                        M += c4aVar.Z0(true, arrayList, sc6.M0(2131753889, null), xd7Var.c, xd7Var.f, !xd7Var.e, 2);
                    }
                    M = M + c4aVar.Z0(false, arrayList, sc6.M0(2131753892, null), c4aVar.X1, c4aVar.p2 || c4aVar.o2, c4aVar.n2, 3) + c4aVar.Z0(false, arrayList, sc6.M0(2131753891, null), c4aVar.Y1, c4aVar.w2 || c4aVar.v2, c4aVar.u2, 4);
                }
                if (arrayList.size() <= ((c4aVar.U1 || !TextUtils.isEmpty(c4aVar.l2) || c4aVar.c2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(c4aVar.l2)) {
                        arrayList.add(a22.i(sc6.M0(2131747967, null), sc6.M0(2131747966, null)));
                    } else {
                        arrayList.add(a22.i(gl.T2(sc6.a0(null, null, c4aVar.l2.length() >= 3 ? 2131747964 : 2131747965, c4aVar.l2)), sc6.M0(2131747966, null)));
                    }
                }
                arrayList.add(tac.C(null));
                arrayList.add(tac.D(Math.max(0, gl.M(24.0f) + (((gl.q.y - (gl.M(12.0f) + M)) - gl.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                c4a c4aVar2 = this.b;
                ArrayList arrayList2 = c4aVar2.Y1;
                c4aVar2.v2 = false;
                c4aVar2.w2 = false;
                if (messages_botresults == null) {
                    c4aVar2.j2.O(true);
                    break;
                } else {
                    ce7.s1(c4aVar2.a).j4(messages_botresults.users, false);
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
                                int i2 = c4aVar2.C2;
                                c4aVar2.C2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = pdc.h(c4aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new y57(c4aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    c4aVar2.t2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(c4aVar2.t2)) {
                        z = true;
                    }
                    c4aVar2.u2 = z;
                    c4aVar2.j2.O(true);
                    break;
                }
                break;
        }
    }
}
