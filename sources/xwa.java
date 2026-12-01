// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xwa implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wza b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xwa(wza wzaVar, long j, long j2, shc shcVar, long j3) {
        this.b = wzaVar;
        this.c = j;
        this.d = j2;
        this.f = shcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                wza wzaVar = this.b;
                wzaVar.getClass();
                gl.d3(new dxa(wzaVar, (hd) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                gl.d3(new dxa(this.b, tLObject, this.c, this.d, (shc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ xwa(wza wzaVar, hd hdVar, long j, long j2, long j3) {
        this.b = wzaVar;
        this.f = hdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
