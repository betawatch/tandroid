// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu8 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ zu8(ProfileActivity profileActivity, String str, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        String str = this.c;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.a7;
                l11.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().P2 + "/nft/" + str);
                break;
            default:
                RectF rectF2 = ProfileActivity.a7;
                l11.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().P2 + "/nft/" + str);
                break;
        }
    }
}
