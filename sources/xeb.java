// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xeb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ xeb(byte b, vwc vwcVar, boolean[] zArr) {
        this.a = b;
        this.b = vwcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    vwcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    vwcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    vwcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
