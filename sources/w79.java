// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w79 extends gja {
    public final /* synthetic */ ProfileActivity e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w79(ProfileActivity profileActivity, v79 v79Var) {
        super(v79Var);
        this.e = profileActivity;
    }

    @Override // gja, android.widget.PopupWindow
    public final void dismiss() {
        super.dismiss();
        this.e.f6 = null;
    }
}
