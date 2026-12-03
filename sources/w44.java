// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class w44 extends e {
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        psa psaVar = new psa(context, null);
        this.fragmentView = psaVar;
        return psaVar;
    }
}
