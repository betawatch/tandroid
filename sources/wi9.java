// default package

import j$.util.DesugarCollections;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class wi9 {
    public final or4 a;
    public final ys5 b;
    public final long c;
    public final List d;
    public final p99 e;

    public wi9(or4 or4Var, ys5 ys5Var, q6a q6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        u4f.f(!ys5Var.isEmpty());
        this.a = or4Var;
        this.b = ys5.q(ys5Var);
        this.d = DesugarCollections.unmodifiableList(arrayList);
        this.e = q6aVar.b(this);
        long j = q6aVar.c;
        long j2 = q6aVar.b;
        String str = dkc.a;
        this.c = dkc.b0(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public String a() {
        return null;
    }

    public abstract n83 b();

    public p99 c() {
        return null;
    }
}
