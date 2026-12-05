// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z4a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5a b;

    public /* synthetic */ z4a(d5a d5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                if (d5aVar.Z == null) {
                    d5aVar.dismiss();
                    break;
                }
                break;
            default:
                d5aVar.dismiss();
                break;
        }
    }
}
