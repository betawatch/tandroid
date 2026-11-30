// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qe7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ xc7(qe7 qe7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = qe7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        qe7 qe7Var = this.b;
        switch (b) {
            case 0:
                qe7Var.b(tL_error);
                break;
            default:
                qe7Var.b(tL_error);
                break;
        }
    }
}
