// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wi9 extends ImageReceiver {
    public final /* synthetic */ yi9 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi9(yi9 yi9Var) {
        super(null);
        this.Q1 = yi9Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
