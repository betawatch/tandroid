// default package

import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
