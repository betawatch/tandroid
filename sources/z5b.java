// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class z5b implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbf b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ z5b(byte b, nbf nbfVar, boolean[] zArr) {
        this.a = b;
        this.b = nbfVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    nbfVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    nbfVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    nbfVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
