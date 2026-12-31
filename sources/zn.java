// default package

import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zn {
    public final int a;
    public final RectF b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final long g;
    public final short h;
    public Object i;

    /* JADX WARN: Type inference failed for: r2v6, types: [int, short] */
    public zn(int i, RectF rectF, float f, float f2, long j, long j2) {
        this.a = i;
        this.b = rectF;
        this.c = 0.0f + rectF.left;
        float f3 = rectF.top;
        this.d = f3;
        this.e = f3 + f;
        this.f = 1.0f - f2;
        this.g = j;
        this.h = (int) j2;
    }

    public final float a(long j) {
        long j2 = this.h;
        if (j2 <= 0) {
            return 1.0f;
        }
        long j3 = this.g;
        if (j <= j3) {
            return 0.0f;
        }
        if (j >= j3 + j2) {
            return 1.0f;
        }
        return (j - j3) / j2;
    }
}
