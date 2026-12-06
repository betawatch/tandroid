// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class zl9 extends bm9 implements kvb, stb, lm9, ut7, qs3 {
    public final int E;
    public int F;
    public final int G;
    public final int H;
    public boolean I;
    public int J;
    public int K;
    public int L;
    public StaticLayout M;
    public StaticLayout N;
    public String O;
    public ip9 P;
    public k97 Q;
    public TLRPC.Document R;
    public byte S;
    public boolean T;
    public boolean U;
    public final km9 V;
    public boolean W;
    public final int n;
    public final nvb r;
    public final Paint s;
    public final TextPaint w;
    public final RadialProgress2 x;
    public final u5a y;

    public zl9(int i, nvb nvbVar, Context context) {
        super(context);
        this.s = new Paint(1);
        this.w = new TextPaint(1);
        this.F = ul.M(16.0f);
        int M = ul.M(10.0f);
        this.G = M;
        int M2 = ul.M(44.0f);
        this.H = M2;
        this.n = i;
        this.r = nvbVar;
        setWillNotDraw(false);
        this.E = ss3.q(i).k();
        RadialProgress2 radialProgress2 = new RadialProgress2(this, nvbVar);
        this.x = radialProgress2;
        radialProgress2.setCircleRadius(ul.M(24.0f));
        int i2 = this.F;
        radialProgress2.p(i2, M, i2 + M2, M2 + M);
        u5a u5aVar = new u5a(this);
        this.y = u5aVar;
        u5aVar.h = new cp8(this, (byte) 7);
        setMinimumHeight(ul.M(66.0f));
        km9 km9Var = new km9(context, nvbVar, new n59(this, (byte) 5));
        this.V = km9Var;
        addView(km9Var.a, n0f.e(-2, -2, 51));
        updateColors();
    }

    private TLRPC.Document getDisplayDocument() {
        e57 e57Var;
        ql0 ql0Var = this.a;
        if (ql0Var == null || (e57Var = ql0Var.g) == null) {
            return null;
        }
        TLRPC.Document document = e57Var.h;
        return document != null ? document : e57Var.i;
    }

    private int getIconForCurrentState() {
        if (!l()) {
            byte b = this.S;
            if (b == 1) {
                return 1;
            }
            if (b == 2) {
                return 2;
            }
            if (b != 3) {
                return 0;
            }
        }
        return 3;
    }

    @Override // qs3
    public final void C(boolean z) {
        o(true);
    }

    @Override // qs3
    public final void O(String str) {
        this.x.o(true, 1.0f);
        o(true);
    }

    @Override // lm9
    public final boolean a(int i, int i2) {
        return this.V.f(i, i2);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.lg));
    }

    @Override // lm9
    public final void b() {
        this.V.i();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k97 k97Var;
        k97 k97Var2 = this.Q;
        if (k97Var2 == null || i2 != this.n) {
            return;
        }
        if (i == yt7.j2 || i == yt7.h2 || i == yt7.i2) {
            o(true);
            return;
        }
        if (i == yt7.g2) {
            if (k97Var2.f1() != ((Integer) objArr[0]).intValue() || (k97Var = MediaController.z().v0) == null) {
                return;
            }
            k97 k97Var3 = this.Q;
            k97Var3.b0 = k97Var.b0;
            k97Var3.i0 = k97Var.i0;
            k97Var3.j0 = k97Var.j0;
            p();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.V.c(canvas);
    }

    @Override // bm9
    public final void e(int i) {
        int M = ul.M(16.0f);
        if (this.I) {
            i = 0;
        }
        int i2 = M + i;
        this.F = i2;
        int i3 = this.H;
        int i4 = this.G;
        this.x.p(i2, i4, i2 + i3, i3 + i4);
        requestLayout();
        invalidate();
    }

    public final TLRPC.TL_documentAttributeAudio g() {
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument == null) {
            return null;
        }
        for (int i = 0; i < displayDocument.attributes.size(); i++) {
            if (displayDocument.attributes.get(i) instanceof TLRPC.TL_documentAttributeAudio) {
                return (TLRPC.TL_documentAttributeAudio) displayDocument.attributes.get(i);
            }
        }
        return null;
    }

    @Override // lm9
    public en9 getCaptionEditText() {
        return this.V.a;
    }

    @Override // qs3
    public int getObserverTag() {
        return this.E;
    }

    @Override // lm9
    public ql0 getRow() {
        return this.a;
    }

    @Override // qs3
    public final void h(long j, long j2) {
        this.x.o(true, Math.min(1.0f, j2 <= 0 ? 0.0f : j / j2));
        if (this.S != 3) {
            o(true);
        }
    }

    public final void i(ql0 ql0Var, ip9 ip9Var) {
        e57 e57Var;
        this.a = ql0Var;
        this.P = ip9Var;
        if (ql0Var != null && ql0Var.g == null) {
            ql0Var.g = new e57();
        }
        this.I = fg6.a0;
        c(ql0Var);
        this.V.b();
        TLRPC.Document displayDocument = getDisplayDocument();
        if (displayDocument != this.R) {
            this.R = displayDocument;
            this.Q = null;
            this.O = null;
            this.N = null;
        }
        if (k() && this.Q == null && displayDocument != null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = -Long.valueOf(displayDocument.id).hashCode();
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            int i = this.n;
            long e = uic.h(i).e();
            peer.user_id = e;
            tL_peerUser.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = displayDocument;
            tL_message.flags |= 768;
            ql0 ql0Var2 = this.a;
            if (ql0Var2 != null && (e57Var = ql0Var2.g) != null && !TextUtils.isEmpty(e57Var.e)) {
                tL_message.attachPath = this.a.g.e;
            }
            this.Q = new k97(i, tL_message, false, true);
        }
        n();
        if (this.U) {
            o(false);
        }
        requestLayout();
        invalidate();
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        this.V.e(arrayList);
    }

    public final boolean k() {
        e57 e57Var;
        ql0 ql0Var = this.a;
        return (ql0Var == null || (e57Var = ql0Var.g) == null || !e57Var.b()) ? false : true;
    }

    public final boolean l() {
        e57 e57Var;
        ql0 ql0Var = this.a;
        return (ql0Var == null || (e57Var = ql0Var.g) == null || !e57Var.a()) ? false : true;
    }

    public final void n() {
        int M = ul.M(50.0f) + this.F;
        int i = this.H;
        this.J = M + i;
        this.L = Math.max(0, (((getMeasuredWidth() > 0 ? getMeasuredWidth() : ul.q.x) - this.J) - ul.M(16.0f)) - (this.I ? this.c : 0));
        k97 k97Var = this.Q;
        String x1 = k97Var != null ? k97Var.x1(false) : g() != null ? g().performer : null;
        k97 k97Var2 = this.Q;
        String z1 = k97Var2 != null ? k97Var2.z1(false) : g() != null ? g().title : null;
        boolean isEmpty = TextUtils.isEmpty(z1);
        int i2 = this.G;
        if (isEmpty && TextUtils.isEmpty(x1)) {
            this.M = null;
            this.K = ((i - ul.M(30.0f)) / 2) + i2;
        } else {
            SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(z1) || TextUtils.isEmpty(x1)) ? !TextUtils.isEmpty(z1) ? new SpannableStringBuilder(z1) : new SpannableStringBuilder(x1) : new SpannableStringBuilder(xg4.p(x1, " - ", z1));
            if (!TextUtils.isEmpty(x1)) {
                spannableStringBuilder.setSpan(new vfc(ul.o()), 0, x1.length(), 18);
            }
            float M2 = ul.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M2);
            this.M = new StaticLayout(TextUtils.ellipsize(spannableStringBuilder, textPaint, this.L, TextUtils.TruncateAt.END), textPaint, ul.M(50.0f) + this.L, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.K = ul.M(11.0f) + ((i - ul.M(30.0f)) / 2) + i2;
        }
        this.y.h(this.L, ul.M(30.0f));
    }

    public final void o(boolean z) {
        File L;
        e57 e57Var;
        int i = svb.Ze;
        int i2 = svb.af;
        int i3 = svb.ld;
        int i4 = svb.md;
        RadialProgress2 radialProgress2 = this.x;
        radialProgress2.g(i, i2, i3, i4);
        radialProgress2.d = svb.w0(svb.se, this.r);
        this.W = true;
        boolean l = l();
        int i5 = this.n;
        if (l) {
            ss3.q(i5).v(this);
            radialProgress2.o(z, this.a.g.f);
            radialProgress2.setIcon(3, false, z);
            p();
            return;
        }
        TLRPC.Document document = k() ? this.a.g.h : null;
        String s = df4.s(null, document);
        ql0 ql0Var = this.a;
        boolean z2 = (ql0Var == null || (e57Var = ql0Var.g) == null || TextUtils.isEmpty(e57Var.e) || !new File(this.a.g.e).exists()) ? false : true;
        if (document == null) {
            L = null;
        } else {
            df4.H(i5);
            L = df4.L(document, null, true, true);
        }
        boolean z3 = z2 || (L != null && L.exists());
        if (TextUtils.isEmpty(s)) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (z3) {
            ss3.q(i5).v(this);
            this.S = (!MediaController.z().H(this.Q) || MediaController.z().G()) ? (byte) 0 : (byte) 1;
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            ss3.q(i5).a(s, null, this);
            if (df4.H(i5).U(s)) {
                this.S = (byte) 3;
                Float s2 = rr5.z().s(s);
                radialProgress2.o(z, s2 != null ? s2.floatValue() : 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            } else {
                this.S = (byte) 2;
                radialProgress2.o(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            }
        }
        p();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.U = true;
        this.x.m(this);
        this.y.s = this;
        o(false);
        int i = this.n;
        yt7.f(i).b(this, yt7.j2);
        yt7.f(i).b(this, yt7.h2);
        yt7.f(i).b(this, yt7.i2);
        yt7.f(i).b(this, yt7.g2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U = false;
        int i = this.n;
        ss3.q(i).v(this);
        yt7.f(i).n(this, yt7.j2);
        yt7.f(i).n(this, yt7.h2);
        yt7.f(i).n(this, yt7.i2);
        yt7.f(i).n(this, yt7.g2);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ttb textSelectionHelper;
        if (getDisplayDocument() != null) {
            this.x.draw(canvas);
            int i = svb.le;
            nvb nvbVar = this.r;
            int w0 = svb.w0(i, nvbVar);
            int w02 = svb.w0(svb.me, nvbVar);
            int i2 = svb.oe;
            int w03 = svb.w0(i2, nvbVar);
            int w04 = svb.w0(i2, nvbVar);
            int w05 = svb.w0(svb.ne, nvbVar);
            u5a u5aVar = this.y;
            u5aVar.f(w0, w02, w03, w04, w05);
            if (!l()) {
                canvas.save();
                canvas.translate(this.J, this.K);
                u5aVar.b(canvas);
                canvas.restore();
            }
            int w06 = svb.w0(svb.ee, nvbVar);
            TextPaint textPaint = this.w;
            textPaint.setColor(w06);
            if (this.N != null) {
                canvas.save();
                canvas.translate(ul.M(54.0f) + this.F, ul.M(6.0f) + this.K);
                this.N.draw(canvas);
                canvas.restore();
            }
            if (this.M != null) {
                textPaint.setColor(svb.w0(svb.G6, nvbVar));
                canvas.save();
                canvas.translate(ul.M(54.0f) + this.F, this.K - ul.M(16.0f));
                this.M.draw(canvas);
                canvas.restore();
            }
            ip9 ip9Var = this.P;
            if (ip9Var == null || (textSelectionHelper = ip9Var.a.getTextSelectionHelper()) == null || !textSelectionHelper.w() || !(getParent() instanceof RecyclerView)) {
                return;
            }
            ((RecyclerView) getParent()).getClass();
            int S = RecyclerView.S(this);
            if (S < 0 || S <= textSelectionHelper.p0 || S > textSelectionHelper.s0) {
                return;
            }
            canvas.drawRoundRect(ul.M(8.0f) + (this.I ? 0 : this.c), ul.M(2.0f), (getWidth() - (this.I ? this.c : 0)) - ul.M(8.0f), ul.M(64.0f), ul.M(8.0f), ul.M(8.0f), this.s);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.I;
        int i5 = this.c;
        int i6 = 0;
        if (!z2) {
            i6 = i5;
            i5 = 0;
        }
        this.V.g(i6, i5, i3 - i, ul.M(66.0f));
        n();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        boolean z = this.I;
        int i3 = this.c;
        int i4 = 0;
        if (!z) {
            i4 = i3;
            i3 = 0;
        }
        setMeasuredDimension(size, ul.M(66.0f) + this.V.h(i4, i3, size));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (!l()) {
            if (this.y.e(x - this.J, y - this.K, actionMasked)) {
                if (actionMasked == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                invalidate();
                return true;
            }
        }
        if (actionMasked == 0) {
            if (x >= this.F) {
                int i = this.H;
                if (x <= r0 + i) {
                    if (y >= this.G && y <= r0 + i) {
                        this.T = true;
                        invalidate();
                        return true;
                    }
                }
            }
        } else if (actionMasked == 1) {
            if (this.T) {
                this.T = false;
                playSoundEffect(0);
                if (l()) {
                    ip9 ip9Var = this.P;
                    if (ip9Var != null) {
                        ql0 ql0Var = this.a;
                        op9 op9Var = ip9Var.a;
                        ArrayList arrayList = op9Var.u3;
                        rq9 rq9Var = (rq9) op9Var.i4.remove(ql0Var.g);
                        if (rq9Var != null) {
                            rq9Var.b();
                        }
                        int indexOf = arrayList.indexOf(ql0Var);
                        if (indexOf >= 0) {
                            co9 co9Var = op9Var.S3;
                            if (co9Var != null) {
                                co9Var.d();
                            }
                            arrayList.remove(indexOf);
                            op9Var.h3.O(true);
                            co9 co9Var2 = op9Var.S3;
                            if (co9Var2 != null) {
                                co9Var2.h();
                            }
                        }
                        op9Var.q3.onContentChanged();
                    }
                } else if (this.Q != null) {
                    TLRPC.Document document = k() ? this.a.g.h : null;
                    byte b = this.S;
                    RadialProgress2 radialProgress2 = this.x;
                    if (b == 0) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(this.Q);
                        if (MediaController.z().q0(arrayList2, this.Q, 0L, false, null, 0L)) {
                            this.S = (byte) 1;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (b != 1) {
                        int i2 = this.n;
                        if (b == 2) {
                            radialProgress2.o(false, 0.0f);
                            df4.H(i2).Z(document, this.Q, 1, 1);
                            this.S = (byte) 3;
                            radialProgress2.setIcon(getIconForCurrentState(), true, true);
                            invalidate();
                        } else if (b == 3) {
                            df4.H(i2).g(document);
                            this.S = (byte) 2;
                            radialProgress2.setIcon(getIconForCurrentState(), false, true);
                            invalidate();
                        }
                    } else if (MediaController.z().U(this.Q, true)) {
                        this.S = (byte) 0;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 3) {
            this.T = false;
        }
        return this.T || super.onTouchEvent(motionEvent);
    }

    public final void p() {
        double d;
        int i;
        k97 k97Var;
        if (!l() && (k97Var = this.Q) != null) {
            u5a u5aVar = this.y;
            if (!u5aVar.e) {
                u5aVar.g(k97Var.b0);
            }
        }
        if (l()) {
            if (g() != null) {
                d = g().duration;
                i = (int) d;
            }
            i = 0;
        } else if (this.Q == null || !MediaController.z().H(this.Q)) {
            TLRPC.TL_documentAttributeAudio g = g();
            if (g != null) {
                d = g.duration;
                i = (int) d;
            }
            i = 0;
        } else {
            i = this.Q.i0;
        }
        String h0 = ul.h0(i, false, false);
        String str = this.O;
        if (str == null || !str.equals(h0)) {
            this.O = h0;
            float M = ul.M(16.0f);
            TextPaint textPaint = this.w;
            textPaint.setTextSize(M);
            this.N = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        invalidate();
    }

    @Override // kvb
    public final void updateColors() {
        RadialProgress2 radialProgress2;
        int i = svb.lg;
        nvb nvbVar = this.r;
        this.s.setColor(svb.w0(i, nvbVar));
        km9 km9Var = this.V;
        if (km9Var != null) {
            km9Var.a();
        }
        try {
            if (this.W && (radialProgress2 = this.x) != null) {
                radialProgress2.d = svb.w0(svb.se, nvbVar);
            }
            if (getBackground() instanceof vn9) {
                ((vn9) getBackground()).a(svb.w0(svb.d6, nvbVar));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // qs3
    public final void m(long j, long j2) {
    }
}
