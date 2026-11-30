// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wb2 extends cc2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ ec2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public wb2(ec2 ec2Var, int i) {
        this.e = ec2Var;
        this.d = i;
    }

    @Override // cc2
    public final void a() {
        q57 q57Var;
        kc2 kc2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        ec2 ec2Var = this.e;
        int[] iArr = ec2Var.L2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), gl.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? gl.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        y57 y57Var = ec2Var.Q5;
        boolean z2 = y57Var != null && y57Var.O3();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!ec2Var.E2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = ec2.Jd;
                    int i3 = i2 << 1;
                    float M2 = gl.M(kha.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((ec2Var.C6 && ec2Var.M == null) || ec2Var.G) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = ec2.Jd;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = gl.M(ec2Var.G ? Math.min(5, kha.U0) : kha.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = ec2.Jd;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || ec2Var.K || (q57Var = ec2Var.M) != null || (q57Var != null && ((kc2Var = ec2Var.x2) == null || !kc2Var.b))) {
            this.c.addRoundRect(rectF, ec2.Jd, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + gl.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + gl.M(6.0f), (rectF.bottom - gl.M(6.0f)) - gl.M(5.0f));
            RectF rectF2 = gl.P;
            rectF2.set(rectF.left + gl.M(-7.0f), rectF.bottom - gl.M(23.0f), rectF.left + gl.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = ec2.Jd;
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
