// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ydb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rvc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ ydb(byte b, rvc rvcVar, boolean[] zArr) {
        this.a = b;
        this.b = rvcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    rvcVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    rvcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    rvcVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
