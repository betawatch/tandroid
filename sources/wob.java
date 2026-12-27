// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wob implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ npb c;

    public wob(npb npbVar, long j, qhe qheVar) {
        this.c = npbVar;
        this.a = j;
        this.b = qheVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new ni9((Object) this, (Object) tLObject, this.a, (Object) this.b, (byte) 12));
    }
}
