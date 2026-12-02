// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class xy5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ dz5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy5(dz5 dz5Var, Context context) {
        super(context);
        this.b = dz5Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        dz5 dz5Var = this.b;
        ArrayList arrayList = dz5Var.o1;
        if (dz5Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = gl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) dz5Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = dz5Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, dz5Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (dz5Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(dz5Var.s1);
                        arrayList.add(max, dz5Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
