// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class w44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        psa psaVar = new psa(context, null);
        this.fragmentView = psaVar;
        return psaVar;
    }
}
