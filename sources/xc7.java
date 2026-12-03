// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class xc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ long d;

    public /* synthetic */ xc7(zg7 zg7Var, TLRPC.TL_error tL_error, long j, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = tL_error;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLRPC.TL_error tL_error = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.D(j, tL_error.text);
                es7.f(zg7Var.currentAccount).k(es7.H5, Long.valueOf(j));
                break;
            default:
                zg7Var.D(j, tL_error.text);
                zg7Var.l1.remove(Long.valueOf(j));
                break;
        }
    }
}
