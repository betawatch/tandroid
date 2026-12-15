// default package

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.StateSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class yxb {
    public static final int a = gyb.X5;
    public static float[] b;

    public static float[] a(float... fArr) {
        return fArr.length == 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f} : fArr.length == 1 ? new float[]{bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[0])} : fArr.length == 2 ? new float[]{bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[1]), bm.M(fArr[1]), bm.M(fArr[1]), bm.M(fArr[1])} : fArr.length == 3 ? new float[]{bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[1]), bm.M(fArr[1]), bm.M(fArr[2]), bm.M(fArr[2]), bm.M(fArr[2]), bm.M(fArr[2])} : fArr.length < 8 ? new float[]{bm.M(fArr[0]), bm.M(fArr[0]), bm.M(fArr[1]), bm.M(fArr[1]), bm.M(fArr[2]), bm.M(fArr[2]), bm.M(fArr[3]), bm.M(fArr[3])} : new float[]{bm.M(fArr[0]), bm.M(fArr[1]), bm.M(fArr[2]), bm.M(fArr[3]), bm.M(fArr[4]), bm.M(fArr[5]), bm.M(fArr[6]), bm.M(fArr[7])};
    }

    public static int b(int i) {
        float[] fArr = b;
        if (fArr == null) {
            fArr = new float[3];
            b = fArr;
        }
        Color.colorToHSV(i, fArr);
        float[] fArr2 = b;
        float f = fArr2[1];
        if (f > 0.01f) {
            fArr2[1] = Math.min(1.0f, Math.max(0.0f, f + (gyb.I.o() ? 0.25f : -0.25f)));
            float[] fArr3 = b;
            fArr3[2] = Math.min(1.0f, Math.max(0.0f, fArr3[2] + (gyb.I.o() ? 0.05f : -0.05f)));
        } else {
            fArr2[2] = Math.min(1.0f, Math.max(0.0f, fArr2[2] + (gyb.I.o() ? 0.1f : -0.1f)));
        }
        return Color.HSVToColor(uv7.K1, b);
    }

    public static zv9 c(my9 my9Var, int i) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i});
        my9 my9Var2 = new my9((byte) 1);
        if (my9.c == null) {
            Paint paint = new Paint(1);
            my9.c = paint;
            paint.setColor(-1);
        }
        my9Var2.b = my9.c;
        return new zv9(colorStateList, my9Var, my9Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zv9 d(int i, int i2, float... fArr) {
        ColorDrawable colorDrawable;
        ShapeDrawable shapeDrawable;
        if (i != 0) {
            int i3 = 0;
            while (true) {
                if (i3 >= Math.min(8, fArr.length)) {
                    colorDrawable = new ColorDrawable(i);
                    break;
                }
                if (fArr[i3] > 0.0f) {
                    ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(a(fArr), null, null));
                    shapeDrawable2.getPaint().setColor(i);
                    colorDrawable = shapeDrawable2;
                    break;
                }
                i3++;
            }
        } else {
            colorDrawable = null;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= Math.min(8, fArr.length)) {
                shapeDrawable = new ShapeDrawable(new RectShape());
                shapeDrawable.getPaint().setColor(-1);
                break;
            }
            if (fArr[i4] > 0.0f) {
                shapeDrawable = new ShapeDrawable(new RoundRectShape(a(fArr), null, null));
                shapeDrawable.getPaint().setColor(-1);
                break;
            }
            i4++;
        }
        return new zv9(new ColorStateList(new int[][]{StateSet.WILD_CARD}, new int[]{i2}), colorDrawable, shapeDrawable);
    }

    public static zv9 e(int i, float... fArr) {
        return d(i, b(i), fArr);
    }

    public static zv9 f(int i, float... fArr) {
        return e(gyb.v0(null, i, false), fArr);
    }
}
