// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf implements DialogInterface.OnShowListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk b;

    public /* synthetic */ xf(bk bkVar, byte b) {
        this.a = b;
        this.b = bkVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        byte b = this.a;
        bk bkVar = this.b;
        switch (b) {
            case 0:
                bkVar.requestFocus();
                am.H3(bkVar);
                break;
            case 1:
                bkVar.requestFocus();
                am.H3(bkVar);
                break;
            default:
                am.f3(new c1(bkVar, (byte) 12));
                break;
        }
    }
}
