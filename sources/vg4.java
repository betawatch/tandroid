// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vg4 extends b66 {
    public final /* synthetic */ xf2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg4(xf2 xf2Var, Context context) {
        super(context);
        this.r = xf2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((gl.M(21.0f) + r6.getRight()) > ((ch4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // b66, ja9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, ia9 ia9Var) {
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
        int max = Math.max(ep7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            ia9Var.b(-j, -k, max, this.j);
        }
    }
}
