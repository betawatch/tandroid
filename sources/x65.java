// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x65 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z65 b;

    public /* synthetic */ x65(z65 z65Var, byte b) {
        this.a = b;
        this.b = z65Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z65 z65Var = this.b;
        switch (b) {
            case 0:
                z65Var.c(null);
                break;
            default:
                z65Var.d();
                break;
        }
    }
}
