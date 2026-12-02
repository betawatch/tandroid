// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zy8 extends View implements kr7 {
    public final lm E;
    public float F;
    public a2b G;
    public final ArrayList H;
    public final ArrayList I;
    public final HashSet J;
    public int K;
    public final DecelerateInterpolator L;
    public final LinearInterpolator M;
    public yy8 N;
    public final int a;
    public final long b;
    public final f56 c;
    public boolean d;
    public float e;
    public float f;
    public boolean h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public zy8(Context context, int i, long j, f56 f56Var) {
        super(context);
        this.d = true;
        this.E = new lm(this, 0L, 350L, q53.h);
        this.F = 1.0f;
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new HashSet();
        this.L = new DecelerateInterpolator();
        this.M = new LinearInterpolator();
        this.a = i;
        this.b = j;
        this.c = f56Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d4 A[LOOP:4: B:75:0x01d0->B:77:0x01d4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        TLRPC.EmojiStatus emojiStatus;
        boolean z;
        int i;
        zy8 zy8Var;
        ArrayList arrayList;
        int i2;
        int i3;
        yy8 yy8Var;
        yy8 yy8Var2;
        zy8 zy8Var2;
        if (!fg7.s1(this.a).l4.U1.f) {
            return;
        }
        this.K = fg7.s1(this.a).l4.S1.f();
        this.H.clear();
        this.H.addAll(this.I);
        this.I.clear();
        this.J.clear();
        long j = this.b;
        int i4 = this.a;
        if (j >= 0) {
            TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(this.b));
            if (X1 != null) {
                emojiStatus = X1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User X12 = fg7.s1(i4).X1(Long.valueOf(-this.b));
            if (X12 != null) {
                emojiStatus = X12.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.J.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        a2b D = j2b.v(this.a, false).D(this.b, true);
        this.G = D;
        if (D != null) {
            for (int i5 = 0; i5 < this.G.l.size(); i5++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.G.l.get(i5);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        yy8 yy8Var3 = new yy8(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.J.contains(Long.valueOf(yy8Var3.a))) {
                            this.I.add(yy8Var3);
                            this.J.add(Long.valueOf(yy8Var3.a));
                        }
                    }
                }
            }
        }
        if (this.I.size() == this.H.size()) {
            for (int i6 = 0; i6 < this.I.size(); i6++) {
                yy8 yy8Var4 = (yy8) this.I.get(i6);
                yy8 yy8Var5 = (yy8) this.H.get(i6);
                if (yy8Var5 == null) {
                    yy8Var4.getClass();
                } else if (yy8Var5.a == yy8Var4.a) {
                }
            }
            z = false;
            i = 0;
            while (i < this.I.size()) {
                yy8 yy8Var6 = (yy8) this.I.get(i);
                int i7 = 0;
                while (true) {
                    if (i7 >= this.H.size()) {
                        yy8Var2 = null;
                        break;
                    } else {
                        if (((yy8) this.H.get(i7)).a == yy8Var6.a) {
                            yy8Var2 = (yy8) this.H.get(i7);
                            break;
                        }
                        i7++;
                    }
                }
                if (yy8Var2 != null) {
                    yy8Var6.getClass();
                    yy8Var6.h = yy8Var2.h;
                    yy8Var6.j = yy8Var2.j;
                    yy8Var6.i = yy8Var2.i;
                    yy8Var6.k = yy8Var2.k;
                    yy8Var6.f = yy8Var2.f;
                    yy8Var6.g = yy8Var2.g;
                    zy8Var2 = this;
                } else {
                    float M = gl.M(22.5f);
                    int i8 = yy8Var6.d;
                    yy8Var6.h = new RadialGradient(0.0f, 0.0f, M, new int[]{i8, etb.p1(0.0f, i8)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    yy8Var6.i = paint;
                    paint.setShader(yy8Var6.h);
                    TLRPC.Document document = yy8Var6.b;
                    int i9 = this.a;
                    if (document != null) {
                        yy8Var6.j = vl.l(i9, 0, document);
                    } else {
                        yy8Var6.j = vl.m(i9, yy8Var6.c, null, 0);
                    }
                    zy8Var2 = this;
                    lm lmVar = new lm(zy8Var2, 0L, 320L, (Interpolator) null);
                    yy8Var6.k = lmVar;
                    lmVar.e(true, 0.0f);
                    if (zy8Var2.isAttachedToWindow()) {
                        yy8Var6.j.b(zy8Var2);
                    }
                }
                i++;
                this = zy8Var2;
            }
            zy8Var = this;
            arrayList = new ArrayList();
            for (i2 = 0; i2 < zy8Var.K; i2 = nf4.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < zy8Var.H.size(); i3++) {
                yy8 yy8Var7 = (yy8) zy8Var.H.get(i3);
                int i10 = 0;
                while (true) {
                    if (i10 >= zy8Var.I.size()) {
                        yy8Var = null;
                        break;
                    } else {
                        if (((yy8) zy8Var.I.get(i10)).a == yy8Var7.a) {
                            yy8Var = (yy8) zy8Var.I.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (yy8Var == null) {
                    yy8Var7.j.o(zy8Var);
                    yy8Var7.j = null;
                    yy8Var7.h = null;
                } else {
                    arrayList.remove(Integer.valueOf(yy8Var7.g));
                }
            }
            if (!arrayList.isEmpty()) {
                qe0 qe0Var = new qe0(arrayList);
                for (int i11 = 0; i11 < zy8Var.I.size(); i11++) {
                    yy8 yy8Var8 = (yy8) zy8Var.I.get(i11);
                    if (yy8Var8.g == -1) {
                        yy8Var8.g = ((Integer) qe0Var.b()).intValue();
                    }
                }
            }
            if (z) {
                return;
            }
            zy8Var.invalidate();
            return;
        }
        z = true;
        i = 0;
        while (i < this.I.size()) {
        }
        zy8Var = this;
        arrayList = new ArrayList();
        while (i2 < zy8Var.K) {
        }
        while (i3 < zy8Var.H.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (z) {
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.H3 && ((Long) objArr[0]).longValue() == this.b) {
            a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0185  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float M;
        int M2;
        float f2;
        float l;
        float f3;
        ArrayList arrayList;
        float f4;
        yy8 yy8Var;
        boolean z;
        zy8 zy8Var = this;
        ArrayList arrayList2 = zy8Var.I;
        if (arrayList2.isEmpty()) {
            return;
        }
        float f5 = 1.0f;
        if (zy8Var.e < 1.0f) {
            float f6 = 0.0f;
            if (zy8Var.f > 0.0f) {
                f56 f56Var = zy8Var.c;
                float x = f56Var.getX();
                float y = f56Var.getY();
                float scaleX = f56Var.getScaleX() * f56Var.getWidth();
                float scaleY = f56Var.getScaleY() * f56Var.getHeight();
                float O = gl.O(96.0f);
                float f7 = 2.0f;
                float min = Math.min(x, (zy8Var.getWidth() - O) / 2.0f);
                float f8 = pp1.f(zy8Var.y, O, 2.0f, y);
                float max = Math.max(scaleX, O);
                float max2 = Math.max(scaleY, O);
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, zy8Var.getWidth(), zy8Var.x);
                float f9 = (max / 2.0f) + min;
                float f10 = (max2 / 2.0f) + f8;
                float f11 = (scaleX / 2.0f) + x;
                float f12 = (scaleY / 2.0f) + y;
                float f13 = zy8Var.x;
                float f14 = f13 / zy8Var.y;
                float l2 = Utilities.l((f13 - (a.getCurrentActionBarHeight() + gl.m)) / gl.M(50.0f));
                boolean z2 = false;
                int i = 0;
                while (i < arrayList2.size()) {
                    yy8 yy8Var2 = (yy8) arrayList2.get(i);
                    float f15 = f7;
                    float e = yy8Var2.k.e(z2, f5);
                    float S1 = gl.S1(0.5f, f5, e);
                    float f16 = f6;
                    int i2 = i;
                    float z3 = nf4.z(f5, zy8Var.n, (f5 - zy8Var.e) * e, l2);
                    int i3 = yy8Var2.g;
                    float f17 = 1.6f;
                    float f18 = f5;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                f = l2;
                                M = ((f9 * f15) / 3.0f) - (gl.M(12.0f) * f14);
                                f2 = (f8 + max2) - gl.M(16.0f);
                            } else if (i3 == 3) {
                                f = l2;
                                M = (gl.M(20.0f) * f14) + (1.5f * f9);
                                M2 = gl.M(13.0f);
                            } else if (i3 != 4) {
                                M = (gl.M(12.0f) * f14) + ((4.0f * f9) / 3.0f);
                                f = l2;
                                f2 = (f8 + max2) - gl.M(16.0f);
                            } else {
                                f = l2;
                                M = (gl.M(12.0f) * f14) + ((f9 * 4.0f) / 3.0f);
                                f2 = f8 - gl.M(4.0f);
                            }
                            f17 = 0.9f;
                            float min2 = (!zy8Var.h || e >= f18) ? zy8Var.f : Math.min(e, zy8Var.f);
                            float f19 = f17 * 0.2f;
                            l = min2 >= f18 - f19 ? f18 : Utilities.l(((min2 - 0.32000002f) + f19) / 0.67999995f);
                            if (l < f18) {
                                M = gl.S1(f11, M, zy8Var.L.getInterpolation(l));
                                f2 = gl.S1(f12, f2, zy8Var.M.getInterpolation(l));
                                S1 = gl.S1(S1 / f15, S1, l);
                            }
                            if (z3 <= f16) {
                                f3 = f12;
                                arrayList = arrayList2;
                                f4 = f16;
                                z = false;
                            } else {
                                float M3 = gl.M(45.0f);
                                float f20 = S1;
                                float f21 = M3 / f15;
                                f3 = f12;
                                arrayList = arrayList2;
                                yy8Var2.l.set(M - f21, f2 - f21, M + f21, f2 + f21);
                                canvas.save();
                                canvas.translate(M, f2);
                                f4 = f16;
                                canvas.rotate(f4);
                                float a = yy8Var2.m.a(0.1f) * f20;
                                canvas.scale(a, a);
                                yy8Var2.f.d();
                                yy8Var2.f.b(canvas, yy8Var2.d, z3);
                                Paint paint = yy8Var2.i;
                                if (paint != null) {
                                    paint.setAlpha((int) (z3 * 255.0f * f18));
                                    float f22 = (-M3) / f15;
                                    yy8Var = yy8Var2;
                                    z = false;
                                    canvas.drawRect(f22, f22, f21, f21, yy8Var2.i);
                                } else {
                                    yy8Var = yy8Var2;
                                    z = false;
                                }
                                if (yy8Var.j != null) {
                                    int M4 = gl.M(24.0f);
                                    int i4 = (-M4) / 2;
                                    int i5 = M4 / 2;
                                    yy8Var.j.setBounds(i4, i4, i5, i5);
                                    yy8Var.j.setAlpha((int) (z3 * 255.0f));
                                    yy8Var.j.draw(canvas);
                                }
                                canvas.restore();
                            }
                            i = i2 + 1;
                            f6 = f4;
                            f7 = f15;
                            z2 = z;
                            f12 = f3;
                            f5 = f18;
                            arrayList2 = arrayList;
                            l2 = f;
                            zy8Var = this;
                        } else {
                            f = l2;
                            M = ((f9 * f15) / 3.0f) - (gl.M(6.0f) * f14);
                            f2 = f8 - gl.M(4.0f);
                        }
                        f17 = f16;
                        if (zy8Var.h) {
                        }
                        float f192 = f17 * 0.2f;
                        if (min2 >= f18 - f192) {
                        }
                        if (l < f18) {
                        }
                        if (z3 <= f16) {
                        }
                        i = i2 + 1;
                        f6 = f4;
                        f7 = f15;
                        z2 = z;
                        f12 = f3;
                        f5 = f18;
                        arrayList2 = arrayList;
                        l2 = f;
                        zy8Var = this;
                    } else {
                        f = l2;
                        M = (f9 / f15) - (gl.M(20.0f) * f14);
                        M2 = gl.M(13.0f);
                    }
                    f2 = f10 - M2;
                    if (zy8Var.h) {
                    }
                    float f1922 = f17 * 0.2f;
                    if (min2 >= f18 - f1922) {
                    }
                    if (l < f18) {
                    }
                    if (z3 <= f16) {
                    }
                    i = i2 + 1;
                    f6 = f4;
                    f7 = f15;
                    z2 = z;
                    f12 = f3;
                    f5 = f18;
                    arrayList2 = arrayList;
                    l2 = f;
                    zy8Var = this;
                }
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.a).b(this, or7.H3);
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yy8) obj).j.b(this);
        }
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.a).n(this, or7.H3);
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((yy8) obj).j.o(this);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yy8 yy8Var;
        yy8 yy8Var2;
        if (this.d) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.I;
                if (i >= arrayList.size()) {
                    yy8Var = null;
                    break;
                }
                if (((yy8) arrayList.get(i)).l.contains(x, y)) {
                    yy8Var = (yy8) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.N = yy8Var;
                if (yy8Var != null) {
                    yy8Var.m.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                yy8 yy8Var3 = this.N;
                if (yy8Var3 != yy8Var && yy8Var3 != null) {
                    yy8Var3.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 1) {
                yy8 yy8Var4 = this.N;
                if (yy8Var4 != null) {
                    y01.u(getContext(), "https://t.me/nft/" + yy8Var4.e);
                    this.N.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 3 && (yy8Var2 = this.N) != null) {
                yy8Var2.m.c(false);
                this.N = null;
            }
            if (this.N != null) {
                return true;
            }
        }
        return false;
    }

    public void setActionBarActionMode(float f) {
        this.n = f;
        invalidate();
    }

    public void setActive(boolean z) {
        this.d = z;
    }

    public void setExpandCoords(float f) {
        this.x = f;
        invalidate();
    }

    public void setExpandProgress(float f) {
        if (this.e != f) {
            this.e = f;
            invalidate();
        }
    }

    public void setProgressToStoriesInsets(float f) {
        if (this.F == f) {
            return;
        }
        this.F = f;
        invalidate();
    }
}
