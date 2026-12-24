// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wj9 extends ImageReceiver {
    public final /* synthetic */ yj9 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj9(yj9 yj9Var) {
        super(null);
        this.Q1 = yj9Var;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        if (drawable != null) {
            this.Q1.c();
        }
        return super.g0(drawable, str, i, z, i2);
    }
}
