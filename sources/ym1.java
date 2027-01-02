// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ym1(ku1 ku1Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = arrayList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                ku1 ku1Var = this.b;
                if (ku1Var.getParentActivity() != null && ku1Var.getParentActivity() != null) {
                    new wy3(ku1Var, ku1Var.getParentActivity(), ku1Var.Na, this.c).show();
                    ku1Var.T5(true);
                    break;
                }
                break;
            default:
                ku1 ku1Var2 = this.b;
                bq1 bq1Var = new bq1(ku1Var2, ku1Var2, ku1Var2.getParentActivity(), ku1Var2.Na, this.c, (byte) 1);
                boolean g8 = ku1Var2.g8();
                bq1Var.j0 = g8;
                bq1Var.h = g8;
                bq1Var.q0 = false;
                ku1Var2.T5(false);
                ku1Var2.showDialog(bq1Var);
                break;
        }
    }
}
