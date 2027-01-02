// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya2 implements wk4, yo5 {
    public final /* synthetic */ nb2 a;

    public /* synthetic */ ya2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    @Override // yo5
    public final void f(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        this.a.g3(canvas, bitmap, bitmapShader, i, f, i2, i3);
    }

    @Override // wk4
    public final boolean run() {
        a9c a9cVar;
        cf5 cf5Var;
        nb2 nb2Var = this.a;
        n57 n57Var = nb2Var.W5;
        if (n57Var == null || (a9cVar = n57Var.k) == null) {
            return false;
        }
        if (n57Var.D != 29 || ((cf5Var = nb2Var.d6) != null && cf5Var.i)) {
            return (a9cVar.noforwards && !n57.q3(a9cVar)) || nb2Var.W5.g5() || nb2Var.W5.J2();
        }
        return true;
    }
}
