// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vt1 extends hl8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ yv1 c;

    public vt1(yv1 yv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = yv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        this.c.M((uu6) this.b.get(0), dafVar, z, i2, z2, 0L);
    }

    @Override // hl8, nl8
    public final au5 k(int i) {
        return new au5(this.a, null, 0);
    }
}
