// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y1b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iic b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ y1b(byte b, iic iicVar, boolean[] zArr) {
        this.a = b;
        this.b = iicVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    iicVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    iicVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    iicVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
