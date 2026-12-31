// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zb2 extends ec2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ hc2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public zb2(hc2 hc2Var, int i) {
        this.e = hc2Var;
        this.d = i;
    }

    @Override // ec2
    public final void a() {
        r77 r77Var;
        mc2 mc2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        hc2 hc2Var = this.e;
        int[] iArr = hc2Var.O2;
        boolean z = this.d;
        int i = iArr[z ? 1 : 0];
        if (i == 3 || i == 4) {
            this.c.addCircle(rectF.centerX(), rectF.centerY(), pm.M(iArr[z ? 1 : 0] == 3 ? 16.0f : 20.0f), Path.Direction.CW);
            return;
        }
        if (i != 2) {
            float M = i == 0 ? pm.M(6.0f) : 0.0f;
            this.c.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        z77 z77Var = hc2Var.W5;
        boolean z2 = z77Var != null && z77Var.c4();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!hc2Var.H2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = hc2.Se;
                    int i3 = i2 << 1;
                    float M2 = pm.M(oia.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((hc2Var.I6 && hc2Var.O == null) || hc2Var.I) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = hc2.Se;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = pm.M(hc2Var.I ? Math.min(5, oia.U0) : oia.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = hc2.Se;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || hc2Var.M || (r77Var = hc2Var.O) != null || (r77Var != null && ((mc2Var = hc2Var.A2) == null || !mc2Var.b))) {
            this.c.addRoundRect(rectF, hc2.Se, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + pm.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + pm.M(6.0f), (rectF.bottom - pm.M(6.0f)) - pm.M(5.0f));
            RectF rectF2 = pm.P;
            rectF2.set(rectF.left + pm.M(-7.0f), rectF.bottom - pm.M(23.0f), rectF.left + pm.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = hc2.Se;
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
