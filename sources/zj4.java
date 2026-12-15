// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zj4 extends pb6 {
    public final /* synthetic */ wh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj4(wh2 wh2Var, Context context) {
        super(context);
        this.r = wh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((bm.M(21.0f) + r6.getRight()) > ((gk4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // pb6, bh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, ah9 ah9Var) {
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
        int max = Math.max(sv7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            ah9Var.b(-j, -k, max, this.j);
        }
    }
}
