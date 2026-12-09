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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yq8 extends rg0 implements n6a, us3, fwb {
    public int E;
    public int F;
    public boolean G;
    public StaticLayout H;
    public int I;
    public int J;
    public int K;
    public boolean e;
    public pa7 f;
    public int h;
    public TextPaint n;
    public o6a r;
    public g49 s;
    public int w;
    public int x;
    public byte y;

    @Override // us3
    public final void C(boolean z) {
        v();
    }

    @Override // us3
    public final void O(String str) {
        v();
    }

    @Override // n6a
    public final void f(float f) {
        pa7 pa7Var = this.f;
        if (pa7Var == null) {
            return;
        }
        pa7Var.b0 = f;
        MediaController.z().k0(this.f, f);
    }

    public final pa7 getMessageObject() {
        return this.f;
    }

    @Override // us3
    public int getObserverTag() {
        return this.K;
    }

    @Override // us3
    public final void h(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            v();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws3.q(this.h).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = bm.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            nwb.q3.o((int) getY(), i2, i);
            n97 n97Var = nwb.q3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (n97Var != null) {
                n97Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            nwb.q3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b == 0 || b == 1) {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            } else {
                canvas.translate(bm.M(12.0f) + this.w, this.x);
                g49 g49Var = this.s;
                float f = g49Var.e / 2;
                float f2 = g49Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, g49Var.d, f2 + f, g49Var.a);
                float f3 = g49Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, g49Var.c * g49Var.d, f2 + f3, g49Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = nwb.U4[b2][this.G ? 1 : 0];
            int M = bm.M(36.0f);
            rg0.r(((M - drawable.getIntrinsicWidth()) / 2) + this.E, ((M - drawable.getIntrinsicHeight()) / 2) + this.F, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.I, bm.M(18.0f));
            this.H.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g49 g49Var = this.s;
        if (this.f != null) {
            this.w = bm.M(54.0f);
            this.E = bm.M(10.0f);
            this.I = (getMeasuredWidth() - this.J) - bm.M(16.0f);
            this.r.h((getMeasuredWidth() - bm.M(70.0f)) - this.J, bm.M(30.0f));
            g49Var.d = (getMeasuredWidth() - bm.M(94.0f)) - this.J;
            g49Var.e = bm.M(30.0f);
            this.x = bm.M(13.0f);
            this.F = bm.M(10.0f);
            w();
            if (z || !this.e) {
                this.e = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(56.0f));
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
        boolean e = this.r.e(motionEvent.getX() - this.w, motionEvent.getY() - this.x, motionEvent.getAction());
        if (e) {
            if (motionEvent.getAction() == 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            invalidate();
            return e;
        }
        int M = bm.M(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.E && x <= r5 + M) {
                if (y >= this.F && y <= r0 + M) {
                    this.G = true;
                    invalidate();
                    e = true;
                }
            }
        } else if (this.G) {
            if (motionEvent.getAction() == 1) {
                this.G = false;
                playSoundEffect(0);
                byte b = this.y;
                if (b == 0) {
                    boolean V = MediaController.z().V(this.f);
                    if (!this.f.O3()) {
                        TLRPC.Message message = this.f.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            xi7.s1(this.h).z3(this.f);
                            this.f.k.media_unread = false;
                        }
                    }
                    if (V) {
                        this.y = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.z().U(this.f, true)) {
                        this.y = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    hf4.H(this.h).Z(this.f.F0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    hf4.H(this.h).g(this.f.F0());
                    this.y = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.G = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.E && x <= r3 + M) {
                    if (y >= this.F) {
                    }
                }
                this.G = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public void setMessageObject(pa7 pa7Var) {
        if (this.f != pa7Var) {
            this.h = pa7Var.K1;
            o6a o6aVar = this.r;
            int i = nwb.le;
            int x0 = nwb.x0(null, i, false);
            int x02 = nwb.x0(null, i, false);
            int i2 = nwb.oe;
            o6aVar.f(x0, x02, nwb.x0(null, i2, false), nwb.x0(null, i2, false), nwb.x0(null, nwb.ne, false));
            g49 g49Var = this.s;
            g49Var.a.setColor(-2497813);
            g49Var.b.setColor(-7944712);
            this.f = pa7Var;
            this.e = false;
            requestLayout();
        }
        v();
    }

    @Override // fwb
    public final void updateColors() {
        try {
            o6a o6aVar = this.r;
            if (o6aVar == null || this.f == null) {
                return;
            }
            int i = nwb.le;
            int x0 = nwb.x0(null, i, false);
            int x02 = nwb.x0(null, i, false);
            int i2 = nwb.oe;
            o6aVar.f(x0, x02, nwb.x0(null, i2, false), nwb.x0(null, i2, false), nwb.x0(null, nwb.ne, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void v() {
        g49 g49Var = this.s;
        String T0 = this.f.T0();
        hf4.H(this.h);
        boolean exists = hf4.O(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            ws3.q(i).v(this);
            boolean H = MediaController.z().H(this.f);
            if (!H || (H && MediaController.z().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            g49Var.a(0.0f);
        } else {
            ws3.q(i).a(T0, null, this);
            if (hf4.H(this.h).U(T0)) {
                this.y = (byte) 3;
                Float s = vs5.z().s(T0);
                if (s != null) {
                    g49Var.a(s.floatValue());
                } else {
                    g49Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                g49Var.a(0.0f);
            }
        }
        w();
    }

    public final void w() {
        int i;
        TextPaint textPaint = this.n;
        pa7 pa7Var = this.f;
        if (pa7Var == null) {
            return;
        }
        o6a o6aVar = this.r;
        if (!o6aVar.e) {
            o6aVar.g(pa7Var.b0);
        }
        if (!MediaController.z().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f.F0().attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.f.F0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.f.i0;
        }
        String h0 = bm.h0(i, true, false);
        this.J = (int) Math.ceil(textPaint.measureText(h0));
        this.H = new StaticLayout(h0, textPaint, this.J, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // n6a
    public final void g(float f) {
    }

    @Override // us3
    public final void m(long j, long j2) {
    }
}
