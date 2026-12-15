// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vf5 extends rte {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ yf5 c;

    public vf5(yf5 yf5Var, ArrayList arrayList, ArrayList arrayList2) {
        this.c = yf5Var;
        this.a = arrayList;
        this.b = arrayList2;
    }

    @Override // rte
    public final boolean a(int i, int i2) {
        return true;
    }

    @Override // rte
    public final boolean b(int i, int i2) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        yf5 yf5Var = this.c;
        if (i < size && i2 < yf5Var.e.size()) {
            return ((af2) arrayList.get(i)).equals(yf5Var.e.get(i2));
        }
        int size2 = i - arrayList.size();
        ArrayList arrayList2 = yf5Var.e;
        ArrayList arrayList3 = yf5Var.e;
        ArrayList arrayList4 = yf5Var.f;
        int size3 = i2 - arrayList2.size();
        ArrayList arrayList5 = this.b;
        if (size3 < 0 || size3 >= arrayList4.size() || size2 < 0 || size2 >= arrayList5.size()) {
            return xa7.C1((i < arrayList.size() ? ((af2) arrayList.get(i)).a : (TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == xa7.C1((i2 < arrayList3.size() ? ((af2) arrayList3.get(i2)).a : (TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
        }
        return xa7.C1(((TLRPC.GroupCallParticipant) arrayList5.get(size2)).peer) == xa7.C1(((TLRPC.GroupCallParticipant) arrayList4.get(size3)).peer);
    }

    @Override // rte
    public final int c() {
        yf5 yf5Var = this.c;
        return yf5Var.f.size() + yf5Var.e.size();
    }

    @Override // rte
    public final int d() {
        return this.b.size() + this.a.size();
    }
}
