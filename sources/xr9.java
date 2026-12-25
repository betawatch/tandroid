// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ z6c d;
    public final /* synthetic */ qy9 e;

    public /* synthetic */ xr9(e eVar, Context context, z6c z6cVar, qy9 qy9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = z6cVar;
        this.e = qy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qy9 qy9Var = this.e;
        z6c z6cVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                b61.b0(eVar).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 11), z6cVar)).j();
                cn.g3(qy9Var);
                break;
            case 1:
                b61.b0(eVar).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 9), z6cVar)).j();
                cn.g3(qy9Var);
                break;
            default:
                b61.b0(eVar).c(cn.R2(uo6.M0(2131754480, null), -1, 2, new zi1(context, (byte) 14), z6cVar)).j();
                cn.g3(qy9Var);
                break;
        }
    }
}
