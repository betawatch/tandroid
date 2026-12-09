// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xfc implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fgc b;

    public /* synthetic */ xfc(fgc fgcVar, byte b) {
        this.a = b;
        this.b = fgcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final fgc fgcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() { // from class: zfc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fgc fgcVar2 = fgcVar;
                        switch (b4) {
                            case 0:
                                fgcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                fgcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                bm.f3(new agc(fgcVar, tL_error, b2));
                break;
            case 2:
                bm.f3(new agc(fgcVar, tL_error, b3));
                break;
            case 3:
                bm.f3(new agc(fgcVar, tL_error, (byte) 2));
                break;
            default:
                fgcVar.getClass();
                bm.f3(new Runnable() { // from class: zfc
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        fgc fgcVar2 = fgcVar;
                        switch (b4) {
                            case 0:
                                fgcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                fgcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
