// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wf9 {
    public static int X;
    public float A;
    public boolean B;
    public int C;
    public boolean D;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final wja K;
    public float O;
    public float P;
    public tf9 Q;
    public boolean R;
    public yc9 S;
    public float a;
    public int b;
    public int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int k;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public final float q;
    public int r;
    public final rg0 w;
    public fc7 x;
    public k0c y;
    public Integer z;
    public static final Paint T = new Paint(1);
    public static final Paint U = new Paint(1);
    public static final Paint V = new Paint(1);
    public static final TextPaint W = new TextPaint(1);
    public static final sf9 Y = new sf9();
    public static int Z = 1;
    public static final wt7 a0 = new wt7(18);
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final HashMap u = new HashMap();
    public final HashMap v = new HashMap();
    public final HashMap E = new HashMap();
    public final ArrayList L = new ArrayList();
    public final RectF M = new RectF();
    public final Rect N = new Rect();
    public final int l = znc.t0;

    public wf9(rg0 rg0Var, wja wjaVar) {
        this.w = rg0Var;
        this.K = wjaVar;
        n(this.y);
        this.q = ViewConfiguration.get(a.b).getScaledTouchSlop();
    }

    public static boolean g(TLRPC.Reaction reaction, TLRPC.Reaction reaction2) {
        return ((reaction instanceof TLRPC.TL_reactionEmoji) && (reaction2 instanceof TLRPC.TL_reactionEmoji)) ? TextUtils.equals(((TLRPC.TL_reactionEmoji) reaction).emoticon, ((TLRPC.TL_reactionEmoji) reaction2).emoticon) : (reaction instanceof TLRPC.TL_reactionCustomEmoji) && (reaction2 instanceof TLRPC.TL_reactionCustomEmoji) && ((TLRPC.TL_reactionCustomEmoji) reaction).document_id == ((TLRPC.TL_reactionCustomEmoji) reaction2).document_id;
    }

    public static void h(RectF rectF, RectF rectF2, Path path) {
        path.rewind();
        float f = rectF.left;
        rectF2.set(f, rectF.top, bm.M(12.0f) + f, rectF.top + bm.M(12.0f));
        path.arcTo(rectF2, -90.0f, -90.0f, false);
        rectF2.set(rectF.left, rectF.bottom - bm.M(12.0f), rectF.left + bm.M(12.0f), rectF.bottom);
        path.arcTo(rectF2, -180.0f, -90.0f, false);
        float f2 = rectF.height() > ((float) bm.M(26.0f)) ? 1.4f : 0.0f;
        float O = rectF.right - bm.O(9.09f);
        float O2 = O - bm.O(0.056f);
        float O3 = bm.O(1.22f) + O;
        float O4 = bm.O(3.07f) + O;
        float O5 = bm.O(2.406f) + O;
        float O6 = bm.O(8.27f + f2) + O;
        float O7 = bm.O(8.923f + f2) + O;
        float O8 = bm.O(1.753f) + rectF.top;
        float O9 = rectF.bottom - bm.O(1.753f);
        float O10 = bm.O(0.663f) + rectF.top;
        float O11 = rectF.bottom - bm.O(0.663f);
        float f3 = 10.263f + f2;
        float O12 = bm.O(f3) + rectF.top;
        float O13 = rectF.bottom - bm.O(f3);
        float f4 = f2 + 11.333f;
        float O14 = bm.O(f4) + rectF.top;
        float O15 = rectF.bottom - bm.O(f4);
        path.lineTo(O2, rectF.bottom);
        path.cubicTo(O3, rectF.bottom, O5, O11, O4, O9);
        path.lineTo(O6, O13);
        path.cubicTo(O7, O15, O7, O14, O6, O12);
        path.lineTo(O4, O8);
        float f5 = rectF.top;
        path.cubicTo(O5, O10, O3, f5, O2, f5);
        path.close();
    }

    public static long j(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return ((TLRPC.User) tLObject).id;
        }
        if (tLObject instanceof TLRPC.Chat) {
            return ((TLRPC.Chat) tLObject).id;
        }
        return 0L;
    }

    public static void n(k0c k0cVar) {
        T.setColor(p0c.u0(p0c.Te, k0cVar));
        int u0 = p0c.u0(p0c.Bi, k0cVar);
        TextPaint textPaint = W;
        textPaint.setColor(u0);
        nu9.p(textPaint, bm.M(12.0f));
        V.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public final boolean a() {
        ArrayList arrayList;
        rd0 rd0Var;
        int i;
        int i2;
        if (this.x == null) {
            return false;
        }
        HashMap hashMap = this.v;
        hashMap.clear();
        int i3 = 0;
        while (true) {
            arrayList = this.t;
            if (i3 >= arrayList.size()) {
                break;
            }
            ((tf9) arrayList.get(i3)).b();
            i3++;
        }
        arrayList.clear();
        hashMap.putAll(this.u);
        int i4 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.s;
            if (i4 >= arrayList2.size()) {
                break;
            }
            tf9 tf9Var = (tf9) arrayList2.get(i4);
            String str = tf9Var.n;
            r03 r03Var = tf9Var.E;
            tf9 tf9Var2 = (tf9) hashMap.get(str);
            if (tf9Var2 != null) {
                hashMap.remove(tf9Var.n);
                int i5 = tf9Var.w;
                int i6 = tf9Var2.w;
                if (i5 == i6 && tf9Var.x == tf9Var2.x && tf9Var.z == tf9Var2.z && tf9Var.v == tf9Var2.v && tf9Var.o == tf9Var2.o && tf9Var.S == null && tf9Var2.S == null) {
                    tf9Var.b = (byte) 0;
                    i4++;
                } else {
                    tf9Var.c = i6;
                    tf9Var.d = tf9Var2.x;
                    tf9Var.e = tf9Var2.z;
                    tf9Var.h = tf9Var2.M;
                    tf9Var.f = tf9Var2.N;
                    tf9Var.g = tf9Var2.O;
                    tf9Var.b = (byte) 3;
                    int i7 = tf9Var.v;
                    int i8 = tf9Var2.v;
                    if (i7 != i8 && r03Var != null) {
                        r03Var.c(i8, false);
                        r03Var.c(tf9Var.v, true);
                    }
                    if (tf9Var.S == null) {
                        if (tf9Var2.S != null) {
                            tf9Var.p(new ArrayList());
                        }
                    }
                    if (tf9Var2.S == null) {
                        tf9Var2.p(new ArrayList());
                    }
                    ArrayList arrayList3 = tf9Var2.T;
                    ArrayList arrayList4 = tf9Var.T;
                    if (arrayList3 != null && arrayList4 != null && arrayList3.size() == arrayList4.size()) {
                        for (0; i2 < arrayList3.size(); i2 + 1) {
                            TLObject tLObject = (TLObject) arrayList3.get(i2);
                            TLObject tLObject2 = (TLObject) arrayList4.get(i2);
                            i2 = (tLObject == null || tLObject2 == null || j(tLObject) != j(tLObject2)) ? 0 : i2 + 1;
                        }
                    }
                    rd0 rd0Var2 = tf9Var.S;
                    if (rd0Var2 != null && (rd0Var = tf9Var2.S) != null) {
                        ValueAnimator valueAnimator = rd0Var.f;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            if (rd0Var2.w) {
                                rd0Var2.w = false;
                                rd0Var2.k();
                            }
                        }
                        TLObject[] tLObjectArr = new TLObject[3];
                        int i9 = 0;
                        while (true) {
                            i = this.l;
                            if (i9 >= 3) {
                                break;
                            }
                            tLObjectArr[i9] = rd0Var2.b[i9].h;
                            rd0Var2.j(i9, i, rd0Var.b[i9].h);
                            i9++;
                        }
                        rd0Var2.a(false, true);
                        for (int i10 = 0; i10 < 3; i10++) {
                            rd0Var2.j(i10, i, tLObjectArr[i10]);
                        }
                        rd0Var2.d = true;
                        rd0Var2.a(true, false);
                    }
                }
            } else {
                tf9Var.b = (byte) 1;
            }
            z = true;
            i4++;
        }
        if (!hashMap.isEmpty()) {
            arrayList.addAll(hashMap.values());
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((tf9) arrayList.get(i11)).k = ((tf9) arrayList.get(i11)).m;
                ((tf9) arrayList.get(i11)).a();
            }
            z = true;
        }
        if (this.h) {
            float f = this.f;
            if (f != this.b || this.g != this.c) {
                this.i = true;
                this.d = f;
                this.e = this.g;
                z = true;
            }
        }
        if (this.C != this.o) {
            z = true;
        }
        int i12 = this.F;
        if (i12 == this.n) {
            return z;
        }
        this.j = true;
        this.G = i12;
        return true;
    }

    public final void b(vf9 vf9Var) {
        int i = 0;
        if (vf9Var.g == 0) {
            HashMap hashMap = this.E;
            if (hashMap.get(vf9Var) == null) {
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.n0(this.w);
                int i2 = X;
                X = i2 + 1;
                imageReceiver.v1 = Integer.toString(i2);
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(this.l).r.get(vf9Var.f);
                if (tL_availableReaction != null) {
                    imageReceiver.b0(gu5.b(tL_availableReaction.center_icon), "40_40_nolimit", null, "tgs", tL_availableReaction, 1);
                }
                imageReceiver.L(0);
                imageReceiver.H();
                hashMap.put(vf9Var, imageReceiver);
                return;
            }
        }
        if (!this.J || vf9Var.g == 0) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                return;
            }
            if (vf9Var.f(((tf9) arrayList.get(i)).q)) {
                ((tf9) arrayList.get(i)).q();
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c(MotionEvent motionEvent) {
        fc7 fc7Var;
        TLRPC.Message message;
        int i = 0;
        if (this.p || (fc7Var = this.x) == null || (message = fc7Var.k) == null || message.reactions == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        rg0 rg0Var = this.w;
        float paddingTop = y - rg0Var.getPaddingTop();
        if (rg0Var instanceof im1) {
            x -= ((im1) rg0Var).J / 2.0f;
        }
        float f = x - this.b;
        float f2 = paddingTop - this.c;
        byte b = 2;
        if (motionEvent.getAction() == 0) {
            ArrayList arrayList = this.s;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                if (f <= ((tf9) arrayList.get(i)).w || f >= ((tf9) arrayList.get(i)).w + ((tf9) arrayList.get(i)).z || f2 <= ((tf9) arrayList.get(i)).x || f2 >= ((tf9) arrayList.get(i)).x + ((tf9) arrayList.get(i)).A) {
                    i++;
                } else {
                    this.O = motionEvent.getX();
                    this.P = paddingTop;
                    this.Q = (tf9) arrayList.get(i);
                    yc9 yc9Var = this.S;
                    if (yc9Var != null) {
                        bm.r(yc9Var);
                        this.S = null;
                    }
                    this.Q.X.c(true);
                    yc9 yc9Var2 = new yc9(this, this.Q, b);
                    this.S = yc9Var2;
                    bm.h3(yc9Var2, ViewConfiguration.getLongPressTimeout());
                    this.R = true;
                }
            }
        } else if (motionEvent.getAction() == 2) {
            boolean z = this.R;
            float f3 = this.q;
            if ((z && Math.abs(motionEvent.getX() - this.O) > f3) || Math.abs(paddingTop - this.P) > f3) {
                this.R = false;
                tf9 tf9Var = this.Q;
                if (tf9Var != null) {
                    tf9Var.X.c(false);
                }
                this.Q = null;
                yc9 yc9Var3 = this.S;
                if (yc9Var3 != null) {
                    bm.r(yc9Var3);
                    this.S = null;
                }
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            yc9 yc9Var4 = this.S;
            if (yc9Var4 != null) {
                bm.r(yc9Var4);
                this.S = null;
            }
            if (this.R && this.Q != null && motionEvent.getAction() == 1) {
                ((mr5) rg0Var).d(this.Q.a, false, motionEvent.getX(), paddingTop);
            }
            this.R = false;
            tf9 tf9Var2 = this.Q;
            if (tf9Var2 != null) {
                tf9Var2.X.c(false);
            }
            this.Q = null;
        }
        return this.R;
    }

    public final void d(Canvas canvas, float f, Integer num) {
        float f2;
        float f3;
        float f4;
        Canvas canvas2 = canvas;
        boolean z = this.p;
        ArrayList arrayList = this.t;
        if (z && arrayList.isEmpty()) {
            return;
        }
        float f5 = this.b;
        float f6 = this.c;
        if (this.p) {
            f5 = this.f;
            f6 = this.g;
        } else if (this.i) {
            float f7 = 1.0f - f;
            f5 = (f5 * f) + (this.d * f7);
            f6 = (f6 * f) + (this.e * f7);
        }
        float f8 = f5;
        float f9 = f6;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.s;
            if (i2 >= arrayList2.size()) {
                break;
            }
            tf9 tf9Var = (tf9) arrayList2.get(i2);
            if (this.z == null && num == null && this.A < 0.5f) {
                tf9Var.c();
            }
            if (!Integer.valueOf(tf9Var.q.hashCode()).equals(this.z) && (num == null || tf9Var.q.hashCode() == num.intValue())) {
                canvas2.save();
                float f10 = tf9Var.w;
                float f11 = tf9Var.x;
                if (f != 1.0f && tf9Var.b == 3) {
                    float f12 = 1.0f - f;
                    f10 = (f10 * f) + (tf9Var.c * f12);
                    f11 = (f11 * f) + (tf9Var.d * f12);
                }
                if (f == 1.0f || tf9Var.b != 1) {
                    f2 = 1.0f;
                } else {
                    float f13 = (f * 0.5f) + 0.5f;
                    canvas2.scale(f13, f13, (tf9Var.z / 2.0f) + f8 + f10, (tf9Var.A / 2.0f) + f9 + f11);
                    f2 = f;
                }
                float f14 = f10 + f8;
                float f15 = f11 + f9;
                if (tf9Var.b == 3) {
                    f3 = f2;
                    f4 = f;
                } else {
                    f3 = f2;
                    f4 = 1.0f;
                }
                tf9Var.d(canvas2, f14, f15, f4, f3, num != null, this.B, this.A);
                canvas2.restore();
            }
            i2++;
        }
        while (i < arrayList.size()) {
            tf9 tf9Var2 = (tf9) arrayList.get(i);
            float f16 = 1.0f - f;
            float f17 = (f16 * 0.5f) + 0.5f;
            canvas2.save();
            canvas2.scale(f17, f17, (tf9Var2.z / 2.0f) + tf9Var2.w + f8, (tf9Var2.A / 2.0f) + tf9Var2.x + f9);
            ((tf9) arrayList.get(i)).d(canvas2, tf9Var2.w + f8, tf9Var2.x + f9, 1.0f, f16, false, this.B, this.A);
            canvas.restore();
            i++;
            canvas2 = canvas;
        }
    }

    public final void e(Canvas canvas, float f) {
        float f2;
        boolean z = this.p;
        ArrayList arrayList = this.t;
        if (z && arrayList.isEmpty()) {
            return;
        }
        float f3 = this.b;
        float f4 = this.c;
        float f5 = 1.0f;
        if (this.p) {
            f3 = this.f;
            f4 = this.g;
        } else if (this.i) {
            float f6 = 1.0f - f;
            f3 = (f3 * f) + (this.d * f6);
            f4 = (f4 * f) + (this.e * f6);
        }
        int i = 0;
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.s;
            if (i >= arrayList2.size()) {
                break;
            }
            tf9 tf9Var = (tf9) arrayList2.get(i);
            if (tf9Var.l) {
                canvas.save();
                float f7 = tf9Var.w;
                float f8 = tf9Var.x;
                if (f != f5) {
                    f2 = f5;
                    if (tf9Var.b == 3) {
                        float f9 = f2 - f;
                        f7 = (f7 * f) + (tf9Var.c * f9);
                        f8 = (f8 * f) + (tf9Var.d * f9);
                    }
                } else {
                    f2 = f5;
                }
                if (f != f5 && tf9Var.b == 1) {
                    float f10 = (f * 0.5f) + 0.5f;
                    canvas.scale(f10, f10, (tf9Var.z / 2.0f) + f3 + f7, (tf9Var.A / 2.0f) + f4 + f8);
                }
                z2 = z2 || tf9Var.f(canvas, f7 + f3, f8 + f4);
                canvas.restore();
            } else {
                f2 = f5;
            }
            i++;
            f5 = f2;
        }
        float f11 = f5;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tf9 tf9Var2 = (tf9) arrayList.get(i2);
            if (tf9Var2.l) {
                float f12 = ((f11 - f) * 0.5f) + 0.5f;
                canvas.save();
                canvas.scale(f12, f12, (tf9Var2.z / 2.0f) + tf9Var2.w + f3, (tf9Var2.A / 2.0f) + tf9Var2.x + f4);
                boolean z3 = z2 || ((tf9) arrayList.get(i2)).f(canvas, ((float) tf9Var2.w) + f3, ((float) tf9Var2.x) + f4);
                canvas.restore();
                z2 = z3;
            }
        }
    }

    public final void f(nu1 nu1Var, Canvas canvas, int i, Integer num) {
        if (this.p && this.t.isEmpty()) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i2 >= arrayList.size()) {
                return;
            }
            tf9 tf9Var = (tf9) arrayList.get(i2);
            if (num != null && tf9Var.q.hashCode() == num.intValue()) {
                RectF rectF = bm.P;
                rectF.set(tf9Var.s);
                float M = bm.M(140.0f);
                float M2 = bm.M(14.0f);
                float i3 = Utilities.i(rectF.left - bm.M(12.0f), ((this.w instanceof yd2 ? ((yd2) r8).getParentWidth() : bm.q.x) - M) - bm.M(24.0f), bm.M(24.0f));
                float f = rectF.top - M2;
                float f2 = i;
                float f3 = f + f2;
                RectF rectF2 = this.M;
                rectF2.set(i3, (f - M) + f2, M + i3, f3);
                float interpolation = a73.h.getInterpolation(this.A);
                bm.Z1(interpolation, rectF, rectF2, rectF2);
                int i4 = tf9Var.U;
                vf9 vf9Var = tf9Var.r;
                View view = tf9Var.V;
                if (tf9Var.e0 == null && tf9Var.f0 == null) {
                    if (view != null && (view.getParent() instanceof View)) {
                        view = (View) view.getParent();
                    }
                    if (tf9Var.q != null && !vf9Var.a) {
                        if (vf9Var.f != null) {
                            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i4).r.get(vf9Var.f);
                            if (tL_availableReaction != null && tL_availableReaction.activate_animation != null) {
                                tsb f4 = os3.f(tL_availableReaction.static_icon, p0c.U6, 1.0f, null);
                                ImageReceiver imageReceiver = new ImageReceiver(view);
                                tf9Var.e0 = imageReceiver;
                                imageReceiver.k0(7);
                                tf9Var.e0.H();
                                tf9Var.e0.o0(bm.M(14.0f));
                                ImageReceiver imageReceiver2 = tf9Var.e0;
                                imageReceiver2.v0 = true;
                                imageReceiver2.u0 = true;
                                imageReceiver2.L(1);
                                ImageReceiver imageReceiver3 = tf9Var.e0;
                                imageReceiver3.x0 = true;
                                imageReceiver3.b0(gu5.b(tL_availableReaction.activate_animation), "140_140", f4, null, tL_availableReaction, 1);
                            }
                        } else if (vf9Var.g != 0) {
                            qm qmVar = new qm(24, i4, vf9Var.g);
                            tf9Var.f0 = qmVar;
                            qmVar.b(view);
                        }
                    }
                }
                this.N.set((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                if (interpolation > 0.0f) {
                    ImageReceiver imageReceiver4 = tf9Var.e0;
                    if (imageReceiver4 != null) {
                        imageReceiver4.i0(rectF2);
                        tf9Var.e0.setAlpha(interpolation);
                        tf9Var.e0.g(canvas);
                    } else {
                        qm qmVar2 = tf9Var.f0;
                        if (qmVar2 != null) {
                            qmVar2.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
                            tf9Var.f0.setAlpha((int) (interpolation * 255.0f));
                            tf9Var.f0.draw(canvas);
                        }
                    }
                    nu1Var.invalidate();
                }
            }
            i2++;
        }
    }

    public final float i(float f) {
        if (!this.j) {
            return this.n;
        }
        return (this.n * f) + ((1.0f - f) * this.G);
    }

    public final tf9 k(vf9 vf9Var) {
        String l;
        if (vf9Var.a) {
            l = "stars";
        } else {
            String str = vf9Var.f;
            l = str != null ? str : Long.toString(vf9Var.g);
        }
        return l(l);
    }

    public final tf9 l(String str) {
        return (tf9) this.u.get(str);
    }

    public final boolean m() {
        if (this.I) {
            return !(this.p && this.t.isEmpty()) && nf6.e(8200) && nf6.e(131072);
        }
        return false;
    }

    public final void o(int i, int i2) {
        ArrayList arrayList;
        this.m = 0;
        this.o = 0;
        this.k = 0;
        this.n = 0;
        if (this.p) {
            return;
        }
        ArrayList arrayList2 = this.L;
        arrayList2.clear();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.s;
            if (i3 >= arrayList.size()) {
                break;
            }
            tf9 tf9Var = (tf9) arrayList.get(i3);
            tf9Var.getClass();
            io ioVar = tf9Var.F;
            r03 r03Var = tf9Var.E;
            float f = 8.0f;
            if (tf9Var.R) {
                tf9Var.z = bm.M(42.0f);
                tf9Var.A = bm.M(26.0f);
                if (tf9Var.t) {
                    tf9Var.z = (int) (ioVar.d + bm.M(8.0f) + tf9Var.z);
                } else if (r03Var != null && tf9Var.v > 1) {
                    tf9Var.z = nu9.w(8.0f, (int) Math.ceil(r03Var.l), tf9Var.z);
                }
            } else {
                tf9Var.z = bm.M(tf9Var.C != null ? 6.0f : 4.0f) + bm.M(20.0f) + bm.M(8.0f);
                if (tf9Var.S != null && tf9Var.T.size() > 0) {
                    tf9Var.T.size();
                    tf9Var.z = (int) ((bm.M(20.0f) * (tf9Var.T.size() > 1 ? tf9Var.T.size() - 1 : 0) * 0.8f) + bm.M(20.0f) + bm.M(2.0f) + bm.M(1.0f) + tf9Var.z);
                    tf9Var.S.o = bm.M(26.0f);
                } else if (tf9Var.t) {
                    tf9Var.z = (int) (ioVar.d + bm.M(8.0f) + tf9Var.z);
                } else {
                    int ceil = (int) Math.ceil(r03Var.l);
                    int i8 = tf9Var.z;
                    if (ceil > 0) {
                        int ceil2 = (int) Math.ceil(r03Var.l);
                        rg0 rg0Var = this.w;
                        if ((rg0Var instanceof yd2) && ((yd2) rg0Var).C2()) {
                            f = 9.0f;
                        }
                        tf9Var.z = nu9.w(f, ceil2, i8);
                    } else {
                        tf9Var.z = i8 - bm.M(1.0f);
                    }
                }
                tf9Var.A = bm.M(26.0f);
            }
            if (tf9Var.z + i4 > i) {
                arrayList2.add(Integer.valueOf(i4));
                i6 = nu9.w(4.0f, tf9Var.A, i6);
                i7++;
                i4 = 0;
            }
            tf9Var.w = i4;
            tf9Var.x = i6;
            tf9Var.y = i7;
            i4 = nu9.w(4.0f, tf9Var.z, i4);
            if (i4 > i5) {
                i5 = i4;
            }
            i3++;
        }
        arrayList2.add(Integer.valueOf(i4));
        if (i2 == 5 && !arrayList.isEmpty()) {
            int i9 = ((tf9) arrayList.get(0)).x;
            int i10 = 0;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (((tf9) arrayList.get(i11)).x != i9) {
                    int i12 = i11 - 1;
                    int i13 = i - (((tf9) arrayList.get(i12)).w + ((tf9) arrayList.get(i12)).z);
                    while (i10 < i11) {
                        ((tf9) arrayList.get(i10)).w += i13;
                        i10++;
                    }
                    i10 = i11;
                }
            }
            int size = arrayList.size() - 1;
            int i14 = i - (((tf9) arrayList.get(size)).w + ((tf9) arrayList.get(size)).z);
            while (i10 <= size) {
                ((tf9) arrayList.get(i10)).w += i14;
                i10++;
            }
        } else if (i2 == 1 && !arrayList.isEmpty()) {
            for (int i15 = 0; i15 < arrayList.size(); i15++) {
                tf9 tf9Var2 = (tf9) arrayList.get(i15);
                int i16 = tf9Var2.y;
                tf9Var2.w = (int) xr1.y(i, (i16 < 0 || i16 >= arrayList2.size()) ? 0.0f : ((Integer) arrayList2.get(tf9Var2.y)).intValue(), 2.0f, tf9Var2.w);
            }
        }
        this.r = i4;
        if (i2 == 5 || i2 == 1) {
            this.o = i;
        } else {
            this.o = i5;
        }
        this.m = i6 + (arrayList.size() == 0 ? 0 : bm.M(26.0f));
        this.a = 0.0f;
    }

    public final void p() {
        int i = 0;
        this.D = false;
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                break;
            }
            ((tf9) arrayList.get(i)).b();
            i++;
        }
        HashMap hashMap = this.E;
        if (!hashMap.isEmpty()) {
            Iterator it = hashMap.values().iterator();
            while (it.hasNext()) {
                ((ImageReceiver) it.next()).J();
            }
        }
        hashMap.clear();
    }

    public final void q() {
        HashMap hashMap = this.u;
        hashMap.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.s;
            if (i >= arrayList.size()) {
                this.h = !this.p;
                this.f = this.b;
                this.g = this.c;
                this.C = this.o;
                this.F = this.n;
                return;
            }
            hashMap.put(((tf9) arrayList.get(i)).n, (tf9) arrayList.get(i));
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0226 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(fc7 fc7Var, boolean z, k0c k0cVar) {
        int i;
        ?? r7;
        TLRPC.TL_messageReactions tL_messageReactions;
        boolean z2;
        int i2;
        TLRPC.ReactionCount reactionCount;
        tf9 tf9Var;
        boolean z3;
        int i3;
        int i4;
        int i5;
        boolean z4 = z;
        this.y = k0cVar;
        this.J = z4;
        this.x = fc7Var;
        ArrayList arrayList = this.s;
        ArrayList arrayList2 = new ArrayList(arrayList);
        ?? r5 = 0;
        r5 = 0;
        r5 = 0;
        this.H = false;
        this.I = false;
        arrayList.clear();
        if (fc7Var != null) {
            long E0 = fc7.E0(fc7Var.k);
            sf9 sf9Var = Y;
            sf9Var.a = E0;
            TLRPC.TL_messageReactions tL_messageReactions2 = fc7Var.k.reactions;
            if (tL_messageReactions2 != null && tL_messageReactions2.results != null) {
                int i6 = 0;
                for (int i7 = 0; i7 < fc7Var.k.reactions.results.size(); i7++) {
                    i6 += fc7Var.k.reactions.results.get(i7).count;
                }
                int i8 = this.l;
                TLRPC.ChatFull N0 = pk7.u1(i8).N0(-fc7.E0(fc7Var.k));
                if (!fc7Var.k.reactions.results.isEmpty() && N0 != null && N0.paid_reactions_available) {
                    boolean z5 = false;
                    for (int i9 = 0; i9 < fc7Var.k.reactions.results.size(); i9++) {
                        TLRPC.Reaction reaction = fc7Var.k.reactions.results.get(i9).reaction;
                        if (reaction instanceof TLRPC.TL_reactionPaid) {
                            z5 = true;
                        }
                        if (reaction instanceof TLRPC.TL_reactionEmoji) {
                            String str = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
                            TextUtils.equals("👍", str);
                            TextUtils.equals("👎", str);
                        }
                    }
                    if (!z5) {
                        z2 = true;
                        ArrayList arrayList3 = new ArrayList();
                        if (z2) {
                            arrayList3.add(new TLRPC.TL_reactionPaid());
                        }
                        i2 = -arrayList3.size();
                        while (i2 < fc7Var.k.reactions.results.size()) {
                            if (i2 < 0) {
                                reactionCount = new TLRPC.TL_reactionCount();
                                reactionCount.reaction = (TLRPC.Reaction) arrayList3.get(arrayList3.size() + i2);
                                reactionCount.chosen = r5;
                                reactionCount.count = r5 == true ? 1 : 0;
                            } else {
                                reactionCount = fc7Var.k.reactions.results.get(i2);
                            }
                            int i10 = r5 == true ? 1 : 0;
                            while (true) {
                                if (i10 >= arrayList2.size()) {
                                    tf9Var = null;
                                    break;
                                }
                                tf9Var = (tf9) arrayList2.get(i10);
                                if (tf9Var.q.equals(reactionCount.reaction)) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            uf9 uf9Var = new uf9(this, tf9Var, reactionCount, z4);
                            uf9Var.Q = fc7Var.F2();
                            arrayList.add(uf9Var);
                            this.I = (this.I || uf9Var.l) ? true : r5 == true ? 1 : 0;
                            if (!z4) {
                                TLRPC.Message message = fc7Var.k;
                                if (message.reactions.recent_reactions != null) {
                                    long E02 = fc7.E0(message);
                                    r03 r03Var = uf9Var.E;
                                    if (E02 <= 0 || moc.A(fc7.E0(fc7Var.k))) {
                                        i3 = i8;
                                        if (reactionCount.count <= 3 && i6 <= 3) {
                                            int i11 = 0;
                                            ArrayList arrayList4 = null;
                                            while (i11 < fc7Var.k.reactions.recent_reactions.size()) {
                                                TLRPC.MessagePeerReaction messagePeerReaction = fc7Var.k.reactions.recent_reactions.get(i11);
                                                vf9 d = vf9.d(messagePeerReaction.reaction);
                                                vf9 d2 = vf9.d(reactionCount.reaction);
                                                int i12 = i11;
                                                int i13 = i6;
                                                int i14 = i2;
                                                TLObject d22 = pk7.u1(i3).d2(fc7.F1(messagePeerReaction.peer_id));
                                                if (d.equals(d2) && d22 != null) {
                                                    if (arrayList4 == null) {
                                                        arrayList4 = new ArrayList();
                                                    }
                                                    arrayList4.add(d22);
                                                }
                                                i11 = i12 + 1;
                                                i6 = i13;
                                                i2 = i14;
                                            }
                                            i4 = i6;
                                            i5 = i2;
                                            uf9Var.p(arrayList4);
                                            if (arrayList4 != null && !arrayList4.isEmpty()) {
                                                z3 = false;
                                                uf9Var.v = 0;
                                                r03Var.c(0, false);
                                                if (!this.D) {
                                                    uf9Var.a();
                                                }
                                                i2 = i5 + 1;
                                                r5 = z3;
                                                i8 = i3;
                                                i6 = i4;
                                                z4 = z;
                                            }
                                            z3 = false;
                                            if (!this.D) {
                                            }
                                            i2 = i5 + 1;
                                            r5 = z3;
                                            i8 = i3;
                                            i6 = i4;
                                            z4 = z;
                                        }
                                    } else {
                                        ArrayList arrayList5 = new ArrayList();
                                        TLRPC.User f = znc.h(i8).f();
                                        TLRPC.User Z1 = pk7.u1(i8).Z1(Long.valueOf(fc7.E0(fc7Var.k)));
                                        i3 = i8;
                                        if (reactionCount.count == 2) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                            if (Z1 != null) {
                                                arrayList5.add(Z1);
                                            }
                                        } else if (reactionCount.chosen) {
                                            if (f != null) {
                                                arrayList5.add(f);
                                            }
                                        } else if (Z1 != null) {
                                            arrayList5.add(Z1);
                                        }
                                        uf9Var.p(arrayList5);
                                        if (!arrayList5.isEmpty()) {
                                            uf9Var.v = 0;
                                            r03Var.c(0, false);
                                        }
                                    }
                                    i4 = i6;
                                    i5 = i2;
                                    z3 = false;
                                    if (!this.D) {
                                    }
                                    i2 = i5 + 1;
                                    r5 = z3;
                                    i8 = i3;
                                    i6 = i4;
                                    z4 = z;
                                }
                            }
                            z3 = r5 == true ? 1 : 0;
                            i3 = i8;
                            i4 = i6;
                            i5 = i2;
                            if (!this.D) {
                            }
                            i2 = i5 + 1;
                            r5 = z3;
                            i8 = i3;
                            i6 = i4;
                            z4 = z;
                        }
                    }
                }
                z2 = false;
                ArrayList arrayList32 = new ArrayList();
                if (z2) {
                }
                i2 = -arrayList32.size();
                while (i2 < fc7Var.k.reactions.results.size()) {
                }
            }
            i = r5;
            if (!arrayList.isEmpty()) {
                Collections.sort(arrayList, sf9Var);
                for (int i15 = i; i15 < arrayList.size(); i15++) {
                    TLRPC.ReactionCount reactionCount2 = ((tf9) arrayList.get(i15)).a;
                    int i16 = Z;
                    Z = i16 + 1;
                    reactionCount2.lastDrawnPosition = i16;
                }
            }
            TLRPC.Message message2 = fc7Var.k;
            if (message2 != null && (tL_messageReactions = message2.reactions) != null) {
                for (int i17 = i; i17 < tL_messageReactions.recent_reactions.size(); i17++) {
                    if (tL_messageReactions.recent_reactions.get(i17).unread) {
                        r7 = 1;
                        break;
                    }
                }
            }
            r7 = i;
            this.H = r7;
        } else {
            i = 0;
        }
        for (int i18 = i; i18 < arrayList2.size(); i18++) {
            ((tf9) arrayList2.get(i18)).b();
        }
        this.p = arrayList.isEmpty();
    }
}
