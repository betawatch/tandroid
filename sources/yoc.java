// default package

import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yoc implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gpc b;

    public /* synthetic */ yoc(gpc gpcVar, byte b) {
        this.a = b;
        this.b = gpcVar;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        gpc gpcVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                suc sucVar = (suc) obj2;
                String[] strArr = gpcVar.c2;
                arrayList.add(htc.E(null));
                sucVar.J = true;
                sucVar.V();
                String str = gpcVar.Y1;
                arrayList.add(zoc.i(3, "", str != null ? voc.B0(voc.G0(str, null, null)) : xo6.M0(2131754983, null), null, null));
                byte b2 = 2;
                arrayList.add(epc.i(4, gpcVar.U1, gpcVar.e2, new o2c(gpcVar, sucVar, (byte) 6), new g29(gpcVar, b2), null));
                StringBuilder sb = new StringBuilder();
                sb.append(voc.G0(gpcVar.Z1, null, null));
                sb.append((gpcVar.a2 == 1 || strArr == null) ? "" : y50.k(new StringBuilder(" ("), strArr[gpcVar.a2], ")"));
                arrayList.add(zoc.i(5, "", voc.B0(sb.toString()), null, new xoc(gpcVar, (byte) 4)));
                arrayList.add(epc.i(6, gpcVar.W1, false, null, new g29(gpcVar, b2), null));
                sucVar.U();
                arrayList.add(htc.E(null));
                sucVar.V();
                arrayList.add(htc.c(1, R.drawable.msg_copy, xo6.M0(2131743404, null)));
                sucVar.U();
                break;
            default:
                TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                gpcVar.f2 = -1;
                f81 f81Var = gpcVar.T1;
                f81Var.setLoading(false);
                if (tL_error == null) {
                    if (tL_messages_translateResult != null && !tL_messages_translateResult.result.isEmpty()) {
                        gpcVar.W1 = fi7.i0(tL_messages_translateResult.result.get(0), false);
                        gpcVar.V1 = false;
                        gpcVar.d2.O(true);
                        break;
                    } else {
                        f81Var.setText(xo6.M0(2131747393, null));
                        f81Var.setOnClickListener(new xoc(gpcVar, (byte) 1));
                        break;
                    }
                } else {
                    j19.v(gpcVar.H, gpcVar.K0, tL_error, false);
                    f81Var.setText(xo6.M0(2131747393, null));
                    f81Var.setOnClickListener(new xoc(gpcVar, (byte) 0));
                    break;
                }
                break;
        }
    }
}
