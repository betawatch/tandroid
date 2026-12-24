// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class y0a extends mw9 implements e8c, l6c, ww9 {
    public static Paint q0;
    public final ArrayList H;
    public final ArrayList I;
    public final ArrayList J;
    public final ArrayList K;
    public final boolean L;
    public final lb5 M;
    public final o7g N;
    public final ArrayList O;
    public final HashMap P;
    public x8b Q;
    public uz9 R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public final io b0;
    public int c0;
    public int d0;
    public float e0;
    public boolean f0;
    public float g0;
    public float h0;
    public int i0;
    public int j0;
    public int k0;
    public VelocityTracker l0;
    public ValueAnimator m0;
    public final h8c n;
    public final ArrayList n0;
    public int o0;
    private final Path p0;
    public final Paint r;
    public final Paint s;
    public final vw9 w;
    public final ImageView x;
    public final ImageView y;

    public y0a(Context context, h8c h8cVar) {
        super(context);
        byte b = 1;
        this.r = new Paint(1);
        this.s = new Paint(1);
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        boolean z = i >= 31 && yxa.f();
        this.L = z;
        this.O = new ArrayList();
        this.P = new HashMap();
        this.a0 = -1;
        this.b0 = new io(this, 0L, 320L, m93.h);
        this.n0 = new ArrayList();
        this.o0 = n9c.b;
        this.p0 = new Path();
        this.n = h8cVar;
        setWillNotDraw(false);
        f(0, cn.M(6.0f), 0, cn.M(4.0f));
        vw9 vw9Var = new vw9(context, h8cVar, new eg9(this, (byte) 7));
        this.w = vw9Var;
        addView(vw9Var.a, mgf.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        if (z && i >= 31) {
            lb5 lb5Var = new lb5(new hb5());
            this.M = lb5Var;
            lb5Var.m(cn.M(24.0f));
            this.N = new o7g((byte) 25);
        }
        ImageView h = h();
        this.x = h;
        h.setImageResource(R.drawable.iv_media_add);
        addView(h, mgf.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        h.setOnClickListener(new v0a(this, b));
        ImageView h2 = h();
        this.y = h2;
        h2.setVisibility(8);
        addView(h2, mgf.d(32, 32.0f, 53, 12.0f, 12.0f, 66.0f, 12.0f));
        h2.setOnClickListener(new v0a(this, (byte) 2));
        updateColors();
    }

    private x8b getSpoilerEffect() {
        x8b x8bVar = null;
        if (this.S) {
            x8b x8bVar2 = this.Q;
            if (x8bVar2 == null || !x8bVar2.i) {
                x8bVar = x8bVar2;
            } else {
                this.Q = null;
            }
            if (x8bVar == null) {
                x8b e = x8b.e(this);
                this.Q = e;
                return e;
            }
        }
        return x8bVar;
    }

    private void settle(float f) {
        int i;
        int size = this.H.size();
        if (f >= 0.0f || this.d0 >= size - 1) {
            i = -1;
            if (f <= 0.0f || this.d0 <= 0) {
                float f2 = this.e0;
                if (f2 <= 0.5f || this.d0 >= size - 1) {
                    if (f2 >= -0.5f || this.d0 <= 0) {
                        i = 0;
                    }
                }
            }
            int i2 = i + this.d0;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e0, i2 - r7);
            this.m0 = ofFloat;
            ofFloat.setDuration(220L);
            this.m0.setInterpolator(m93.h);
            this.m0.addUpdateListener(new f99(this, (byte) 15));
            this.m0.addListener(new fp(this, i2, (byte) 9));
            this.m0.start();
        }
        i = 1;
        int i22 = i + this.d0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.e0, i22 - r7);
        this.m0 = ofFloat2;
        ofFloat2.setDuration(220L);
        this.m0.setInterpolator(m93.h);
        this.m0.addUpdateListener(new f99(this, (byte) 15));
        this.m0.addListener(new fp(this, i22, (byte) 9));
        this.m0.start();
    }

    @Override // ww9
    public final boolean a(int i, int i2) {
        return this.w.f(i, i2);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.re));
        hashSet.add(Integer.valueOf(l8c.fg));
    }

    @Override // ww9
    public final void b() {
        this.w.i();
    }

    @Override // mw9
    public final int d() {
        return cn.M(16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.n0;
        h8c h8cVar = this.n;
        int i = this.o0;
        int i2 = n9c.b;
        if (i != i2) {
            this.o0 = i2;
            try {
                int u0 = l8c.u0(l8c.X5, h8cVar);
                if (getBackground() instanceof iy9) {
                    ((iy9) getBackground()).a(u0);
                }
                int s = l8c.s(u0, l8c.u0(l8c.c6, h8cVar));
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    Drawable drawable = (Drawable) arrayList.get(i3);
                    if (drawable instanceof RippleDrawable) {
                        RippleDrawable rippleDrawable = (RippleDrawable) drawable;
                        if (rippleDrawable.getNumberOfLayers() > 0 && rippleDrawable.getId(0) != 16908334 && (rippleDrawable.getDrawable(0) instanceof ShapeDrawable)) {
                            ShapeDrawable shapeDrawable = (ShapeDrawable) rippleDrawable.getDrawable(0);
                            if (shapeDrawable.getPaint().getColor() != u0) {
                                shapeDrawable.getPaint().setColor(u0);
                                rippleDrawable.setColor(ColorStateList.valueOf(s));
                                rippleDrawable.invalidateSelf();
                            }
                        }
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        super.dispatchDraw(canvas);
        this.w.c(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.I.contains(view)) {
            nn0 nn0Var = this.a;
            if ((nn0Var == null ? 0 : nn0Var.k.size()) > 0) {
                canvas.save();
                this.p0.rewind();
                this.p0.addRoundRect(getPaddingLeft(), getPaddingTop(), Math.max(0, (getWidth() - getPaddingLeft()) - getPaddingRight()) + getPaddingLeft(), getPaddingTop() + this.T, cn.M(8.0f), cn.M(8.0f), Path.Direction.CW);
                canvas.clipPath(this.p0);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        this.w.e(arrayList);
    }

    @Override // ww9
    public px9 getCaptionEditText() {
        return this.w.a;
    }

    @Override // ww9
    public nn0 getRow() {
        return this.a;
    }

    public final ImageView h() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (!this.L || Build.VERSION.SDK_INT < 31) {
            int i = l8c.A6;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            h8c h8cVar = this.n;
            n9c.s(imageView, i, h8cVar, mode);
            int i2 = l8c.X5;
            l4a X = l8c.X(l8c.u0(i2, h8cVar), l8c.s(l8c.u0(i2, h8cVar), l8c.u0(l8c.c6, h8cVar)), 20, 20);
            this.n0.add(X);
            imageView.setBackground(new ky9(X));
        } else {
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            lb5 lb5Var = this.M;
            io0 io0Var = new io0(lb5Var, lb5Var, lb5Var);
            io0Var.q(this.N);
            io0Var.s(cn.M(16.0f));
            this.P.put(imageView, io0Var);
        }
        anf.a(imageView);
        this.O.add(imageView);
        return imageView;
    }

    public final void j(Canvas canvas, ImageView imageView) {
        io0 io0Var;
        if (imageView.getVisibility() != 0 || (io0Var = (io0) this.P.get(imageView)) == null) {
            return;
        }
        io0Var.setBounds(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
        io0Var.setAlpha((int) (imageView.getAlpha() * 255.0f));
        go0 go0Var = io0Var.k0;
        if (go0Var != null) {
            go0Var.h = true;
        }
        io0Var.draw(canvas);
    }

    public final void k(Canvas canvas) {
        char c;
        int i;
        int i2;
        y0a y0aVar = this;
        Canvas canvas2 = canvas;
        int paddingTop = y0aVar.getPaddingTop();
        int paddingLeft = y0aVar.getPaddingLeft();
        int i3 = 0;
        int max = Math.max(0, (y0aVar.getWidth() - paddingLeft) - y0aVar.getPaddingRight());
        canvas2.save();
        canvas2.translate(paddingLeft, 0.0f);
        nn0 nn0Var = y0aVar.a;
        if ((nn0Var == null ? 0 : nn0Var.k.size()) > 0) {
            y0aVar.p0.rewind();
            y0aVar.p0.addRoundRect(0.0f, paddingTop, max, y0aVar.T + paddingTop, cn.M(8.0f), cn.M(8.0f), Path.Direction.CW);
            canvas2.clipPath(y0aVar.p0);
        } else {
            canvas2.clipRect(0, paddingTop, max, y0aVar.T + paddingTop);
        }
        boolean m = y0aVar.m();
        char c2 = 2;
        int i4 = 1;
        ArrayList arrayList = y0aVar.H;
        boolean z = m && arrayList.size() >= 2;
        nn0 nn0Var2 = y0aVar.a;
        int M = (nn0Var2 == null ? 0 : nn0Var2.k.size()) > 0 ? cn.M(8.0f) : 0;
        Paint paint = y0aVar.r;
        if (z && (((i2 = y0aVar.d0) == 0 && y0aVar.e0 < 0.0f) || (i2 == arrayList.size() - 1 && y0aVar.e0 > 0.0f))) {
            canvas2.drawRect(0.0f, paddingTop, max, y0aVar.T + paddingTop, paint);
        }
        int size = arrayList.size();
        ArrayList arrayList2 = y0aVar.K;
        if (size == 1 && arrayList2.size() == 1) {
            RectF rectF = (RectF) arrayList2.get(0);
            if (rectF.left > 0.5f || rectF.right < max - 0.5f) {
                RectF rectF2 = cn.P;
                rectF2.set(0.0f, paddingTop, max, paddingTop + y0aVar.T);
                b1a b1aVar = (b1a) arrayList.get(0);
                ImageReceiver imageReceiver = b1aVar.b;
                if (b1aVar.b()) {
                    imageReceiver.j0(rectF2);
                    imageReceiver.setAlpha(b1aVar.a.l1);
                    imageReceiver.g(canvas2);
                }
            }
        }
        int i5 = 0;
        while (i5 < arrayList.size() && i5 < arrayList2.size()) {
            b1a b1aVar2 = (b1a) arrayList.get(i5);
            RectF rectF3 = (RectF) arrayList2.get(i5);
            if (z) {
                int i6 = i5 == 0 ? M : i3;
                int i7 = i5 == arrayList.size() - i4 ? M : i3;
                int i8 = i5 == arrayList.size() - i4 ? M : i3;
                int i9 = i5 == 0 ? M : i3;
                c = c2;
                b1aVar2.a.q0(i6, i7, i8, i9);
                b1aVar2.b.q0(i6, i7, i8, i9);
            } else {
                c = c2;
                b1aVar2.a.q0(i3, i3, i3, i3);
                b1aVar2.b.q0(i3, i3, i3, i3);
            }
            boolean c3 = b1aVar2.c();
            ImageReceiver imageReceiver2 = b1aVar2.a;
            if (!c3) {
                canvas2.drawRect(rectF3, paint);
            }
            imageReceiver2.h0(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.width()), Math.round(rectF3.height()));
            if (b1aVar2.c()) {
                imageReceiver2.g(canvas2);
            }
            RadialProgress2 radialProgress2 = b1aVar2.d;
            ae7 ae7Var = b1aVar2.e;
            if (ae7Var == null || !ae7Var.a()) {
                i = i4;
            } else {
                int M2 = cn.M(48.0f);
                int round = Math.round(rectF3.centerX());
                int round2 = Math.round(rectF3.centerY());
                int i10 = M2 / 2;
                radialProgress2.o(round - i10, round2 - i10, round + i10, round2 + i10);
                i = 1;
                radialProgress2.n(true, b1aVar2.e.f);
                radialProgress2.draw(canvas2);
            }
            ae7 ae7Var2 = b1aVar2.e;
            if (ae7Var2 != null && ae7Var2.n && b1aVar2.c()) {
                x8b spoilerEffect = y0aVar.getSpoilerEffect();
                ImageReceiver imageReceiver3 = b1aVar2.b;
                canvas2.save();
                canvas2.clipRect(rectF3);
                if (b1aVar2.b()) {
                    imageReceiver3.j0(rectF3);
                    imageReceiver3.setAlpha(imageReceiver2.l1);
                    imageReceiver3.g(canvas2);
                }
                if (spoilerEffect != null) {
                    canvas2.translate(rectF3.left, rectF3.top);
                    spoilerEffect.c(canvas2, y0aVar, Math.round(rectF3.width()), Math.round(rectF3.height()), imageReceiver2.l1, false);
                }
                canvas.restore();
            }
            i5++;
            y0aVar = this;
            canvas2 = canvas;
            i4 = i;
            c2 = c;
            i3 = 0;
        }
        canvas.restore();
    }

    public final void l(int i) {
        if (this.R == null || this.a == null) {
            return;
        }
        List o = o();
        if (o.isEmpty() || (o.size() == 1 && ((ae7) o.get(0)).a == 0)) {
            uz9 uz9Var = this.R;
            nn0 nn0Var = this.a;
            b0a b0aVar = uz9Var.a;
            b0aVar.m4 = nn0Var;
            b0aVar.s3.k(0);
            return;
        }
        if (i < 0 || i >= o.size() || !((ae7) o.get(i)).a()) {
            return;
        }
        uz9 uz9Var2 = this.R;
        uz9Var2.a.v2(this.a, (ae7) o.get(i));
    }

    public final boolean m() {
        nn0 nn0Var = this.a;
        return nn0Var != null && (nn0Var.b instanceof TL_iv.pageBlockSlideshow);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List o() {
        boolean z;
        nn0 nn0Var = this.a;
        if (nn0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow)) {
                z = true;
                if (z) {
                    ae7 ae7Var = nn0Var.g;
                    return ae7Var != null ? Collections.singletonList(ae7Var) : Collections.EMPTY_LIST;
                }
                ArrayList arrayList = nn0Var.h;
                return arrayList != null ? arrayList : Collections.EMPTY_LIST;
            }
        }
        z = false;
        if (z) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                return;
            }
            b1a b1aVar = (b1a) arrayList.get(i);
            b1aVar.a.H();
            b1aVar.b.H();
            b1aVar.a();
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.S = false;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        VelocityTracker velocityTracker = this.l0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l0 = null;
        }
        this.f0 = false;
        while (true) {
            ArrayList arrayList = this.H;
            if (i >= arrayList.size()) {
                break;
            }
            b1a b1aVar = (b1a) arrayList.get(i);
            b1aVar.a.J();
            b1aVar.b.J();
            b1aVar.c = null;
            i++;
        }
        x8b x8bVar = this.Q;
        if (x8bVar != null) {
            x8bVar.b(this);
            this.Q = null;
        }
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.m0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        lb5 lb5Var;
        ImageView imageView;
        ImageView imageView2;
        m6c textSelectionHelper;
        float f;
        float f2;
        float i;
        int paddingTop = getPaddingTop();
        k(canvas);
        io ioVar = this.b0;
        float f3 = ioVar.c;
        ArrayList arrayList = this.H;
        if (arrayList.size() >= 2 && f3 > 0.001f) {
            if (q0 == null) {
                Paint paint = new Paint(1);
                q0 = paint;
                paint.setColor(-1);
                q0.setShadowLayer(cn.O(3.0f), 0.0f, cn.O(1.0f), TLObject.FLAG_31);
            }
            int size = arrayList.size();
            float M = cn.M(5.0f) + ((getPaddingTop() + this.T) - cn.M(23.0f));
            int M2 = cn.M(4.0f) + dg9.y(6.0f, size - 1, cn.M(7.0f) * size);
            int paddingLeft = getPaddingLeft();
            int max = Math.max(0, (getWidth() - paddingLeft) - getPaddingRight());
            float f4 = this.d0 + this.e0;
            if (M2 < max) {
                i = ((max - M2) / 2.0f) + paddingLeft;
                f = 23.0f;
                f2 = 4.0f;
            } else {
                float M3 = cn.M(4.0f) + paddingLeft;
                int M4 = cn.M(13.0f);
                f = 23.0f;
                f2 = 4.0f;
                i = M3 - (Utilities.i(f4 - (((max - cn.M(8.0f)) / 2) / M4), Math.max(0, (size - (r12 << 1)) - 1), 0.0f) * M4);
            }
            canvas.save();
            canvas.clipRect(paddingLeft, (getPaddingTop() + this.T) - cn.M(f), max + paddingLeft, getPaddingTop() + this.T);
            for (int i2 = 0; i2 < size; i2++) {
                float max2 = Math.max(0.0f, 1.0f - Math.abs(i2 - f4));
                q0.setAlpha((int) xyb.A(max2, 95.0f, 160.0f, f3));
                canvas.drawCircle(cn.M(f2) + i + (cn.M(13.0f) * i2), M, (cn.M(1.0f) * max2) + cn.M(2.0f), q0);
            }
            canvas.restore();
        }
        uz9 uz9Var = this.R;
        if (uz9Var != null && (textSelectionHelper = uz9Var.a.getTextSelectionHelper()) != null && textSelectionHelper.w() && (getParent() instanceof RecyclerView)) {
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U > textSelectionHelper.p0 && U <= textSelectionHelper.s0) {
                canvas.drawRect(getPaddingLeft(), paddingTop, getWidth() - getPaddingRight(), paddingTop + this.T, this.s);
            }
        }
        if (this.L && (lb5Var = this.M) != null && Build.VERSION.SDK_INT >= 31) {
            int width = getWidth();
            int height = getHeight();
            if (width > 0 && height > 0) {
                if (canvas.isHardwareAccelerated() && !lb5Var.r) {
                    try {
                        k(lb5Var.j(width, height));
                    } finally {
                        lb5Var.k();
                    }
                }
                int i3 = 0;
                while (true) {
                    ArrayList arrayList2 = this.O;
                    int size2 = arrayList2.size();
                    imageView = this.y;
                    imageView2 = this.x;
                    if (i3 >= size2) {
                        break;
                    }
                    ImageView imageView3 = (ImageView) arrayList2.get(i3);
                    if (imageView3 != imageView2 && imageView3 != imageView) {
                        j(canvas, imageView3);
                    }
                    i3++;
                }
                j(canvas, imageView);
                j(canvas, imageView2);
            }
        }
        if (ioVar.i) {
            requestLayout();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i5 = i3 - i;
        int max = Math.max(0, (i5 - paddingLeft) - paddingRight);
        int i6 = i5 - paddingRight;
        int M = kmf.b(this.a) > 0 ? cn.M(16.0f) : 0;
        this.w.g(paddingLeft - M, paddingRight - M, i5, getPaddingTop() + this.T);
        int M2 = cn.M(6.0f);
        int i7 = i6 - M2;
        ImageView imageView = this.x;
        imageView.layout(i7 - imageView.getMeasuredWidth(), getPaddingTop() + M2, i7, imageView.getMeasuredHeight() + getPaddingTop() + M2);
        int i8 = i7 - M2;
        int measuredWidth = i8 - imageView.getMeasuredWidth();
        ImageView imageView2 = this.y;
        imageView2.layout(measuredWidth - imageView2.getMeasuredWidth(), getPaddingTop() + M2, i8 - imageView.getMeasuredWidth(), imageView.getMeasuredHeight() + getPaddingTop() + M2);
        List o = o();
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i9 >= arrayList.size()) {
                return;
            }
            ImageView imageView3 = (ImageView) arrayList.get(i9);
            if (i9 < o.size() && ((ae7) o.get(i9)).a != 0) {
                ArrayList arrayList2 = this.K;
                if (i9 < arrayList2.size()) {
                    RectF rectF = (RectF) arrayList2.get(i9);
                    if (rectF.right <= 0.0f || rectF.left >= max || rectF.bottom <= getPaddingTop() || rectF.top >= getPaddingTop() + this.T) {
                        imageView3.setVisibility(8);
                    } else {
                        int i10 = ((int) rectF.left) + M2 + paddingLeft;
                        int i11 = ((int) rectF.top) + M2;
                        imageView3.layout(i10, i11, imageView3.getMeasuredWidth() + i10, imageView3.getMeasuredHeight() + i11);
                        float f = 1.0f;
                        if (this.L) {
                            int left = (imageView2.getVisibility() == 0 ? imageView2.getLeft() : imageView.getLeft()) - cn.M(4.0f);
                            if (imageView3.getMeasuredWidth() + i10 > left) {
                                f = ds1.v(r9 - left, imageView3.getMeasuredWidth(), 1.0f, 0.0f);
                            }
                        }
                        imageView3.setAlpha(f);
                        imageView3.setVisibility(f > 0.01f ? 0 : 8);
                    }
                    i9++;
                }
            }
            imageView3.setVisibility(8);
            i9++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x03ec A[LOOP:1: B:24:0x03e4->B:26:0x03ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0408 A[EDGE_INSN: B:27:0x0408->B:28:0x0408 BREAK  A[LOOP:1: B:24:0x03e4->B:26:0x03ec], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x039a  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        xh7[] xh7VarArr;
        int round;
        int i10;
        xh7[] xh7VarArr2;
        int i11;
        float[] fArr;
        int i12;
        ae7 ae7Var;
        int i13;
        int i14;
        ae7 ae7Var2;
        int i15;
        int i16;
        int M;
        int i17;
        int i18;
        int size;
        int i19;
        ArrayList arrayList;
        int size2 = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int max = Math.max(0, (size2 - paddingLeft) - paddingRight);
        float f = m() ? 1.0f : 0.0f;
        io ioVar = this.b0;
        float f2 = ioVar.f(false, f);
        ArrayList arrayList2 = this.J;
        arrayList2.clear();
        int paddingTop = getPaddingTop();
        ArrayList arrayList3 = this.H;
        int size3 = arrayList3.size();
        int i20 = 1;
        if (size3 == 0) {
            i6 = (cn.M(200.0f) - getPaddingTop()) - getPaddingBottom();
            this.W = i6;
            this.U = i6;
            this.V = max;
            i4 = paddingLeft;
            i5 = paddingRight;
        } else {
            if (size3 != 1) {
                float[] fArr2 = new float[size3];
                int i21 = 0;
                while (i21 < size3) {
                    b1a b1aVar = (b1a) arrayList3.get(i21);
                    ae7 ae7Var3 = b1aVar.e;
                    if (ae7Var3 == null) {
                        i12 = i20;
                        ae7Var = ae7Var3;
                        i13 = 0;
                    } else {
                        boolean d = b1aVar.d();
                        i12 = i20;
                        ae7Var = b1aVar.e;
                        i13 = d ? ae7Var.k : ae7Var.j;
                    }
                    if (ae7Var == null) {
                        i14 = 0;
                    } else {
                        boolean d2 = b1aVar.d();
                        ae7 ae7Var4 = b1aVar.e;
                        i14 = d2 ? ae7Var4.j : ae7Var4.k;
                    }
                    fArr2[i21] = (i13 <= 0 || i14 <= 0) ? 1.0f : i13 / i14;
                    i21++;
                    i20 = i12;
                }
                i3 = i20;
                xh7[] e = t2a.e(fArr2);
                int i22 = 0;
                for (xh7 xh7Var : e) {
                    i22 = Math.max(i22, (int) xh7Var.d);
                }
                int i23 = i22 + 1;
                float[] fArr3 = new float[i23];
                int length = e.length;
                i4 = paddingLeft;
                int i24 = 0;
                while (i24 < length) {
                    int i25 = i24;
                    xh7 xh7Var2 = e[i25];
                    int i26 = paddingRight;
                    byte b = xh7Var2.c;
                    int i27 = i23;
                    if (b == xh7Var2.d) {
                        fArr3[b] = Math.max(fArr3[b], xh7Var2.f);
                    }
                    i24 = i25 + 1;
                    paddingRight = i26;
                    i23 = i27;
                }
                i5 = paddingRight;
                int i28 = i23;
                int length2 = e.length;
                int i29 = 0;
                while (i29 < length2) {
                    xh7 xh7Var3 = e[i29];
                    int i30 = xh7Var3.c;
                    int i31 = length2;
                    byte b2 = xh7Var3.d;
                    if (i30 != b2) {
                        int i32 = (b2 - i30) + 1;
                        i11 = i29;
                        float[] fArr4 = xh7Var3.m;
                        if (fArr4 == null || fArr4.length != i32) {
                            fArr = fArr3;
                            float f3 = xh7Var3.f / i32;
                            while (i30 <= xh7Var3.d) {
                                fArr[i30] = Math.max(fArr[i30], f3);
                                i30++;
                            }
                            i29 = i11 + 1;
                            length2 = i31;
                            fArr3 = fArr;
                        } else {
                            int i33 = 0;
                            while (i33 < i32) {
                                int i34 = xh7Var3.c + i33;
                                int i35 = i33;
                                float[] fArr5 = fArr3;
                                fArr5[i34] = Math.max(fArr3[i34], xh7Var3.m[i35]);
                                i33 = i35 + 1;
                                fArr3 = fArr5;
                            }
                        }
                    } else {
                        i11 = i29;
                    }
                    fArr = fArr3;
                    i29 = i11 + 1;
                    length2 = i31;
                    fArr3 = fArr;
                }
                float[] fArr6 = fArr3;
                Point point = cn.q;
                float max2 = Math.max(point.x, point.y) * 0.5f;
                int[] iArr = new int[i22 + 2];
                float f4 = 0.0f;
                for (int i36 = 0; i36 <= i22; i36++) {
                    iArr[i36] = Math.round(f4 * max2);
                    f4 += fArr6[i36];
                }
                iArr[i28] = Math.round(f4 * max2);
                int M2 = cn.M(2.0f);
                int i37 = 0;
                while (i37 < e.length) {
                    xh7 xh7Var4 = e[i37];
                    int i38 = iArr[xh7Var4.c];
                    int i39 = iArr[xh7Var4.d + 1] - i38;
                    int i40 = M2;
                    if (xh7Var4.j > 0) {
                        round = Math.round((r2 * max) / 1000.0f);
                        i9 = i39;
                        xh7VarArr = e;
                    } else {
                        i9 = i39;
                        int i41 = 0;
                        int i42 = 0;
                        while (i41 < e.length) {
                            if (i41 == i37) {
                                i10 = i41;
                                xh7VarArr2 = e;
                            } else {
                                xh7 xh7Var5 = e[i41];
                                i10 = i41;
                                byte b3 = xh7Var5.c;
                                xh7VarArr2 = e;
                                byte b4 = xh7Var4.c;
                                if (b3 <= b4 && xh7Var5.d >= b4 && xh7Var5.a < xh7Var4.a) {
                                    i42 += xh7Var5.e;
                                }
                            }
                            i41 = i10 + 1;
                            e = xh7VarArr2;
                        }
                        xh7VarArr = e;
                        round = Math.round((i42 * max) / 1000.0f);
                    }
                    arrayList2.add(new RectF(round, i38 + paddingTop, Math.max(0, (xh7Var4.l & 2) != 0 ? max - round : Math.round((xh7Var4.e * max) / 1000.0f) - i40) + round, Math.max(0, (xh7Var4.l & 8) == 0 ? i9 - i40 : i9) + r15));
                    i37++;
                    M2 = i40;
                    iArr = iArr;
                    e = xh7VarArr;
                }
                this.U = iArr[i28];
                this.V = max;
                float f5 = 0.0f;
                for (int i43 = 0; i43 < size3; i43++) {
                    b1a b1aVar2 = (b1a) arrayList3.get(i43);
                    ae7 ae7Var5 = b1aVar2.e;
                    if (ae7Var5 == null) {
                        i7 = 0;
                    } else {
                        boolean d3 = b1aVar2.d();
                        ae7 ae7Var6 = b1aVar2.e;
                        i7 = d3 ? ae7Var6.k : ae7Var6.j;
                        ae7Var5 = ae7Var6;
                    }
                    if (ae7Var5 == null) {
                        i8 = 0;
                    } else {
                        boolean d4 = b1aVar2.d();
                        ae7 ae7Var7 = b1aVar2.e;
                        i8 = d4 ? ae7Var7.j : ae7Var7.k;
                    }
                    f5 = ((i7 <= 0 || i8 <= 0) ? 1.0f : i7 / i8) + f5;
                }
                int max3 = (int) (this.V / Math.max(0.5f, f5 / size3));
                Point point2 = cn.q;
                int max4 = (int) (Math.max(point2.x, point2.y) * 0.55f);
                i6 = max3 > max4 ? max4 : max3;
                this.W = i6;
                this.T = Math.round(cn.Y1(f2, this.U, i6));
                ArrayList arrayList4 = this.K;
                arrayList4.clear();
                size = arrayList3.size();
                if (size != 0) {
                    int paddingTop2 = getPaddingTop();
                    if (size == i3) {
                        arrayList4.add(new RectF((RectF) arrayList2.get(0)));
                    } else {
                        float f6 = (-this.e0) * this.V;
                        int i44 = 0;
                        while (i44 < size && i44 < arrayList2.size()) {
                            RectF rectF = (RectF) arrayList2.get(i44);
                            float f7 = ((i44 - this.d0) * this.V) + f6;
                            arrayList4.add(new RectF(cn.V1(rectF.left, f7, f2), cn.V1(rectF.top, paddingTop2, f2), cn.V1(rectF.right, f7 + this.V, f2), cn.V1(rectF.bottom, this.W + paddingTop2, f2)));
                            i44++;
                            size = size;
                        }
                    }
                }
                int M3 = kmf.b(this.a) <= 0 ? cn.M(16.0f) : 0;
                setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.T + this.w.h(i4 - M3, i5 - M3, size2));
                this.x.measure(View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
                this.y.measure(View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
                i19 = 0;
                while (true) {
                    arrayList = this.I;
                    if (i19 < arrayList.size()) {
                        break;
                    }
                    ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
                    i19++;
                }
                if (ioVar.i) {
                    return;
                }
                requestLayout();
                return;
            }
            b1a b1aVar3 = (b1a) arrayList3.get(0);
            ae7 ae7Var8 = b1aVar3.e;
            if (ae7Var8 == null) {
                ae7Var2 = ae7Var8;
                i15 = 0;
            } else {
                boolean d5 = b1aVar3.d();
                ae7Var2 = b1aVar3.e;
                i15 = d5 ? ae7Var2.k : ae7Var2.j;
            }
            if (ae7Var2 == null) {
                i16 = 0;
            } else {
                boolean d6 = b1aVar3.d();
                ae7 ae7Var9 = b1aVar3.e;
                i16 = d6 ? ae7Var9.j : ae7Var9.k;
            }
            if (i15 <= 0 || i16 <= 0) {
                M = (cn.M(200.0f) - getPaddingTop()) - getPaddingBottom();
                i17 = max;
            } else {
                i18 = (int) ((max / Math.max(1, i15)) * i16);
                Point point3 = cn.q;
                M = (int) (Math.max(point3.x, point3.y) * 0.55f);
                if (i18 > M) {
                    i17 = (int) ((M / Math.max(1, i16)) * i15);
                } else {
                    i17 = max;
                    arrayList2.add(new RectF((max - i17) / 2, paddingTop, r4 + i17, paddingTop + i18));
                    this.U = i18;
                    this.V = i17;
                    this.W = i18;
                    i4 = paddingLeft;
                    i5 = paddingRight;
                    i6 = i18;
                }
            }
            i18 = M;
            arrayList2.add(new RectF((max - i17) / 2, paddingTop, r4 + i17, paddingTop + i18));
            this.U = i18;
            this.V = i17;
            this.W = i18;
            i4 = paddingLeft;
            i5 = paddingRight;
            i6 = i18;
        }
        i3 = 1;
        this.T = Math.round(cn.Y1(f2, this.U, i6));
        ArrayList arrayList42 = this.K;
        arrayList42.clear();
        size = arrayList3.size();
        if (size != 0) {
        }
        if (kmf.b(this.a) <= 0) {
        }
        setMeasuredDimension(size2, getPaddingBottom() + getPaddingTop() + this.T + this.w.h(i4 - M3, i5 - M3, size2));
        this.x.measure(View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
        this.y.measure(View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
        i19 = 0;
        while (true) {
            arrayList = this.I;
            if (i19 < arrayList.size()) {
            }
            ((ImageView) arrayList.get(i19)).measure(View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
            i19++;
        }
        if (ioVar.i) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00f4, code lost:
    
        if (r2 == 3) goto L70;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        int i = 0;
        boolean z = y >= ((float) getPaddingTop()) && y < ((float) (getPaddingTop() + this.T));
        int i2 = -1;
        if (m() && !this.b0.i) {
            ArrayList arrayList = this.H;
            if (arrayList.size() >= 2) {
                if (actionMasked == 0) {
                    if (!z) {
                        return super.onTouchEvent(motionEvent);
                    }
                    if (this.i0 == 0) {
                        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
                        this.i0 = viewConfiguration.getScaledTouchSlop();
                        this.j0 = viewConfiguration.getScaledMinimumFlingVelocity();
                        this.k0 = viewConfiguration.getScaledMaximumFlingVelocity();
                    }
                    this.g0 = x;
                    this.h0 = y;
                    this.f0 = false;
                    VelocityTracker velocityTracker = this.l0;
                    if (velocityTracker == null) {
                        this.l0 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    this.l0.addMovement(motionEvent);
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    ValueAnimator valueAnimator = this.m0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        this.m0 = null;
                    }
                    this.a0 = this.d0;
                    return true;
                }
                float f = 0.0f;
                if (actionMasked != 2) {
                    if (actionMasked == 1) {
                        VelocityTracker velocityTracker2 = this.l0;
                        if (velocityTracker2 != null) {
                            velocityTracker2.addMovement(motionEvent);
                            this.l0.computeCurrentVelocity(1000, this.k0);
                            float xVelocity = this.l0.getXVelocity();
                            float yVelocity = this.l0.getYVelocity();
                            if (Math.abs(xVelocity) >= this.j0 && Math.abs(xVelocity) > Math.abs(yVelocity)) {
                                f = xVelocity;
                            }
                        }
                    }
                    VelocityTracker velocityTracker3 = this.l0;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                        this.l0 = null;
                    }
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                    }
                    if (this.f0) {
                        this.f0 = false;
                        settle(f);
                    } else if (actionMasked == 1) {
                        int i3 = this.a0;
                        int i4 = this.d0;
                        if (i3 == i4) {
                            l(i4);
                        }
                    }
                    this.a0 = -1;
                    return true;
                }
                VelocityTracker velocityTracker4 = this.l0;
                if (velocityTracker4 != null) {
                    velocityTracker4.addMovement(motionEvent);
                }
                float f2 = x - this.g0;
                float f3 = y - this.h0;
                if (!this.f0 && Math.abs(f2) > this.i0 && Math.abs(f2) > Math.abs(f3)) {
                    this.f0 = true;
                    this.a0 = -1;
                }
                if (this.f0) {
                    float f4 = (-f2) / this.V;
                    int i5 = this.d0;
                    if (i5 == 0 && f4 < 0.0f) {
                        f4 *= 0.3f;
                    }
                    if (i5 == arrayList.size() - 1 && f4 > 0.0f) {
                        f4 *= 0.3f;
                    }
                    this.e0 = f4;
                    requestLayout();
                    invalidate();
                    return true;
                }
            }
        }
        ArrayList arrayList2 = this.K;
        if (actionMasked == 0) {
            if (!z) {
                return super.onTouchEvent(motionEvent);
            }
            while (true) {
                if (i >= arrayList2.size()) {
                    break;
                }
                if (((RectF) arrayList2.get(i)).contains(x, y)) {
                    i2 = i;
                    break;
                }
                i++;
            }
            this.a0 = i2;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 3) {
                this.a0 = -1;
            }
            return super.onTouchEvent(motionEvent);
        }
        if (z) {
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList2.size()) {
                    i6 = -1;
                    break;
                }
                if (((RectF) arrayList2.get(i6)).contains(x, y)) {
                    break;
                }
                i6++;
            }
            int i7 = this.a0;
            if (i6 == i7) {
                l(i7);
            }
        }
        boolean z2 = this.a0 != -1 || z;
        this.a0 = -1;
        return z2 || super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        ArrayList arrayList;
        ArrayList arrayList2;
        List o = o();
        while (true) {
            arrayList = this.H;
            if (arrayList.size() >= o.size()) {
                break;
            }
            b1a b1aVar = new b1a(this, this.n);
            if (this.S) {
                b1aVar.a.H();
                b1aVar.b.H();
                b1aVar.a();
            }
            arrayList.add(b1aVar);
        }
        while (arrayList.size() > o.size()) {
            b1a b1aVar2 = (b1a) rl4.n(1, arrayList);
            b1aVar2.a.J();
            b1aVar2.b.J();
            b1aVar2.c = null;
        }
        Object[] objArr = 0;
        for (int i = 0; i < o.size(); i++) {
            b1a b1aVar3 = (b1a) arrayList.get(i);
            b1aVar3.e = (ae7) o.get(i);
            b1aVar3.a();
        }
        while (true) {
            arrayList2 = this.I;
            if (arrayList2.size() >= o.size()) {
                break;
            }
            ImageView h = h();
            h.setImageResource(R.drawable.iv_media_dots);
            h.setOnClickListener(new v0a(this, objArr == true ? 1 : 0));
            addView(h, mgf.e(32, 32, 51));
            arrayList2.add(h);
        }
        this.x.bringToFront();
        this.y.bringToFront();
        while (arrayList2.size() > o.size()) {
            ImageView imageView = (ImageView) rl4.n(1, arrayList2);
            removeView(imageView);
            this.O.remove(imageView);
            this.P.remove(imageView);
        }
        if (this.Q != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ae7 ae7Var = ((b1a) arrayList.get(i2)).e;
                if (ae7Var != null && ae7Var.n) {
                    return;
                }
            }
            this.Q.b(this);
            this.Q = null;
        }
    }

    public final void q(boolean z) {
        boolean z2 = this.H.size() >= 2;
        int i = z2 ? 0 : 8;
        ImageView imageView = this.y;
        imageView.setVisibility(i);
        if (z2) {
            int i2 = m() ? R.drawable.iv_media_slideshow : R.drawable.iv_media_collage;
            if (i2 == this.c0) {
                return;
            }
            this.c0 = i2;
            if (z) {
                cn.P3(imageView, i2);
            } else {
                imageView.setImageResource(i2);
            }
        }
    }

    @Override // e8c
    public final void updateColors() {
        int i = l8c.re;
        h8c h8cVar = this.n;
        this.r.setColor(l8c.u0(i, h8cVar));
        this.s.setColor(l8c.u0(l8c.fg, h8cVar));
        vw9 vw9Var = this.w;
        if (vw9Var != null) {
            vw9Var.a();
        }
    }
}
