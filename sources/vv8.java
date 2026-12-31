// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vv8 extends h5a {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv8(ProfileActivity profileActivity, uv8 uv8Var) {
        super(uv8Var);
        this.e = profileActivity;
    }

    @Override // h5a, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
