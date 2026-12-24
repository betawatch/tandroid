// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class yt9 extends sp9 implements h0c, pyb, cq9 {
    public static final /* synthetic */ int N = 0;
    public final ImageReceiver E;
    public final Drawable F;
    public final View G;
    public wt9 H;
    public int I;
    public String J;
    public Drawable K;
    public int L;
    public final bq9 M;
    public final int n;
    public final k0c r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;

    public yt9(int i, k0c k0cVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.n = i;
        this.r = k0cVar;
        setWillNotDraw(false);
        textPaint.setTextSize(bm.M(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.E = new ImageReceiver(this);
        this.F = getContext().getResources().getDrawable(R.drawable.msg_map).mutate();
        f(bm.M(16.0f), bm.M(6.0f), bm.M(16.0f), bm.M(4.0f));
        View view = new View(context);
        this.G = view;
        view.setOnClickListener(new aw8(this, (byte) 14));
        addView(view, n6f.e(-1, -2, 51));
        bq9 bq9Var = new bq9(context, k0cVar, new hm8(this, (byte) 11));
        this.M = bq9Var;
        addView(bq9Var.a, n6f.e(-2, -2, 51));
        updateColors();
    }

    private TL_iv.pageBlockMap getMap() {
        vl0 vl0Var = this.a;
        if (vl0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = vl0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            return (TL_iv.pageBlockMap) pageBlock;
        }
        return null;
    }

    @Override // cq9
    public final boolean a(int i, int i2) {
        return this.M.f(i, i2);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.af));
        hashSet.add(Integer.valueOf(p0c.re));
        hashSet.add(Integer.valueOf(p0c.fg));
        hashSet.add(Integer.valueOf(p0c.A6));
    }

    @Override // cq9
    public final void b() {
        this.M.i();
    }

    @Override // sp9
    public final int d() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.M.c(canvas);
    }

    public final void g(vl0 vl0Var, wt9 wt9Var) {
        this.a = vl0Var;
        this.H = wt9Var;
        c(vl0Var);
        this.J = null;
        this.M.b();
        i();
        requestLayout();
        invalidate();
    }

    @Override // cq9
    public wq9 getCaptionEditText() {
        return this.M.a;
    }

    @Override // cq9
    public vl0 getRow() {
        return this.a;
    }

    public final void i() {
        TL_iv.pageBlockMap map = getMap();
        ImageReceiver imageReceiver = this.E;
        if (map == null || !(map.geo instanceof TLRPC.TL_geoPoint)) {
            imageReceiver.e0(null);
            this.J = null;
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int i = this.L;
        if (measuredWidth <= 0 || i <= 0) {
            return;
        }
        float f = bm.p;
        int i2 = (int) (measuredWidth / f);
        int i3 = (int) (i / f);
        String str = map.geo.lat + "_" + map.geo._long + "_" + i2 + "x" + i3;
        if (str.equals(this.J)) {
            return;
        }
        this.J = str;
        int i4 = pk7.u1(this.n).h3;
        this.I = i4;
        if (i4 == 2) {
            imageReceiver.b0(gu5.p(vbd.b(map.geo, i2, i3, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, null, 0);
            return;
        }
        TLRPC.GeoPoint geoPoint = map.geo;
        imageReceiver.c0(bm.f0(this.n, geoPoint.lat, geoPoint._long, i2, i3, true, 15, -1), null, null, null, 0L);
    }

    @Override // pyb
    public final void j(ArrayList arrayList) {
        this.M.e(arrayList);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E.H();
        this.J = null;
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        qyb textSelectionHelper;
        if (getMap() != null) {
            ImageReceiver imageReceiver = this.E;
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.v(), imageReceiver.w(), this.s);
            int q = (int) imageReceiver.q();
            int r = (int) imageReceiver.r();
            Drawable drawable = this.F;
            if (drawable != null) {
                int A = xr1.A(2, q, drawable);
                int z = xr1.z(2, r, drawable);
                drawable.setBounds(A, z, drawable.getIntrinsicWidth() + A, drawable.getIntrinsicHeight() + z);
                drawable.draw(canvas2);
            }
            TL_iv.pageBlockMap map = getMap();
            if (map != null && (map.geo instanceof TLRPC.TL_geoPoint)) {
                imageReceiver.g(canvas2);
                if (this.I == 2 && imageReceiver.D()) {
                    Drawable drawable2 = this.K;
                    if (drawable2 == null) {
                        drawable2 = getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                        this.K = drawable2;
                    }
                    int intrinsicWidth = (int) (drawable2.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.K.getIntrinsicHeight() * 0.8f);
                    int q2 = (int) (imageReceiver.q() - (intrinsicWidth / 2.0f));
                    int r2 = (int) (imageReceiver.r() - intrinsicHeight);
                    this.K.setAlpha((int) (imageReceiver.i1 * 255.0f));
                    this.K.setBounds(q2, r2, intrinsicWidth + q2, intrinsicHeight + r2);
                    this.K.draw(canvas2);
                }
            }
        } else {
            canvas2 = canvas;
        }
        wt9 wt9Var = this.H;
        if (wt9Var == null || (textSelectionHelper = ((dt9) wt9Var).a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
            return;
        }
        ((RecyclerView) getParent()).getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
            return;
        }
        canvas2.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop() + this.L, this.x);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i5 = i3 - i;
        int max = Math.max(0, (i5 - paddingLeft) - paddingRight);
        this.E.g0(paddingLeft, getPaddingTop(), max, this.L);
        this.G.layout(paddingLeft, getPaddingTop(), max + paddingLeft, getPaddingTop() + this.L);
        this.M.g(paddingLeft, paddingRight, i5, getPaddingTop() + this.L);
        i();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int max = Math.max(0, (size - paddingLeft) - paddingRight);
        TL_iv.pageBlockMap map = getMap();
        if (map == null || map.w <= 0 || map.h <= 0) {
            this.L = (bm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
        } else {
            this.L = Math.max(Math.min((int) (((max - bm.M(32.0f)) * map.h) / map.w), bm.M(420.0f)), bm.M(120.0f));
        }
        int h = this.M.h(paddingLeft, paddingRight, size);
        this.G.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.L, TLObject.FLAG_30));
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + this.L + h);
    }

    @Override // h0c
    public final void updateColors() {
        int i = p0c.af;
        k0c k0cVar = this.r;
        this.s.setColor(p0c.u0(i, k0cVar));
        this.w.setColor(p0c.u0(p0c.re, k0cVar));
        this.x.setColor(p0c.u0(p0c.fg, k0cVar));
        int i2 = p0c.A6;
        this.y.setColor(p0c.p1(0.5f, p0c.u0(i2, k0cVar)));
        this.F.setColorFilter(new PorterDuffColorFilter(p0c.p1(0.5f, p0c.u0(i2, k0cVar)), PorterDuff.Mode.SRC_IN));
        bq9 bq9Var = this.M;
        if (bq9Var != null) {
            bq9Var.a();
        }
    }
}
