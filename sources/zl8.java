// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ zl8(am8 am8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = am8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        am8 am8Var = this.b;
        switch (b) {
            case 0:
                gua guaVar = am8Var.d;
                if (guaVar.I) {
                    am8Var.I = runnable;
                    guaVar.a(true);
                    break;
                }
                break;
            default:
                gua guaVar2 = am8Var.d;
                if (guaVar2.I) {
                    am8Var.I = runnable;
                    guaVar2.a(true);
                    break;
                }
                break;
        }
    }
}
