// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v82 implements do9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v82(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // do9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((da5) this.b).i++;
                break;
        }
    }

    @Override // do9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof un8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((un8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.s0());
                break;
            default:
                ((da5) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
