// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ vl6(lm6 lm6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = lm6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        lm6 lm6Var = this.b;
        switch (b) {
            case 0:
                lm6Var.f0(tLObject, tL_error);
                break;
            default:
                lm6Var.getNotificationCenter().d(new vl6(lm6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}
