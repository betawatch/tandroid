// default package

import android.graphics.Color;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vc {
    public final float a;
    public final uc b;
    public final uc c;

    public vc(float f) {
        this.a = f;
        this.b = a(10.0f * f, new tc(f, (byte) 0));
        this.c = a(4.0f * f, new tc(f, (byte) 1));
    }

    public static uc a(float f, tc tcVar) {
        float pow;
        float[] fArr = new float[32];
        int[] iArr = new int[32];
        for (int i = 0; i < 32; i++) {
            fArr[i] = (i * f) / 31.0f;
            switch (tcVar.a) {
                case 0:
                    pow = (float) Math.pow(Math.max(0.0d, 1.0d - (r4 / (tcVar.b * 10.0f))), 2.2d);
                    break;
                default:
                    pow = (((float) Math.exp((-r4) / (tcVar.b * 0.9f))) - 0.011743626f) / 0.9882564f;
                    break;
            }
            iArr[i] = Color.argb(Math.round(Utilities.i(pow, 1.0f, 0.0f) * 255.0f), j38.d4, j38.d4, j38.d4);
        }
        return new uc(fArr, iArr);
    }
}
