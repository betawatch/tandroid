// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z6a implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c7a b;

    public /* synthetic */ z6a(c7a c7aVar, byte b) {
        this.a = b;
        this.b = c7aVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                lfc lfcVar = (lfc) obj2;
                c7a c7aVar = this.b;
                vg7 vg7Var = c7aVar.V1;
                lfcVar.G = true;
                int M = pl.M(64.0f);
                arrayList.add(cec.E(pl.M(64.0f)));
                if (c7aVar.Q1 || c7aVar.Y1) {
                    M += c7aVar.T0(true, arrayList, qf6.M0(2131753890, null), c7aVar.S1, false, false, -1);
                }
                if (!c7aVar.Q1) {
                    if (TextUtils.isEmpty(c7aVar.h2) && !c7aVar.Y1) {
                        lfcVar.V();
                        cec c = cec.c(1, R.drawable.msg2_folder, qf6.M0(2131744247, null));
                        c.r = true;
                        arrayList.add(c);
                        lfcVar.U();
                        M += pl.M(50.0f);
                    }
                    if (!c7aVar.Y1 && vg7Var != null) {
                        M += c7aVar.T0(true, arrayList, qf6.M0(2131753889, null), vg7Var.c, vg7Var.f, !vg7Var.e, 2);
                    }
                    M = M + c7aVar.T0(false, arrayList, qf6.M0(2131753892, null), c7aVar.T1, c7aVar.l2 || c7aVar.k2, c7aVar.j2, 3) + c7aVar.T0(false, arrayList, qf6.M0(2131753891, null), c7aVar.U1, c7aVar.s2 || c7aVar.r2, c7aVar.q2, 4);
                }
                if (arrayList.size() <= ((c7aVar.Q1 || !TextUtils.isEmpty(c7aVar.h2) || c7aVar.Y1) ? 1 : 2)) {
                    if (TextUtils.isEmpty(c7aVar.h2)) {
                        arrayList.add(f32.i(qf6.M0(2131747962, null), qf6.M0(2131747961, null)));
                    } else {
                        arrayList.add(f32.i(pl.U2(qf6.a0(null, null, c7aVar.h2.length() >= 3 ? 2131747959 : 2131747960, c7aVar.h2)), qf6.M0(2131747961, null)));
                    }
                }
                arrayList.add(cec.D(null));
                arrayList.add(cec.E(Math.max(0, pl.M(24.0f) + (((pl.q.y - (pl.M(12.0f) + M)) - pl.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) obj;
                c7a c7aVar2 = this.b;
                ArrayList arrayList2 = c7aVar2.U1;
                c7aVar2.r2 = false;
                c7aVar2.s2 = false;
                if (messages_botresults == null) {
                    c7aVar2.f2.O(true);
                    break;
                } else {
                    ah7.s1(c7aVar2.a).k4(messages_botresults.users, false);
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
                                int i2 = c7aVar2.y2;
                                c7aVar2.y2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = ygc.h(c7aVar2.a).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = tL_botInlineMediaResult.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new u87(c7aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    c7aVar2.p2 = messages_botresults.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(c7aVar2.p2)) {
                        z = true;
                    }
                    c7aVar2.q2 = z;
                    c7aVar2.f2.O(true);
                    break;
                }
                break;
        }
    }
}
