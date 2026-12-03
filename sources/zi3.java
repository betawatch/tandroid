// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ sl3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ zi3(sl3 sl3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = sl3Var;
        this.d = i;
        this.c = arrayList;
        this.e = z;
        this.f = hashSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.Y3(this.d, this.c, this.e, this.f);
                break;
            default:
                this.b.K4(this.c, this.d, false, this.e, this.f);
                break;
        }
    }

    public /* synthetic */ zi3(sl3 sl3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = sl3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
