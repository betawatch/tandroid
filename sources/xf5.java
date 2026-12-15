// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xf5 extends bue {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ ag5 c;

    public xf5(ag5 ag5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = ag5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // bue
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // bue
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        ag5 ag5Var = this.c;
        if (i < size && i2 < ag5Var.e.size()) {
            return ((af2) arrayList.get(i)).equals(ag5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = ag5Var.e;
        ArrayList arrayList3 = ag5Var.e;
        ArrayList arrayList4 = ag5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return ab7.C1((i < arrayList.size() ? ((af2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == ab7.C1((i2 < arrayList3.size() ? ((af2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return ab7.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == ab7.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // bue
    public final int c() {
        ag5 ag5Var = this.c;
        return ag5Var.f.size() + ag5Var.e.size();
    }

    @Override // bue
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
