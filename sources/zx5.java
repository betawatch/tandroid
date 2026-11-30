// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zx5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ fy5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx5(fy5 fy5Var, Context context) {
        super(context);
        this.b = fy5Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        fy5 fy5Var = this.b;
        ArrayList arrayList = fy5Var.s1;
        if (fy5Var.v1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = hl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) fy5Var.p1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = fy5Var.w1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, fy5Var.w1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (fy5Var.w1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(fy5Var.w1);
                        arrayList.add(max, fy5Var.w1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
