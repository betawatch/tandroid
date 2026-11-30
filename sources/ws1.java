// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ws1 extends gg8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ cv1 c;

    public ws1(cv1 cv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = cv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        this.c.F((uq6) this.b.get(0), nicVar, z, i2, z2, 0L);
    }

    @Override // gg8, mg8
    public final pp5 k(int i) {
        return new pp5(this.a, null, 0);
    }
}
