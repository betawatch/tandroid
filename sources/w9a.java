// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w9a implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z9a b;

    public /* synthetic */ w9a(z9a z9aVar, byte b) {
        this.a = b;
        this.b = z9aVar;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o4f o4fVar = (o4f) obj2;
                z9a z9aVar = this.b;
                bj7 bj7Var = z9aVar.Y1;
                o4fVar.J = true;
                int M = nm.M(64.0f);
                arrayList.add(d3f.F(nm.M(64.0f)));
                if (z9aVar.T1 || z9aVar.b2) {
                    M += z9aVar.U0(true, arrayList, ki6.M0(2131753859, null), z9aVar.V1, false, false, -1);
                }
                if (!z9aVar.T1) {
                    if (TextUtils.isEmpty(z9aVar.k2) && !z9aVar.b2) {
                        o4fVar.V();
                        d3f c = d3f.c(1, R.drawable.msg2_folder, ki6.M0(2131744059, null));
                        c.r = true;
                        arrayList.add(c);
                        o4fVar.U();
                        M += nm.M(50.0f);
                    }
                    if (!z9aVar.b2 && bj7Var != null) {
                        M += z9aVar.U0(true, arrayList, ki6.M0(2131753858, null), bj7Var.c, bj7Var.f, !bj7Var.e, 2);
                    }
                    M = M + z9aVar.U0(false, arrayList, ki6.M0(2131753861, null), z9aVar.W1, z9aVar.o2 || z9aVar.n2, z9aVar.m2, 3) + z9aVar.U0(false, arrayList, ki6.M0(2131753860, null), z9aVar.X1, z9aVar.v2 || z9aVar.u2, z9aVar.t2, 4);
                }
                if (arrayList.size() <= ((z9aVar.T1 || !TextUtils.isEmpty(z9aVar.k2) || z9aVar.b2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(z9aVar.k2)) {
                        arrayList.add(d32.i(ki6.M0(2131747813, null), ki6.M0(2131747812, null)));
                    } else {
                        arrayList.add(d32.i(nm.X2(ki6.a0(null, null, z9aVar.k2.length() >= 3 ? 2131747810 : 2131747811, z9aVar.k2)), ki6.M0(2131747812, null)));
                    }
                }
                arrayList.add(d3f.E(null));
                arrayList.add(d3f.F(Math.max(0, nm.M(24.0f) + (((nm.q.y - (nm.M(12.0f) + M)) - nm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                kad kadVar = (kad) obj;
                z9a z9aVar2 = this.b;
                ArrayList arrayList2 = z9aVar2.X1;
                z9aVar2.u2 = false;
                z9aVar2.v2 = false;
                if (kadVar == null) {
                    z9aVar2.i2.O(true);
                    break;
                } else {
                    gj7.w1(z9aVar2.a).q4(kadVar.users, false);
                    ArrayList<frb> arrayList3 = kadVar.results;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        frb frbVar = arrayList3.get(i);
                        i++;
                        frb frbVar2 = frbVar;
                        if (frbVar2 instanceof grb) {
                            grb grbVar = (grb) frbVar2;
                            if (grbVar.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i2 = z9aVar2.B2;
                                z9aVar2.B2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new tic();
                                tic ticVar = new tic();
                                tL_message.from_id = ticVar;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(z9aVar2.a).e();
                                ticVar.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = grbVar.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new xa7(z9aVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    z9aVar2.s2 = kadVar.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(z9aVar2.s2)) {
                        z = true;
                    }
                    z9aVar2.t2 = z;
                    z9aVar2.i2.O(true);
                    break;
                }
                break;
        }
    }
}
