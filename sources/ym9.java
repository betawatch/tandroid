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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ym9 extends bm9 implements kvb, stb, lm9, qs3 {
    public final RadialProgress2 E;
    public final ImageReceiver F;
    public final km9 G;
    public final int H;
    public final int I;
    public final int J;
    public int K;
    public int L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public byte Q;
    public StaticLayout R;
    public StaticLayout S;
    public jp9 T;
    public k97 U;
    public TLRPC.Document V;
    public int W;
    public boolean a0;
    public int b0;
    public final int n;
    public final nvb r;
    public final Paint s;
    public final Paint w;
    public final TextPaint x;
    public final TextPaint y;

    public ym9(int i, nvb nvbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new Paint(1);
        this.x = new TextPaint(1);
        this.y = new TextPaint(1);
        int M = ul.M(10.0f);
        this.I = M;
        int M2 = ul.M(44.0f);
        this.J = M2;
        this.K = ul.M(16.0f);
        this.L = ul.M(16.0f);
        this.W = -1;
        this.b0 = qwb.b;
        this.n = i;
        this.r = nvbVar;
        setWillNotDraw(false);
        setMinimumHeight(ul.M(66.0f));
        this.H = ss3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, nvbVar);
        this.E = radialProgress2;
        radialProgress2.setCircleRadius(ul.M(24.0f));
        int i2 = this.K;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.F = imageReceiver;
        imageReceiver.A1 = true;
        imageReceiver.q0(ul.M(6.0f));
        km9 km9Var = new km9(context, nvbVar, new he9(this, (byte) 2));
        this.G = km9Var;
        addView(km9Var.a, n0f.e(-2, -2, 51));
        updateColors();
    }

    @Override // qs3
    public final void C(boolean z) {
        n(true);
    }

    @Override // qs3
    public final void O(String str) {
        this.E.o(true, 1.0f);
        n(true);
    }

    @Override // lm9
    public final boolean a(int i, int i2) {
        return this.G.f(i, i2);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.lg));
    }

    @Override // lm9
    public final void b() {
        this.G.i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.G.c(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2 = this.b0;
        int i3 = qwb.b;
        if (i2 != i3) {
            this.b0 = i3;
            try {
                RadialProgress2 radialProgress2 = this.E;
                nvb nvbVar = this.r;
                if (radialProgress2 != null && (i = this.W) >= 0) {
                    radialProgress2.d = svb.w0(i, nvbVar);
                }
                if (this.a0 && (getBackground() instanceof vn9)) {
                    ((vn9) getBackground()).a(svb.w0(svb.d6, nvbVar));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        super.draw(canvas);
    }

    @Override // bm9
    public final void e(int i) {
        int M = ul.M(16.0f);
        if (this.N) {
            i = 0;
        }
        int i2 = M + i;
        this.L = i2;
        if (this.M) {
            i2 += ul.M(21.0f);
        }
        this.K = i2;
        int M2 = this.M ? ul.M(31.0f) : this.I;
        int i3 = this.K;
        int i4 = this.J;
        this.E.p(i3, M2, i3 + i4, i4 + M2);
        requestLayout();
    }

    public final void g(TLRPC.Document document) {
        String str;
        e57 e57Var;
        ql0 ql0Var = this.a;
        String str2 = (ql0Var == null || (e57Var = ql0Var.g) == null) ? null : e57Var.e;
        File file = TextUtils.isEmpty(str2) ? null : new File(str2);
        String lowerCase = (document == null || (str = document.mime_type) == null) ? "" : str.toLowerCase();
        boolean z = k() && file != null && file.exists() && (lowerCase.startsWith("image/") || lowerCase.equals("video/mp4"));
        boolean X2 = k97.X2(document);
        this.M = z || X2;
        int M = ul.M(16.0f) + (this.N ? 0 : this.c);
        this.L = M;
        if (this.M) {
            M += ul.M(21.0f);
        }
        this.K = M;
        int M2 = this.M ? ul.M(31.0f) : this.I;
        int i = this.K;
        int i2 = this.J;
        this.E.p(i, M2, i + i2, i2 + M2);
        ImageReceiver imageReceiver = this.F;
        if (z) {
            imageReceiver.i0(this.L, ul.M(10.0f), ul.M(86.0f), ul.M(86.0f));
            imageReceiver.d0(sr5.g(str2), "86_86", null, null, document, 1);
            return;
        }
        if (!X2) {
            imageReceiver.f();
            return;
        }
        TLRPC.PhotoSize x = df4.x(document.thumbs, yt7.q5, false, null, true);
        jp9 jp9Var = this.T;
        k97 k97Var = jp9Var == null ? null : jp9Var.a.r3;
        imageReceiver.i0(this.L, ul.M(10.0f), ul.M(86.0f), ul.M(86.0f));
        sr5 c = x != null ? sr5.c(x, document) : null;
        BitmapDrawable i3 = rr5.i(document.thumbs);
        if (k97Var == null) {
            k97Var = this.U;
        }
        imageReceiver.d0(c, "86_86", i3, null, k97Var, 1);
    }

    @Override // lm9
    public en9 getCaptionEditText() {
        return this.G.a;
    }

    @Override // qs3
    public int getObserverTag() {
        return this.H;
    }

    @Override // lm9
    public ql0 getRow() {
        return this.a;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        this.E.o(true, j2 <= 0 ? 0.0f : Math.min(1.0f, j / j2));
    }

    public final TLRPC.Document i() {
        e57 e57Var;
        ql0 ql0Var = this.a;
        if (ql0Var == null || (e57Var = ql0Var.g) == null) {
            return null;
        }
        return e57Var.h;
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        this.G.e(arrayList);
    }

    public final boolean k() {
        e57 e57Var;
        ql0 ql0Var = this.a;
        return (ql0Var == null || (e57Var = ql0Var.g) == null || !e57Var.a()) ? false : true;
    }

    public final void l() {
        int i;
        float f;
        e57 e57Var;
        TLRPC.Document i2 = i();
        if (i2 == null) {
            return;
        }
        if (this.M) {
            i = this.L;
            f = 97.0f;
        } else {
            i = this.K;
            f = 54.0f;
        }
        int max = Math.max(ul.M(40.0f), (((getMeasuredWidth() > 0 ? getMeasuredWidth() : ul.q.x) - (ul.M(f) + i)) - ul.M(16.0f)) - (this.N ? this.c : 0));
        float M = ul.M(15.0f);
        TextPaint textPaint = this.x;
        textPaint.setTextSize(M);
        textPaint.setTypeface(ul.o());
        float M2 = ul.M(13.0f);
        TextPaint textPaint2 = this.y;
        textPaint2.setTextSize(M2);
        String C = df4.C(i2);
        if (TextUtils.isEmpty(C) && (e57Var = this.a.g) != null && !TextUtils.isEmpty(e57Var.e)) {
            C = new File(this.a.g.e).getName();
        }
        if (C == null) {
            C = "";
        }
        CharSequence ellipsize = TextUtils.ellipsize(C, textPaint, max, TextUtils.TruncateAt.END);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.R = new StaticLayout(ellipsize, textPaint, max, alignment, 1.0f, 0.0f, false);
        long j = i2.size;
        if (j <= 0) {
            e57 e57Var2 = this.a.g;
            j = (e57Var2 == null || TextUtils.isEmpty(e57Var2.e)) ? 0L : new File(this.a.g.e).length();
        }
        this.S = new StaticLayout(ul.j0(j, false, false), textPaint2, max, alignment, 1.0f, 0.0f, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007a, code lost:
    
        if (r6.exists() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z) {
        File L;
        e57 e57Var;
        boolean z2 = this.M;
        nvb nvbVar = this.r;
        RadialProgress2 radialProgress2 = this.E;
        if (z2) {
            radialProgress2.g(svb.cf, svb.df, svb.ef, svb.ff);
            int i = svb.Yd;
            this.W = i;
            radialProgress2.d = svb.w0(i, nvbVar);
        } else {
            radialProgress2.g(svb.Ze, svb.af, svb.ld, svb.md);
            int i2 = svb.se;
            this.W = i2;
            radialProgress2.d = svb.w0(i2, nvbVar);
        }
        boolean k = k();
        int i3 = this.n;
        if (k) {
            ss3.q(i3).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            return;
        }
        String s = df4.s(null, i());
        ql0 ql0Var = this.a;
        if (ql0Var != null && (e57Var = ql0Var.g) != null && !TextUtils.isEmpty(e57Var.e)) {
            L = new File(this.a.g.e);
        }
        if (i() == null) {
            L = null;
        } else {
            df4.H(i3);
            L = df4.L(i(), null, false, true);
            if (L == null || !L.exists()) {
                df4.H(i3);
                L = df4.L(i(), null, true, true);
            }
        }
        if (L != null && L.exists()) {
            ss3.q(i3).v(this);
            this.Q = (byte) 0;
            radialProgress2.setIcon(this.M ? 4 : 5, false, z);
        } else {
            if (TextUtils.isEmpty(s)) {
                return;
            }
            ss3.q(i3).a(s, null, this);
            if (!df4.H(i3).U(s)) {
                this.Q = (byte) 1;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(2, false, z);
            } else {
                this.Q = (byte) 2;
                Float s2 = rr5.z().s(s);
                radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(3, true, z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O = true;
        this.E.m(this);
        this.F.I();
        n(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O = false;
        this.F.K();
        ss3.q(this.n).v(this);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        ttb textSelectionHelper;
        if (i() != null) {
            boolean z = this.M;
            nvb nvbVar = this.r;
            if (z && !this.F.h(canvas, null)) {
                int w0 = svb.w0(svb.xe, nvbVar);
                Paint paint = this.w;
                paint.setColor(w0);
                canvas.drawRoundRect(this.L, ul.M(10.0f), ul.M(86.0f) + this.L, ul.M(96.0f), ul.M(6.0f), ul.M(6.0f), paint);
            }
            this.E.draw(canvas);
            if (this.M) {
                i = this.L;
                f = 97.0f;
            } else {
                i = this.K;
                f = 54.0f;
            }
            int M = ul.M(f) + i;
            this.x.setColor(svb.w0(svb.ue, nvbVar));
            int M2 = ul.M(12.0f);
            if (this.R != null) {
                canvas.save();
                canvas.translate(M, M2);
                this.R.draw(canvas);
                canvas.restore();
            }
            this.y.setColor(svb.w0(svb.ee, nvbVar));
            StaticLayout staticLayout = this.R;
            int M3 = ul.M(2.0f) + M2 + (staticLayout == null ? 0 : staticLayout.getHeight());
            if (this.S != null) {
                canvas.save();
                canvas.translate(M, M3);
                this.S.draw(canvas);
                canvas.restore();
            }
            if (this.T == null || !(getParent() instanceof RecyclerView) || (textSelectionHelper = this.T.a.getTextSelectionHelper()) == null || !textSelectionHelper.w()) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(ul.M(8.0f) + (this.N ? 0 : this.c), ul.M(2.0f), (getWidth() - (this.N ? this.c : 0)) - ul.M(8.0f), ul.M(this.M ? 104.0f : 64.0f), ul.M(8.0f), ul.M(8.0f), this.s);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.N;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.G.g(i6, i5, i3 - i, ul.M(this.M ? 106.0f : 66.0f));
        l();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.N;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, ul.M(this.M ? 106.0f : 66.0f) + this.G.h(i4, i3, size));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Object[] objArr;
        k97 k97Var;
        if (motionEvent.getX() >= this.L && motionEvent.getX() <= getWidth() - ul.M(12.0f) && motionEvent.getY() >= ul.M(10.0f)) {
            if (motionEvent.getY() <= ul.M(this.M ? 96.0f : 54.0f)) {
                objArr = true;
                if (motionEvent.getActionMasked() != 0 && objArr == true) {
                    this.P = true;
                    return true;
                }
                if (motionEvent.getActionMasked() == 1 || !this.P) {
                    if (motionEvent.getActionMasked() == 3) {
                        this.P = false;
                    }
                    if (this.P && !super.onTouchEvent(motionEvent)) {
                        return false;
                    }
                } else {
                    this.P = false;
                    if (objArr != false) {
                        playSoundEffect(0);
                        if (k()) {
                            jp9 jp9Var = this.T;
                            if (jp9Var != null) {
                                ql0 ql0Var = this.a;
                                op9 op9Var = jp9Var.a;
                                rq9 rq9Var = (rq9) op9Var.i4.remove(ql0Var.g);
                                if (rq9Var != null) {
                                    rq9Var.b();
                                }
                                co9 co9Var = op9Var.S3;
                                if (co9Var != null) {
                                    co9Var.d();
                                }
                                op9Var.u3.remove(ql0Var);
                                op9Var.h3.O(true);
                                co9 co9Var2 = op9Var.S3;
                                if (co9Var2 != null) {
                                    co9Var2.h();
                                }
                                op9Var.q3.onContentChanged();
                            }
                        } else {
                            byte b = this.Q;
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
                                if (activity != null && (k97Var = this.U) != null) {
                                    ul.t2(k97Var, activity, this.r, false);
                                }
                            } else {
                                RadialProgress2 radialProgress2 = this.E;
                                int i = this.n;
                                if (b == 1 && i() != null) {
                                    jp9 jp9Var2 = this.T;
                                    k97 k97Var2 = jp9Var2 != null ? jp9Var2.a.r3 : null;
                                    df4 H = df4.H(i);
                                    TLRPC.Document i2 = i();
                                    if (k97Var2 == null) {
                                        k97Var2 = this.U;
                                    }
                                    H.Z(i2, k97Var2, 1, 1);
                                    this.Q = (byte) 2;
                                    radialProgress2.setIcon(3, true, true);
                                } else if (this.Q == 2 && i() != null) {
                                    df4.H(i).g(i());
                                    this.Q = (byte) 1;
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
        if (this.P) {
        }
        return true;
    }

    @Override // kvb
    public final void updateColors() {
        this.s.setColor(svb.w0(svb.lg, this.r));
        km9 km9Var = this.G;
        if (km9Var != null) {
            km9Var.a();
        }
    }

    @Override // qs3
    public final void m(long j, long j2) {
    }
}
