// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ h8c d;
    public final /* synthetic */ hw9 e;

    public /* synthetic */ xs9(e eVar, Context context, h8c h8cVar, hw9 hw9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = h8cVar;
        this.e = hw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hw9 hw9Var = this.e;
        h8c h8cVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                d61.b0(eVar).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 11), h8cVar)).j();
                cn.g3(hw9Var);
                break;
            case 1:
                d61.b0(eVar).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 9), h8cVar)).j();
                cn.g3(hw9Var);
                break;
            default:
                d61.b0(eVar).c(cn.R2(xo6.M0(2131754480, null), -1, 2, new bj1(context, (byte) 14), h8cVar)).j();
                cn.g3(hw9Var);
                break;
        }
    }
}
