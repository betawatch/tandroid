// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class x54 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        zua zuaVar = new zua(context, null);
        this.fragmentView = zuaVar;
        return zuaVar;
    }
}
