// default package

import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vda implements View.OnClickListener {
    public final /* synthetic */ dea a;

    public vda(dea deaVar) {
        this.a = deaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        w69 w69Var = this.a.j1;
        if (w69Var.b() || w69Var.getAnimatedDrawable() == null) {
            return;
        }
        w69Var.getAnimatedDrawable().H(40);
        w69Var.d();
    }
}
