// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vf2 extends ag2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ dg2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public vf2(dg2 dg2Var, int i) {
        this.e = dg2Var;
        this.d = i;
    }

    @Override // ag2
    public final void a() {
        ih7 ih7Var;
        jg2 jg2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        dg2 dg2Var = this.e;
        int[] iArr = dg2Var.O2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), cn.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? cn.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        qh7 qh7Var = dg2Var.W5;
        boolean z2 = qh7Var != null && qh7Var.a4();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!dg2Var.H2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = dg2.Ee;
                    int i3 = i2 << 1;
                    float M2 = cn.M(xwa.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((dg2Var.I6 && dg2Var.O == null) || dg2Var.I) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = dg2.Ee;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = cn.M(dg2Var.I ? Math.min(5, xwa.U0) : xwa.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = dg2.Ee;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || dg2Var.M || (ih7Var = dg2Var.O) != null || (ih7Var != null && ((jg2Var = dg2Var.A2) == null || !jg2Var.b))) {
            this.c.addRoundRect(rectF, dg2.Ee, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + cn.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + cn.M(6.0f), (rectF.bottom - cn.M(6.0f)) - cn.M(5.0f));
            RectF rectF2 = cn.P;
            rectF2.set(rectF.left + cn.M(-7.0f), rectF.bottom - cn.M(23.0f), rectF.left + cn.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = dg2.Ee;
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
