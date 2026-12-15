// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vk9 extends wk9 {
    public final qb9 f;
    public final jv8 h;

    public vk9(is4 is4Var, zu5 zu5Var, l8a l8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(is4Var, zu5Var, l8aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((gi0) zu5Var.get(0)).a);
        long j = l8aVar.e;
        qb9 qb9Var = j <= 0 ? null : new qb9(l8aVar.d, j, null);
        this.f = qb9Var;
        this.h = qb9Var == null ? new jv8(new qb9(0L, -1L, null), (byte) 16) : null;
    }

    @Override // wk9
    public final String a() {
        return null;
    }

    @Override // wk9
    public final e93 b() {
        return this.h;
    }

    @Override // wk9
    public final qb9 d() {
        return this.f;
    }
}
