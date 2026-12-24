// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z1b {
    public final int a;
    public final int b;
    public final y1b c;
    public final /* synthetic */ a2b d;

    public z1b(a2b a2bVar, Context context, int i) {
        this.d = a2bVar;
        this.b = i;
        int i2 = a2bVar.d2;
        a2bVar.d2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new y1b(this, context, i);
    }
}
