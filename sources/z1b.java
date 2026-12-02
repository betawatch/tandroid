// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z1b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jic b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ z1b(byte b, jic jicVar, boolean[] zArr) {
        this.a = b;
        this.b = jicVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        jic jicVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    jicVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    jicVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    jicVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
