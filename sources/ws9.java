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
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ws9 extends to9 implements rle, xje, dp9 {
    public static final /* synthetic */ int Q = 0;
    public final ImageReceiver H;
    public final Drawable I;
    public final View J;
    public us9 K;
    public int L;
    public String M;
    public Drawable N;
    public int O;
    public final cp9 P;
    public final int n;
    public final ule r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;

    public ws9(int i, ule uleVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new Paint(1);
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.n = i;
        this.r = uleVar;
        setWillNotDraw(false);
        textPaint.setTextSize(nm.M(15.0f));
        textPaint.setTextAlign(Paint.Align.CENTER);
        this.H = new ImageReceiver(this);
        this.I = getContext().getResources().getDrawable(R.drawable.msg_map).mutate();
        f(nm.M(16.0f), nm.M(6.0f), nm.M(16.0f), nm.M(4.0f));
        View view = new View(context);
        this.J = view;
        view.setOnClickListener(new xs8(this, (byte) 16));
        addView(view, euh.e(-1, -2, 51));
        cp9 cp9Var = new cp9(context, uleVar, new xa8(this, (byte) 16));
        this.P = cp9Var;
        addView(cp9Var.a, euh.e(-2, -2, 51));
        updateColors();
    }

    private TL_iv.pageBlockMap getMap() {
        nm0 nm0Var = this.a;
        if (nm0Var == null) {
            return null;
        }
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockMap) {
            return (TL_iv.pageBlockMap) pageBlock;
        }
        return null;
    }

    @Override // dp9
    public final boolean a(int i, int i2) {
        return this.P.f(i, i2);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.af));
        hashSet.add(Integer.valueOf(yle.re));
        hashSet.add(Integer.valueOf(yle.fg));
        hashSet.add(Integer.valueOf(yle.A6));
    }

    @Override // dp9
    public final void b() {
        this.P.i();
    }

    @Override // to9
    public final int d() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.P.c(canvas);
    }

    public final void g(nm0 nm0Var, us9 us9Var) {
        this.a = nm0Var;
        this.K = us9Var;
        c(nm0Var);
        this.M = null;
        this.P.b();
        i();
        requestLayout();
        invalidate();
    }

    @Override // dp9
    public wp9 getCaptionEditText() {
        return this.P.a;
    }

    @Override // dp9
    public nm0 getRow() {
        return this.a;
    }

    @Override // xje
    public final void h(ArrayList arrayList) {
        this.P.e(arrayList);
    }

    public final void i() {
        TL_iv.pageBlockMap map = getMap();
        ImageReceiver imageReceiver = this.H;
        if (map == null || !(map.geo instanceof l3c)) {
            imageReceiver.e0(null);
            this.M = null;
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int i = this.O;
        if (measuredWidth <= 0 || i <= 0) {
            return;
        }
        float f = nm.p;
        int i2 = (int) (measuredWidth / f);
        int i3 = (int) (i / f);
        String str = map.geo.lat + "_" + map.geo._long + "_" + i2 + "x" + i3;
        if (str.equals(this.M)) {
            return;
        }
        this.M = str;
        int i4 = mk7.w1(this.n).k3;
        this.L = i4;
        if (i4 == 2) {
            imageReceiver.b0(au5.p(wyf.b(map.geo, i2, i3, 15, Math.min(2, (int) Math.ceil(nm.p)))), null, null, null, null, 0);
            return;
        }
        k3c k3cVar = map.geo;
        imageReceiver.c0(nm.f0(this.n, k3cVar.lat, k3cVar._long, i2, i3, true, 15, -1), null, null, null, 0L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.H.H();
        this.M = null;
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.H.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        yje textSelectionHelper;
        if (getMap() != null) {
            ImageReceiver imageReceiver = this.H;
            canvas2 = canvas;
            canvas2.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), this.s);
            int q = (int) imageReceiver.q();
            int r = (int) imageReceiver.r();
            Drawable drawable = this.I;
            if (drawable != null) {
                int z = oq1.z(2, q, drawable);
                int y = oq1.y(2, r, drawable);
                drawable.setBounds(z, y, drawable.getIntrinsicWidth() + z, drawable.getIntrinsicHeight() + y);
                drawable.draw(canvas2);
            }
            TL_iv.pageBlockMap map = getMap();
            if (map != null && (map.geo instanceof l3c)) {
                imageReceiver.g(canvas2);
                if (this.L == 2 && imageReceiver.D()) {
                    Drawable drawable2 = this.N;
                    if (drawable2 == null) {
                        drawable2 = getContext().getResources().getDrawable(R.drawable.map_pin).mutate();
                        this.N = drawable2;
                    }
                    int intrinsicWidth = (int) (drawable2.getIntrinsicWidth() * 0.8f);
                    int intrinsicHeight = (int) (this.N.getIntrinsicHeight() * 0.8f);
                    int q2 = (int) (imageReceiver.q() - (intrinsicWidth / 2.0f));
                    int r2 = (int) (imageReceiver.r() - intrinsicHeight);
                    this.N.setAlpha((int) (imageReceiver.l1 * 255.0f));
                    this.N.setBounds(q2, r2, intrinsicWidth + q2, intrinsicHeight + r2);
                    this.N.draw(canvas2);
                }
            }
        } else {
            canvas2 = canvas;
        }
        us9 us9Var = this.K;
        if (us9Var == null || (textSelectionHelper = ((bs9) us9Var).a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
            return;
        }
        ((RecyclerView) getParent()).getClass();
        int U = RecyclerView.U(this);
        if (U < 0 || U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
            return;
        }
        canvas2.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop() + this.O, this.x);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i5 = i3 - i;
        int max = Math.max(0, (i5 - paddingLeft) - paddingRight);
        this.H.g0(paddingLeft, getPaddingTop(), max, this.O);
        this.J.layout(paddingLeft, getPaddingTop(), max + paddingLeft, getPaddingTop() + this.O);
        this.P.g(paddingLeft, paddingRight, i5, getPaddingTop() + this.O);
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
            this.O = (nm.M(200.0f) - getPaddingTop()) - getPaddingBottom();
        } else {
            this.O = Math.max(Math.min((int) (((max - nm.M(32.0f)) * map.h) / map.w), nm.M(420.0f)), nm.M(120.0f));
        }
        int h = this.P.h(paddingLeft, paddingRight, size);
        this.J.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.O, TLObject.FLAG_30));
        setMeasuredDimension(size, getPaddingBottom() + getPaddingTop() + this.O + h);
    }

    @Override // rle
    public final void updateColors() {
        int i = yle.af;
        ule uleVar = this.r;
        this.s.setColor(yle.u0(i, uleVar));
        this.w.setColor(yle.u0(yle.re, uleVar));
        this.x.setColor(yle.u0(yle.fg, uleVar));
        int i2 = yle.A6;
        this.y.setColor(yle.q1(0.5f, yle.u0(i2, uleVar)));
        this.I.setColorFilter(new PorterDuffColorFilter(yle.q1(0.5f, yle.u0(i2, uleVar)), PorterDuff.Mode.SRC_IN));
        cp9 cp9Var = this.P;
        if (cp9Var != null) {
            cp9Var.a();
        }
    }
}
