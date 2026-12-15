// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nm3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ vj3(nm3 nm3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = nm3Var;
        this.d = i;
        this.c = arrayList;
        this.e = z;
        this.f = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.Z3(this.d, this.c, this.e, this.f);
                break;
            default:
                this.b.L4(this.c, this.d, false, this.e, this.f);
                break;
        }
    }

    public /* synthetic */ vj3(nm3 nm3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = nm3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
