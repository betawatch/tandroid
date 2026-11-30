// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy2 implements pr4, it7 {
    public final /* synthetic */ az2 a;

    public /* synthetic */ vy2(az2 az2Var) {
        this.a = az2Var;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        WindowInsets g = i5dVar.g();
        az2 az2Var = this.a;
        az2Var.q0(g);
        az2Var.T1.a(i5dVar.a.f(8).d > 0, true);
        return i5d.b;
    }

    @Override // pr4
    public final void a(int i) {
        int min = Math.min(i, gl.M(144.0f));
        if (i > 0) {
            min -= gl.M(8.0f);
        }
        az2 az2Var = this.a;
        if (az2Var.g2 != min) {
            az2Var.g2 = min;
            az2Var.S1.a(min);
            az2Var.c2.postOnAnimation(new ee2(az2Var, (byte) 18));
        }
    }
}
