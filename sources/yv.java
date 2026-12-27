// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.RadialProgress2;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yv extends View implements ax3, ppd {
    public int H;
    public int I;
    public int J;
    public int K;
    public byte L;
    public boolean M;
    public final int N;
    public TL_iv.pageBlockAudio O;
    public TLRPC.Document P;
    public vh7 Q;
    public final zu5 a;
    public final bz b;
    public yx c;
    public yx d;
    public final RadialProgress2 e;
    public final sga f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public yx x;
    public StaticLayout y;

    public yv(Activity activity, zu5 zu5Var, bz bzVar) {
        super(activity);
        this.r = an.M(58.0f);
        this.a = zu5Var;
        this.b = bzVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(an.M(24.0f));
        this.N = cx3.q(((o) zu5Var).b0).k();
        sga sgaVar = new sga(this);
        this.f = sgaVar;
        sgaVar.h = new l0(this, (byte) 21);
    }

    private int getIconForCurrentState() {
        byte b = this.L;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 3 ? 3 : 0;
    }

    @Override // ax3
    public final void F(boolean z) {
        a(true);
    }

    @Override // ax3
    public final void S(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).b0;
        String t = hk4.t(null, this.P);
        hk4.I(i);
        boolean exists = hk4.M(this.P, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(t);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            cx3.q(i).v(this);
            boolean H = MediaController.x().H(this.Q);
            if (!H || (H && MediaController.x().G())) {
                this.L = (byte) 0;
            } else {
                this.L = (byte) 1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            cx3.q(i).a(t, null, this);
            if (hk4.I(i).V(t)) {
                this.L = (byte) 3;
                Float s = nz5.z().s(t);
                if (s != null) {
                    radialProgress2.n(z, s.floatValue());
                } else {
                    radialProgress2.n(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            } else {
                this.L = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            }
        }
        b();
    }

    public final void b() {
        vh7 vh7Var;
        int i;
        if (this.P == null || (vh7Var = this.Q) == null) {
            return;
        }
        sga sgaVar = this.f;
        if (!sgaVar.e) {
            sgaVar.g(vh7Var.b0);
        }
        if (!MediaController.x().H(this.Q)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.P.attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.P.attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.Q.i0;
        }
        String h0 = an.h0(i, false, false);
        String str = this.w;
        if (str == null || !str.equals(h0)) {
            this.w = h0;
            TextPaint textPaint = o.j1;
            textPaint.setTextSize(an.M(16.0f));
            this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        TextPaint textPaint2 = o.j1;
        ((o) this.a).getClass();
        textPaint2.setColor(ord.v0(null, ord.A6, false));
        invalidate();
    }

    @Override // ppd
    public final void g(ArrayList arrayList) {
        yx yxVar = this.x;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        yx yxVar2 = this.c;
        if (yxVar2 != null) {
            arrayList.add(yxVar2);
        }
        yx yxVar3 = this.d;
        if (yxVar3 != null) {
            arrayList.add(yxVar3);
        }
    }

    public vh7 getMessageObject() {
        return this.Q;
    }

    @Override // ax3
    public int getObserverTag() {
        return this.N;
    }

    @Override // ax3
    public final void i(long j, long j2) {
        this.e.n(true, Math.min(1.0f, j / j2));
        if (this.L != 3) {
            a(true);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        yx yxVar = this.x;
        if (yxVar != null) {
            yxVar.k(this);
        }
        yx yxVar2 = this.c;
        if (yxVar2 != null) {
            yxVar2.k(this);
        }
        yx yxVar3 = this.d;
        if (yxVar3 != null) {
            yxVar3.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cx3.q(((o) this.a).b0).v(this);
        yx yxVar = this.x;
        if (yxVar != null) {
            yxVar.h(this);
        }
        yx yxVar2 = this.c;
        if (yxVar2 != null) {
            yxVar2.h(this);
        }
        yx yxVar3 = this.d;
        if (yxVar3 != null) {
            yxVar3.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.O == null) {
            return;
        }
        int i = ord.Te;
        int i2 = ord.Ue;
        int i3 = ord.fd;
        int i4 = ord.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = ord.me;
        zu5 zu5Var = this.a;
        ((o) zu5Var).getClass();
        radialProgress2.d = ord.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.H, this.I);
        int i6 = ord.fe;
        ((o) zu5Var).getClass();
        int t0 = ord.t0(i6);
        int i7 = ord.ge;
        ((o) zu5Var).getClass();
        int t02 = ord.t0(i7);
        int i8 = ord.ie;
        ((o) zu5Var).getClass();
        int t03 = ord.t0(i8);
        ((o) zu5Var).getClass();
        int t04 = ord.t0(i8);
        int i9 = ord.he;
        ((o) zu5Var).getClass();
        int t05 = ord.t0(i9);
        sga sgaVar = this.f;
        sgaVar.f(t0, t02, t03, t04, t05);
        sgaVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(an.M(54.0f) + this.J, an.M(6.0f) + this.I);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = an.M(54.0f) + this.J;
            this.x.w = this.I - an.M(16.0f);
            yx yxVar = this.x;
            canvas.translate(yxVar.s, yxVar.w);
            o.s(zu5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        yx yxVar2 = this.c;
        int i11 = this.r;
        if (yxVar2 != null) {
            canvas.save();
            yx yxVar3 = this.c;
            int i12 = this.n;
            yxVar3.s = i12;
            yxVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(zu5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            yx yxVar4 = this.d;
            int i13 = this.n;
            yxVar4.s = i13;
            yxVar4.w = i11 + this.s;
            canvas.translate(i13, i11 + r5);
            o.s(zu5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, zu5Var, this.O, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(qo6.M0(2131754869, null));
        if (this.x != null) {
            sb.append(", ");
            sb.append(this.x.d.getText());
        }
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        int size = View.MeasureSpec.getSize(i);
        int M2 = an.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.O;
        if (pageblockaudio != null) {
            if (pageblockaudio.level > 0) {
                M = an.M(18.0f) + an.M(r0 * 14);
                this.n = M;
            } else {
                M = an.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - an.M(18.0f);
            int M4 = an.M(44.0f);
            this.J = an.M(16.0f);
            int M5 = an.M(5.0f);
            this.K = M5;
            int i4 = this.J;
            this.e.o(i4, M5, i4 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.O;
            yx m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + an.M(8.0f);
                this.s = height;
                M2 = de9.v(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.O;
            yx n = o.n(this.a, this, null, pageblockaudio3.caption.credit, M3, this.r + this.s, pageblockaudio3, this.b.K ? xjb.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + an.M(4.0f);
            }
            if (!this.h && this.O.level <= 0) {
                i3 += an.M(8.0f);
            }
            String A1 = this.Q.A1(false);
            String C1 = this.Q.C1(false);
            int v = de9.v(50.0f, this.J, M4);
            this.H = v;
            int M6 = (size - v) - an.M(18.0f);
            if (TextUtils.isEmpty(C1) && TextUtils.isEmpty(A1)) {
                this.x = null;
                this.I = ((M4 - an.M(30.0f)) / 2) + this.K;
            } else {
                SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(C1) || TextUtils.isEmpty(A1)) ? !TextUtils.isEmpty(C1) ? new SpannableStringBuilder(C1) : new SpannableStringBuilder(A1) : new SpannableStringBuilder(kl4.r(A1, " - ", C1));
                if (!TextUtils.isEmpty(A1)) {
                    spannableStringBuilder.setSpan(new ice(an.o()), 0, A1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, ord.I2, M6, TextUtils.TruncateAt.END);
                yx yxVar = new yx(this.a);
                this.x = yxVar;
                yxVar.d = new StaticLayout(ellipsize, o.j1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.O;
                this.I = an.M(11.0f) + ((M4 - an.M(30.0f)) / 2) + this.K;
            }
            this.f.h(M6, an.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r1 <= (an.M(48.0f) + r0)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        r18.M = true;
        invalidate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r18.L == 0) goto L23;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.f.e(motionEvent.getX() - this.H, motionEvent.getY() - this.I, motionEvent.getAction())) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.L != -1) {
                if (x >= this.J && x <= an.M(48.0f) + r2) {
                    if (y >= this.K) {
                    }
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.M) {
                this.M = false;
                playSoundEffect(0);
                int i = ((o) this.a).b0;
                byte b = this.L;
                bz bzVar = this.b;
                RadialProgress2 radialProgress2 = this.e;
                if (b == 0) {
                    if (bzVar != null && MediaController.x().m0(bzVar.w, this.Q, 0L, false, null, 0L)) {
                        this.L = (byte) 1;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.x().P(this.Q, true)) {
                        this.L = (byte) 0;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 2) {
                    radialProgress2.n(false, 0.0f);
                    hk4.I(i).a0(this.P, bzVar == null ? null : bzVar.I, 1, 1);
                    this.L = (byte) 3;
                    radialProgress2.setIcon(getIconForCurrentState(), true, true);
                    invalidate();
                } else if (b == 3) {
                    hk4.I(i).g(this.P);
                    this.L = (byte) 2;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
                invalidate();
            }
        } else if (motionEvent.getAction() == 3) {
            this.M = false;
        }
        if (!this.M) {
            if (!o.i(this.a, this.b, motionEvent, this, this.c, this.n, this.r)) {
                if (!o.i(this.a, this.b, motionEvent, this, this.d, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }
}
