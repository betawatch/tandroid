// default package

import android.graphics.Bitmap;
import android.graphics.Color;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public abstract class zpe {
    public static float[] a;

    public static int a(int i, boolean z) {
        float[] fArr = a;
        if (fArr == null) {
            fArr = new float[3];
            a = fArr;
        }
        Color.colorToHSV(i, fArr);
        float[] fArr2 = a;
        fArr2[2] = Utilities.i(fArr2[2] + (z ? -0.05f : 0.07f), 0.85f, 0.15f);
        float[] fArr3 = a;
        float f = fArr3[1];
        if (f > 0.1f && f <= 0.95f) {
            if (f <= 0.5f) {
                fArr3[1] = Utilities.i(f + 0.2f, 1.0f, 0.0f);
            } else if (f > 0.8f) {
                fArr3[1] = Utilities.i(f - 0.4f, 1.0f, 0.0f);
            }
        }
        return Color.HSVToColor(a);
    }

    public static int[] b(Bitmap bitmap, boolean z) {
        return new int[]{a(bitmap.getPixel(bitmap.getWidth() / 2, (int) (bitmap.getHeight() * 0.1f)), z), a(bitmap.getPixel(bitmap.getWidth() / 2, (int) (bitmap.getHeight() * 0.9f)), z)};
    }
}
