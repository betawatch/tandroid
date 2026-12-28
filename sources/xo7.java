// default package

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo7 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp7 b;

    public /* synthetic */ xo7(cp7 cp7Var, byte b) {
        this.a = b;
        this.b = cp7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cp7 cp7Var = this.b;
        switch (b) {
            case 0:
                bp7 bp7Var = cp7Var.k2;
                HashSet hashSet = cp7Var.X1;
                if (hashSet.size() != 0 && bp7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (qzc qzcVar : cp7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(qzcVar.id))) {
                            arrayList.add(Long.valueOf(qzcVar.id));
                        }
                    }
                    bp7Var.a(arrayList);
                    cp7Var.dismiss();
                    break;
                }
                break;
            default:
                cp7Var.X1.clear();
                cp7Var.S1.d.b(true);
                cp7Var.X0(true, false);
                break;
        }
    }
}
