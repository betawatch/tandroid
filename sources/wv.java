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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wv extends HorizontalScrollView implements zxb, ax {
    public final jp5 a;
    public final FrameLayout b;
    public final ImageView c;
    public int d;

    public wv(Activity activity, jp5 jp5Var) {
        super(activity);
        this.a = jp5Var;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        addView(frameLayout, l3f.c(-2.0f, -2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, l3f.c(-2.0f, -2));
        updateColors();
    }

    @Override // ax
    public int getBoundLeft() {
        if (this.d > getMeasuredWidth()) {
            return 0;
        }
        return (getMeasuredWidth() - this.d) / 2;
    }

    @Override // ax
    public int getBoundRight() {
        return this.d > getMeasuredWidth() ? getMeasuredWidth() : (getMeasuredWidth() + this.d) / 2;
    }

    @Override // ax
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
        g66 a;
        ImageView imageView = this.c;
        imageView.setImageBitmap(null);
        jp5 jp5Var = this.a;
        jp5Var.getClass();
        int M = bm.M(18.0f);
        jp5Var.getClass();
        imageView.setPadding(M, 0, bm.M(18.0f), 0);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
        jp5Var.getClass();
        this.d = bm.M(36.0f);
        if (pageblockmath == null || (a = g66.a(pageblockmath.source, bm.M(20.0f), false)) == null) {
            return;
        }
        imageView.setImageBitmap(a.a);
        int D = ft8.D(jp5Var, 36.0f, a.b);
        this.d = D;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(D, a.c));
    }

    @Override // zxb
    public final void updateColors() {
        ((o) this.a).getClass();
        this.c.setColorFilter(new PorterDuffColorFilter(gyb.t0(gyb.A6), PorterDuff.Mode.SRC_IN));
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
