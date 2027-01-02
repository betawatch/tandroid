// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xe5 extends FrameLayout implements xue {
    public int H;
    public boolean I;
    public final byte J;
    public ValueAnimator K;
    public boolean L;
    public float M;
    public final Paint N;
    public final boolean O;
    public final boolean P;
    public final ave Q;
    public final un R;
    public boolean S;
    public long T;
    public mrc U;
    public boolean V;
    public jn8 W;
    public final vf0 a;
    public Drawable a0;
    public final xg0 b;
    public Paint b0;
    public final nka c;
    public int c0;
    public final cg2 d;
    public final md0 e;
    public Object f;
    public CharSequence h;
    public CharSequence n;
    public boolean r;
    public boolean s;
    public final byte w;
    public final int x;
    public String y;

    /* JADX WARN: Multi-variable type inference failed */
    public xe5(int i, int i2, ave aveVar, Context context, boolean z, boolean z2) {
        super(context);
        this.x = yhf.w0;
        this.R = new un(this, 0L, 350L, q33.h);
        this.Q = aveVar;
        this.w = i;
        this.O = z2;
        this.I = false;
        this.J = i2;
        this.P = z;
        this.e = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(24.0f));
        boolean z3 = md6.a0;
        addView(vf0Var, f2i.d(46, 46.0f, (z3 ? 5 : 3) | 48, z3 ? 0.0f : i2 + 13, 6.0f, z3 ? i2 + 13 : 0.0f, 0.0f));
        xg0 xg0Var = new xg0(context, (byte) 2);
        this.b = xg0Var;
        jq7.i(xg0Var);
        fwe.W(xg0Var, z2 ? eve.Wg : eve.A6, aveVar);
        xg0Var.setTypeface(pm.o());
        xg0Var.setTextSize(16);
        xg0Var.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z4 = md6.a0;
        addView(xg0Var, f2i.d(-1, 20.0f, (z4 ? 5 : 3) | 48, (z4 ? 28 : 72) + i2, 10.0f, (z4 ? 72 : 28) + i2, 0.0f));
        nka nkaVar = new nka(context);
        this.c = nkaVar;
        nkaVar.setTextSize(14);
        nkaVar.setGravity((md6.a0 ? 5 : 3) | 48);
        boolean z5 = md6.a0;
        addView(nkaVar, f2i.d(-1, 20.0f, (z5 ? 5 : 3) | 48, (z5 ? 28 : 72) + i2, 32.0f, (z5 ? 72 : 28) + i2, 0.0f));
        if (i == 1) {
            cg2 cg2Var = new cg2(21, aveVar, context);
            this.d = cg2Var;
            cg2Var.b(-1, eve.X5, eve.e7);
            cg2Var.setDrawUnchecked(false);
            cg2Var.setDrawBackgroundAsArc(3);
            boolean z6 = md6.a0;
            addView(cg2Var, f2i.d(24, 24.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : i2 + 40, 33.0f, z6 ? i2 + 39 : 0.0f, 0.0f));
        } else if (i == 2) {
            Paint paint = new Paint(1);
            this.N = paint;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(pm.M(2.0f));
        }
        setWillNotDraw(false);
    }

    public static md0 a(boolean z) {
        md0 md0Var = new md0((ave) null);
        md0Var.f(8);
        md0Var.p = z ? 0.8f : 1.1f;
        md0Var.h(eve.v0(null, eve.N7, false), eve.v0(null, eve.U7, false));
        return md0Var;
    }

    public static mm2 b(Context context, boolean z) {
        mm2 mm2Var = new mm2(new xh5(new jn8(eve.vk, eve.uk, -1, -1, null), (byte) 5), context.getResources().getDrawable(R.drawable.msg_settings_premium), 0, 0);
        if (z) {
            int M = pm.M(18.0f);
            int M2 = pm.M(18.0f);
            mm2Var.e = M;
            mm2Var.f = M2;
        }
        return mm2Var;
    }

    public final void c(boolean z, boolean z2) {
        cg2 cg2Var = this.d;
        if (cg2Var != null) {
            cg2Var.a(z, z2);
            return;
        }
        if (this.w != 2 || this.L == z) {
            return;
        }
        this.L = z;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (z2) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new v94((Object) this, (byte) 22));
            this.K.addListener(new xe4((Object) this, (byte) 13));
            this.K.setDuration(180L);
            this.K.setInterpolator(q33.g);
            this.K.start();
        } else {
            float f = this.L ? 0.82f : 1.0f;
            vf0 vf0Var = this.a;
            vf0Var.setScaleX(f);
            vf0Var.setScaleY(this.L ? 0.82f : 1.0f);
            this.M = this.L ? 1.0f : 0.0f;
        }
        invalidate();
    }

    public final void d(Object obj, CharSequence charSequence, CharSequence charSequence2) {
        this.f = obj;
        this.n = charSequence2;
        this.h = charSequence;
        this.I = false;
        this.r = false;
        this.s = false;
        f(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        jn8 jn8Var;
        super.dispatchDraw(canvas);
        float e = this.R.e(this.S);
        if (e > 0.0f) {
            vf0 vf0Var = this.a;
            float height = (vf0Var.getHeight() / 2.0f) + vf0Var.getY() + pm.M(18.0f);
            float width = (vf0Var.getWidth() / 2.0f) + vf0Var.getX() + pm.M(18.0f);
            canvas.save();
            Paint paint2 = eve.q0;
            int i = eve.X5;
            ave aveVar = this.Q;
            paint2.setColor(eve.u0(i, aveVar));
            canvas.drawCircle(width, height, pm.M(11.33f) * e, eve.q0);
            if (this.U == null) {
                jn8 jn8Var2 = this.W;
                if (jn8Var2 == null) {
                    jn8 jn8Var3 = new jn8(eve.uk, eve.vk, -1, -1, this.Q);
                    this.W = jn8Var3;
                    jn8Var = jn8Var3;
                } else {
                    jn8Var = jn8Var2;
                }
                jn8Var.d((int) (width - pm.M(10.0f)), 0.0f, (int) (height - pm.M(10.0f)), (int) (pm.M(10.0f) + width), 0.0f, (int) (pm.M(10.0f) + height));
                paint = this.W.f;
            } else {
                Paint paint3 = this.b0;
                if (paint3 == null) {
                    paint3 = new Paint();
                    this.b0 = paint3;
                }
                paint3.setColor(eve.u0(eve.W7, aveVar));
                paint = this.b0;
            }
            canvas.drawCircle(width, height, pm.M(10.0f) * e, paint);
            if (this.a0 == null) {
                Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_mini_lock2).mutate();
                this.a0 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            this.a0.setBounds((int) (width - (((r2.getIntrinsicWidth() / 2.0f) * 0.875f) * e)), (int) (height - (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f) * e)), (int) (((this.a0.getIntrinsicWidth() / 2.0f) * 0.875f * e) + width), (int) (((this.a0.getIntrinsicHeight() / 2.0f) * 0.875f * e) + height));
            this.a0.setAlpha((int) (e * 255.0f));
            this.a0.draw(canvas);
            canvas.restore();
        }
    }

    public final void e(TLObject tLObject, String str, String str2, boolean z) {
        d(tLObject, str, str2);
        this.I = z;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i) {
        String str;
        jlb jlbVar;
        String str2;
        String str3;
        x9d x9dVar;
        CharSequence charSequence;
        char c;
        Object obj = this.f;
        if (obj == null || this.r || this.s) {
            return;
        }
        boolean z = obj instanceof String;
        ave aveVar = this.Q;
        cg2 cg2Var = this.d;
        boolean z2 = this.O;
        vf0 vf0Var = this.a;
        xg0 xg0Var = this.b;
        md0 md0Var = this.e;
        nka nkaVar = this.c;
        if (z) {
            ((FrameLayout.LayoutParams) xg0Var.getLayoutParams()).topMargin = pm.M(15.0f);
            ViewGroup.LayoutParams layoutParams = vf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams2 = vf0Var.getLayoutParams();
            int M = pm.M(38.0f);
            layoutParams2.height = M;
            layoutParams.width = M;
            if (cg2Var != null) {
                ((FrameLayout.LayoutParams) cg2Var.getLayoutParams()).topMargin = pm.M(25.0f);
                if (md6.a0) {
                    ((FrameLayout.LayoutParams) cg2Var.getLayoutParams()).rightMargin = pm.M(31.0f);
                } else {
                    ((FrameLayout.LayoutParams) cg2Var.getLayoutParams()).leftMargin = pm.M(32.0f);
                }
            }
            String str4 = (String) this.f;
            str4.getClass();
            char c2 = 65535;
            switch (str4.hashCode()) {
                case -1716307998:
                    if (str4.equals("archived")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1237460524:
                    if (str4.equals("groups")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1197490811:
                    if (str4.equals("non_contacts")) {
                        c = 2;
                        c2 = c;
                        break;
                    }
                    break;
                case -567451565:
                    if (str4.equals("contacts")) {
                        c = 3;
                        c2 = c;
                        break;
                    }
                    break;
                case -268161860:
                    if (str4.equals("new_chats")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 3029900:
                    if (str4.equals("bots")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case 3496342:
                    if (str4.equals("read")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case 104264043:
                    if (str4.equals("muted")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 151051367:
                    if (str4.equals("existing_chats")) {
                        c2 = '\b';
                        break;
                    }
                    break;
                case 1432626128:
                    if (str4.equals("channels")) {
                        c2 = '\t';
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    md0Var.f(11);
                    break;
                case 1:
                    md0Var.f(6);
                    break;
                case 2:
                    md0Var.f(5);
                    break;
                case 3:
                    md0Var.f(4);
                    break;
                case 4:
                    md0Var.f(24);
                    break;
                case 5:
                    md0Var.f(8);
                    break;
                case 6:
                    md0Var.f(10);
                    break;
                case 7:
                    md0Var.f(9);
                    break;
                case '\b':
                    md0Var.f(23);
                    break;
                case '\t':
                    md0Var.f(7);
                    break;
            }
            this.y = null;
            xg0Var.l(this.h, true);
            nkaVar.l(null, false);
            vf0Var.p(null, "50_50", md0Var);
        } else {
            CharSequence charSequence2 = this.n;
            if (charSequence2 == null || !TextUtils.isEmpty(charSequence2)) {
                ((FrameLayout.LayoutParams) xg0Var.getLayoutParams()).topMargin = pm.M(10.0f);
            } else {
                ((FrameLayout.LayoutParams) xg0Var.getLayoutParams()).topMargin = pm.M(19.0f);
            }
            ViewGroup.LayoutParams layoutParams3 = vf0Var.getLayoutParams();
            ViewGroup.LayoutParams layoutParams4 = vf0Var.getLayoutParams();
            int M2 = pm.M(46.0f);
            layoutParams4.height = M2;
            layoutParams3.width = M2;
            if (cg2Var != null) {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) cg2Var.getLayoutParams();
                int M3 = pm.M(29.0f);
                byte b = this.J;
                layoutParams5.topMargin = M3 + b;
                if (md6.a0) {
                    ((FrameLayout.LayoutParams) cg2Var.getLayoutParams()).rightMargin = pm.M(40.0f) + b;
                } else {
                    ((FrameLayout.LayoutParams) cg2Var.getLayoutParams()).leftMargin = pm.M(40.0f) + b;
                }
            }
            Object obj2 = this.f;
            if (!(obj2 instanceof w8d)) {
                jlb jlbVar2 = (jlb) obj2;
                cob cobVar = jlbVar2.photo;
                TLRPC.FileLocation fileLocation = cobVar != null ? cobVar.photo_small : null;
                if (i != 0) {
                    int i2 = rd7.A5;
                    boolean z3 = ((i & 2) == 0 || fileLocation == null) ? false : true;
                    if (z3 || this.h != null || (str2 = this.y) == null || (i & 1) == 0) {
                        str = null;
                    } else {
                        str = jlbVar2.title;
                        if (!str.equals(str2)) {
                            z3 = true;
                        }
                    }
                    if (!z3) {
                        return;
                    }
                } else {
                    str = null;
                }
                md0Var.o(jlbVar2);
                CharSequence charSequence3 = this.h;
                if (charSequence3 != null) {
                    this.y = null;
                    xg0Var.l(charSequence3, true);
                } else {
                    if (str == null) {
                        str = jlbVar2.title;
                    }
                    this.y = str;
                    xg0Var.l(str, false);
                }
                if (this.n == null) {
                    int i3 = eve.s6;
                    nkaVar.setTag(Integer.valueOf(i3));
                    if (z2) {
                        i3 = eve.Xg;
                    }
                    fwe.W(nkaVar, i3, null);
                    nkaVar.setEmojiColor(nkaVar.getTextColor());
                    if (jlbVar2.participants_count != 0) {
                        if (!lc2.T(jlbVar2) || jlbVar2.megagroup) {
                            nkaVar.l(md6.G(jlbVar2.participants_count, "Members", new Object[0]), false);
                        } else {
                            nkaVar.l(md6.G(jlbVar2.participants_count, "Subscribers", new Object[0]), false);
                        }
                    } else if (jlbVar2.has_geo) {
                        nkaVar.l(md6.M0(2131748248, null), false);
                    } else if (lc2.t0(jlbVar2)) {
                        if (!lc2.T(jlbVar2) || jlbVar2.megagroup) {
                            nkaVar.l(md6.M0(2131748244, null), false);
                        } else {
                            nkaVar.l(md6.M0(2131752247, null), false);
                        }
                    } else if (!lc2.T(jlbVar2) || jlbVar2.megagroup) {
                        nkaVar.l(md6.M0(2131748247, null), false);
                    } else {
                        nkaVar.l(md6.M0(2131752258, null), false);
                    }
                }
                vf0Var.h(jlbVar2, md0Var);
                jlbVar = jlbVar2;
                vf0Var.setRoundRadius(pm.M((jlbVar == null && jlbVar.forum) ? 14.0f : 24.0f));
                charSequence = this.n;
                if (charSequence != null) {
                    nkaVar.l(charSequence, true);
                    int i4 = eve.s6;
                    nkaVar.setTag(Integer.valueOf(i4));
                    if (z2) {
                        i4 = eve.Xg;
                    }
                    fwe.W(nkaVar, i4, aveVar);
                    nkaVar.setEmojiColor(nkaVar.getTextColor());
                }
                g();
            }
            w8d w8dVar = (w8d) obj2;
            if (this.P && hif.D(w8dVar)) {
                xg0Var.l(md6.M0(2131745430, null), true);
                nkaVar.l(null, false);
                md0Var.f(1);
                vf0Var.m(null, "50_50", md0Var, w8dVar);
                ((FrameLayout.LayoutParams) xg0Var.getLayoutParams()).topMargin = pm.M(19.0f);
                return;
            }
            u9d u9dVar = w8dVar.photo;
            TLRPC.FileLocation fileLocation2 = u9dVar != null ? u9dVar.photo_small : null;
            if (i != 0) {
                int i5 = rd7.A5;
                boolean z4 = ((i & 2) == 0 || fileLocation2 == null) ? false : true;
                if (this.n == null && !z4 && (i & 4) != 0) {
                    x9d x9dVar2 = w8dVar.status;
                    if ((x9dVar2 != null ? x9dVar2.expires : 0) != this.H) {
                        z4 = true;
                    }
                }
                if (z4 || this.h != null || this.y == null || (i & 1) == 0) {
                    str3 = null;
                } else {
                    str3 = hif.r(w8dVar);
                    if (!str3.equals(this.y)) {
                        z4 = true;
                    }
                }
                if (!z4) {
                    return;
                }
            } else {
                str3 = null;
            }
            md0Var.p(w8dVar);
            x9d x9dVar3 = w8dVar.status;
            this.H = x9dVar3 != null ? x9dVar3.expires : 0;
            CharSequence charSequence4 = this.h;
            if (charSequence4 != null) {
                this.y = null;
                xg0Var.l(charSequence4, true);
            } else {
                if (str3 == null) {
                    str3 = hif.r(w8dVar);
                }
                this.y = str3;
                xg0Var.l(str3, false);
            }
            if (this.n == null) {
                if (w8dVar.bot) {
                    int i6 = eve.s6;
                    nkaVar.setTag(Integer.valueOf(i6));
                    if (z2) {
                        i6 = eve.Xg;
                    }
                    fwe.W(nkaVar, i6, aveVar);
                    nkaVar.l(md6.M0(2131753111, null), false);
                } else {
                    long j = w8dVar.id;
                    int i7 = this.x;
                    if (j == yhf.h(i7).e() || (((x9dVar = w8dVar.status) != null && x9dVar.expires > ConnectionsManager.getInstance(i7).getCurrentTime()) || rd7.w1(i7).f0.containsKey(Long.valueOf(w8dVar.id)))) {
                        int i8 = eve.h6;
                        nkaVar.setTag(Integer.valueOf(i8));
                        if (z2) {
                            i8 = eve.Yg;
                        }
                        fwe.W(nkaVar, i8, aveVar);
                        nkaVar.l(md6.M0(2131747358, null), false);
                    } else {
                        int i9 = eve.s6;
                        nkaVar.setTag(Integer.valueOf(i9));
                        if (z2) {
                            i9 = eve.Xg;
                        }
                        fwe.W(nkaVar, i9, aveVar);
                        nkaVar.l(md6.d0(i7, w8dVar, null, null), false);
                    }
                }
                nkaVar.setEmojiColor(nkaVar.getTextColor());
            }
            vf0Var.h(w8dVar, md0Var);
        }
        jlbVar = null;
        vf0Var.setRoundRadius(pm.M((jlbVar == null && jlbVar.forum) ? 14.0f : 24.0f));
        charSequence = this.n;
        if (charSequence != null) {
        }
        g();
    }

    public final void g() {
        jrc jrcVar = null;
        if (this.V) {
            mrc mrcVar = this.U;
            if (mrcVar != null) {
                jrcVar = mrcVar;
            } else if (this.f instanceof w8d) {
                jrcVar = rd7.w1(this.x).R2(((w8d) this.f).id);
            }
        }
        boolean z = jrcVar instanceof mrc;
        if (this.S == z && this.T == pth.j(jrcVar)) {
            return;
        }
        this.S = z;
        this.T = pth.j(jrcVar);
        this.R.g(this.S, true);
        invalidate();
    }

    public cg2 getCheckBox() {
        return this.d;
    }

    public Object getObject() {
        return this.f;
    }

    public nka getStatusTextView() {
        return this.c;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.R.e(this.S);
        ave aveVar = this.Q;
        if (e <= 0.0f && this.w == 2 && (this.L || this.M > 0.0f)) {
            int u0 = eve.u0(eve.Q6, aveVar);
            Paint paint = this.N;
            paint.setColor(u0);
            vf0 vf0Var = this.a;
            canvas.drawCircle((vf0Var.getMeasuredWidth() / 2) + vf0Var.getLeft(), (vf0Var.getMeasuredHeight() / 2) + vf0Var.getTop(), (pm.M(4.0f) * this.M) + pm.M(18.0f), paint);
        }
        if (this.I) {
            boolean z = md6.a0;
            byte b = this.J;
            int M = pm.M(z ? 0.0f : b + 72);
            int measuredWidth = getMeasuredWidth() - pm.M(md6.a0 ? b + 72 : 0.0f);
            if (!this.O) {
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), eve.V0(aveVar));
            } else {
                eve.i0.setColor(eve.u0(eve.Pg, aveVar));
                canvas.drawRect(M, getMeasuredHeight() - 1, measuredWidth, getMeasuredHeight(), eve.i0);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        cg2 cg2Var = this.d;
        if (cg2Var != null ? cg2Var.a.q : this.L) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        Object obj = this.f;
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pm.M((!(obj instanceof String) || "premium".equalsIgnoreCase((String) obj) || "miniapps".equalsIgnoreCase((String) this.f)) ? 58.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setCheckBoxEnabled(boolean z) {
        cg2 cg2Var = this.d;
        if (cg2Var != null) {
            cg2Var.setEnabled(z);
        }
    }

    public void setDrawDivider(boolean z) {
        this.I = z;
        invalidate();
    }

    public void setForbiddenCheck(boolean z) {
        this.d.setForbidden(z);
    }

    @Override // xue
    public final void updateColors() {
        int textColor;
        nka nkaVar = this.c;
        if (nkaVar != null) {
            try {
                if (this.f != null && !this.r && !this.s && (textColor = nkaVar.getTextColor()) != this.c0) {
                    this.c0 = textColor;
                    nkaVar.setEmojiColor(textColor);
                }
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        vf0 vf0Var = this.a;
        if (vf0Var != null) {
            vf0Var.invalidate();
        }
        try {
            if (!this.s || vf0Var == null) {
                return;
            }
            Drawable s = vf0Var.getImageReceiver().s();
            if (s instanceof md0) {
                ((md0) s).h(eve.v0(null, eve.N7, false), eve.v0(null, eve.U7, false));
                vf0Var.invalidate();
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    public xe5(Context context, int i, int i2, boolean z) {
        this(i, i2, null, context, z, false);
    }
}
