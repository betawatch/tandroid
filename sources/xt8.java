// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt8 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ xt8(yt8 yt8Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = yt8Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        yt8 yt8Var = this.b;
        switch (b) {
            case 0:
                e4b e4bVar = yt8Var.d;
                if (e4bVar.L) {
                    yt8Var.L = runnable;
                    e4bVar.a(true);
                    break;
                }
                break;
            default:
                e4b e4bVar2 = yt8Var.d;
                if (e4bVar2.L) {
                    yt8Var.L = runnable;
                    e4bVar2.a(true);
                    break;
                }
                break;
        }
    }
}
