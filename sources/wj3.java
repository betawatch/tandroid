// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wj3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ om3 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ HashSet f;

    public /* synthetic */ wj3(om3 om3Var, int i, ArrayList arrayList, boolean z, HashSet hashSet) {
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

    public /* synthetic */ wj3(om3 om3Var, ArrayList arrayList, int i, boolean z, HashSet hashSet) {
        this.b = om3Var;
        this.c = arrayList;
        this.d = i;
        this.e = z;
        this.f = hashSet;
    }
}
