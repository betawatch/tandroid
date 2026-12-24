// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ or6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ yq6(or6 or6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = or6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        or6 or6Var = this.b;
        switch (b) {
            case 0:
                or6Var.g0(tLObject, tL_error);
                break;
            default:
                or6Var.getNotificationCenter().d(new yq6(or6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
