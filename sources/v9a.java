// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class v9a implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ w9a b;

    public v9a(w9a w9aVar, Runnable runnable) {
        this.b = w9aVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new hp9((Object) this, (Object) tLObject, (Object) this.a, (byte) 15));
    }
}
