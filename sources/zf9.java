// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ p31 c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ ysb e;

    public /* synthetic */ zf9(Runnable runnable, p31 p31Var, Context context, ysb ysbVar, byte b) {
        this.a = b;
        this.b = runnable;
        this.c = p31Var;
        this.d = context;
        this.e = ysbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ysb ysbVar = this.e;
        Context context = this.d;
        p31 p31Var = this.c;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                runnable.run();
                p31Var.c(gl.O2(ve6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 10), ysbVar)).j();
                break;
            case 1:
                runnable.run();
                p31Var.c(gl.O2(ve6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 12), ysbVar)).j();
                break;
            default:
                runnable.run();
                p31Var.c(gl.O2(ve6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 13), ysbVar)).j();
                break;
        }
    }
}
