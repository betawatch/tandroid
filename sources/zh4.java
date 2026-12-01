// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zh4 extends c86 {
    public final /* synthetic */ rg2 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh4(rg2 rg2Var, Context context) {
        super(context);
        this.r = rg2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if ((gl.M(21.0f) + r6.getRight()) > ((gi4) r5.r.J).getMeasuredWidth()) goto L12;
     */
    @Override // c86, uc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, tc9 tc9Var) {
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
        int max = Math.max(nr7.J2, m((int) Math.sqrt((k * k) + (j * j))));
        if (max > 0) {
            tc9Var.b(-j, -k, max, this.j);
        }
    }
}
