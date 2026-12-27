// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y03 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ c13 c;

    public y03(c13 c13Var, ArrayList arrayList, boolean z) {
        this.c = c13Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g13 g13Var = this.c.a;
        if (g13Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                e13 e13Var = g13Var.l;
                if (e13Var != null) {
                    TLRPC.Document document = g13Var.W;
                    String str = g13Var.Y;
                    boolean z = true;
                    Object obj = g13Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    e13Var.o(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                e13 e13Var2 = g13Var.l;
                if (e13Var2 != null) {
                    e13Var2.U(g13Var.a0, g13Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                c57.e0(g13Var.r).d(2, g13Var.b0, g13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = g13Var.W;
                Object obj2 = g13Var.b0;
                String str2 = g13Var.Y;
                e13 e13Var3 = g13Var.l;
                if (e13Var3 == null) {
                    return;
                } else {
                    dl.J(g13Var.w, e13Var3.a(), new mv((Object) e13Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                c57.e0(g13Var.r).d(0, g13Var.b0, g13Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                g13Var.l.O(g13Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                g13Var.l.r(g13Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                g13Var.l.I(g13Var.W);
            }
            g13Var.d();
        }
    }
}
