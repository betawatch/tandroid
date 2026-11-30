// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class vb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ od7 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ vb7(od7 od7Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = od7Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        od7 od7Var = this.b;
        switch (b) {
            case 0:
                od7Var.b(tL_error);
                break;
            default:
                od7Var.b(tL_error);
                break;
        }
    }
}
