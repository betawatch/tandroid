// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xb2 extends dc2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ fc2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public xb2(fc2 fc2Var, int i) {
        this.e = fc2Var;
        this.d = i;
    }

    @Override // dc2
    public final void a() {
        s67 s67Var;
        lc2 lc2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        fc2 fc2Var = this.e;
        int[] iArr = fc2Var.L2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), hl.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? hl.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        a77 a77Var = fc2Var.Q5;
        boolean z2 = a77Var != null && a77Var.O3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!fc2Var.E2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = fc2.Jd;
                    int i3 = i2 << 1;
                    float M2 = hl.M(qia.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((fc2Var.C6 && fc2Var.M == null) || fc2Var.G) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = fc2.Jd;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = hl.M(fc2Var.G ? Math.min(5, qia.U0) : qia.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = fc2.Jd;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || fc2Var.K || (s67Var = fc2Var.M) != null || (s67Var != null && ((lc2Var = fc2Var.x2) == null || !lc2Var.b))) {
            this.c.addRoundRect(rectF, fc2.Jd, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + hl.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + hl.M(6.0f), (rectF.bottom - hl.M(6.0f)) - hl.M(5.0f));
            RectF rectF2 = hl.P;
            rectF2.set(rectF.left + hl.M(-7.0f), rectF.bottom - hl.M(23.0f), rectF.left + hl.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = fc2.Jd;
            float f6 = f5 - (fArr4[4] * 2.0f);
            float f7 = rectF.bottom;
            rectF2.set(f6, f7 - (fArr4[5] * 2.0f), f5, f7);
            this.c.arcTo(rectF2, 90.0f, -90.0f, false);
            this.c.lineTo(rectF.right, rectF.top);
            this.c.close();
        }
        this.c.close();
    }
}
