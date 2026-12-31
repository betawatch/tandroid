// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yva implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;

    public /* synthetic */ yva(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.e2.setLoading(false);
                break;
            default:
                zxaVar.e2.setLoading(false);
                break;
        }
    }
}
