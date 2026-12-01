// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ ysb d;
    public final /* synthetic */ iq9 e;

    public /* synthetic */ yf9(e eVar, Context context, ysb ysbVar, iq9 iq9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = ysbVar;
        this.e = iq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iq9 iq9Var = this.e;
        ysb ysbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                p31.b0(eVar).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 11), ysbVar)).j();
                gl.d3(iq9Var);
                break;
            case 1:
                p31.b0(eVar).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 9), ysbVar)).j();
                gl.d3(iq9Var);
                break;
            default:
                p31.b0(eVar).c(gl.O2(ve6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 14), ysbVar)).j();
                gl.d3(iq9Var);
                break;
        }
    }
}
