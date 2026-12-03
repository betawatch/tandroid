// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
