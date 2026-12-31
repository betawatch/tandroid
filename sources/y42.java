// default package

import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y42 implements au2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ y42(byte b) {
        this.a = b;
    }

    @Override // au2
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                View view = (View) obj;
                boolean z = ChatAttachAlertPhotoLayout.T1;
                if (view instanceof id8) {
                    id8 id8Var = (id8) view;
                    id8Var.g(id8Var.getPhotoEntry() != null && id8Var.getPhotoEntry().M, Float.valueOf(250.0f));
                    id8Var.setHighQuality(id8Var.getPhotoEntry() != null && id8Var.getPhotoEntry().c());
                    id8Var.j(id8Var.getPhotoEntry() != null ? id8Var.getPhotoEntry().N : 0L, ChatAttachAlertPhotoLayout.V1.size() > 1);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                View view2 = (View) obj;
                if (view2 instanceof m0a) {
                    ((m0a) view2).a(false, true);
                    break;
                }
                break;
            default:
                View view3 = (View) obj;
                if (view3 instanceof m0a) {
                    ((m0a) view3).a(false, true);
                    break;
                }
                break;
        }
    }
}
