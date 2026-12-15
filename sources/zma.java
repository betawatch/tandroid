// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zma implements jo3 {
    public final /* synthetic */ tna a;

    public zma(tna tnaVar) {
        this.a = tnaVar;
    }

    @Override // jo3
    public final void a(to6 to6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((ko3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !bf2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        tna tnaVar = this.a;
        tnaVar.v2 = arrayList;
        for (int i2 = 0; i2 < tnaVar.v2.size(); i2++) {
            ko3 ko3Var = (ko3) tnaVar.v2.get(i2);
            TLObject tLObject2 = ko3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                lj7.s1(tnaVar.a).j4((TLRPC.User) ko3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                lj7.s1(tnaVar.a).b4((TLRPC.Chat) ko3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                lj7.s1(tnaVar.a).g4((TLRPC.EncryptedChat) ko3Var.a, true);
            }
        }
        tnaVar.D1.f();
    }
}
