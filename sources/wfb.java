// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wfb implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyc b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ wfb(byte b, dyc dycVar, boolean[] zArr) {
        this.a = b;
        this.b = dycVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        dyc dycVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    dycVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    dycVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    dycVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
