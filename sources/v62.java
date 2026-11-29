// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v62 implements qv4 {
    public final WeakReference a;

    public v62(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
        this.a = new WeakReference(chatAttachAlertPhotoLayout);
    }

    @Override // qv4
    public final void a(nv4 nv4Var, int[] iArr) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.a.get();
        if (chatAttachAlertPhotoLayout == null) {
            rv4.a().c(this);
            return;
        }
        boolean z = ChatAttachAlertPhotoLayout.x1;
        if (chatAttachAlertPhotoLayout.H != null) {
            if (nv4Var == chatAttachAlertPhotoLayout.X0 && chatAttachAlertPhotoLayout.Y0 == null) {
                return;
            }
            chatAttachAlertPhotoLayout.Y0 = nv4Var;
            hm.r(chatAttachAlertPhotoLayout.Z0);
            chatAttachAlertPhotoLayout.S();
        }
    }
}
