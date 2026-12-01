// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yy5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ ez5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy5(ez5 ez5Var, Context context) {
        super(context);
        this.b = ez5Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ez5 ez5Var = this.b;
        ArrayList arrayList = ez5Var.o1;
        if (ez5Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = gl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ez5Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = ez5Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, ez5Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (ez5Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(ez5Var.s1);
                        arrayList.add(max, ez5Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
