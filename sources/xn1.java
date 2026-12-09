// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ xn1(kw1 kw1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                kw1 kw1Var = this.b;
                if (kw1Var.getParentActivity() != null && kw1Var.getParentActivity() != null) {
                    new y04(kw1Var, kw1Var.getParentActivity(), kw1Var.Da, this.c).show();
                    kw1Var.M5(true);
                    break;
                }
                break;
            default:
                kw1 kw1Var2 = this.b;
                er1 er1Var = new er1(kw1Var2, kw1Var2, kw1Var2.getParentActivity(), kw1Var2.Da, this.c);
                boolean X7 = kw1Var2.X7();
                er1Var.g0 = X7;
                er1Var.h = X7;
                er1Var.n0 = false;
                kw1Var2.M5(false);
                kw1Var2.showDialog(er1Var);
                break;
        }
    }
}
