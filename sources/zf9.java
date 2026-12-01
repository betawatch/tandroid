// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ atb d;
    public final /* synthetic */ ko9 e;

    public /* synthetic */ zf9(e eVar, Context context, atb atbVar, ko9 ko9Var, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = context;
        this.d = atbVar;
        this.e = ko9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ko9 ko9Var = this.e;
        atb atbVar = this.d;
        Context context = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                p31.b0(eVar).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 11), atbVar)).j();
                gl.d3(ko9Var);
                break;
            case 1:
                p31.b0(eVar).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 9), atbVar)).j();
                gl.d3(ko9Var);
                break;
            default:
                p31.b0(eVar).c(gl.O2(ue6.M0(2131754480, null), -1, 2, new lg1(context, (byte) 14), atbVar)).j();
                gl.d3(ko9Var);
                break;
        }
    }
}
