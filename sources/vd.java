// default package

import android.app.Activity;
import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id b;
    public final /* synthetic */ Context c;

    public /* synthetic */ vd(id idVar, Context context) {
        this.a = (byte) 2;
        this.c = context;
        this.b = idVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        id idVar = this.b;
        Context context = this.c;
        switch (b) {
            case 0:
                if (idVar != null) {
                    idVar.dismiss();
                }
                n01.u(context, xd6.M0(2131752868, null));
                break;
            case 1:
                if (idVar != null) {
                    idVar.dismiss();
                }
                n01.u(context, xd6.M0(2131752868, null));
                break;
            default:
                if (!((Activity) context).isFinishing()) {
                    try {
                        idVar.dismiss();
                        break;
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ vd(id idVar, Context context, byte b) {
        this.a = b;
        this.b = idVar;
        this.c = context;
    }
}
