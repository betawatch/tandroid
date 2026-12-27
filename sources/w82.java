// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w82 implements cp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w82(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // cp9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((ea5) this.b).i++;
                break;
        }
    }

    @Override // cp9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof uo8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((uo8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.s0());
                break;
            default:
                ((ea5) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
