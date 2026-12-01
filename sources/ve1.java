// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ve1 extends EditTextBoldCursor {
    public final /* synthetic */ byte N1;
    public final /* synthetic */ we1 O1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ve1(we1 we1Var, Context context, byte b) {
        super(context);
        this.N1 = b;
        this.O1 = we1Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final atb getResourcesProvider() {
        byte b = this.N1;
        we1 we1Var = this.O1;
        switch (b) {
        }
        return we1Var.d;
    }
}
