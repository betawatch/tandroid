// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class y54 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        uwa uwaVar = new uwa(context, null);
        this.fragmentView = uwaVar;
        return uwaVar;
    }
}
