// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x86 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ d96 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x86(d96 d96Var, Context context) {
        super(context);
        this.b = d96Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        d96 d96Var = this.b;
        ArrayList arrayList = d96Var.r1;
        if (d96Var.u1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = cn.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) d96Var.o1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = d96Var.v1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, d96Var.v1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (d96Var.v1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(d96Var.v1);
                        arrayList.add(max, d96Var.v1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
