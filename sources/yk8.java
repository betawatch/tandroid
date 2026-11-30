// default package

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yk8 extends jf0 implements b1a, tq3, hqb {
    public byte E;
    public int F;
    public int G;
    public boolean H;
    public StaticLayout I;
    public int J;
    public int K;
    public int L;
    public boolean f;
    public y57 h;
    public int n;
    public TextPaint r;
    public c1a s;
    public by8 w;
    public int x;
    public int y;

    public final void A() {
        int i;
        TextPaint textPaint = this.r;
        y57 y57Var = this.h;
        if (y57Var == null) {
            return;
        }
        c1a c1aVar = this.s;
        if (!c1aVar.e) {
            c1aVar.g(y57Var.b0);
        }
        if (!MediaController.z().H(this.h)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.h.F0().attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.h.F0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.h.i0;
        }
        String h0 = gl.h0(i, true, false);
        this.K = (int) Math.ceil(textPaint.measureText(h0));
        this.I = new StaticLayout(h0, textPaint, this.K, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // tq3
    public final void B(boolean z) {
        y();
    }

    @Override // tq3
    public final void M(String str) {
        y();
    }

    @Override // b1a
    public final void g(float f) {
        y57 y57Var = this.h;
        if (y57Var == null) {
            return;
        }
        y57Var.b0 = f;
        MediaController.z().l0(this.h, f);
    }

    public final y57 getMessageObject() {
        return this.h;
    }

    @Override // tq3
    public int getObserverTag() {
        return this.L;
    }

    @Override // tq3
    public final void i(long j, long j2) {
        this.w.a(Math.min(1.0f, j / j2));
        if (this.E != 3) {
            y();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vq3.q(this.n).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.h != null) {
            if (!this.f) {
                requestLayout();
                return;
            }
            Point point = gl.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            pqb.q3.o((int) getY(), i2, i);
            y47 y47Var = pqb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (y47Var != null) {
                y47Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            pqb.q3.draw(canvas);
            if (this.h == null) {
                return;
            }
            canvas.save();
            byte b = this.E;
            if (b == 0 || b == 1) {
                canvas.translate(this.x, this.y);
                this.s.b(canvas);
            } else {
                canvas.translate(gl.M(12.0f) + this.x, this.y);
                by8 by8Var = this.w;
                float f = by8Var.e / 2;
                float f2 = by8Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, by8Var.d, f2 + f, by8Var.a);
                float f3 = by8Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, by8Var.c * by8Var.d, f2 + f3, by8Var.b);
            }
            canvas.restore();
            byte b2 = this.E;
            this.r.setColor(-6182221);
            Drawable drawable = pqb.U4[b2][this.H ? 1 : 0];
            int M = gl.M(36.0f);
            jf0.u(((M - drawable.getIntrinsicWidth()) / 2) + this.F, ((M - drawable.getIntrinsicHeight()) / 2) + this.G, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.J, gl.M(18.0f));
            this.I.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        by8 by8Var = this.w;
        if (this.h != null) {
            this.x = gl.M(54.0f);
            this.F = gl.M(10.0f);
            this.J = (getMeasuredWidth() - this.K) - gl.M(16.0f);
            this.s.h((getMeasuredWidth() - gl.M(70.0f)) - this.K, gl.M(30.0f));
            by8Var.d = (getMeasuredWidth() - gl.M(94.0f)) - this.K;
            by8Var.e = gl.M(30.0f);
            this.y = gl.M(13.0f);
            this.G = gl.M(10.0f);
            A();
            if (z || !this.f) {
                this.f = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(56.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0129, code lost:
    
        if (r1 <= (r0 + r4)) goto L58;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        boolean e = this.s.e(motionEvent.getX() - this.x, motionEvent.getY() - this.y, motionEvent.getAction());
        if (e) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return e;
        }
        int M = gl.M(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.F && x <= r5 + M) {
                if (y >= this.G && y <= r0 + M) {
                    this.H = true;
                    invalidate();
                    e = true;
                }
            }
        } else if (this.H) {
            if (motionEvent.getAction() == 1) {
                this.H = false;
                playSoundEffect(0);
                byte b = this.E;
                if (b == 0) {
                    boolean W = MediaController.z().W(this.h);
                    if (!this.h.N3()) {
                        TLRPC.Message message = this.h.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            ce7.s1(this.n).z3(this.h);
                            this.h.k.media_unread = false;
                        }
                    }
                    if (W) {
                        this.E = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.z().V(this.h, true)) {
                        this.E = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    tc4.H(this.n).Y(this.h.F0(), this.h, 1, 0);
                    this.E = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    tc4.H(this.n).g(this.h.F0());
                    this.E = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.H = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.F && x <= r3 + M) {
                    if (y >= this.G) {
                    }
                }
                this.H = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public void setMessageObject(y57 y57Var) {
        if (this.h != y57Var) {
            this.n = y57Var.K1;
            c1a c1aVar = this.s;
            int i = pqb.le;
            int w0 = pqb.w0(null, i, false);
            int w02 = pqb.w0(null, i, false);
            int i2 = pqb.oe;
            c1aVar.f(w0, w02, pqb.w0(null, i2, false), pqb.w0(null, i2, false), pqb.w0(null, pqb.ne, false));
            by8 by8Var = this.w;
            by8Var.a.setColor(-2497813);
            by8Var.b.setColor(-7944712);
            this.h = y57Var;
            this.f = false;
            requestLayout();
        }
        y();
    }

    @Override // hqb
    public final void updateColors() {
        try {
            c1a c1aVar = this.s;
            if (c1aVar == null || this.h == null) {
                return;
            }
            int i = pqb.le;
            int w0 = pqb.w0(null, i, false);
            int w02 = pqb.w0(null, i, false);
            int i2 = pqb.oe;
            c1aVar.f(w0, w02, pqb.w0(null, i2, false), pqb.w0(null, i2, false), pqb.w0(null, pqb.ne, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void y() {
        by8 by8Var = this.w;
        String S0 = this.h.S0();
        tc4.H(this.n);
        boolean exists = tc4.N(this.h.k, false, true).exists();
        int i = this.n;
        if (exists) {
            vq3.q(i).v(this);
            boolean H = MediaController.z().H(this.h);
            if (!H || (H && MediaController.z().G())) {
                this.E = (byte) 0;
            } else {
                this.E = (byte) 1;
            }
            by8Var.a(0.0f);
        } else {
            vq3.q(i).a(S0, null, this);
            if (tc4.H(this.n).T(S0)) {
                this.E = (byte) 3;
                Float s = ho5.z().s(S0);
                if (s != null) {
                    by8Var.a(s.floatValue());
                } else {
                    by8Var.a(0.0f);
                }
            } else {
                this.E = (byte) 2;
                by8Var.a(0.0f);
            }
        }
        A();
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // b1a
    public final void h(float f) {
    }

    @Override // tq3
    public final void l(long j, long j2) {
    }
}
