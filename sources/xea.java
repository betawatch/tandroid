// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xea implements RequestDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ zea b;

    public xea(zea zeaVar, String str) {
        this.b = zeaVar;
        this.a = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new nx9((Object) this, (Object) this.a, (byte) 19));
    }
}
