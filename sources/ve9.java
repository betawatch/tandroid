// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ve9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ trb d;
    public final /* synthetic */ fp9 e;

    public /* synthetic */ ve9(e eVar, Context context, trb trbVar, fp9 fp9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = trbVar;
        this.e = fp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fp9 fp9Var = this.e;
        trb trbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                e31.b0(eVar).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 11), trbVar)).j();
                hl.d3(fp9Var);
                break;
            case 1:
                e31.b0(eVar).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 9), trbVar)).j();
                hl.d3(fp9Var);
                break;
            default:
                e31.b0(eVar).c(hl.O2(xd6.M0(2131754480, null), -1, 2, new zf1(context, (byte) 14), trbVar)).j();
                hl.d3(fp9Var);
                break;
        }
    }
}
