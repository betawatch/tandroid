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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vk4 extends FrameLayout implements bwb {
    public kua a;
    public ImageView b;
    public zo2 c;
    public int d;
    public int e;

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.N6));
        hashSet.add(Integer.valueOf(jwb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        kua kuaVar = this.a;
        int textHeight = ((i4 - i2) - kuaVar.getTextHeight()) / 2;
        if (jh6.a0) {
            M = (getMeasuredWidth() - kuaVar.getMeasuredWidth()) - am.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = am.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        kuaVar.layout(M, textHeight, kuaVar.getMeasuredWidth() + M, kuaVar.getMeasuredHeight() + textHeight);
        int M2 = !jh6.a0 ? am.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - am.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = am.a;
        this.a.measure(zr8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, am.M(50.0f));
    }

    @Override // bwb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof zo2) {
                    zo2 zo2Var = (zo2) imageView.getDrawable();
                    int x0 = jwb.x0(null, jwb.N6, false);
                    int x02 = jwb.x0(null, jwb.k7, false);
                    if (zo2Var == this.c && x0 == this.d && x02 == this.e) {
                        return;
                    }
                    this.c = zo2Var;
                    this.d = x0;
                    this.e = x02;
                    Drawable drawable = zo2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = zo2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(x02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }
}
