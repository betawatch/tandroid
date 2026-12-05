// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yza implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d2b b;

    public /* synthetic */ yza(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.b2.setLoading(false);
                break;
            default:
                d2bVar.b2.setLoading(false);
                break;
        }
    }
}
