// default package

import android.graphics.Path;
import android.graphics.Rect;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y67 {
    Path a = new Path();
    public final Rect b = new Rect();
    public boolean c;
    public boolean d;

    public final boolean a(Rect rect, boolean z, boolean z2) {
        Rect rect2 = this.b;
        boolean z3 = (!rect2.isEmpty() && rect2.top == rect.top && rect2.bottom == rect.bottom && rect2.right == rect.right && rect2.left == rect.left && this.c == z2 && this.d == z && z2 && z) ? false : true;
        this.c = z2;
        this.d = z;
        rect2.set(rect);
        return z3;
    }
}
