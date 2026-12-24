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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yz8 extends di0 implements yga, gx3, e8c {
    public int H;
    public int I;
    public boolean J;
    public StaticLayout K;
    public int L;
    public int M;
    public int N;
    public boolean e;
    public fi7 f;
    public int h;
    public TextPaint n;
    public zga r;
    public nd9 s;
    public int w;
    public int x;
    public byte y;

    @Override // gx3
    public final void G(boolean z) {
        t();
    }

    @Override // gx3
    public final void S(String str) {
        t();
    }

    @Override // yga
    public final void Z(float f) {
        fi7 fi7Var = this.f;
        if (fi7Var == null) {
            return;
        }
        fi7Var.b0 = f;
        MediaController.x().f0(this.f, f);
    }

    public final fi7 getMessageObject() {
        return this.f;
    }

    @Override // gx3
    public int getObserverTag() {
        return this.N;
    }

    @Override // gx3
    public final void i(long j, long j2) {
        this.s.a(Math.min(1.0f, j / j2));
        if (this.y != 3) {
            t();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ix3.q(this.h).v(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f != null) {
            if (!this.e) {
                requestLayout();
                return;
            }
            Point point = cn.q;
            int i = point.y;
            int i2 = point.x;
            if (getParent() instanceof View) {
                View view = (View) getParent();
                int measuredWidth = view.getMeasuredWidth();
                i = view.getMeasuredHeight();
                i2 = measuredWidth;
            }
            l8c.k3.o((int) getY(), i2, i);
            fh7 fh7Var = l8c.k3;
            int measuredWidth2 = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if (fh7Var != null) {
                fh7Var.setBounds(0, 0, measuredWidth2, measuredHeight);
            }
            l8c.k3.draw(canvas);
            if (this.f == null) {
                return;
            }
            canvas.save();
            byte b = this.y;
            if (b == 0 || b == 1) {
                canvas.translate(this.w, this.x);
                this.r.b(canvas);
            } else {
                canvas.translate(cn.M(12.0f) + this.w, this.x);
                nd9 nd9Var = this.s;
                float f = nd9Var.e / 2;
                float f2 = nd9Var.f / 2.0f;
                canvas.drawRect(0.0f, f - f2, nd9Var.d, f2 + f, nd9Var.a);
                float f3 = nd9Var.e / 2;
                canvas.drawRect(0.0f, f3 - f2, nd9Var.c * nd9Var.d, f2 + f3, nd9Var.b);
            }
            canvas.restore();
            byte b2 = this.y;
            this.n.setColor(-6182221);
            Drawable drawable = l8c.O4[b2][this.J ? 1 : 0];
            int M = cn.M(36.0f);
            di0.o(((M - drawable.getIntrinsicWidth()) / 2) + this.H, ((M - drawable.getIntrinsicHeight()) / 2) + this.I, drawable);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate(this.L, cn.M(18.0f));
            this.K.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        nd9 nd9Var = this.s;
        if (this.f != null) {
            this.w = cn.M(54.0f);
            this.H = cn.M(10.0f);
            this.L = (getMeasuredWidth() - this.M) - cn.M(16.0f);
            this.r.h((getMeasuredWidth() - cn.M(70.0f)) - this.M, cn.M(30.0f));
            nd9Var.d = (getMeasuredWidth() - cn.M(94.0f)) - this.M;
            nd9Var.e = cn.M(30.0f);
            this.x = cn.M(13.0f);
            this.I = cn.M(10.0f);
            u();
            if (z || !this.e) {
                this.e = true;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(56.0f));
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
        int M = cn.M(36.0f);
        if (motionEvent.getAction() == 0) {
            if (x >= this.H && x <= r5 + M) {
                if (y >= this.I && y <= r0 + M) {
                    this.J = true;
                    invalidate();
                    e = true;
                }
            }
        } else if (this.J) {
            if (motionEvent.getAction() == 1) {
                this.J = false;
                playSoundEffect(0);
                byte b = this.y;
                if (b == 0) {
                    boolean Q = MediaController.x().Q(this.f);
                    if (!this.f.Z3()) {
                        TLRPC.Message message = this.f.k;
                        if (message.media_unread && message.peer_id.channel_id == 0) {
                            pq7.v1(this.h).D3(this.f);
                            this.f.k.media_unread = false;
                        }
                    }
                    if (Q) {
                        this.y = (byte) 1;
                        invalidate();
                    }
                } else if (b == 1) {
                    if (MediaController.x().P(this.f, true)) {
                        this.y = (byte) 0;
                        invalidate();
                    }
                } else if (b == 2) {
                    ok4.I(this.h).a0(this.f.I0(), this.f, 1, 0);
                    this.y = (byte) 4;
                    invalidate();
                } else if (b == 3) {
                    ok4.I(this.h).g(this.f.I0());
                    this.y = (byte) 2;
                    invalidate();
                }
                invalidate();
            } else if (motionEvent.getAction() == 3) {
                this.J = false;
                invalidate();
            } else if (motionEvent.getAction() == 2) {
                if (x >= this.H && x <= r3 + M) {
                    if (y >= this.I) {
                    }
                }
                this.J = false;
                invalidate();
            }
        }
        return !e ? super.onTouchEvent(motionEvent) : e;
    }

    public void setMessageObject(fi7 fi7Var) {
        if (this.f != fi7Var) {
            this.h = fi7Var.K1;
            zga zgaVar = this.r;
            int i = l8c.fe;
            int v0 = l8c.v0(null, i, false);
            int v02 = l8c.v0(null, i, false);
            int i2 = l8c.ie;
            zgaVar.f(v0, v02, l8c.v0(null, i2, false), l8c.v0(null, i2, false), l8c.v0(null, l8c.he, false));
            nd9 nd9Var = this.s;
            nd9Var.a.setColor(-2497813);
            nd9Var.b.setColor(-7944712);
            this.f = fi7Var;
            this.e = false;
            requestLayout();
        }
        t();
    }

    public final void t() {
        nd9 nd9Var = this.s;
        String W0 = this.f.W0();
        ok4.I(this.h);
        boolean exists = ok4.P(this.f.k, false, true).exists();
        int i = this.h;
        if (exists) {
            ix3.q(i).v(this);
            boolean H = MediaController.x().H(this.f);
            if (!H || (H && MediaController.x().G())) {
                this.y = (byte) 0;
            } else {
                this.y = (byte) 1;
            }
            nd9Var.a(0.0f);
        } else {
            ix3.q(i).a(W0, null, this);
            if (ok4.I(this.h).V(W0)) {
                this.y = (byte) 3;
                Float s = wz5.z().s(W0);
                if (s != null) {
                    nd9Var.a(s.floatValue());
                } else {
                    nd9Var.a(0.0f);
                }
            } else {
                this.y = (byte) 2;
                nd9Var.a(0.0f);
            }
        }
        u();
    }

    public final void u() {
        int i;
        TextPaint textPaint = this.n;
        fi7 fi7Var = this.f;
        if (fi7Var == null) {
            return;
        }
        zga zgaVar = this.r;
        if (!zgaVar.e) {
            zgaVar.g(fi7Var.b0);
        }
        if (!MediaController.x().H(this.f)) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f.I0().attributes.size()) {
                    i = 0;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.f.I0().attributes.get(i2);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                    i = (int) documentAttribute.duration;
                    break;
                }
                i2++;
            }
        } else {
            i = this.f.i0;
        }
        String h0 = cn.h0(i, true, false);
        this.M = (int) Math.ceil(textPaint.measureText(h0));
        this.K = new StaticLayout(h0, textPaint, this.M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        invalidate();
    }

    @Override // e8c
    public final void updateColors() {
        try {
            zga zgaVar = this.r;
            if (zgaVar == null || this.f == null) {
                return;
            }
            int i = l8c.fe;
            int v0 = l8c.v0(null, i, false);
            int v02 = l8c.v0(null, i, false);
            int i2 = l8c.ie;
            zgaVar.f(v0, v02, l8c.v0(null, i2, false), l8c.v0(null, i2, false), l8c.v0(null, l8c.he, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // yga
    public final void H0(float f) {
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // gx3
    public final void n(long j, long j2) {
    }
}
