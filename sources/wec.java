// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wec implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ efc b;

    public /* synthetic */ wec(efc efcVar, byte b) {
        this.a = b;
        this.b = efcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final byte b2 = 0;
        final byte b3 = 1;
        final efc efcVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() { // from class: yec
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        efc efcVar2 = efcVar;
                        switch (b4) {
                            case 0:
                                efcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                efcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
            case 1:
                pl.e3(new zec(efcVar, tL_error, b2));
                break;
            case 2:
                pl.e3(new zec(efcVar, tL_error, b3));
                break;
            case 3:
                pl.e3(new zec(efcVar, tL_error, (byte) 2));
                break;
            default:
                efcVar.getClass();
                pl.e3(new Runnable() { // from class: yec
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        efc efcVar2 = efcVar;
                        switch (b4) {
                            case 0:
                                efcVar2.p0(tLObject2, tL_error2);
                                break;
                            default:
                                efcVar2.q0(tLObject2, tL_error2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
