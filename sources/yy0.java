// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yy0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ yy0(cqc cqcVar, boolean[] zArr) {
        this.b = cqcVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    cqcVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    cqcVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yy0(boolean[] zArr, cqc cqcVar) {
        this.c = zArr;
        this.b = cqcVar;
    }
}
