// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w09 extends hba {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w09(ProfileActivity profileActivity, v09 v09Var) {
        super(v09Var);
        this.e = profileActivity;
    }

    @Override // hba, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
