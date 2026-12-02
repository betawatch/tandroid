// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
