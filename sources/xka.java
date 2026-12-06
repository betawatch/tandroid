// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xka implements un3 {
    public final /* synthetic */ qla a;

    public xka(qla qlaVar) {
        this.a = qlaVar;
    }

    @Override // un3
    public final void a(qm6 qm6Var, ArrayList arrayList) {
        int i = 0;
        while (i < arrayList.size()) {
            TLObject tLObject = ((vn3) arrayList.get(i)).a;
            if ((tLObject instanceof TLRPC.Chat) && !se2.B((TLRPC.Chat) tLObject)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
        qla qlaVar = this.a;
        qlaVar.v2 = arrayList;
        for (int i2 = 0; i2 < qlaVar.v2.size(); i2++) {
            vn3 vn3Var = (vn3) qlaVar.v2.get(i2);
            TLObject tLObject2 = vn3Var.a;
            if (tLObject2 instanceof TLRPC.User) {
                qh7.s1(qlaVar.a).j4((TLRPC.User) vn3Var.a, true, false);
            } else if (tLObject2 instanceof TLRPC.Chat) {
                qh7.s1(qlaVar.a).b4((TLRPC.Chat) vn3Var.a, true);
            } else if (tLObject2 instanceof TLRPC.EncryptedChat) {
                qh7.s1(qlaVar.a).g4((TLRPC.EncryptedChat) vn3Var.a, true);
            }
        }
        qlaVar.D1.f();
    }
}
