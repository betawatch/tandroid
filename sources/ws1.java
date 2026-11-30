// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ws1 extends ye8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ cv1 c;

    public ws1(cv1 cv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = cv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.F((rp6) this.b.get(0), fhcVar, z, i2, z2, 0L);
    }

    @Override // ye8, ef8
    public final lo5 k(int i) {
        return new lo5(this.a, null, 0);
    }
}
