// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yq1 extends f24 {
    public final /* synthetic */ byte P1;
    public final /* synthetic */ Object Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yq1(Object obj, e eVar, Context context, ule uleVar, ArrayList arrayList, byte b) {
        super(eVar, context, uleVar, arrayList);
        this.P1 = b;
        this.Q1 = obj;
    }

    @Override // f24
    public final void C0() {
        byte b = this.P1;
        Object obj = this.Q1;
        switch (b) {
            case 1:
                ((f24) obj).dismiss();
                break;
            case 2:
                ((pv8) obj).dismiss();
                break;
        }
    }

    @Override // f24, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        switch (this.P1) {
            case 0:
                super.dismiss();
                ((zq1) this.Q1).p.F6(false, true, 0.0f);
                break;
            default:
                super.dismiss();
                break;
        }
    }
}
