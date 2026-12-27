// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z03 implements View.OnClickListener {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ d13 c;

    public z03(d13 d13Var, ArrayList arrayList, boolean z) {
        this.c = d13Var;
        this.a = arrayList;
        this.b = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h13 h13Var = this.c.a;
        if (h13Var.w != null) {
            int intValue = ((Integer) view.getTag()).intValue();
            ArrayList arrayList = this.a;
            if (((Integer) arrayList.get(intValue)).intValue() == 0 || ((Integer) arrayList.get(intValue)).intValue() == 6) {
                f13 f13Var = h13Var.l;
                if (f13Var != null) {
                    TLRPC.Document document = h13Var.W;
                    String str = h13Var.Y;
                    boolean z = true;
                    Object obj = h13Var.b0;
                    if (((Integer) arrayList.get(intValue)).intValue() != 0) {
                        z = false;
                    }
                    f13Var.o(document, str, obj, z, 0, 0);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 1) {
                f13 f13Var2 = h13Var.l;
                if (f13Var2 != null) {
                    f13Var2.U(h13Var.a0, h13Var.i);
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 2) {
                q57.e0(h13Var.r).d(2, h13Var.b0, h13Var.W, (int) (System.currentTimeMillis() / 1000), this.b);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 3) {
                TLRPC.Document document2 = h13Var.W;
                Object obj2 = h13Var.b0;
                String str2 = h13Var.Y;
                f13 f13Var3 = h13Var.l;
                if (f13Var3 == null) {
                    return;
                } else {
                    dl.J(h13Var.w, f13Var3.a(), new mv((Object) f13Var3, (Object) document2, obj2, str2, (byte) 8));
                }
            } else if (((Integer) arrayList.get(intValue)).intValue() == 4) {
                q57.e0(h13Var.r).d(0, h13Var.b0, h13Var.W, (int) (System.currentTimeMillis() / 1000), true);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 5) {
                h13Var.l.O(h13Var.X);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 7) {
                h13Var.l.r(h13Var.W);
            } else if (((Integer) arrayList.get(intValue)).intValue() == 8) {
                h13Var.l.I(h13Var.W);
            }
            h13Var.d();
        }
    }
}
