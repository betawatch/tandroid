// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class w44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        bua buaVar = new bua(context, null);
        this.fragmentView = buaVar;
        return buaVar;
    }
}
