// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vob implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ oc6 b;
    public final /* synthetic */ npb c;

    public vob(npb npbVar, long j, oc6 oc6Var) {
        this.c = npbVar;
        this.a = j;
        this.b = oc6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new ni9(this, tLObject, this.a, this.b, (byte) 11));
    }
}
