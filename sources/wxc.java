// default package

import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wxc implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wxc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cqc
    public final void a(Object obj) {
        jmc jmcVar;
        byte b;
        byte b2 = this.a;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                ((hyc) obj2).v(true);
                break;
            case 1:
                ((VoIPService) obj2).lambda$onStartCommand$1((Boolean) obj);
                break;
            case 2:
                ((q1d) ((yja) obj2).e).n(obj);
                break;
            case 3:
                bm.g3(new c5d((x6d) obj2, (TLRPC.UserFull) obj, (byte) 4));
                break;
            case 4:
                b7d b7dVar = (b7d) obj2;
                byte b3 = ((Integer) obj).intValue() == 0 ? (byte) 12 : (byte) 24;
                if (b7dVar.a != b3) {
                    b7dVar.a = b3;
                    b7dVar.Z(b7dVar.getParentActivity());
                    b7dVar.d0();
                    b7dVar.h.setText(b7dVar.s != null ? wi6.V(null, null, 2131742563, Integer.valueOf(b3)) : wi6.V(null, null, 2131742561, Integer.valueOf(b3)));
                    break;
                }
                break;
            case 5:
                ubd ubdVar = (ubd) obj2;
                ubdVar.r = ((ArrayList) obj).size();
                za zaVar = ubdVar.a;
                if (zaVar != null && (jmcVar = zaVar.g3) != null && zaVar.H) {
                    jmcVar.O(true);
                    break;
                }
                break;
            default:
                jhd jhdVar = (jhd) obj2;
                if (((s46) obj) == s46.d && ((b = jhdVar.s) == 2 || b == 3)) {
                    jhdVar.s = (byte) 1;
                }
                jhdVar.h.run();
                break;
        }
    }
}
