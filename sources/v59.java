// default package

import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v59 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ v59(ProfileActivity profileActivity, String str, byte b) {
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
                RectF rectF = ProfileActivity.o7;
                k31.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().S2 + "/nft/" + str);
                break;
            default:
                RectF rectF2 = ProfileActivity.o7;
                k31.u(profileActivity.getParentActivity(), "https://" + profileActivity.getMessagesController().S2 + "/nft/" + str);
                break;
        }
    }
}
