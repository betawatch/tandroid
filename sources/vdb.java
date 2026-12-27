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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vdb extends View {
    public float H;
    public ValueAnimator I;
    public long J;
    public float K;
    public final udb L;
    public boolean M;
    public final ArrayList N;
    public final int[] O;
    public final qx1 a;
    public ai0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final go s;
    public final hp w;
    public boolean x;
    public final uab y;

    public vdb(qx1 qx1Var) {
        super(qx1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new go(this, 0L, 420L, c93.h);
        hp hpVar = new hp(false, false, false);
        this.w = hpVar;
        this.N = new ArrayList();
        this.O = new int[]{R.raw.star_reaction_effect1, R.raw.star_reaction_effect2, R.raw.star_reaction_effect3, R.raw.star_reaction_effect4, R.raw.star_reaction_effect5};
        this.a = qx1Var;
        hpVar.setCallback(this);
        hpVar.r(false, true);
        hpVar.w(an.M(40.0f));
        hpVar.x(an.r1("fonts/num.otf"));
        hpVar.s(an.M(12.0f), an.M(3.5f), 0);
        hpVar.N = an.q.x;
        hpVar.u(-1);
        hpVar.b = 17;
        this.L = new udb(this, (byte) 0);
        this.y = new uab((Object) this, (Object) qx1Var, (byte) 9);
    }

    private hh7 getMessageObject() {
        ai0 ai0Var = this.b;
        if (ai0Var instanceof vf2) {
            return ((vf2) ai0Var).getPrimaryMessageObject();
        }
        if (ai0Var instanceof yn1) {
            return ((yn1) ai0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            hh7 messageObject = getMessageObject();
            qx1 qx1Var = this.a;
            tfb v = tfb.v(qx1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (!v.e || v.n(null, false, false).amount >= B) {
                return;
            }
            rfb rfbVar = tfb.v(qx1Var.getCurrentAccount(), false).B;
            if (rfbVar != null) {
                rfbVar.a();
            }
            long a = qx1Var.a();
            if (a >= 0) {
                str = nee.l(qx1Var.getMessagesController().b2(Long.valueOf(a)));
            } else {
                TLRPC.Chat O0 = qx1Var.getMessagesController().O0(Long.valueOf(-a));
                str = O0 == null ? "" : O0.title;
            }
            new mhb(qx1Var.getParentActivity(), qx1Var.getResourceProvider(), B, 5, str, new oh9((Object) this, (Object) v, (Object) messageObject, B, (byte) 6), 0L).show();
        }
    }

    public final void b(float f, udb udbVar) {
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            this.I = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.H, f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new gfa(this, (byte) 20));
        this.I.addListener(new ct4(this, f, udbVar, (byte) 4));
        this.I.setInterpolator(c93.h);
        this.I.setDuration(320L);
        this.I.start();
    }

    public final void c() {
        this.M = true;
        an.r(this.L);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new udb(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b == null || this.M) {
            return;
        }
        hh7 messageObject = getMessageObject();
        ll9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (messageObject == null || reactionsLayoutInBubble == null) {
            return;
        }
        qx1 qx1Var = this.a;
        tfb v = tfb.v(qx1Var.getCurrentAccount(), false);
        while (true) {
            arrayList = this.N;
            if (arrayList.size() <= 4) {
                break;
            } else {
                ((qi9) arrayList.remove(0)).y(true);
            }
        }
        i9f i9fVar = Utilities.c;
        int[] iArr = this.O;
        qi9 qi9Var = new qi9(iArr[i9fVar.nextInt(iArr.length)], an.M(70.0f), an.M(70.0f));
        qi9Var.N(this);
        qi9Var.F(true);
        qi9Var.G(0);
        qi9Var.start();
        arrayList.add(qi9Var);
        invalidate();
        il9 l = reactionsLayoutInBubble.l("stars");
        if (l != null) {
            l.q();
        }
        if (z) {
            try {
                performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
            tfb.v(qx1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
        }
        hp hpVar = this.w;
        hpVar.a();
        hpVar.t("+" + v.B(messageObject), true, true);
        this.r = true;
        udb udbVar = this.L;
        an.r(udbVar);
        an.i3(udbVar, 1500L);
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - this.J;
        float f3 = this.K;
        if (j < 100) {
            this.K = f3 + 0.5f;
            return;
        }
        this.K = Utilities.i(1.0f - ((j - 100) / 200.0f), 1.0f, 0.0f) * f3;
        int measuredWidth = getMeasuredWidth();
        int[] iArr2 = this.e;
        if (measuredWidth != 0 || qx1Var.getLayoutContainer() == null) {
            getLocationInWindow(iArr2);
        } else {
            qx1Var.getLayoutContainer().getLocationInWindow(iArr2);
        }
        LaunchActivity.b0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.K, 0.9f, 0.3f));
        this.K = 0.0f;
        this.J = currentTimeMillis;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v4 */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        ?? r19;
        float f;
        float f2;
        Integer num;
        float f3;
        float f4;
        ai0 ai0Var = this.b;
        if (ai0Var instanceof vf2) {
            if (!((vf2) ai0Var).R0) {
                return;
            }
        } else if ((ai0Var instanceof yn1) && !((yn1) ai0Var).s0) {
            return;
        }
        hh7 messageObject = getMessageObject();
        if ((messageObject != null ? messageObject.i1() : 0) != this.c) {
            setMessageCell(null);
            return;
        }
        ll9 reactionsLayoutInBubble = getReactionsLayoutInBubble();
        if (reactionsLayoutInBubble == null) {
            setMessageCell(null);
            return;
        }
        float V1 = an.V1(1.0f, 1.8f, this.H);
        qx1 qx1Var = this.a;
        float y = qx1Var.E0.getY() + (((qx1Var.Ea == null || (qx1Var.Aa && !qx1Var.Ba)) && !qx1Var.yb) ? (qx1Var.Y9 - qx1Var.aa) - an.M(4.0f) : 0.0f);
        float bottom = (qx1Var.fragmentView.getBottom() - qx1Var.E0.getBottom()) + (((qx1Var.Ea == null || (qx1Var.Aa && !qx1Var.Ba)) && !qx1Var.yb) ? qx1Var.kb : 0);
        canvas.save();
        canvas.clipRect(0.0f, (1.0f - this.H) * y, getWidth(), dd9.d(1.0f, this.H, bottom, getHeight()));
        int[] iArr = this.e;
        getLocationInWindow(iArr);
        ai0 ai0Var2 = this.b;
        int[] iArr2 = this.d;
        ai0Var2.getLocationInWindow(iArr2);
        iArr2[1] = iArr2[1] + ((int) qx1Var.ib);
        canvas.save();
        il9 l = reactionsLayoutInBubble.l("stars");
        RectF rectF = this.f;
        if (l != null) {
            int i = (iArr2[0] - iArr[0]) + reactionsLayoutInBubble.b + l.w;
            f = 12.0f;
            float f5 = i;
            f2 = 2.0f;
            float f6 = (iArr2[1] - iArr[1]) + reactionsLayoutInBubble.c + l.x;
            r19 = 1;
            rectF.set(f5, f6, i + l.z, r2 + l.A);
            an.j3(rectF, V1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            Paint paint = this.n;
            paint.setColor(0);
            z = 0;
            paint.setShadowLayer(an.M(12.0f), 0.0f, an.M(3.0f), fqd.q1(this.H, 1426063360));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint);
            canvas.scale(V1, V1, (l.z * 0.1f) + f5, (l.A / 2.0f) + f6);
            num = Integer.valueOf(l.q.hashCode());
        } else {
            z = 0;
            r19 = 1;
            f = 12.0f;
            f2 = 2.0f;
            num = null;
        }
        canvas.translate(iArr2[z] - iArr[z], this.b.getPaddingTop() + (iArr2[r19] - iArr[r19]));
        ai0 ai0Var3 = this.b;
        if (ai0Var3 instanceof vf2) {
            vf2 vf2Var = (vf2) ai0Var3;
            vf2Var.setScrimReaction(null);
            vf2Var.s1(canvas, 1.0f, num);
            vf2Var.t1(canvas);
            vf2Var.setScrimReaction(num);
        } else if (ai0Var3 instanceof yn1) {
            yn1 yn1Var = (yn1) ai0Var3;
            yn1Var.setScrimReaction(null);
            boolean z2 = r19;
            yn1Var.I(canvas, z2, z, num);
            yn1Var.I(canvas, z2, z2, null);
            yn1Var.setScrimReaction(num);
        }
        canvas.restore();
        canvas.restore();
        if (l != null) {
            RectF rectF2 = this.h;
            rectF2.set(rectF);
            rectF2.inset(-an.M(42.0f), -an.M(42.0f));
            int M = (int) (an.M(90.0f) * V1);
            int i2 = 0;
            while (true) {
                ArrayList arrayList = this.N;
                if (i2 >= arrayList.size()) {
                    break;
                }
                qi9 qi9Var = (qi9) arrayList.get(i2);
                if (qi9Var.e0 >= qi9Var.e[0]) {
                    arrayList.remove(i2);
                    i2--;
                } else {
                    float f7 = M / f2;
                    qi9Var.setBounds((int) (((an.M(15.0f) * V1) + rectF.left) - f7), (int) (rectF.centerY() - f7), (int) rw2.i(an.M(15.0f), V1, rectF.left, f7), (int) (rectF.centerY() + f7));
                    qi9Var.setAlpha((int) (this.H * 255.0f));
                    qi9Var.draw(canvas);
                }
                i2++;
            }
            float centerX = rectF.centerX();
            float M2 = rectF.top - an.M(36.0f);
            canvas.save();
            float e = this.s.e(this.r);
            if (this.r) {
                f4 = an.M(60.0f);
                f3 = 1.0f;
            } else {
                f3 = 1.0f;
                f4 = -an.M(30.0f);
            }
            canvas.translate(0.0f, (f3 - e) * f4);
            float V12 = an.V1(this.r ? 1.8f : 1.3f, f3, e);
            canvas.scale(V12, V12, centerX, M2);
            hp hpVar = this.w;
            hpVar.C = (int) (255.0f * e);
            hpVar.s(an.M(f), an.M(3.5f), fqd.q1(e, -1442840576));
            hpVar.o(centerX - an.M(100.0f), rectF.top - an.M(48.0f), centerX + an.M(100.0f), rectF.top - an.M(24.0f));
            hpVar.draw(canvas);
            canvas.restore();
        }
        if (!this.r) {
            a();
        }
        invalidate();
    }

    public ll9 getReactionsLayoutInBubble() {
        ai0 ai0Var = this.b;
        if (ai0Var instanceof vf2) {
            return ((vf2) ai0Var).R;
        }
        if (ai0Var instanceof yn1) {
            return ((yn1) ai0Var).d0;
        }
        return null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ll9 reactionsLayoutInBubble;
        if (this.b == null || this.M || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        uab uabVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                il9 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                an.r(uabVar);
                an.i3(uabVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            il9 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            an.r(uabVar);
        }
        return this.x;
    }

    public void setMessageCell(ai0 ai0Var) {
        ai0 ai0Var2 = this.b;
        if (ai0Var2 == ai0Var) {
            return;
        }
        if (ai0Var2 instanceof vf2) {
            ((vf2) ai0Var2).setScrimReaction(null);
            ((vf2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (ai0Var2 instanceof yn1) {
            ((yn1) ai0Var2).setScrimReaction(null);
            ((yn1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = ai0Var;
        this.c = getMessageObject() == null ? 0 : getMessageObject().i1();
        ai0 ai0Var3 = this.b;
        if (ai0Var3 instanceof vf2) {
            ai0Var3.invalidate();
            ((vf2) this.b).setInvalidateListener(new udb(this, (byte) 1));
        } else if (ai0Var3 instanceof yn1) {
            ai0Var3.invalidate();
            ((yn1) this.b).setInvalidateListener(new udb(this, (byte) 1));
        }
        invalidate();
    }
}
