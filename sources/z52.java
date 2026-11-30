// default package

import java.lang.ref.WeakReference;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z52 implements qv4 {
    public final WeakReference a;

    public z52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout) {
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
            hl.r(chatAttachAlertPhotoLayout.Z0);
            chatAttachAlertPhotoLayout.S();
        }
    }
}
