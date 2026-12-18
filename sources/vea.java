// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vea implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zea b;

    public /* synthetic */ vea(zea zeaVar, byte b) {
        this.a = b;
        this.b = zeaVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        zea zeaVar = this.b;
        switch (b) {
            case 0:
                if (zeaVar.d0 == null) {
                    zeaVar.dismiss();
                    break;
                }
                break;
            default:
                zeaVar.dismiss();
                break;
        }
    }
}
