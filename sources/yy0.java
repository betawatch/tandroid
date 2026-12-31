// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy0 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yjf b;
    public final /* synthetic */ boolean[] c;

    public /* synthetic */ yy0(yjf yjfVar, boolean[] zArr) {
        this.b = yjfVar;
        this.c = zArr;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    yjfVar.a(Boolean.FALSE);
                    zArr[0] = true;
                    break;
                }
                break;
            default:
                if (!zArr[0]) {
                    yjfVar.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yy0(boolean[] zArr, yjf yjfVar) {
        this.c = zArr;
        this.b = yjfVar;
    }
}
