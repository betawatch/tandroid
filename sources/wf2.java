// default package

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wf2 extends bg2 {
    public final /* synthetic */ boolean d;
    public final /* synthetic */ eg2 e;

    /* JADX WARN: Multi-variable type inference failed */
    public wf2(eg2 eg2Var, int i) {
        this.e = eg2Var;
        this.d = i;
    }

    @Override // bg2
    public final void a() {
        xh7 xh7Var;
        kg2 kg2Var;
        Rect bounds = getBounds();
        float f = bounds.left;
        float f2 = bounds.top;
        float f3 = bounds.right;
        float f4 = bounds.bottom;
        RectF rectF = this.b;
        rectF.set(f, f2, f3, f4);
        this.c.rewind();
        eg2 eg2Var = this.e;
        int[] iArr = eg2Var.O2;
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
        fi7 fi7Var = eg2Var.W5;
        boolean z2 = fi7Var != null && fi7Var.a4();
        for (int i2 = 0; i2 < 4; i2++) {
            if (!eg2Var.H2) {
                if (i2 == (z2 ? 3 : 2)) {
                    float[] fArr = eg2.Ee;
                    int i3 = i2 << 1;
                    float M2 = cn.M(yxa.U0);
                    fArr[i3 + 1] = M2;
                    fArr[i3] = M2;
                } else if (((eg2Var.I6 && eg2Var.O == null) || eg2Var.I) && (i2 == 2 || i2 == 3)) {
                    float[] fArr2 = eg2.Ee;
                    int i4 = i2 << 1;
                    int i5 = i4 + 1;
                    float M3 = cn.M(eg2Var.I ? Math.min(5, yxa.U0) : yxa.U0);
                    fArr2[i5] = M3;
                    fArr2[i4] = M3;
                }
            }
            float[] fArr3 = eg2.Ee;
            int i6 = i2 << 1;
            fArr3[i6 + 1] = 0.0f;
            fArr3[i6] = 0.0f;
        }
        if (z2 || eg2Var.M || (xh7Var = eg2Var.O) != null || (xh7Var != null && ((kg2Var = eg2Var.A2) == null || !kg2Var.b))) {
            this.c.addRoundRect(rectF, eg2.Ee, Path.Direction.CW);
        } else {
            this.c.moveTo(rectF.left + cn.M(6.0f), rectF.top);
            this.c.lineTo(rectF.left + cn.M(6.0f), (rectF.bottom - cn.M(6.0f)) - cn.M(5.0f));
            RectF rectF2 = cn.P;
            rectF2.set(rectF.left + cn.M(-7.0f), rectF.bottom - cn.M(23.0f), rectF.left + cn.M(6.0f), rectF.bottom);
            this.c.arcTo(rectF2, 0.0f, 83.0f, false);
            float f5 = rectF.right;
            float[] fArr4 = eg2.Ee;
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
