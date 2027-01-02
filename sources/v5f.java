// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5f implements f6, dd7, cz1, vu7, r79 {
    public final /* synthetic */ n6f a;

    public /* synthetic */ v5f(n6f n6fVar) {
        this.a = n6fVar;
    }

    @Override // f6
    public final void b(Canvas canvas, float f, Rect rect, Paint paint) {
        if (yda.f()) {
            n6f n6fVar = this.a;
            if (n6fVar.m1 != null) {
                canvas.save();
                canvas.translate(0.0f, -f);
                n6fVar.m1.f(rect.left, rect.top + f, rect.right, rect.bottom + f, canvas);
                canvas.restore();
                int alpha = paint.getAlpha();
                paint.setAlpha(jq7.H2);
                canvas.drawRect(rect, paint);
                paint.setAlpha(alpha);
                return;
            }
        }
        canvas.drawRect(rect, paint);
    }

    @Override // dd7
    public final boolean c(bvb bvbVar) {
        return this.a.S0(bvbVar);
    }

    @Override // cz1
    public final void e(boolean z, boolean z2) {
        n6f n6fVar = this.a;
        n6fVar.Y0.j(n6fVar.V0.f(), z, z2);
    }

    @Override // r79
    public final boolean g(float f, float f2, int i, View view) {
        return this.a.R0(view, f);
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        int i = mbgVar.a.f(519).d;
        n6f n6fVar = this.a;
        n6fVar.k1 = i;
        k6f k6fVar = n6fVar.v0;
        if (k6fVar != null) {
            k6fVar.setPadding(0, 0, 0, i);
        }
        z4f z4fVar = n6fVar.n;
        if (z4fVar != null) {
            ((TextView) z4fVar.d).setTranslationY((-n6fVar.k1) - n6fVar.j1);
        }
        n6fVar.h.setTranslationY(((-n6fVar.b1) - n6fVar.k1) - n6fVar.j1);
        n6fVar.K0();
        return mbg.b;
    }

    @Override // r79
    public final void h() {
    }

    @Override // r79
    public final void m(float f) {
    }
}
