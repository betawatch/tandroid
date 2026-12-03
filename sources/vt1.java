// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vt1 extends bi8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ bw1 c;

    public vt1(bw1 bw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = bw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((ls6) this.b.get(0), pkcVar, z, i2, z2, 0L);
    }

    @Override // bi8, hi8
    public final gr5 k(int i) {
        return new gr5(this.a, null, 0);
    }
}
