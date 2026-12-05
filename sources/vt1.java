// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vt1 extends ij8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ bw1 c;

    public vt1(bw1 bw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = bw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // ij8, oj8
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.H((ws6) this.b.get(0), emcVar, z, i2, z2, 0L);
    }

    @Override // ij8, oj8
    public final or5 k(int i) {
        return new or5(this.a, null, 0);
    }
}
