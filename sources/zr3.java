// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderNode;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zr3 {
    public final yr3 b;
    public final yr3 c;
    public long e;
    public final RenderNode a = jl1.k();
    public final Rect d = new Rect();

    public zr3(as3 as3Var) {
        boolean z = as3Var.a;
        boolean z2 = as3Var.c;
        if (!z) {
            if (z2) {
                yr3 yr3Var = new yr3(as3Var, "blur", 0, false);
                this.b = yr3Var;
                byte b = as3Var.b ? (byte) 16 : (byte) 8;
                yr3Var.e = b;
                yr3Var.f = b;
                yr3Var.d(gl.O(40.0f), hy.o());
                this.c = null;
                return;
            }
            yr3 yr3Var2 = new yr3(as3Var, "blur", 1, false);
            this.b = yr3Var2;
            yr3Var2.e = (byte) 8;
            yr3Var2.f = (byte) 8;
            yr3Var2.c(gl.O(40.0f));
            yr3Var2.e(hy.o());
            this.c = null;
            return;
        }
        if (z2) {
            yr3 yr3Var3 = new yr3(as3Var, "glass", 0, true);
            this.c = yr3Var3;
            yr3Var3.e = (byte) 4;
            yr3Var3.f = (byte) 4;
            yr3Var3.d(gl.O(6.0f), hy.o());
        } else {
            yr3 yr3Var4 = new yr3(as3Var, "glass", 1, true);
            this.c = yr3Var4;
            yr3Var4.e = (byte) 4;
            yr3Var4.f = (byte) 4;
            yr3Var4.c(gl.O(6.0f));
            yr3Var4.e(hy.o());
        }
        yr3 yr3Var5 = new yr3(as3Var, "blur", 0, false);
        this.b = yr3Var5;
        yr3Var5.e = (byte) 8;
        yr3Var5.f = (byte) 8;
        yr3Var5.c(gl.O(38.34f));
    }

    public final void a(RectF rectF) {
        float f = rectF.left;
        int round = Math.round(f - (f % 16.0f));
        Rect rect = this.d;
        rect.left = round;
        float f2 = rectF.top;
        rect.top = Math.round(f2 - (f2 % 16.0f));
        float f3 = rectF.right;
        rect.right = Math.round((16.0f - (f3 % 16.0f)) + f3);
        float f4 = rectF.bottom;
        rect.bottom = Math.round((16.0f - (f4 % 16.0f)) + f4);
    }
}
