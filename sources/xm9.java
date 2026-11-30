// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class xm9 extends qi9 implements qrb, xpb {
    public kl9 E;
    public boolean F;
    public final int[] G;
    public final trb n;
    public final Paint r;
    public final HorizontalScrollView s;
    public final ImageView w;
    public Bitmap x;
    public int y;

    public xm9(Context context, trb trbVar) {
        super(context);
        this.r = new Paint(1);
        this.y = 0;
        this.G = new int[4];
        this.n = trbVar;
        setWillNotDraw(false);
        f(hl.M(16.0f), hl.M(6.0f), hl.M(16.0f), hl.M(6.0f));
        ImageView imageView = new ImageView(context);
        this.w = imageView;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(imageView, new FrameLayout.LayoutParams(-2, -2, 17));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.setPadding(0, 0, 0, 0);
        horizontalScrollView.setFillViewport(true);
        horizontalScrollView.addView(frameLayout, new FrameLayout.LayoutParams(-2, -2));
        addView(horizontalScrollView, rwe.e(-1, -2, 16));
        updateColors();
    }

    private String getSource() {
        mk0 mk0Var = this.a;
        if (mk0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockMath) {
            return ((TL_iv.pageBlockMath) pageBlock).source;
        }
        return null;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.lg));
        hashSet.add(Integer.valueOf(xrb.G6));
    }

    public final void g(mk0 mk0Var, kl9 kl9Var) {
        v16 a;
        this.a = mk0Var;
        this.E = kl9Var;
        c(mk0Var);
        this.x = null;
        this.s.scrollTo(0, 0);
        String source = getSource();
        if (!TextUtils.isEmpty(source) && (a = v16.a(source, hl.M(qia.S0 + 4), false)) != null) {
            this.x = a.a;
        }
        this.w.setImageBitmap(this.x);
        invalidate();
    }

    public mk0 getRow() {
        return this.a;
    }

    public final void i(int[] iArr) {
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (this.x != null && this.w.getWidth() > this.s.getWidth()) {
            iArr[0] = getPaddingLeft();
            iArr[1] = paddingTop;
            iArr[2] = getWidth() - getPaddingRight();
            iArr[3] = height;
            return;
        }
        Bitmap bitmap = this.x;
        int width = bitmap != null ? bitmap.getWidth() : Math.max(1, getWidth() / 2);
        int width2 = (getWidth() - width) / 2;
        iArr[0] = width2 - hl.M(4.0f);
        iArr[1] = paddingTop;
        iArr[2] = hl.M(4.0f) + width2 + width;
        iArr[3] = height;
    }

    @Override // xpb
    public final void k(ArrayList arrayList) {
        int[] iArr = this.G;
        i(iArr);
        arrayList.add(k2f.a(iArr[0], iArr[1], iArr[2], iArr[3]));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kl9 kl9Var;
        ypb textSelectionHelper;
        if (this.y != xrb.v0(xrb.G6, this.n)) {
            updateColors();
        }
        if (this.x == null || (kl9Var = this.E) == null || (textSelectionHelper = kl9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
            return;
        }
        ((RecyclerView) getParent()).getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S < textSelectionHelper.p0 || S > textSelectionHelper.s0) {
            return;
        }
        i(this.G);
        canvas.drawRoundRect(r0[0], r0[1], r0[2], r0[3], hl.M(4.0f), hl.M(4.0f), this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // qrb
    public final void updateColors() {
        int i = xrb.lg;
        trb trbVar = this.n;
        this.r.setColor(xrb.v0(i, trbVar));
        int v0 = xrb.v0(xrb.G6, trbVar);
        if (!this.F || v0 != this.y) {
            this.F = true;
            this.y = v0;
            this.w.setColorFilter(new PorterDuffColorFilter(this.y, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}
