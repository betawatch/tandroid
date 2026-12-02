// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
