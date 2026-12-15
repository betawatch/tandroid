// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vz8 extends eaa {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz8(ProfileActivity profileActivity, uz8 uz8Var) {
        super(uz8Var);
        this.e = profileActivity;
    }

    @Override // eaa, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.k6 = null;
    }
}
