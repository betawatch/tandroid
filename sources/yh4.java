// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yh4 extends b86 {
    public final /* synthetic */ rg2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh4(rg2 rg2Var, Context context) {
        super(context);
        this.r = rg2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((gl.M(21.0f) + r6.getRight()) > ((fi4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // b86, vc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, uc9 uc9Var) {
        int j = j(o(), view);
        if (j > 0 || (j == 0 && view.getLeft() - gl.M(21.0f) < 0)) {
            j += gl.M(60.0f);
        } else {
            if (j >= 0) {
                if (j == 0) {
                }
            }
            j -= gl.M(60.0f);
        }
        int k = k(p(), view);
        int max = Math.max(or7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            uc9Var.b(-j, -k, max, this.j);
        }
    }
}
