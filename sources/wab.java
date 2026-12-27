// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wab implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hdb b;

    public /* synthetic */ wab(hdb hdbVar, byte b) {
        this.a = b;
        this.b = hdbVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        hdb hdbVar = this.b;
        switch (b) {
            case 0:
                hdbVar.e2.setLoading(false);
                break;
            default:
                hdbVar.e2.setLoading(false);
                break;
        }
    }
}
