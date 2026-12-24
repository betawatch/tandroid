// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xw extends FrameLayout implements l6c {
    public final iv5 a;
    public final dz b;
    public Drawable c;
    public ay d;
    public ay e;
    public final ImageReceiver f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public TL_iv.pageBlockMap y;

    public xw(Activity activity, iv5 iv5Var, dz dzVar) {
        super(activity);
        this.a = iv5Var;
        this.b = dzVar;
        setWillNotDraw(false);
        this.f = new ImageReceiver(this);
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        ay ayVar = this.d;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.d;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ay ayVar = this.d;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.e;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y == null) {
            return;
        }
        Paint paint = l8c.Q1;
        int i = l8c.af;
        iv5 iv5Var = this.a;
        ((o) iv5Var).getClass();
        paint.setColor(l8c.t0(i));
        ImageReceiver imageReceiver = this.f;
        canvas.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), l8c.Q1);
        float q = imageReceiver.q();
        Drawable[] drawableArr = l8c.M4;
        int i2 = 0;
        int intrinsicWidth = (int) (q - (drawableArr[0].getIntrinsicWidth() / 2));
        int r = (int) (imageReceiver.r() - (drawableArr[0].getIntrinsicHeight() / 2));
        Drawable drawable = drawableArr[0];
        drawable.setBounds(intrinsicWidth, r, drawable.getIntrinsicWidth() + intrinsicWidth, drawableArr[0].getIntrinsicHeight() + r);
        drawableArr[0].draw(canvas);
        imageReceiver.g(canvas);
        if (this.x == 2 && imageReceiver.D()) {
            Drawable drawable2 = this.c;
            if (drawable2 == null) {
                drawable2 = getContext().getDrawable(R.drawable.map_pin).mutate();
                this.c = drawable2;
            }
            int intrinsicWidth2 = (int) (drawable2.getIntrinsicWidth() * 0.8f);
            int intrinsicHeight = (int) (this.c.getIntrinsicHeight() * 0.8f);
            int x = (int) ds1.x(imageReceiver.Q0, intrinsicWidth2, 2.0f, imageReceiver.O0);
            int i3 = (int) (((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0);
            this.c.setAlpha((int) (imageReceiver.l1 * 255.0f));
            this.c.setBounds(x, i3, intrinsicWidth2 + x, intrinsicHeight + i3);
            this.c.draw(canvas);
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.n, this.r);
            o.s(iv5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
            i2 = 1;
        }
        if (this.e != null) {
            canvas.save();
            canvas.translate(this.n, this.r + this.s);
            o.s(iv5Var, canvas, this, i2);
            this.e.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, iv5Var, this.y, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(xo6.M0(2131748326, null));
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockMap pageblockmap = this.y;
        if (pageblockmap != null) {
            if (pageblockmap.level > 0) {
                i4 = cn.M(18.0f) + cn.M(r0 * 14);
                this.n = i4;
                i5 = j19.C(18.0f, i4, size);
                M = i5;
            } else {
                this.n = cn.M(18.0f);
                i4 = 0;
                M = size - cn.M(36.0f);
                i5 = size;
            }
            TL_iv.pageBlockMap pageblockmap2 = this.y;
            int i7 = (int) ((i5 / pageblockmap2.w) * pageblockmap2.h);
            Point point = cn.q;
            int max = (int) ((Math.max(point.x, point.y) - cn.M(56.0f)) * 0.9f);
            if (i7 > max) {
                TL_iv.pageBlockMap pageblockmap3 = this.y;
                i5 = (int) ((max / pageblockmap3.h) * pageblockmap3.w);
                i4 += ((size - i4) - i5) / 2;
                i6 = max;
            } else {
                i6 = i7;
            }
            float f = i4;
            float M2 = (this.h || this.y.level > 0) ? 0.0f : cn.M(8.0f);
            float f2 = i5;
            float f3 = i6;
            ImageReceiver imageReceiver = this.f;
            imageReceiver.h0(f, M2, f2, f3);
            int i8 = ((o) this.a).b0;
            TLRPC.GeoPoint geoPoint = this.y.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
            float f4 = cn.p;
            String f0 = cn.f0(i8, d, d2, (int) (f2 / f4), (int) (f3 / f4), true, 15, -1);
            TLRPC.GeoPoint geoPoint2 = this.y.geo;
            float f5 = cn.p;
            kld b = kld.b(geoPoint2, (int) (f2 / f5), (int) (f3 / f5), 15, Math.min(2, (int) Math.ceil(f5)));
            int i9 = pq7.v1(i8).k3;
            this.x = i9;
            dz dzVar = this.b;
            if (i9 == 2) {
                imageReceiver.c0(xz5.p(b), null, null, null, dzVar != null ? dzVar.I : null, 0);
            } else {
                imageReceiver.d0(f0, null, null, null, 0L);
            }
            int M3 = (int) (imageReceiver.P0 + imageReceiver.R0 + cn.M(8.0f));
            this.r = M3;
            TL_iv.pageBlockMap pageblockmap4 = this.y;
            ay m = o.m(this.a, this, null, pageblockmap4.caption.text, M, M3, pageblockmap4, this.b);
            this.d = m;
            if (m != null) {
                int height = this.d.d.getHeight() + cn.M(4.0f);
                this.s = height;
                i6 = dg9.w(4.0f, height, i6);
                ay ayVar = this.d;
                ayVar.s = this.n;
                ayVar.w = this.r;
            }
            int i10 = i6;
            TL_iv.pageBlockMap pageblockmap5 = this.y;
            ay n = o.n(this.a, this, null, pageblockmap5.caption.credit, M, 0, pageblockmap5, (dzVar == null || !dzVar.K) ? Layout.Alignment.ALIGN_NORMAL : ekb.a(), 0, this.b);
            this.e = n;
            if (n != null) {
                i10 += this.e.d.getHeight() + cn.M(4.0f);
                ay ayVar2 = this.e;
                ayVar2.s = this.n;
                ayVar2.w = this.r + this.s;
            }
            if (!this.h && this.y.level <= 0) {
                i10 += cn.M(8.0f);
            }
            i3 = cn.M(8.0f) + i10;
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0 && this.f.G(x, y)) {
            this.w = true;
        } else if (motionEvent.getAction() == 1 && this.w) {
            this.w = false;
            try {
                TLRPC.GeoPoint geoPoint = this.y.geo;
                double d = geoPoint.lat;
                double d2 = geoPoint._long;
                getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                tk4.g(e, true);
            }
        } else if (motionEvent.getAction() == 3) {
            this.w = false;
        }
        if (!this.w) {
            if (!o.i(this.a, this.b, motionEvent, this, this.d, this.n, this.r)) {
                if (!o.i(this.a, this.b, motionEvent, this, this.e, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }
}
