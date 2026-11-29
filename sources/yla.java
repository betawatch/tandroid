// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yla {
    public final int a;
    public final int b;
    public final xla c;
    public final wla d;
    public final /* synthetic */ zla e;

    public yla(zla zlaVar, Context context, int i) {
        this.e = zlaVar;
        this.b = i;
        int i2 = zlaVar.o2;
        zlaVar.o2 = i2 + 1;
        this.a = (i2 & 65535) | 65536;
        this.c = new xla(this, context, i);
        this.d = new wla(zlaVar, context, i, false);
    }
}
