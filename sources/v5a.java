// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5a implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z5a b;

    public /* synthetic */ v5a(z5a z5aVar, byte b) {
        this.a = b;
        this.b = z5aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        z5a z5aVar = this.b;
        switch (b) {
            case 0:
                if (z5aVar.Z == null) {
                    z5aVar.dismiss();
                    break;
                }
                break;
            default:
                z5aVar.dismiss();
                break;
        }
    }
}
