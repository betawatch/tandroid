// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w7c extends xh3 {
    public boolean a5;
    public int b5;
    public TLRPC.TL_forumTopic c5;
    public pm d5;
    public Drawable e5;
    public boolean f5;
    public boolean g5;
    public boolean h5;
    public Boolean i5;
    public float j5;
    public ValueAnimator k5;
    public final /* synthetic */ z7c l5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7c(z7c z7cVar, Context context, boolean z) {
        super(context, z);
        this.l5 = z7cVar;
        this.b5 = -1;
        this.x = false;
        this.I = z7cVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.U = 24.0f;
        this.J = (byte) 64;
        this.K = (byte) 76;
        this.n1 = true;
    }

    @Override // xh3
    public final boolean J() {
        return this.h5;
    }

    public final void m0() {
        Drawable drawable = this.e5;
        boolean z = drawable instanceof yr4;
        z7c z7cVar = this.l5;
        if (z) {
            ((yr4) drawable).a(vo2.f(this.j5, z7cVar.getThemedColor(jwb.R9), z7cVar.getThemedColor(jwb.L7)));
        }
        Drawable[] drawableArr = this.h0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof yr4) {
                ((yr4) drawable2).a(vo2.f(this.j5, z7cVar.getThemedColor(jwb.R9), z7cVar.getThemedColor(jwb.L7)));
            }
        }
        invalidate();
    }

    public final void n0(boolean z) {
        boolean z2 = this.i5 != null;
        ValueAnimator valueAnimator = this.k5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.k5 = null;
        }
        this.i5 = Boolean.valueOf(z);
        if (!z2) {
            this.j5 = z ? 1.0f : 0.0f;
            m0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.j5, z ? 1.0f : 0.0f);
        this.k5 = ofFloat;
        ofFloat.addUpdateListener(new pmb(this, (byte) 9));
        this.k5.setInterpolator(r63.g);
        this.k5.start();
    }

    @Override // xh3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5 = true;
        pm pmVar = this.d5;
        if (pmVar != null) {
            pmVar.b(this);
        }
    }

    @Override // xh3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5 = false;
        pm pmVar = this.d5;
        if (pmVar != null) {
            pmVar.o(this);
        }
    }

    @Override // xh3, android.view.View
    public final void onDraw(Canvas canvas) {
        g69 g69Var;
        bb bbVar;
        z7c z7cVar = this.l5;
        if (z7cVar.getMessagesController().B2(-z7cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.F3 = (!this.k0 || (bbVar = this.q2) == null) ? 0.0f : bbVar.getProgress() * am.M(30.0f);
        canvas.save();
        float f = this.F3;
        int i = -am.M(4.0f);
        this.E3 = i;
        canvas.translate(f, i);
        canvas.drawColor(z7cVar.getThemedColor(jwb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.w1, 0.0f);
        if (this.a5) {
            int M = this.t2 ? 0 : am.M(this.I);
            boolean z = jh6.a0;
            float f2 = this.w1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, jwb.j0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, jwb.j0);
            }
        }
        if ((!this.g5 || (g69Var = this.e2) == null || g69Var.C != 0.0f) && (this.d5 != null || this.e5 != null)) {
            int M2 = am.M(10.0f);
            int M3 = am.M(10.0f);
            int M4 = am.M(28.0f);
            pm pmVar = this.d5;
            boolean z2 = jh6.a0;
            if (pmVar != null) {
                if (z2) {
                    pmVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    pmVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.d5.draw(canvas);
            } else {
                Drawable drawable = this.e5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.e5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void setAnimatedEmojiDrawable(pm pmVar) {
        pm pmVar2 = this.d5;
        if (pmVar2 != pmVar) {
            if (pmVar2 != null && this.f5) {
                pmVar2.o(this);
            }
            if (pmVar != null) {
                pmVar.setColorFilter(jwb.v3);
            }
            this.d5 = pmVar;
            if (pmVar == null || !this.f5) {
                return;
            }
            pmVar.b(this);
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.e5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        int i;
        this.c5 = tL_forumTopic;
        boolean z = false;
        this.h5 = tL_forumTopic != null && tL_forumTopic.closed;
        if (this.k0) {
            n0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.g5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        z7c z7cVar = this.l5;
        if (tL_forumTopic != null && this != z7cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.L1 = true;
                this.M1 = jwb.d9;
                this.N1 = jwb.c9;
                this.O1 = "Unhide";
                this.P1 = 2131743458;
                this.Q1 = jwb.y1;
            } else {
                this.L1 = true;
                this.M1 = jwb.c9;
                this.N1 = jwb.d9;
                this.O1 = "Hide";
                this.P1 = 2131749055;
                this.Q1 = jwb.x1;
            }
            invalidate();
        }
        if (this.k0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(zr4.d(getContext(), 1.0f, z7cVar.getThemedColor(jwb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                pm pmVar = this.d5;
                if (pmVar == null || pmVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = z7cVar.v0 ? 13 : 10;
                    i = ((e) z7cVar).currentAccount;
                    setAnimatedEmojiDrawable(new pm(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            n0(z);
            x();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(zr4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        n0(z);
        x();
    }

    @Override // xh3, bwb
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.i5 != null) {
                m0();
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // xh3
    public final void x() {
        super.x();
        m0();
    }
}
