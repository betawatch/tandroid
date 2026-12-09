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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wk4 extends FrameLayout implements fwb {
    public qua a;
    public ImageView b;
    public zo2 c;
    public int d;
    public int e;

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.N6));
        hashSet.add(Integer.valueOf(nwb.k7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        qua quaVar = this.a;
        int textHeight = ((i4 - i2) - quaVar.getTextHeight()) / 2;
        if (kh6.a0) {
            M = (getMeasuredWidth() - quaVar.getMeasuredWidth()) - bm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = bm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        quaVar.layout(M, textHeight, quaVar.getMeasuredWidth() + M, quaVar.getMeasuredHeight() + textHeight);
        int M2 = !kh6.a0 ? bm.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - bm.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = bm.a;
        this.a.measure(js8.f(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, bm.M(50.0f));
    }

    @Override // fwb
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof zo2) {
                    zo2 zo2Var = (zo2) imageView.getDrawable();
                    int x0 = nwb.x0(null, nwb.N6, false);
                    int x02 = nwb.x0(null, nwb.k7, false);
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
                mf4.g(e, true);
            }
        }
    }
}
