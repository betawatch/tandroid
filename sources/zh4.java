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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zh4 extends FrameLayout implements xue {
    public nka a;
    public ImageView b;
    public mm2 c;
    public int d;
    public int e;

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.H6));
        hashSet.add(Integer.valueOf(eve.e7));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        nka nkaVar = this.a;
        int textHeight = ((i4 - i2) - nkaVar.getTextHeight()) / 2;
        if (md6.a0) {
            M = (getMeasuredWidth() - nkaVar.getMeasuredWidth()) - pm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        } else {
            M = pm.M(imageView.getVisibility() == 0 ? 64.0f : 23.0f);
        }
        nkaVar.layout(M, textHeight, nkaVar.getMeasuredWidth() + M, nkaVar.getMeasuredHeight() + textHeight);
        int M2 = !md6.a0 ? pm.M(20.0f) : (i5 - imageView.getMeasuredWidth()) - pm.M(20.0f);
        imageView.layout(M2, 0, imageView.getMeasuredWidth() + M2, imageView.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = pm.a;
        this.a.measure(qm8.g(94.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
        setMeasuredDimension(size, pm.M(50.0f));
    }

    @Override // xue
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof mm2) {
                    mm2 mm2Var = (mm2) imageView.getDrawable();
                    int v0 = eve.v0(null, eve.H6, false);
                    int v02 = eve.v0(null, eve.e7, false);
                    if (mm2Var == this.c && v0 == this.d && v02 == this.e) {
                        return;
                    }
                    this.c = mm2Var;
                    this.d = v0;
                    this.e = v02;
                    Drawable drawable = mm2Var.a;
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                    }
                    Drawable drawable2 = mm2Var.b;
                    if (drawable2 != null) {
                        drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                    }
                    imageView.invalidate();
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }
}
