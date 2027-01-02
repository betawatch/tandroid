// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yp1 extends wy3 {
    public final /* synthetic */ byte P1;
    public final /* synthetic */ Object Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yp1(Object obj, e eVar, Context context, ave aveVar, ArrayList arrayList, byte b) {
        super(eVar, context, aveVar, arrayList);
        this.P1 = b;
        this.Q1 = obj;
    }

    @Override // wy3
    public final void C0() {
        byte b = this.P1;
        Object obj = this.Q1;
        switch (b) {
            case 1:
                ((wy3) obj).dismiss();
                break;
            case 2:
                ((sn8) obj).dismiss();
                break;
        }
    }

    @Override // wy3, ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        switch (this.P1) {
            case 0:
                super.dismiss();
                ((zp1) this.Q1).p.F6(false, true, 0.0f);
                break;
            default:
                super.dismiss();
                break;
        }
    }
}
