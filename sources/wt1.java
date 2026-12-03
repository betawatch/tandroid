// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wt1 extends bi8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ cw1 c;

    public wt1(cw1 cw1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = cw1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        this.c.I((ms6) this.b.get(0), pkcVar, z, i2, z2, 0L);
    }

    @Override // bi8, hi8
    public final hr5 k(int i) {
        return new hr5(this.a, null, 0);
    }
}
