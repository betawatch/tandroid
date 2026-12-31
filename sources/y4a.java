// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y4a extends lq8 {
    public final /* synthetic */ z4a Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4a(z4a z4aVar, Context context) {
        super(2, null, context);
        this.Q = z4aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        z4a z4aVar = this.Q;
        if (z4aVar.getParent() instanceof View) {
            ((View) z4aVar.getParent()).invalidate();
        }
    }
}
