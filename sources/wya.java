// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class wya implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjf b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ wya(byte b, rjf rjfVar, boolean[] zArr) {
        this.a = b;
        this.b = rjfVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    rjfVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
            case 1:
                if (!zArr[0]) {
                    rjfVar.a(0L, Boolean.FALSE);
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    rjfVar.a(Boolean.FALSE, null);
                    break;
                }
                break;
        }
    }
}
