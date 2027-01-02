// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class z8b extends a9b {
    public final /* synthetic */ fh3 g;
    public final /* synthetic */ float h;

    public z8b(fh3 fh3Var, float f) {
        this.g = fh3Var;
        this.h = f;
    }

    @Override // a9b
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        fh3 fh3Var = this.g;
        float f2 = this.h;
        fh3Var.c(canvas, f2, f2, pow);
    }

    @Override // a9b
    public final void e() {
        fh3 fh3Var = this.g;
        fh3Var.post(new eh3(fh3Var, (byte) 1));
    }

    @Override // a9b
    public final void f(boolean z) {
        fh3 fh3Var = this.g;
        fh3Var.x = true;
        fh3Var.invalidate();
        if (z) {
            fh3Var.getLocationInWindow(new int[2]);
            LaunchActivity.b0((fh3Var.getWidth() / 2.0f) + r5[0], (fh3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
