// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class y62 implements pi9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y62(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pi9
    public final void b(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((x45) this.b).i++;
                break;
        }
    }

    @Override // pi9
    public final void c(View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if ((view instanceof li8) && (view.getTag() instanceof Integer)) {
                    chatAttachAlertPhotoLayout.S.L((li8) view, ((Integer) view.getTag()).intValue());
                }
                boolean z = ChatAttachAlertPhotoLayout.Q1;
                chatAttachAlertPhotoLayout.V0(view, chatAttachAlertPhotoLayout.s0());
                break;
            default:
                ((x45) obj).i++;
                break;
        }
    }

    private final void a(View view) {
    }
}
