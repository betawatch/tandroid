// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zya implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wza b;

    public /* synthetic */ zya(wza wzaVar, byte b) {
        this.a = b;
        this.b = wzaVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new cya(wzaVar, tLObject, (byte) 1));
                break;
            case 1:
                gl.d3(new cya(wzaVar, tLObject, (byte) 2));
                break;
            case 2:
                gl.d3(new cya(wzaVar, tLObject, (byte) 3));
                break;
            case 3:
                gl.d3(new cya(wzaVar, tLObject, (byte) 4));
                break;
            default:
                gl.d3(new cya(wzaVar, tLObject, (byte) 0));
                break;
        }
    }
}
