// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vfb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ agb b;

    public /* synthetic */ vfb(agb agbVar, byte b) {
        this.a = b;
        this.b = agbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        agb agbVar = this.b;
        switch (b) {
            case 0:
                agbVar.U0();
                break;
            default:
                agbVar.X0();
                break;
        }
    }
}
