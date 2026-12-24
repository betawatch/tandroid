// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ww0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {p0c.A6, p0c.o8, p0c.A8, p0c.y8, p0c.z8, p0c.C5, p0c.rj};
    public float d;

    public final int a(int i) {
        return fp2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = p0c.A6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(p0c.p1(0.45f, a(i)));
        aVar.K(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.J(a(p0c.o8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, k0c k0cVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, p0c.u0(i4, k0cVar));
                i3++;
            }
            return;
        }
        int i5 = fp2.h(i) < 0.5d ? -1 : -16777216;
        int p = fp2.p(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == p0c.A8 || i6 == p0c.y8 || i6 == p0c.z8 || i6 == (i2 = p0c.C5)) {
                sparseIntArray.put(i6, p0c.u0(i6, k0cVar));
            } else if (i6 == p0c.rj) {
                sparseIntArray.put(i6, fp2.f(0.5f, i, i5));
            } else if (i6 == p0c.o8 || i6 == i2) {
                sparseIntArray.put(i6, p);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
