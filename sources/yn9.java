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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class yn9 extends tj9 implements vsb, drb, dk9 {
    public static final /* synthetic */ int N = 0;
    public final ImageReceiver E;
    public final Drawable F;
    public final View G;
    public wn9 H;
    public int I;
    public String J;
    public Drawable K;
    public int L;
    public final ck9 M;
    public final int n;
    public final ysb r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;

    public yn9(int i, ysb ysbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.n = i;
        this.r = ysbVar;
        setWillNotDraw(false);
        textPaint.setTextSize(gl.M(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.E = new ImageReceiver(this);
        this.F = getContext().getResources().getDrawable(R.drawable.msg_map).mutate();
        f(gl.M(16.0f), gl.M(6.0f), gl.M(16.0f), gl.M(4.0f));
        View view = new View(context);
        this.G = view;
        view.setOnClickListener(new gs8(this, (byte) 10));
        addView(view, uxe.e(-1, -2, 51));
        ck9 ck9Var = new ck9(context, ysbVar, new ic9(this, (byte) 4));
        this.M = ck9Var;
        addView(ck9Var.a, uxe.e(-2, -2, 51));
        updateColors();
    }

    private TL_iv.pageBlockMap getMap() {
        xk0 xk0Var = this.a;
        if (xk0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = xk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            return (TL_iv.pageBlockMap) pageBlock;
        }
        return null;
    }

    @Override // dk9
    public final boolean a(int i, int i2) {
        return this.M.f(i, i2);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.gf));
        hashSet.add(Integer.valueOf(ctb.xe));
        hashSet.add(Integer.valueOf(ctb.lg));
        hashSet.add(Integer.valueOf(ctb.G6));
    }

    @Override // dk9
    public final void b() {
        this.M.i();
    }

    @Override // tj9
    public final int d() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.M.c(canvas);
    }

    public final void g(xk0 xk0Var, wn9 wn9Var) {
        this.a = xk0Var;
        this.H = wn9Var;
        c(xk0Var);
        this.J = null;
        this.M.b();
        i();
        requestLayout();
        invalidate();
    }

    @Override // dk9
    public wk9 getCaptionEditText() {
        return this.M.a;
    }

    @Override // dk9
    public xk0 getRow() {
        return this.a;
    }

    public final void i() {
        TL_iv.pageBlockMap map = getMap();
        ImageReceiver imageReceiver = this.E;
        if (map == null || !(map.geo instanceof TLRPC.TL_geoPoint)) {
            imageReceiver.g0(null);
            this.J = null;
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int i = this.L;
        if (measuredWidth <= 0 || i <= 0) {
            return;
        }
        float f = gl.p;
        int i2 = (int) (measuredWidth / f);
        int i3 = (int) (i / f);
        String str = map.geo.lat + "_" + map.geo._long + "_" + i2 + "x" + i3;
        if (str.equals(this.J)) {
            return;
        }
        this.J = str;
        int i4 = fg7.s1(this.n).f3;
        this.I = i4;
        if (i4 == 2) {
            imageReceiver.d0(jq5.p(b3d.b(map.geo, i2, i3, 15, Math.min(2, (int) Math.ceil(gl.p)))), null, null, null, null, 0);
            return;
        }
        TLRPC.GeoPoint geoPoint = map.geo;
        imageReceiver.e0(gl.f0(this.n, geoPoint.lat, geoPoint._long, i2, i3, true, 15, -1), null, null, null, 0L);
    }

    @Override // drb
    public final void k(ArrayList arrayList) {
        this.M.e(arrayList);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.E.I();
        this.J = null;
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.E.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        erb textSelectionHelper;
        if (getMap() != null) {
            ImageReceiver imageReceiver = this.E;
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), imageReceiver.x(), this.s);
            int r = (int) imageReceiver.r();
            int s = (int) imageReceiver.s();
            Drawable drawable = this.F;
            if (drawable != null) {
                int A = pp1.A(2, r, drawable);
                int y = pp1.y(2, s, drawable);
                drawable.setBounds(A, y, drawable.getIntrinsicWidth() + A, drawable.getIntrinsicHeight() + y);
                drawable.draw(canvas2);
            }
            TL_iv.pageBlockMap map = getMap();
            if (map != null && (map.geo instanceof TLRPC.TL_geoPoint)) {
                imageReceiver.h(canvas2, null);
                if (this.I == 2 && imageReceiver.E()) {
                    Drawable drawable2 = this.K;
                    if (drawable2 == null) {
                        drawable2 = getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                        this.K = drawable2;
                    }
                    int intrinsicWidth = (int) (drawable2.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.K.getIntrinsicHeight() * 0.8f);
                    int r2 = (int) (imageReceiver.r() - (intrinsicWidth / 2.0f));
                    int s2 = (int) (imageReceiver.s() - intrinsicHeight);
                    this.K.setAlpha((int) (imageReceiver.i1 * 255.0f));
                    this.K.setBounds(r2, s2, intrinsicWidth + r2, intrinsicHeight + s2);
                    this.K.draw(canvas2);
                }
            }
        } else {
            canvas2 = canvas;
        }
        wn9 wn9Var = this.H;
        if (wn9Var == null || (textSelectionHelper = ((dn9) wn9Var).a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
            return;
        }
        ((RecyclerView) getParent()).getClass();
        int S = RecyclerView.S(this);
        if (S < 0 || S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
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
        this.E.i0(paddingLeft, getPaddingTop(), max, this.L);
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
            this.L = (gl.M(200.0f) - getPaddingTop()) - getPaddingBottom();
        } else {
            this.L = Math.max(Math.min((int) (((max - gl.M(32.0f)) * map.h) / map.w), gl.M(420.0f)), gl.M(120.0f));
        }
        int h = this.M.h(paddingLeft, paddingRight, size);
        this.G.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.L, TLObject.FLAG_30));
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + this.L + h);
    }

    @Override // vsb
    public final void updateColors() {
        int i = ctb.gf;
        ysb ysbVar = this.r;
        this.s.setColor(ctb.v0(i, ysbVar));
        this.w.setColor(ctb.v0(ctb.xe, ysbVar));
        this.x.setColor(ctb.v0(ctb.lg, ysbVar));
        int i2 = ctb.G6;
        this.y.setColor(ctb.p1(0.5f, ctb.v0(i2, ysbVar)));
        this.F.setColorFilter(new PorterDuffColorFilter(ctb.p1(0.5f, ctb.v0(i2, ysbVar)), PorterDuff.Mode.SRC_IN));
        ck9 ck9Var = this.M;
        if (ck9Var != null) {
            ck9Var.a();
        }
    }
}
