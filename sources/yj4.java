// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yj4 extends ob6 {
    public final /* synthetic */ wh2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj4(wh2 wh2Var, Context context) {
        super(context);
        this.r = wh2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((bm.M(21.0f) + r6.getRight()) > ((fk4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // ob6, ah9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, zg9 zg9Var) {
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
        int max = Math.max(rv7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            zg9Var.b(-j, -k, max, this.j);
        }
    }
}
