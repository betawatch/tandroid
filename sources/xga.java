// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xga implements View.OnClickListener {
    public final /* synthetic */ fha a;

    public xga(fha fhaVar) {
        this.a = fhaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        la9 la9Var = this.a.j1;
        if (la9Var.b() || la9Var.getAnimatedDrawable() == null) {
            return;
        }
        la9Var.getAnimatedDrawable().I(40);
        la9Var.d();
    }
}
