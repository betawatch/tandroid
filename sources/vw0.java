// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseIntArray;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vw0 {
    public final SparseIntArray a = new SparseIntArray();
    public final SparseIntArray b = new SparseIntArray();
    public final int[] c = {svb.G6, svb.u8, svb.G8, svb.E8, svb.F8, svb.I5, svb.xj};
    public float d;

    public final int a(int i) {
        return qo2.f(this.d, this.a.get(i), this.b.get(i));
    }

    public final void b(a aVar, float f) {
        this.d = f;
        int i = svb.G6;
        aVar.setTitleColor(a(i));
        aVar.setSubtitleColor(svb.r1(0.45f, a(i)));
        aVar.L(a(i), false);
        ImageView imageView = aVar.e;
        if (imageView != null) {
            imageView.setColorFilter(new PorterDuffColorFilter(a(i), PorterDuff.Mode.SRC_IN));
        }
        aVar.K(a(svb.u8), false);
    }

    public final void c(SparseIntArray sparseIntArray, int i, nvb nvbVar) {
        int i2;
        int[] iArr = this.c;
        int i3 = 0;
        if (i == 0) {
            while (i3 < iArr.length) {
                int i4 = iArr[i3];
                sparseIntArray.put(i4, svb.w0(i4, nvbVar));
                i3++;
            }
            return;
        }
        int i5 = qo2.h(i) < 0.5d ? -1 : -16777216;
        int o = qo2.o(i5, 60);
        while (i3 < iArr.length) {
            int i6 = iArr[i3];
            if (i6 == svb.G8 || i6 == svb.E8 || i6 == svb.F8 || i6 == (i2 = svb.I5)) {
                sparseIntArray.put(i6, svb.w0(i6, nvbVar));
            } else if (i6 == svb.xj) {
                sparseIntArray.put(i6, qo2.f(0.5f, i, i5));
            } else if (i6 == svb.u8 || i6 == i2) {
                sparseIntArray.put(i6, o);
            } else {
                sparseIntArray.put(i6, i5);
            }
            i3++;
        }
    }
}
