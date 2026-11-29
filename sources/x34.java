// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class x34 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        rpa rpaVar = new rpa(context, null);
        this.fragmentView = rpaVar;
        return rpaVar;
    }
}
