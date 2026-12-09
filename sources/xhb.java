// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xhb implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fib b;

    public /* synthetic */ xhb(fib fibVar, byte b) {
        this.a = b;
        this.b = fibVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        fib fibVar = this.b;
        switch (b) {
            case 0:
                kib kibVar = fibVar.a0;
                kibVar.i1 = (TLRPC.InputPeer) obj;
                HashSet hashSet = kibVar.q1;
                hashSet.clear();
                if (kibVar.A1 && kibVar.w1) {
                    kibVar.w1 = false;
                }
                glc glcVar = kibVar.M1;
                if (glcVar != null) {
                    glcVar.a(kibVar.i1);
                }
                rib ribVar = kibVar.N1;
                if (ribVar != null) {
                    ribVar.a(new HashSet(hashSet));
                }
                fibVar.h(true);
                break;
            case 1:
                kib kibVar2 = fibVar.a0;
                int i = kib.T1;
                kibVar2.B0(new iib(5, kibVar2.a, (ArrayList) obj), new vd8(kibVar2, b2), false);
                break;
            case 2:
                kib kibVar3 = fibVar.a0;
                HashSet hashSet2 = kibVar3.q1;
                hashSet2.add(Integer.valueOf(((leb) obj).a));
                fibVar.h(true);
                rib ribVar2 = kibVar3.N1;
                if (ribVar2 != null) {
                    ribVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                fibVar.J = str;
                fibVar.h(false);
                break;
        }
    }
}
