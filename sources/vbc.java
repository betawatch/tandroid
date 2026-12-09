// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vbc extends dcc {
    public final /* synthetic */ psb P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vbc(Context context, String str, String str2, CharSequence charSequence, psb psbVar) {
        super(context, str, str2, charSequence, null, 0, false, null);
        this.P1 = psbVar;
    }

    @Override // dcc, vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        psb psbVar = this.P1;
        if (psbVar != null) {
            psbVar.run();
        }
    }
}
