// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zaa extends iv8 {
    public final /* synthetic */ aba Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zaa(aba abaVar, Context context) {
        super(2, null, context);
        this.Q = abaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        aba abaVar = this.Q;
        if (abaVar.getParent() instanceof View) {
            ((View) abaVar.getParent()).invalidate();
        }
    }
}
