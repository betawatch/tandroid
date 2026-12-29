// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x62 implements ph9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x62(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ph9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((d65) this.b).i++;
                break;
        }
    }

    @Override // ph9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof ei8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((ei8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.s0());
                break;
            default:
                ((d65) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
