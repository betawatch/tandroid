// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z0b {
    public final int a;
    public final int b;
    public final y0b c;
    public final /* synthetic */ a1b d;

    public z0b(a1b a1bVar, Context context, int i) {
        this.d = a1bVar;
        this.b = i;
        int i2 = a1bVar.d2;
        a1bVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new y0b(this, context, i);
    }
}
