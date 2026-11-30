// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ww5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ cx5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww5(cx5 cx5Var, Context context) {
        super(context);
        this.b = cx5Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        cx5 cx5Var = this.b;
        ArrayList arrayList = cx5Var.s1;
        if (cx5Var.v1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = gl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cx5Var.p1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = cx5Var.w1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, cx5Var.w1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (cx5Var.w1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(cx5Var.w1);
                        arrayList.add(max, cx5Var.w1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
