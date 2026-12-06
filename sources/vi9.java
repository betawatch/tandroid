// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vi9 extends wi9 {
    public final p99 f;
    public final cp8 h;

    public vi9(or4 or4Var, ys5 ys5Var, p6a p6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(or4Var, ys5Var, p6aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((ai0) ys5Var.get(0)).a);
        long j = p6aVar.e;
        p99 p99Var = j <= 0 ? null : new p99(p6aVar.d, j, null);
        this.f = p99Var;
        this.h = p99Var == null ? new cp8(new p99(0L, -1L, null), (byte) 17) : null;
    }

    @Override // wi9
    public final String a() {
        return null;
    }

    @Override // wi9
    public final n83 b() {
        return this.h;
    }

    @Override // wi9
    public final p99 c() {
        return this.f;
    }
}
