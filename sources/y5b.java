// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y5b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jmc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ y5b(byte b, jmc jmcVar, boolean[] zArr) {
        this.a = b;
        this.b = jmcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    jmcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    jmcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    jmcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
