// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xl5 extends f6f {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ am5 c;

    public xl5(am5 am5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = am5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // f6f
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // f6f
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        am5 am5Var = this.c;
        if (i < size && i2 < am5Var.e.size()) {
            return ((eh2) arrayList.get(i)).equals(am5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = am5Var.e;
        ArrayList arrayList3 = am5Var.e;
        ArrayList arrayList4 = am5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return qh7.F1((i < arrayList.size() ? ((eh2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == qh7.F1((i2 < arrayList3.size() ? ((eh2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return qh7.F1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == qh7.F1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // f6f
    public final int c() {
        am5 am5Var = this.c;
        return am5Var.f.size() + am5Var.e.size();
    }

    @Override // f6f
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
