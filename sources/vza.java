// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vza implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ d3b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vza(d3b d3bVar, long j, long j2, xkc xkcVar, long j3) {
        this.b = d3bVar;
        this.c = j;
        this.d = j2;
        this.f = xkcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                d3b d3bVar = this.b;
                d3bVar.getClass();
                am.f3(new g0b(d3bVar, (ce) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                am.f3(new g0b(this.b, tLObject, this.c, this.d, (xkc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ vza(d3b d3bVar, ce ceVar, long j, long j2, long j3) {
        this.b = d3bVar;
        this.f = ceVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
