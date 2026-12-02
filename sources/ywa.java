// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ywa implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xza b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ywa(xza xzaVar, long j, long j2, vhc vhcVar, long j3) {
        this.b = xzaVar;
        this.c = j;
        this.d = j2;
        this.f = vhcVar;
        this.e = j3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        switch (b) {
            case 0:
                xza xzaVar = this.b;
                xzaVar.getClass();
                gl.d3(new exa(xzaVar, (hd) obj, tLObject, this.c, this.d, this.e, tL_error));
                break;
            default:
                gl.d3(new exa(this.b, tLObject, this.c, this.d, (vhc) obj, tL_error, this.e));
                break;
        }
    }

    public /* synthetic */ ywa(xza xzaVar, hd hdVar, long j, long j2, long j3) {
        this.b = xzaVar;
        this.f = hdVar;
        this.c = j;
        this.d = j2;
        this.e = j3;
    }
}
