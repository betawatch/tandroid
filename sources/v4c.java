// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class v4c extends tg3 {
    public boolean b5;
    public int c5;
    public TLRPC.TL_forumTopic d5;
    public vl e5;
    public Drawable f5;
    public boolean g5;
    public boolean h5;
    public boolean i5;
    public Boolean j5;
    public float k5;
    public ValueAnimator l5;
    public final /* synthetic */ y4c m5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4c(y4c y4cVar, Context context, boolean z) {
        super(context, z);
        this.m5 = y4cVar;
        this.c5 = -1;
        this.y = false;
        this.J = y4cVar.isInPreviewMode() ? (byte) 11 : (byte) 50;
        this.V = 24.0f;
        this.K = (byte) 64;
        this.L = (byte) 76;
        this.o1 = true;
    }

    @Override // tg3
    public final boolean K() {
        return this.i5;
    }

    public final void n0() {
        Drawable drawable = this.f5;
        boolean z = drawable instanceof pq4;
        y4c y4cVar = this.m5;
        if (z) {
            ((pq4) drawable).a(yn2.f(this.k5, y4cVar.getThemedColor(etb.R9), y4cVar.getThemedColor(etb.L7)));
        }
        Drawable[] drawableArr = this.i0;
        if (drawableArr != null) {
            Drawable drawable2 = drawableArr[0];
            if (drawable2 instanceof pq4) {
                ((pq4) drawable2).a(yn2.f(this.k5, y4cVar.getThemedColor(etb.R9), y4cVar.getThemedColor(etb.L7)));
            }
        }
        invalidate();
    }

    public final void o0(boolean z) {
        boolean z2 = this.j5 != null;
        ValueAnimator valueAnimator = this.l5;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.l5 = null;
        }
        this.j5 = Boolean.valueOf(z);
        if (!z2) {
            this.k5 = z ? 1.0f : 0.0f;
            n0();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.k5, z ? 1.0f : 0.0f);
        this.l5 = ofFloat;
        ofFloat.addUpdateListener(new a2c(this, (byte) 3));
        this.l5.setInterpolator(q53.g);
        this.l5.start();
    }

    @Override // tg3, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g5 = true;
        vl vlVar = this.e5;
        if (vlVar != null) {
            vlVar.b(this);
        }
    }

    @Override // tg3, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g5 = false;
        vl vlVar = this.e5;
        if (vlVar != null) {
            vlVar.o(this);
        }
    }

    @Override // tg3, android.view.View
    public final void onDraw(Canvas canvas) {
        z29 z29Var;
        ya yaVar;
        y4c y4cVar = this.m5;
        if (y4cVar.getMessagesController().B2(-y4cVar.a)) {
            super.onDraw(canvas);
            return;
        }
        this.G3 = (!this.l0 || (yaVar = this.r2) == null) ? 0.0f : yaVar.getProgress() * gl.M(30.0f);
        canvas.save();
        float f = this.G3;
        int i = -gl.M(4.0f);
        this.F3 = i;
        canvas.translate(f, i);
        canvas.drawColor(y4cVar.getThemedColor(etb.d6));
        super.onDraw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(this.x1, 0.0f);
        if (this.b5) {
            int M = this.u2 ? 0 : gl.M(this.J);
            boolean z = ue6.a0;
            float f2 = this.x1;
            if (z) {
                canvas.drawLine(0.0f - f2, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, etb.j0);
            } else {
                canvas.drawLine(M - f2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, etb.j0);
            }
        }
        if ((!this.h5 || (z29Var = this.f2) == null || z29Var.C != 0.0f) && (this.e5 != null || this.f5 != null)) {
            int M2 = gl.M(10.0f);
            int M3 = gl.M(10.0f);
            int M4 = gl.M(28.0f);
            vl vlVar = this.e5;
            boolean z2 = ue6.a0;
            if (vlVar != null) {
                if (z2) {
                    vlVar.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    vlVar.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.e5.draw(canvas);
            } else {
                Drawable drawable = this.f5;
                if (z2) {
                    drawable.setBounds((getWidth() - M2) - M4, M3, getWidth() - M2, M4 + M3);
                } else {
                    drawable.setBounds(M2, M3, M2 + M4, M4 + M3);
                }
                this.f5.draw(canvas);
            }
        }
        canvas.restore();
    }

    public void setAnimatedEmojiDrawable(vl vlVar) {
        vl vlVar2 = this.e5;
        if (vlVar2 != vlVar) {
            if (vlVar2 != null && this.g5) {
                vlVar2.o(this);
            }
            if (vlVar != null) {
                vlVar.setColorFilter(etb.v3);
            }
            this.e5 = vlVar;
            if (vlVar == null || !this.g5) {
                return;
            }
            vlVar.b(this);
        }
    }

    public void setForumIcon(Drawable drawable) {
        this.f5 = drawable;
    }

    public void setTopicIcon(TLRPC.TL_forumTopic tL_forumTopic) {
        int i;
        this.d5 = tL_forumTopic;
        boolean z = false;
        this.i5 = tL_forumTopic != null && tL_forumTopic.closed;
        if (this.l0) {
            o0(tL_forumTopic != null && tL_forumTopic.hidden);
        }
        this.h5 = tL_forumTopic != null && tL_forumTopic.id == 1;
        y4c y4cVar = this.m5;
        if (tL_forumTopic != null && this != y4cVar.d1) {
            if (tL_forumTopic.hidden) {
                this.M1 = true;
                this.N1 = etb.d9;
                this.O1 = etb.c9;
                this.P1 = "Unhide";
                this.Q1 = 2131743529;
                this.R1 = etb.y1;
            } else {
                this.M1 = true;
                this.N1 = etb.c9;
                this.O1 = etb.d9;
                this.P1 = "Hide";
                this.Q1 = 2131749071;
                this.R1 = etb.x1;
            }
            invalidate();
        }
        if (this.l0) {
            return;
        }
        if (tL_forumTopic != null) {
            if (tL_forumTopic.id == 1) {
                setAnimatedEmojiDrawable(null);
                setForumIcon(qq4.d(getContext(), 1.0f, y4cVar.getThemedColor(etb.rd), false));
            } else if (tL_forumTopic.icon_emoji_id != 0) {
                setForumIcon(null);
                vl vlVar = this.e5;
                if (vlVar == null || vlVar.h() != tL_forumTopic.icon_emoji_id) {
                    int i2 = y4cVar.v0 ? 13 : 10;
                    i = ((e) y4cVar).currentAccount;
                    setAnimatedEmojiDrawable(new vl(i2, i, tL_forumTopic.icon_emoji_id));
                }
            }
            if (tL_forumTopic != null && tL_forumTopic.hidden) {
                z = true;
            }
            o0(z);
            y();
        }
        setAnimatedEmojiDrawable(null);
        setForumIcon(qq4.f(tL_forumTopic));
        if (tL_forumTopic != null) {
            z = true;
        }
        o0(z);
        y();
    }

    @Override // tg3, xsb
    public final void updateColors() {
        super.updateColors();
        try {
            if (this.j5 != null) {
                n0();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // tg3
    public final void y() {
        super.y();
        n0();
    }
}
