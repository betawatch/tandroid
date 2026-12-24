// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z79 extends oja {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z79(ProfileActivity profileActivity, y79 y79Var) {
        super(y79Var);
        this.e = profileActivity;
    }

    @Override // oja, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
