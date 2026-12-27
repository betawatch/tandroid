// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yp4 extends FrameLayout implements ypd {
    public j4b a;
    public ImageView b;
    public jr2 c;
    public int d;
    public int e;

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.H6));
        hashSet.add(Integer.valueOf(fqd.e7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        j4b j4bVar = this.a;
        int textHeight = ((i4 - i2) - j4bVar.getTextHeight()) / 2;
        if (oo6.a0) {
            M = (getMeasuredWidth() - j4bVar.getMeasuredWidth()) - an.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = an.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        j4bVar.layout(M, textHeight, j4bVar.getMeasuredWidth() + M, j4bVar.getMeasuredHeight() + textHeight);
        int M2 = !oo6.a0 ? an.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - an.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = an.a;
        this.a.measure(g09.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, an.M(50.0f));
    }

    @Override // ypd
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof jr2) {
                    jr2 jr2Var = (jr2) imageView.getDrawable();
                    int v0 = fqd.v0(null, fqd.H6, false);
                    int v02 = fqd.v0(null, fqd.e7, false);
                    if (jr2Var == this.c && v0 == this.d && v02 == this.e) {
                        return;
                    }
                    this.c = jr2Var;
                    this.d = v0;
                    this.e = v02;
                    Drawable drawable = jr2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = jr2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }
}
