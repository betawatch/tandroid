// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zxa extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final yxa I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final cv1 a;
    public jf0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final lm s;
    public final gn w;
    public boolean x;
    public final x9a y;

    public zxa(cv1 cv1Var) {
        super(cv1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new lm(this, 0L, 420L, t43.h);
        gn gnVar = new gn(false, false, false);
        this.w = gnVar;
        this.K = new ArrayList();
        this.L = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = cv1Var;
        gnVar.setCallback(this);
        gnVar.r(false, true);
        gnVar.w(gl.M(40.0f));
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.s(gl.M(12.0f), gl.M(3.5f), 0);
        gnVar.N = gl.q.x;
        gnVar.u(-1);
        gnVar.b = 17;
        this.I = new yxa(this, (byte) 0);
        this.y = new x9a((Object) this, (Object) cv1Var, (byte) 26);
    }

    private y57 getMessageObject() {
        jf0 jf0Var = this.b;
        if (jf0Var instanceof ec2) {
            return ((ec2) jf0Var).getPrimaryMessageObject();
        }
        if (jf0Var instanceof fl1) {
            return ((fl1) jf0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            y57 messageObject = getMessageObject();
            cv1 cv1Var = this.a;
            wza v = wza.v(cv1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            uza uzaVar = wza.v(cv1Var.getCurrentAccount(), false).B;
            if (uzaVar != null) {
                uzaVar.a();
            }
            long a = cv1Var.a();
            if (a >= 0) {
                str = cec.l(cv1Var.getMessagesController().X1(Long.valueOf(a)));
            } else {
                TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-a));
                str = M0 == null ? "" : M0.title;
            }
            new r1b(cv1Var.getParentActivity(), cv1Var.getResourceProvider(), B, 5, str, new h39((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, yxa yxaVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new hoa(this, (byte) 6));
        this.F.addListener(new kl4(this, f, yxaVar, (byte) 4));
        this.F.setInterpolator(t43.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        gl.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new yxa(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.J) {
            return;
        }
        y57 messageObject = getMessageObject();
        f79 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        cv1 cv1Var = this.a;
        wza v = wza.v(cv1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.K;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((j49) arrayList.remove(0)).x(true);
            }
        }
        l6d l6dVar = Utilities.c;
        int[] iArr = this.L;
        j49 j49Var = new j49(iArr[l6dVar.nextInt(iArr.length)], gl.M(70.0f), gl.M(70.0f));
        j49Var.M(this);
        j49Var.E(true);
        j49Var.F(0);
        j49Var.start();
        arrayList.add(j49Var);
        invalidate();
        c79 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.p();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            wza.v(cv1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        gn gnVar = this.w;
        gnVar.a();
        gnVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        yxa yxaVar = this.I;
        gl.r(yxaVar);
        gl.e3(yxaVar, 1500L);
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.G;
        float f3 = this.H;
        if (j < 100) {
            this.H = f3 + 0.5f;
            return;
        }
        this.H = Utilities.i(1.0f - ((j - 100) / 200.0f), 1.0f, 0.0f) * f3;
        int measuredWidth = getMeasuredWidth();
        int[] iArr2 = this.e;
        if (measuredWidth != 0 || cv1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            cv1Var.getLayoutContainer().getLocationInWindow(iArr2);
        }
        LaunchActivity.a0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.H, 0.9f, 0.3f));
        this.H = 0.0f;
        this.G = currentTimeMillis;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0331  */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v3 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int i;
        boolean z;
        Integer num;
        float f2;
        RectF rectF;
        float f3;
        float f4;
        jf0 jf0Var = this.b;
        if (jf0Var instanceof ec2) {
            if (!((ec2) jf0Var).O0) {
                return;
            }
        } else if ((jf0Var instanceof fl1) && !((fl1) jf0Var).j2) {
            return;
        }
        y57 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.e1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        f79 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float S1 = gl.S1(1.0f, 1.8f, this.E);
        cv1 cv1Var = this.a;
        float y = cv1Var.A0.getY() + (((cv1Var.ta == null || (cv1Var.pa && !cv1Var.qa)) && !cv1Var.nb) ? (cv1Var.Q9 - cv1Var.S9) - gl.M(4.0f) : 0.0f);
        float bottom = (cv1Var.fragmentView.getBottom() - cv1Var.A0.getBottom()) + (((cv1Var.ta == null || (cv1Var.pa && !cv1Var.qa)) && !cv1Var.nb) ? cv1Var.Za : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.E) * y, getWidth(), uv6.B(1.0f, this.E, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        jf0 jf0Var2 = this.b;
        int[] iArr2 = this.d;
        jf0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) cv1Var.Xa);
        canvas.save();
        c79 l = reactionsLayoutInBubble.l("stars");
        RectF rectF2 = this.f;
        if (l != null) {
            f = 4.0f;
            int i2 = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            int i3 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            float f5 = i2;
            float f6 = i3;
            z = 1;
            rectF2.set(f5, f6, i2 + l.z, i3 + l.A);
            gl.f3(rectF2, S1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            i = 0;
            paint.setShadowLayer(gl.M(12.0f), 0.0f, gl.M(3.0f), pqb.p1(this.E, 1426063360));
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint);
            canvas.scale(S1, S1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            f = 4.0f;
            i = 0;
            z = 1;
            num = null;
        }
        canvas.translate(iArr2[i] - iArr[i], this.b.getPaddingTop() + (iArr2[z] - iArr[z]));
        jf0 jf0Var3 = this.b;
        if (jf0Var3 instanceof ec2) {
            ec2 ec2Var = (ec2) jf0Var3;
            ec2Var.setScrimReaction(null);
            ec2Var.q1(canvas, 1.0f, num);
            ec2Var.r1(canvas);
            ec2Var.setScrimReaction(num);
        } else if (jf0Var3 instanceof fl1) {
            fl1 fl1Var = (fl1) jf0Var3;
            fl1Var.setScrimReaction(null);
            fl1Var.N(canvas, z, num);
            el1 el1Var = fl1Var.x2;
            f79 f79Var = fl1Var.F0;
            float alpha = fl1Var.getAlpha();
            kqb kqbVar = fl1Var.h1;
            if (kqbVar != null) {
                f2 = 255.0f;
                kqbVar.b(fl1Var.v0, fl1Var.u0 + gl.M(f), fl1Var.getMeasuredWidth(), fl1Var.w0);
            } else {
                f2 = 255.0f;
                pqb.q(fl1Var.v0, fl1Var.u0 + gl.M(f), fl1Var.getMeasuredWidth(), fl1Var.w0);
            }
            y57 y57Var = fl1Var.Q0;
            if (y57Var == null || !y57Var.N5()) {
                rectF = rectF2;
            } else {
                f79Var.getClass();
                f79Var.a = 1.0f;
                if (alpha < 1.0f) {
                    rectF = rectF2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, fl1Var.getWidth(), fl1Var.getHeight(), (int) (alpha * f2), 31);
                } else {
                    rectF = rectF2;
                }
                f79Var.e(canvas, el1Var.b ? el1Var.c : 1.0f);
                if (alpha < 1.0f) {
                    canvas.restore();
                }
            }
            fl1Var.setScrimReaction(num);
            canvas.restore();
            canvas.restore();
            if (l != null) {
                RectF rectF3 = this.h;
                rectF3.set(rectF);
                rectF3.inset(-gl.M(42.0f), -gl.M(42.0f));
                int M = (int) (gl.M(90.0f) * S1);
                int i4 = i;
                while (true) {
                    ArrayList arrayList = this.K;
                    if (i4 >= arrayList.size()) {
                        break;
                    }
                    j49 j49Var = (j49) arrayList.get(i4);
                    if (j49Var.b0 >= j49Var.e[i]) {
                        arrayList.remove(i4);
                        i4--;
                    } else {
                        float f7 = M / 2.0f;
                        j49Var.setBounds((int) (((gl.M(15.0f) * S1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) ks2.i(gl.M(15.0f), S1, rectF.left, f7), (int) (rectF.centerY() + f7));
                        j49Var.setAlpha((int) (this.E * f2));
                        j49Var.draw(canvas);
                    }
                    i4++;
                }
                float centerX = rectF.centerX();
                float M2 = rectF.top - gl.M(36.0f);
                canvas.save();
                float d = this.s.d(this.r);
                if (this.r) {
                    f4 = gl.M(60.0f);
                    f3 = 1.0f;
                } else {
                    f3 = 1.0f;
                    f4 = -gl.M(30.0f);
                }
                canvas.translate(0.0f, (f3 - d) * f4);
                float S12 = gl.S1(this.r ? 1.8f : 1.3f, f3, d);
                canvas.scale(S12, S12, centerX, M2);
                gn gnVar = this.w;
                gnVar.C = (int) (d * f2);
                gnVar.s(gl.M(12.0f), gl.M(3.5f), pqb.p1(d, -1442840576));
                gnVar.o(centerX - gl.M(100.0f), rectF.top - gl.M(48.0f), centerX + gl.M(100.0f), rectF.top - gl.M(24.0f));
                gnVar.draw(canvas);
                canvas.restore();
            }
            if (!this.r) {
                a();
            }
            invalidate();
        }
        rectF = rectF2;
        f2 = 255.0f;
        canvas.restore();
        canvas.restore();
        if (l != null) {
        }
        if (!this.r) {
        }
        invalidate();
    }

    public f79 getReactionsLayoutInBubble() {
        jf0 jf0Var = this.b;
        if (jf0Var instanceof ec2) {
            return ((ec2) jf0Var).O;
        }
        if (jf0Var instanceof fl1) {
            return ((fl1) jf0Var).F0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f79 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        x9a x9aVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                c79 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                gl.r(x9aVar);
                gl.e3(x9aVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            c79 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            gl.r(x9aVar);
        }
        return this.x;
    }

    public void setMessageCell(jf0 jf0Var) {
        jf0 jf0Var2 = this.b;
        if (jf0Var2 == jf0Var) {
            return;
        }
        if (jf0Var2 instanceof ec2) {
            ((ec2) jf0Var2).setScrimReaction(null);
            ((ec2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (jf0Var2 instanceof fl1) {
            ((fl1) jf0Var2).setScrimReaction(null);
            ((fl1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = jf0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().e1();
        jf0 jf0Var3 = this.b;
        if (jf0Var3 instanceof ec2) {
            jf0Var3.invalidate();
            ((ec2) this.b).setInvalidateListener(new yxa(this, (byte) 1));
        } else if (jf0Var3 instanceof fl1) {
            jf0Var3.invalidate();
            ((fl1) this.b).setInvalidateListener(new yxa(this, (byte) 1));
        }
        invalidate();
    }
}
