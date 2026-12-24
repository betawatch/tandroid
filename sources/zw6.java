// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ zw6(qx6 qx6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = qx6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        qx6 qx6Var = this.b;
        switch (b) {
            case 0:
                qx6Var.n0(tLObject, tL_error);
                break;
            default:
                qx6Var.getNotificationCenter().d(new zw6(qx6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
