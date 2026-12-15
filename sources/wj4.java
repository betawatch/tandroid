// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wj4 extends mb6 {
    public final /* synthetic */ wh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj4(wh2 wh2Var, Context context) {
        super(context);
        this.r = wh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((bm.M(21.0f) + r6.getRight()) > ((dk4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // mb6, xg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, wg9 wg9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - bm.M(21.0f) < 0)) {
            j += bm.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= bm.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(ov7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            wg9Var.b(-j, -k, max, this.j);
        }
    }
}
