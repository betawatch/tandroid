// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y42 implements yt2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ y42(byte b) {
        this.a = b;
    }

    @Override // yt2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.t1;
                if (view instanceof ba8) {
                    ba8 ba8Var = (ba8) view;
                    ba8Var.c(ba8Var.getPhotoEntry() != null && ba8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    ba8Var.setHighQuality(ba8Var.getPhotoEntry() != null && ba8Var.getPhotoEntry().c());
                    ba8Var.f(ba8Var.getPhotoEntry() != null ? ba8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.v1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof yy9) {
                    ((yy9) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof yy9) {
                    ((yy9) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
