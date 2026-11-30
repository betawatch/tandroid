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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zu extends HorizontalScrollView implements hqb, dw {
    public final wj5 a;
    public final FrameLayout b;
    public final ImageView c;
    public int d;

    public zu(Activity activity, wj5 wj5Var) {
        super(activity);
        this.a = wj5Var;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        addView(frameLayout, que.c(-2.0f, -2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, que.c(-2.0f, -2));
        updateColors();
    }

    @Override // dw
    public int getBoundLeft() {
        if (this.d > getMeasuredWidth()) {
            return 0;
        }
        return (getMeasuredWidth() - this.d) / 2;
    }

    @Override // dw
    public int getBoundRight() {
        return this.d > getMeasuredWidth() ? getMeasuredWidth() : (getMeasuredWidth() + this.d) / 2;
    }

    @Override // dw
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
        s06 a;
        ImageView imageView = this.c;
        imageView.setImageBitmap(null);
        wj5 wj5Var = this.a;
        wj5Var.getClass();
        int M = gl.M(18.0f);
        wj5Var.getClass();
        imageView.setPadding(M, 0, gl.M(18.0f), 0);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
        wj5Var.getClass();
        this.d = gl.M(36.0f);
        if (pageblockmath == null || (a = s06.a(pageblockmath.source, gl.M(20.0f), false)) == null) {
            return;
        }
        imageView.setImageBitmap(a.a);
        int C = km8.C(wj5Var, 36.0f, a.b);
        this.d = C;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(C, a.c));
    }

    @Override // hqb
    public final void updateColors() {
        ((o) this.a).getClass();
        this.c.setColorFilter(new PorterDuffColorFilter(pqb.u0(pqb.G6), PorterDuff.Mode.SRC_IN));
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
