// default package

import android.net.Uri;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xk9 extends yk9 {
    public final sb9 f;
    public final lv8 h;

    public xk9(is4 is4Var, bv5 bv5Var, n8a n8aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        super(is4Var, bv5Var, n8aVar, arrayList, arrayList2, arrayList3);
        Uri.parse(((gi0) bv5Var.get(0)).a);
        long j = n8aVar.e;
        sb9 sb9Var = j <= 0 ? null : new sb9(n8aVar.d, j, null);
        this.f = sb9Var;
        this.h = sb9Var == null ? new lv8(new sb9(0L, -1L, null), (byte) 16) : null;
    }

    @Override // yk9
    public final String a() {
        return null;
    }

    @Override // yk9
    public final e93 b() {
        return this.h;
    }

    @Override // yk9
    public final sb9 d() {
        return this.f;
    }
}
