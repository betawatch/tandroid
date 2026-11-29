// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v6c implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c7c b;

    public /* synthetic */ v6c(c7c c7cVar, byte b) {
        this.a = b;
        this.b = c7cVar;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c7c c7cVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ncc nccVar = (ncc) obj2;
                String[] strArr = c7cVar.d2;
                arrayList.add(ebc.C(null));
                nccVar.G = true;
                nccVar.V();
                String str = c7cVar.Z1;
                arrayList.add(w6c.i(3, "", str != null ? s6c.F0(s6c.K0(str, null, null)) : nd6.M0(2131754983, null), null, null));
                arrayList.add(a7c.i(4, c7cVar.V1, c7cVar.f2, new jmb(c7cVar, nccVar, (byte) 3), new ua4(c7cVar, (byte) 2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(s6c.K0(c7cVar.a2, null, null));
                sb.append((c7cVar.b2 == 1 || strArr == null) ? "" : b10.k(new StringBuilder(" ("), strArr[c7cVar.b2], ")"));
                arrayList.add(w6c.i(5, "", s6c.F0(sb.toString()), null, new u6c(c7cVar, (byte) 4)));
                arrayList.add(a7c.i(6, c7cVar.X1, false, null, new ua4(c7cVar, (byte) 2), null));
                nccVar.U();
                arrayList.add(ebc.C(null));
                nccVar.V();
                arrayList.add(ebc.c(1, R.drawable.msg_copy, nd6.M0(2131743581, null)));
                nccVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                c7cVar.g2 = -1;
                c61 c61Var = c7cVar.U1;
                c61Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        c7cVar.X1 = s67.h0(tL_messages_translateResult.result.get(0), false);
                        c7cVar.W1 = false;
                        c7cVar.e2.O(true);
                        break;
                    } else {
                        c61Var.setText(nd6.M0(2131747526, null));
                        c61Var.setOnClickListener(new u6c(c7cVar, (byte) 1));
                        break;
                    }
                } else {
                    um8.u(c7cVar.F, c7cVar.J0, tL_error, false);
                    c61Var.setText(nd6.M0(2131747526, null));
                    c61Var.setOnClickListener(new u6c(c7cVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
