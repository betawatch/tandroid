// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zha implements View.OnClickListener {
    public final /* synthetic */ hia a;

    public zha(hia hiaVar) {
        this.a = hiaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        db9 db9Var = this.a.j1;
        if (db9Var.b() || db9Var.getAnimatedDrawable() == null) {
            return;
        }
        db9Var.getAnimatedDrawable().I(40);
        db9Var.d();
    }
}
