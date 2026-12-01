// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x8c implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9c b;

    public /* synthetic */ x8c(e9c e9cVar, byte b) {
        this.a = b;
        this.b = e9cVar;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        e9c e9cVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                oec oecVar = (oec) obj2;
                String[] strArr = e9cVar.Z1;
                arrayList.add(fdc.D(null));
                oecVar.G = true;
                oecVar.V();
                String str = e9cVar.V1;
                arrayList.add(y8c.i(3, "", str != null ? u8c.z0(u8c.E0(str, null, null)) : ve6.M0(2131754983, null), null, null));
                arrayList.add(c9c.i(4, e9cVar.R1, e9cVar.b2, new gnb(e9cVar, oecVar, (byte) 5), new up8(e9cVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(u8c.E0(e9cVar.W1, null, null));
                sb.append((e9cVar.X1 == 1 || strArr == null) ? "" : m00.k(new StringBuilder(" ("), strArr[e9cVar.X1], ")"));
                arrayList.add(y8c.i(5, "", u8c.z0(sb.toString()), null, new w8c(e9cVar, (byte) 4)));
                arrayList.add(c9c.i(6, e9cVar.T1, false, null, new up8(e9cVar, b2), null));
                oecVar.U();
                arrayList.add(fdc.D(null));
                oecVar.V();
                arrayList.add(fdc.c(1, R.drawable.msg_copy, ve6.M0(2131743605, null)));
                oecVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                e9cVar.c2 = -1;
                o51 o51Var = e9cVar.Q1;
                o51Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        e9cVar.T1 = a87.h0(tL_messages_translateResult.result.get(0), false);
                        e9cVar.S1 = false;
                        e9cVar.a2.O(true);
                        break;
                    } else {
                        o51Var.setText(ve6.M0(2131747550, null));
                        o51Var.setOnClickListener(new w8c(e9cVar, (byte) 1));
                        break;
                    }
                } else {
                    yo8.u(e9cVar.E, e9cVar.H0, tL_error, false);
                    o51Var.setText(ve6.M0(2131747550, null));
                    o51Var.setOnClickListener(new w8c(e9cVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
