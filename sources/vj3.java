// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ om3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ vj3(om3 om3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
        this.b = om3Var;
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

    public /* synthetic */ vj3(om3 om3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = om3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
