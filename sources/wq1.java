// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wq1 extends e24 {
    public final /* synthetic */ byte P1;
    public final /* synthetic */ Object Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wq1(Object obj, e eVar, Context context, wie wieVar, ArrayList arrayList, byte b) {
        super(eVar, context, wieVar, arrayList);
        this.P1 = b;
        this.Q1 = obj;
    }

    @Override // e24
    public final void C0() {
        byte b = this.P1;
        Object obj = this.Q1;
        switch (b) {
            case 1:
                ((e24) obj).dismiss();
                break;
            case 2:
                ((xt8) obj).dismiss();
                break;
        }
    }

    @Override // e24, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        switch (this.P1) {
            case 0:
                super.dismiss();
                ((xq1) this.Q1).p.F6(false, true, 0.0f);
                break;
            default:
                super.dismiss();
                break;
        }
    }
}
