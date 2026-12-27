// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vbb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ geb b;

    public /* synthetic */ vbb(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.e2.setLoading(false);
                break;
            default:
                gebVar.e2.setLoading(false);
                break;
        }
    }
}
