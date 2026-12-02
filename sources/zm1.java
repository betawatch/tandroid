// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ zm1(ov1 ov1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ov1 ov1Var = this.b;
                if (ov1Var.getParentActivity() != null && ov1Var.getParentActivity() != null) {
                    new tz3(ov1Var, ov1Var.getParentActivity(), ov1Var.Da, this.c).show();
                    ov1Var.M5(true);
                    break;
                }
                break;
            default:
                ov1 ov1Var2 = this.b;
                gq1 gq1Var = new gq1(ov1Var2, ov1Var2, ov1Var2.getParentActivity(), ov1Var2.Da, this.c);
                boolean X7 = ov1Var2.X7();
                gq1Var.g0 = X7;
                gq1Var.h = X7;
                gq1Var.n0 = false;
                ov1Var2.M5(false);
                ov1Var2.showDialog(gq1Var);
                break;
        }
    }
}
