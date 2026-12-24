// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x8d implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x8d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kyc
    public final void a(Object obj) {
        suc sucVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 1:
                ((ebd) ((qra) obj2).e).m(obj);
                break;
            case 2:
                cn.g3(new a9d((mgd) obj2, (TLRPC.UserFull) obj, (byte) 20));
                break;
            case 3:
                pgd pgdVar = (pgd) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (pgdVar.a != b3) {
                    pgdVar.a = b3;
                    pgdVar.g0(pgdVar.getParentActivity());
                    pgdVar.k0();
                    pgdVar.h.setText(pgdVar.s != null ? xo6.V(null, null, 2131742532, Integer.valueOf(b3)) : xo6.V(null, null, 2131742530, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 4:
                jld jldVar = (jld) obj2;
                jldVar.r = ((ArrayList) obj).size();
                za zaVar = jldVar.a;
                if (zaVar != null && (sucVar = zaVar.j3) != null && zaVar.K) {
                    sucVar.O(true);
                    break;
                }
                break;
            default:
                zqd zqdVar = (zqd) obj2;
                if (((ta6) obj) == ta6.d && ((b = zqdVar.s) == 2 || b == 3)) {
                    zqdVar.s = (byte) 1;
                }
                zqdVar.h.run();
                break;
        }
    }
}
