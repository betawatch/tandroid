// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wr0 extends zc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds0 b;

    public /* synthetic */ wr0(ds0 ds0Var, byte b) {
        this.a = b;
        this.b = ds0Var;
    }

    @Override // zc9
    public final void d(Rect rect, View view, RecyclerView recyclerView, md9 md9Var) {
        byte b = this.a;
        ds0 ds0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof yoa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    yoa yoaVar = (yoa) view;
                    ds0Var.f.getClass();
                    int S = RecyclerView.S(yoaVar);
                    int i = ds0Var.h.J;
                    yoaVar.b0 = S < i;
                    int i2 = S % i;
                    yoaVar.W = i2 == 0;
                    yoaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof yoa)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    yoa yoaVar2 = (yoa) view;
                    ds0Var.r.getClass();
                    int S2 = RecyclerView.S(yoaVar2);
                    int i3 = ds0Var.s.J;
                    yoaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    yoaVar2.W = i4 == 0;
                    yoaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}
