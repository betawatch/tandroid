// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class wdb implements RequestDelegate {
    public final /* synthetic */ long a;
    public final /* synthetic */ g76 b;
    public final /* synthetic */ meb c;

    public wdb(meb mebVar, long j, g76 g76Var) {
        this.c = mebVar;
        this.a = j;
        this.b = g76Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new x89(this, tLObject, this.a, this.b, (byte) 11));
    }
}
