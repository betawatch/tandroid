// default package

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class xn9 extends an9 implements tie, bhe, kn9, yt3 {
    public final RadialProgress2 H;
    public final ImageReceiver I;
    public final jn9 J;
    public final int K;
    public final int L;
    public final int M;
    public int N;
    public int O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public byte T;
    public StaticLayout U;
    public StaticLayout V;
    public hq9 W;
    public xa7 a0;
    public TLRPC.Document b0;
    public int c0;
    public boolean d0;
    public int e0;
    public final int n;
    public final wie r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public xn9(int i, wie wieVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = nm.M(10.0f);
        this.L = M;
        int M2 = nm.M(44.0f);
        this.M = M2;
        this.N = nm.M(16.0f);
        this.O = nm.M(16.0f);
        this.c0 = -1;
        this.e0 = cke.b;
        this.n = i;
        this.r = wieVar;
        setWillNotDraw(false);
        setMinimumHeight(nm.M(66.0f));
        this.K = au3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, wieVar);
        this.H = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(24.0f));
        int i2 = this.N;
        radialProgress2.o(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.I = imageReceiver;
        imageReceiver.C1 = true;
        imageReceiver.o0(nm.M(6.0f));
        jn9 jn9Var = new jn9(context, wieVar, new ph8(this, (byte) 9));
        this.J = jn9Var;
        addView(jn9Var.a, nqh.e(-2, -2, 51));
        updateColors();
    }

    @Override // yt3
    public final void H(boolean z) {
        m(true);
    }

    @Override // yt3
    public final void T(String str) {
        this.H.n(true, 1.0f);
        m(true);
    }

    @Override // kn9
    public final boolean a(int i, int i2) {
        return this.J.f(i, i2);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.fg));
    }

    @Override // kn9
    public final void b() {
        this.J.i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.J.c(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.e0;
        int i3 = cke.b;
        if (i2 != i3) {
            this.e0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.H;
                wie wieVar = this.r;
                if (radialProgress2 != null && (i = this.c0) >= 0) {
                    radialProgress2.d = aje.u0(i, wieVar);
                }
                if (this.d0 && (getBackground() instanceof uo9)) {
                    ((uo9) getBackground()).a(aje.u0(aje.X5, wieVar));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // an9
    public final void e(int i) {
        int M = nm.M(16.0f);
        if (this.Q) {
            i = 0;
        }
        int i2 = M + i;
        this.O = i2;
        if (this.P) {
            i2 += nm.M(21.0f);
        }
        this.N = i2;
        int M2 = this.P ? nm.M(31.0f) : this.L;
        int i3 = this.N;
        int i4 = this.M;
        this.H.o(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        v67 v67Var;
        nm0 nm0Var = this.a;
        String str2 = (nm0Var == null || (v67Var = nm0Var.g) == null) ? null : v67Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean j3 = xa7.j3(document);
        this.P = z || j3;
        int M = nm.M(16.0f) + (this.Q ? 0 : this.c);
        this.O = M;
        if (this.P) {
            M += nm.M(21.0f);
        }
        this.N = M;
        int M2 = this.P ? nm.M(31.0f) : this.L;
        int i = this.N;
        int i2 = this.M;
        this.H.o(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.I;
        if (z) {
            imageReceiver.g0(this.O, nm.M(10.0f), nm.M(86.0f), nm.M(86.0f));
            imageReceiver.b0(yt5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!j3) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize y = og4.y(document.thumbs, yv7.q5, false, null, true);
        hq9 hq9Var = this.W;
        xa7 xa7Var = hq9Var == null ? null : hq9Var.a.t3;
        imageReceiver.g0(this.O, nm.M(10.0f), nm.M(86.0f), nm.M(86.0f));
        yt5 c = y != null ? yt5.c(y, document) : null;
        BitmapDrawable i3 = xt5.i(document.thumbs);
        if (xa7Var == null) {
            xa7Var = this.a0;
        }
        imageReceiver.b0(c, "86_86", i3, null, xa7Var, 1);
    }

    @Override // kn9
    public do9 getCaptionEditText() {
        return this.J.a;
    }

    @Override // yt3
    public int getObserverTag() {
        return this.K;
    }

    @Override // kn9
    public nm0 getRow() {
        return this.a;
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        this.J.e(arrayList);
    }

    public final TLRPC.Document i() {
        v67 v67Var;
        nm0 nm0Var = this.a;
        if (nm0Var == null || (v67Var = nm0Var.g) == null) {
            return null;
        }
        return v67Var.h;
    }

    @Override // yt3
    public final void j(long j, long j2) {
        this.H.n(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final boolean k() {
        v67 v67Var;
        nm0 nm0Var = this.a;
        return (nm0Var == null || (v67Var = nm0Var.g) == null || !v67Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        v67 v67Var;
        TLRPC.Document i2 = i();
        if (i2 == null) {
            return;
        }
        if (this.P) {
            i = this.O;
            f = 97.0f;
        } else {
            i = this.N;
            f = 54.0f;
        }
        int max = Math.max(nm.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : nm.q.x) - (nm.M(f) + i)) - nm.M(16.0f)) - (this.Q ? this.c : 0));
        float M = nm.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(nm.o());
        float M2 = nm.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String D = og4.D(i2);
        if (TextUtils.isEmpty(D) && (v67Var = this.a.g) != null && !TextUtils.isEmpty(v67Var.e)) {
            D = new File(this.a.g.e).getName();
        }
        if (D == null) {
            D = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(D, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.U = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i2.size;
        if (j <= 0) {
            v67 v67Var2 = this.a.g;
            j = (v67Var2 == null || TextUtils.isEmpty(v67Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.V = new StaticLayout(nm.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(boolean z) {
        File M;
        v67 v67Var;
        boolean z2 = this.P;
        wie wieVar = this.r;
        RadialProgress2 radialProgress2 = this.H;
        if (z2) {
            radialProgress2.f(aje.We, aje.Xe, aje.Ye, aje.Ze);
            int i = aje.Sd;
            this.c0 = i;
            radialProgress2.d = aje.u0(i, wieVar);
        } else {
            radialProgress2.f(aje.Te, aje.Ue, aje.fd, aje.gd);
            int i2 = aje.me;
            this.c0 = i2;
            radialProgress2.d = aje.u0(i2, wieVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            au3.q(i3).v(this);
            radialProgress2.n(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String t = og4.t(null, i());
        nm0 nm0Var = this.a;
        if (nm0Var != null && (v67Var = nm0Var.g) != null && !TextUtils.isEmpty(v67Var.e)) {
            M = new File(this.a.g.e);
        }
        if (i() == null) {
            M = null;
        } else {
            og4.I(i3);
            M = og4.M(i(), null, false, true);
            if (M == null || !M.exists()) {
                og4.I(i3);
                M = og4.M(i(), null, true, true);
            }
        }
        if (M != null && M.exists()) {
            au3.q(i3).v(this);
            this.T = (byte) 0;
            radialProgress2.setIcon(this.P ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(t)) {
                return;
            }
            au3.q(i3).a(t, null, this);
            if (!og4.I(i3).V(t)) {
                this.T = (byte) 1;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.T = (byte) 2;
                Float s = xt5.z().s(t);
                radialProgress2.n(z, s != null ? s.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
        this.H.l(this);
        this.I.H();
        m(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.R = false;
        this.I.J();
        au3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        che textSelectionHelper;
        if (i() != null) {
            boolean z = this.P;
            wie wieVar = this.r;
            if (z && !this.I.g(canvas)) {
                int u0 = aje.u0(aje.re, wieVar);
                Paint paint = this.w;
                paint.setColor(u0);
                canvas.drawRoundRect(this.O, nm.M(10.0f), nm.M(86.0f) + this.O, nm.M(96.0f), nm.M(6.0f), nm.M(6.0f), paint);
            }
            this.H.draw(canvas);
            if (this.P) {
                i = this.O;
                f = 97.0f;
            } else {
                i = this.N;
                f = 54.0f;
            }
            int M = nm.M(f) + i;
            this.x.setColor(aje.u0(aje.oe, wieVar));
            int M2 = nm.M(12.0f);
            if (this.U != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.U.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(aje.u0(aje.Yd, wieVar));
            StaticLayout staticLayout = this.U;
            int M3 = nm.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
            if (this.V != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.V.draw(canvas);
                canvas.restore();
            }
            if (this.W == null || !(getParent() instanceof RecyclerView) || (textSelectionHelper = this.W.a.getTextSelectionHelper()) == null || !textSelectionHelper.w()) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int U = RecyclerView.U(this);
            if (U <= textSelectionHelper.p0 || U > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(nm.M(8.0f) + (this.Q ? 0 : this.c), nm.M(2.0f), (getWidth() - (this.Q ? this.c : 0)) - nm.M(8.0f), nm.M(this.P ? 104.0f : 64.0f), nm.M(8.0f), nm.M(8.0f), this.s);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.Q;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.J.g(i6, i5, i3 - i, nm.M(this.P ? 106.0f : 66.0f));
        l();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.Q;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, nm.M(this.P ? 106.0f : 66.0f) + this.J.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        xa7 xa7Var;
        if (motionEvent.getX() >= this.O && motionEvent.getX() <= getWidth() - nm.M(12.0f) && motionEvent.getY() >= nm.M(10.0f)) {
            if (motionEvent.getY() <= nm.M(this.P ? 96.0f : 54.0f)) {
                objArr = true;
                if (motionEvent.getActionMasked() != 0 && objArr == true) {
                    this.S = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.S) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.S = false;
                    }
                    if (this.S && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                } else {
                    this.S = false;
                    if (objArr != false) {
                        playSoundEffect(0);
                        if (k()) {
                            hq9 hq9Var = this.W;
                            if (hq9Var != null) {
                                nm0 nm0Var = this.a;
                                mq9 mq9Var = hq9Var.a;
                                qr9 qr9Var = (qr9) mq9Var.k4.remove(nm0Var.g);
                                if (qr9Var != null) {
                                    qr9Var.b();
                                }
                                bp9 bp9Var = mq9Var.U3;
                                if (bp9Var != null) {
                                    bp9Var.d();
                                }
                                mq9Var.w3.remove(nm0Var);
                                mq9Var.j3.O(true);
                                bp9 bp9Var2 = mq9Var.U3;
                                if (bp9Var2 != null) {
                                    bp9Var2.h();
                                }
                                mq9Var.s3.onContentChanged();
                            }
                        } else {
                            byte b = this.T;
                            Activity activity = null;
                            if (b == 0) {
                                Context context = getContext();
                                while (true) {
                                    if (context instanceof ContextWrapper) {
                                        if (context instanceof Activity) {
                                            activity = (Activity) context;
                                            break;
                                        }
                                        context = ((ContextWrapper) context).getBaseContext();
                                    } else if (context instanceof Activity) {
                                        activity = (Activity) context;
                                    }
                                }
                                if (activity != null && (xa7Var = this.a0) != null) {
                                    nm.v2(xa7Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.H;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    hq9 hq9Var2 = this.W;
                                    xa7 xa7Var2 = hq9Var2 != null ? hq9Var2.a.t3 : null;
                                    og4 I = og4.I(i);
                                    TLRPC.Document i2 = i();
                                    if (xa7Var2 == null) {
                                        xa7Var2 = this.a0;
                                    }
                                    I.a0(i2, xa7Var2, 1, 1);
                                    this.T = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.T == 2 && i() != null) {
                                    og4.I(i).g(i());
                                    this.T = (byte) 1;
                                    radialProgress2.setIcon(2, false, true);
                                }
                            }
                        }
                        invalidate();
                        return true;
                    }
                }
                return true;
            }
        }
        objArr = false;
        if (motionEvent.getActionMasked() != 0) {
        }
        if (motionEvent.getActionMasked() == 1) {
        }
        if (motionEvent.getActionMasked() == 3) {
        }
        if (this.S) {
        }
        return true;
    }

    @Override // tie
    public final void updateColors() {
        this.s.setColor(aje.u0(aje.fg, this.r));
        jn9 jn9Var = this.J;
        if (jn9Var != null) {
            jn9Var.a();
        }
    }

    @Override // yt3
    public final void n(long j, long j2) {
    }
}
