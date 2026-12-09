// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zj9 extends ak9 {
    public final ua9 f;
    public final sm9 h;

    public zj9(ur4 ur4Var, cu5 cu5Var, j7a j7aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(ur4Var, cu5Var, j7aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((fi0) cu5Var.get(0)).a);
        long j = j7aVar.e;
        ua9 ua9Var = j <= 0 ? null : new ua9(j7aVar.d, j, null);
        this.f = ua9Var;
        this.h = ua9Var == null ? new sm9(new ua9(0L, -1L, null), (byte) 10) : null;
    }

    @Override // ak9
    public final String a() {
        return null;
    }

    @Override // ak9
    public final s83 b() {
        return this.h;
    }

    @Override // ak9
    public final ua9 c() {
        return this.f;
    }
}
