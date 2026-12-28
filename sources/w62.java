// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w62 implements xf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w62(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xf9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((c65) this.b).i++;
                break;
        }
    }

    @Override // xf9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof lg8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.V.L((lg8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.s0());
                break;
            default:
                ((c65) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
