// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xt1 extends zm8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ yv1 c;

    public xt1(yv1 yv1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = yv1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // zm8, fn8
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        this.c.M((bw6) this.b.get(0), ydfVar, z, i2, z2, 0L);
    }

    @Override // zm8, fn8
    public final cu5 k(int i) {
        return new cu5(this.a, null, 0);
    }
}
