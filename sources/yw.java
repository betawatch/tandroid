// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yw extends HorizontalScrollView implements e8c, dy {
    public final iv5 a;
    public final FrameLayout b;
    public final ImageView c;
    public int d;

    public yw(Activity activity, iv5 iv5Var) {
        super(activity);
        this.a = iv5Var;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        addView(frameLayout, mgf.c(-2.0f, -2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, mgf.c(-2.0f, -2));
        updateColors();
    }

    @Override // dy
    public int getBoundLeft() {
        if (this.d > getMeasuredWidth()) {
            return 0;
        }
        return (getMeasuredWidth() - this.d) / 2;
    }

    @Override // dy
    public int getBoundRight() {
        return this.d > getMeasuredWidth() ? getMeasuredWidth() : (getMeasuredWidth() + this.d) / 2;
    }

    @Override // dy
    public int getLastLineBoundRight() {
        return getBoundRight();
    }

    public int getMinWidth() {
        return this.d;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = this.d;
        if (i6 > i5) {
            super.onLayout(z, i, i2, i3, i4);
        } else {
            FrameLayout frameLayout = this.b;
            frameLayout.layout((i5 - i6) / 2, 0, (i5 + i6) / 2, frameLayout.getMeasuredHeight());
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setBlock(TL_iv.pageBlockMath pageblockmath) {
        uc6 a;
        ImageView imageView = this.c;
        imageView.setImageBitmap(null);
        iv5 iv5Var = this.a;
        iv5Var.getClass();
        int M = cn.M(18.0f);
        iv5Var.getClass();
        imageView.setPadding(M, 0, cn.M(18.0f), 0);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
        iv5Var.getClass();
        this.d = cn.M(36.0f);
        if (pageblockmath == null || (a = uc6.a(pageblockmath.source, cn.M(20.0f), false)) == null) {
            return;
        }
        imageView.setImageBitmap(a.a);
        int D = j19.D(iv5Var, 36.0f, a.b);
        this.d = D;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(D, a.c));
    }

    @Override // e8c
    public final void updateColors() {
        ((o) this.a).getClass();
        this.c.setColorFilter(new PorterDuffColorFilter(l8c.t0(l8c.A6), PorterDuff.Mode.SRC_IN));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
