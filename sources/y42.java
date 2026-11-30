// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                boolean z = ChatAttachAlertPhotoLayout.x1;
                if (view instanceof ib8) {
                    ib8 ib8Var = (ib8) view;
                    ib8Var.c(ib8Var.getPhotoEntry() != null && ib8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    ib8Var.setHighQuality(ib8Var.getPhotoEntry() != null && ib8Var.getPhotoEntry().c());
                    ib8Var.f(ib8Var.getPhotoEntry() != null ? ib8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.z1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof f0a) {
                    ((f0a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof f0a) {
                    ((f0a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
