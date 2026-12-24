// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z65 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ v65(z65 z65Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = z65Var;
        this.c = runnable;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Runnable runnable = this.c;
        z65 z65Var = this.b;
        switch (b) {
            case 0:
                z65Var.c(runnable);
                break;
            default:
                z65Var.c(runnable);
                break;
        }
    }
}
