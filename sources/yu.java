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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yu extends View implements it3, ewb {
    public int E;
    public int F;
    public int G;
    public int H;
    public byte I;
    public boolean J;
    public final int K;
    public TL_iv.pageBlockAudio L;
    public TLRPC.Document M;
    public ab7 N;
    public final gp5 a;
    public final ay b;
    public yw c;
    public yw d;
    public final RadialProgress2 e;
    public final p7a f;
    public boolean h;
    public int n;
    public final int r;
    public int s;
    public String w;
    public yw x;
    public StaticLayout y;

    public yu(Activity activity, gp5 gp5Var, ay ayVar) {
        super(activity);
        this.r = bm.M(58.0f);
        this.a = gp5Var;
        this.b = ayVar;
        RadialProgress2 radialProgress2 = new RadialProgress2(this, null);
        this.e = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(24.0f));
        this.K = kt3.q(((o) gp5Var).Y).k();
        p7a p7aVar = new p7a(this);
        this.f = p7aVar;
        p7aVar.h = new m0(this, (byte) 19);
    }

    private int getIconForCurrentState() {
        byte b = this.I;
        if (b == 1) {
            return 1;
        }
        if (b == 2) {
            return 2;
        }
        return b == 3 ? 3 : 0;
    }

    @Override // it3
    public final void C(boolean z) {
        a(true);
    }

    @Override // it3
    public final void O(String str) {
        this.e.n(true, 1.0f);
        a(true);
    }

    public final void a(boolean z) {
        int i = ((o) this.a).Y;
        String s = wf4.s(null, this.M);
        wf4.H(i);
        boolean exists = wf4.L(this.M, null, true, true).exists();
        boolean isEmpty = TextUtils.isEmpty(s);
        RadialProgress2 radialProgress2 = this.e;
        if (isEmpty) {
            radialProgress2.setIcon(4, false, false);
            return;
        }
        if (exists) {
            kt3.q(i).v(this);
            boolean H = MediaController.y().H(this.N);
            if (!H || (H && MediaController.y().G())) {
                this.I = (byte) 0;
            } else {
                this.I = (byte) 1;
            }
            radialProgress2.setIcon(getIconForCurrentState(), false, z);
        } else {
            kt3.q(i).a(s, null, this);
            if (wf4.H(i).U(s)) {
                this.I = (byte) 3;
                Float s2 = rt5.z().s(s);
                if (s2 != null) {
                    radialProgress2.n(z, s2.floatValue());
                } else {
                    radialProgress2.n(z, 0.0f);
                }
                radialProgress2.setIcon(getIconForCurrentState(), true, z);
            } else {
                this.I = (byte) 2;
                radialProgress2.n(z, 0.0f);
                radialProgress2.setIcon(getIconForCurrentState(), false, z);
            }
        }
        b();
    }

    public final void b() {
        ab7 ab7Var;
        int i;
        if (this.M == null || (ab7Var = this.N) == null) {
            return;
        }
        p7a p7aVar = this.f;
        if (!p7aVar.e) {
            p7aVar.g(ab7Var.b0);
        }
        if (!MediaController.y().H(this.N)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.M.attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.M.attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.N.i0;
        }
        String h0 = bm.h0(i, false, false);
        String str = this.w;
        if (str == null || !str.equals(h0)) {
            this.w = h0;
            TextPaint textPaint = o.g1;
            textPaint.setTextSize(bm.M(16.0f));
            this.y = new StaticLayout(h0, textPaint, (int) Math.ceil(textPaint.measureText(h0)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        TextPaint textPaint2 = o.g1;
        ((o) this.a).getClass();
        textPaint2.setColor(cyb.v0(null, cyb.A6, false));
        invalidate();
    }

    public ab7 getMessageObject() {
        return this.N;
    }

    @Override // it3
    public int getObserverTag() {
        return this.K;
    }

    @Override // it3
    public final void i(long j, long j2) {
        this.e.n(true, Math.min(1.0f, j / j2));
        if (this.I != 3) {
            a(true);
        }
    }

    @Override // ewb
    public final void j(ArrayList arrayList) {
        yw ywVar = this.x;
        if (ywVar != null) {
            arrayList.add(ywVar);
        }
        yw ywVar2 = this.c;
        if (ywVar2 != null) {
            arrayList.add(ywVar2);
        }
        yw ywVar3 = this.d;
        if (ywVar3 != null) {
            arrayList.add(ywVar3);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        yw ywVar = this.x;
        if (ywVar != null) {
            ywVar.k(this);
        }
        yw ywVar2 = this.c;
        if (ywVar2 != null) {
            ywVar2.k(this);
        }
        yw ywVar3 = this.d;
        if (ywVar3 != null) {
            ywVar3.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kt3.q(((o) this.a).Y).v(this);
        yw ywVar = this.x;
        if (ywVar != null) {
            ywVar.h(this);
        }
        yw ywVar2 = this.c;
        if (ywVar2 != null) {
            ywVar2.h(this);
        }
        yw ywVar3 = this.d;
        if (ywVar3 != null) {
            ywVar3.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.L == null) {
            return;
        }
        int i = cyb.Te;
        int i2 = cyb.Ue;
        int i3 = cyb.fd;
        int i4 = cyb.gd;
        RadialProgress2 radialProgress2 = this.e;
        radialProgress2.f(i, i2, i3, i4);
        int i5 = cyb.me;
        gp5 gp5Var = this.a;
        ((o) gp5Var).getClass();
        radialProgress2.d = cyb.t0(i5);
        radialProgress2.draw(canvas);
        canvas.save();
        canvas.translate(this.E, this.F);
        int i6 = cyb.fe;
        ((o) gp5Var).getClass();
        int t0 = cyb.t0(i6);
        int i7 = cyb.ge;
        ((o) gp5Var).getClass();
        int t02 = cyb.t0(i7);
        int i8 = cyb.ie;
        ((o) gp5Var).getClass();
        int t03 = cyb.t0(i8);
        ((o) gp5Var).getClass();
        int t04 = cyb.t0(i8);
        int i9 = cyb.he;
        ((o) gp5Var).getClass();
        int t05 = cyb.t0(i9);
        p7a p7aVar = this.f;
        p7aVar.f(t0, t02, t03, t04, t05);
        p7aVar.b(canvas);
        canvas.restore();
        if (this.y != null) {
            canvas.save();
            canvas.translate(bm.M(54.0f) + this.G, bm.M(6.0f) + this.F);
            this.y.draw(canvas);
            canvas.restore();
        }
        int i10 = 0;
        if (this.x != null) {
            canvas.save();
            this.x.s = bm.M(54.0f) + this.G;
            this.x.w = this.F - bm.M(16.0f);
            yw ywVar = this.x;
            canvas.translate(ywVar.s, ywVar.w);
            o.s(gp5Var, canvas, this, 0);
            this.x.d(canvas, this);
            canvas.restore();
            i10 = 1;
        }
        yw ywVar2 = this.c;
        int i11 = this.r;
        if (ywVar2 != null) {
            canvas.save();
            yw ywVar3 = this.c;
            int i12 = this.n;
            ywVar3.s = i12;
            ywVar3.w = i11;
            canvas.translate(i12, i11);
            o.s(gp5Var, canvas, this, i10);
            this.c.d(canvas, this);
            canvas.restore();
            i10++;
        }
        if (this.d != null) {
            canvas.save();
            yw ywVar4 = this.d;
            int i13 = this.n;
            ywVar4.s = i13;
            ywVar4.w = i11 + this.s;
            canvas.translate(i13, i11 + r5);
            o.s(gp5Var, canvas, this, i10);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, gp5Var, this.L, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(hi6.M0(2131754869, null));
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
        int M2 = bm.M(54.0f);
        TL_iv.pageBlockAudio pageblockaudio = this.L;
        if (pageblockaudio != null) {
            if (pageblockaudio.level > 0) {
                M = bm.M(18.0f) + bm.M(r0 * 14);
                this.n = M;
            } else {
                M = bm.M(18.0f);
                this.n = M;
            }
            int M3 = (size - M) - bm.M(18.0f);
            int M4 = bm.M(44.0f);
            this.G = bm.M(16.0f);
            int M5 = bm.M(5.0f);
            this.H = M5;
            int i4 = this.G;
            this.e.o(i4, M5, i4 + M4, M5 + M4);
            TL_iv.pageBlockAudio pageblockaudio2 = this.L;
            yw m = o.m(this.a, this, null, pageblockaudio2.caption.text, M3, this.r, pageblockaudio2, this.b);
            this.c = m;
            if (m != null) {
                int height = this.c.d.getHeight() + bm.M(8.0f);
                this.s = height;
                M2 = ps9.v(8.0f, height, M2);
            }
            i3 = M2;
            TL_iv.pageBlockAudio pageblockaudio3 = this.L;
            yw n = o.n(this.a, this, null, pageblockaudio3.caption.credit, M3, this.r + this.s, pageblockaudio3, this.b.H ? kab.a() : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
            this.d = n;
            if (n != null) {
                i3 += this.d.d.getHeight() + bm.M(4.0f);
            }
            if (!this.h && this.L.level <= 0) {
                i3 += bm.M(8.0f);
            }
            String x1 = this.N.x1(false);
            String z1 = this.N.z1(false);
            int v = ps9.v(50.0f, this.G, M4);
            this.E = v;
            int M6 = (size - v) - bm.M(18.0f);
            if (TextUtils.isEmpty(z1) && TextUtils.isEmpty(x1)) {
                this.x = null;
                this.F = ((M4 - bm.M(30.0f)) / 2) + this.H;
            } else {
                SpannableStringBuilder spannableStringBuilder = (TextUtils.isEmpty(z1) || TextUtils.isEmpty(x1)) ? !TextUtils.isEmpty(z1) ? new SpannableStringBuilder(z1) : new SpannableStringBuilder(x1) : new SpannableStringBuilder(io4.p(x1, " - ", z1));
                if (!TextUtils.isEmpty(x1)) {
                    spannableStringBuilder.setSpan(new dic(bm.o()), 0, x1.length(), 18);
                }
                CharSequence ellipsize = TextUtils.ellipsize(spannableStringBuilder, cyb.I2, M6, TextUtils.TruncateAt.END);
                yw ywVar = new yw(this.a);
                this.x = ywVar;
                ywVar.d = new StaticLayout(ellipsize, o.g1, M6, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.x.n = this.L;
                this.F = bm.M(11.0f) + ((M4 - bm.M(30.0f)) / 2) + this.H;
            }
            this.f.h(M6, bm.M(30.0f));
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        if (r1 <= (bm.M(48.0f) + r0)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        r18.J = true;
        invalidate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        if (r18.I == 0) goto L23;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.f.e(motionEvent.getX() - this.E, motionEvent.getY() - this.F, motionEvent.getAction())) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.I != -1) {
                if (x >= this.G && x <= bm.M(48.0f) + r2) {
                    if (y >= this.H) {
                    }
                }
            }
        } else if (motionEvent.getAction() == 1) {
            if (this.J) {
                this.J = false;
                playSoundEffect(0);
                int i = ((o) this.a).Y;
                byte b = this.I;
                ay ayVar = this.b;
                RadialProgress2 radialProgress2 = this.e;
                if (b == 0) {
                    if (ayVar != null && MediaController.y().m0(ayVar.w, this.N, 0L, false, null, 0L)) {
                        this.I = (byte) 1;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.y().P(this.N, true)) {
                        this.I = (byte) 0;
                        radialProgress2.setIcon(getIconForCurrentState(), false, true);
                        invalidate();
                    }
                } else if (b == 2) {
                    radialProgress2.n(false, 0.0f);
                    wf4.H(i).Z(this.M, ayVar == null ? null : ayVar.F, 1, 1);
                    this.I = (byte) 3;
                    radialProgress2.setIcon(getIconForCurrentState(), true, true);
                    invalidate();
                } else if (b == 3) {
                    wf4.H(i).g(this.M);
                    this.I = (byte) 2;
                    radialProgress2.setIcon(getIconForCurrentState(), false, true);
                    invalidate();
                }
                invalidate();
            }
        } else if (motionEvent.getAction() == 3) {
            this.J = false;
        }
        if (!this.J) {
            if (!o.i(this.a, this.b, motionEvent, this, this.c, this.n, this.r)) {
                if (!o.i(this.a, this.b, motionEvent, this, this.d, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // it3
    public final void m(long j, long j2) {
    }
}
