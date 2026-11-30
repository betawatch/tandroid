// default package

import android.graphics.Color;
import java.util.Arrays;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class z08 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public z08(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int i2 = fn2.i(4.5f, -1, i);
        int i3 = fn2.i(3.0f, -1, i);
        if (i2 != -1 && i3 != -1) {
            this.h = fn2.o(-1, i2);
            this.g = fn2.o(-1, i3);
            this.f = true;
            return;
        }
        int i4 = fn2.i(4.5f, -16777216, i);
        int i5 = fn2.i(3.0f, -16777216, i);
        if (i4 == -1 || i5 == -1) {
            this.h = i2 != -1 ? fn2.o(-1, i2) : fn2.o(-16777216, i4);
            this.g = i3 != -1 ? fn2.o(-1, i3) : fn2.o(-16777216, i5);
            this.f = true;
        } else {
            this.h = fn2.o(-16777216, i4);
            this.g = fn2.o(-16777216, i5);
            this.f = true;
        }
    }

    public final float[] b() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        fn2.c(this.a, this.b, this.c, fArr);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z08.class == obj.getClass()) {
            z08 z08Var = (z08) obj;
            if (this.e == z08Var.e && this.d == z08Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(z08.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
