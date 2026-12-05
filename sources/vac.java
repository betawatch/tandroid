// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vac extends dbc {
    public final /* synthetic */ icb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vac(Context context, String str, String str2, CharSequence charSequence, icb icbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = icbVar;
    }

    @Override // dbc, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        icb icbVar = this.P1;
        if (icbVar != null) {
            icbVar.run();
        }
    }
}
