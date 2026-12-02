// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class vca implements RequestDelegate {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ wca b;

    public vca(wca wcaVar, Runnable runnable) {
        this.b = wcaVar;
        this.a = runnable;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ol.d3(new is9((Object) this, (Object) tLObject, (Object) this.a, (byte) 15));
    }
}
