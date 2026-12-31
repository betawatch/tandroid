// default package

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zs1 extends ei8 {
    public final /* synthetic */ Bitmap a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ wu1 c;

    public zs1(wu1 wu1Var, Bitmap bitmap, ArrayList arrayList) {
        this.c = wu1Var;
        this.a = bitmap;
        this.b = arrayList;
    }

    @Override // ei8, ki8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        this.c.L((ds6) this.b.get(0), bmfVar, z, i2, z2, 0L);
    }

    @Override // ei8, ki8
    public final vq5 k(int i) {
        return new vq5(this.a, null, 0);
    }
}
