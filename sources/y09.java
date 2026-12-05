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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y09 extends View implements nt7 {
    public final um E;
    public float F;
    public f4b G;
    public final ArrayList H;
    public final ArrayList I;
    public final HashSet J;
    public int K;
    public final DecelerateInterpolator L;
    public final LinearInterpolator M;
    public x09 N;
    public final int a;
    public final long b;
    public final k66 c;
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

    public y09(Context context, int i, long j, k66 k66Var) {
        super(context);
        this.d = true;
        this.E = new um(this, 0L, 350L, j63.h);
        this.F = 1.0f;
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new HashSet();
        this.L = new DecelerateInterpolator();
        this.M = new LinearInterpolator();
        this.a = i;
        this.b = j;
        this.c = k66Var;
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
        y09 y09Var;
        ArrayList arrayList;
        int i2;
        int i3;
        x09 x09Var;
        x09 x09Var2;
        y09 y09Var2;
        if (!kh7.s1(this.a).n4.W1.f) {
            return;
        }
        this.K = kh7.s1(this.a).n4.U1.f();
        this.H.clear();
        this.H.addAll(this.I);
        this.I.clear();
        this.J.clear();
        long j = this.b;
        int i4 = this.a;
        if (j >= 0) {
            TLRPC.User X1 = kh7.s1(i4).X1(Long.valueOf(this.b));
            if (X1 != null) {
                emojiStatus = X1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User X12 = kh7.s1(i4).X1(Long.valueOf(-this.b));
            if (X12 != null) {
                emojiStatus = X12.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.J.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        f4b D = o4b.v(this.a, false).D(this.b, true);
        this.G = D;
        if (D != null) {
            for (int i5 = 0; i5 < this.G.l.size(); i5++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.G.l.get(i5);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        x09 x09Var3 = new x09(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.J.contains(Long.valueOf(x09Var3.a))) {
                            this.I.add(x09Var3);
                            this.J.add(Long.valueOf(x09Var3.a));
                        }
                    }
                }
            }
        }
        if (this.I.size() == this.H.size()) {
            for (int i6 = 0; i6 < this.I.size(); i6++) {
                x09 x09Var4 = (x09) this.I.get(i6);
                x09 x09Var5 = (x09) this.H.get(i6);
                if (x09Var5 == null) {
                    x09Var4.getClass();
                } else if (x09Var5.a == x09Var4.a) {
                }
            }
            z = false;
            i = 0;
            while (i < this.I.size()) {
                x09 x09Var6 = (x09) this.I.get(i);
                int i7 = 0;
                while (true) {
                    if (i7 >= this.H.size()) {
                        x09Var2 = null;
                        break;
                    } else {
                        if (((x09) this.H.get(i7)).a == x09Var6.a) {
                            x09Var2 = (x09) this.H.get(i7);
                            break;
                        }
                        i7++;
                    }
                }
                if (x09Var2 != null) {
                    x09Var6.getClass();
                    x09Var6.h = x09Var2.h;
                    x09Var6.j = x09Var2.j;
                    x09Var6.i = x09Var2.i;
                    x09Var6.k = x09Var2.k;
                    x09Var6.f = x09Var2.f;
                    x09Var6.g = x09Var2.g;
                    y09Var2 = this;
                } else {
                    float M = pl.M(22.5f);
                    int i8 = x09Var6.d;
                    x09Var6.h = new RadialGradient(0.0f, 0.0f, M, new int[]{i8, lvb.p1(0.0f, i8)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    x09Var6.i = paint;
                    paint.setShader(x09Var6.h);
                    TLRPC.Document document = x09Var6.b;
                    int i9 = this.a;
                    if (document != null) {
                        x09Var6.j = em.l(i9, 0, document);
                    } else {
                        x09Var6.j = em.m(i9, x09Var6.c, null, 0);
                    }
                    y09Var2 = this;
                    um umVar = new um(y09Var2, 0L, 320L, (Interpolator) null);
                    x09Var6.k = umVar;
                    umVar.e(true, 0.0f);
                    if (y09Var2.isAttachedToWindow()) {
                        x09Var6.j.b(y09Var2);
                    }
                }
                i++;
                this = y09Var2;
            }
            y09Var = this;
            arrayList = new ArrayList();
            for (i2 = 0; i2 < y09Var.K; i2 = tg4.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < y09Var.H.size(); i3++) {
                x09 x09Var7 = (x09) y09Var.H.get(i3);
                int i10 = 0;
                while (true) {
                    if (i10 >= y09Var.I.size()) {
                        x09Var = null;
                        break;
                    } else {
                        if (((x09) y09Var.I.get(i10)).a == x09Var7.a) {
                            x09Var = (x09) y09Var.I.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (x09Var == null) {
                    x09Var7.j.o(y09Var);
                    x09Var7.j = null;
                    x09Var7.h = null;
                } else {
                    arrayList.remove(Integer.valueOf(x09Var7.g));
                }
            }
            if (!arrayList.isEmpty()) {
                ef0 ef0Var = new ef0(arrayList);
                for (int i11 = 0; i11 < y09Var.I.size(); i11++) {
                    x09 x09Var8 = (x09) y09Var.I.get(i11);
                    if (x09Var8.g == -1) {
                        x09Var8.g = ((Integer) ef0Var.b()).intValue();
                    }
                }
            }
            if (z) {
                return;
            }
            y09Var.invalidate();
            return;
        }
        z = true;
        i = 0;
        while (i < this.I.size()) {
        }
        y09Var = this;
        arrayList = new ArrayList();
        while (i2 < y09Var.K) {
        }
        while (i3 < y09Var.H.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (z) {
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.J3 && ((Long) objArr[0]).longValue() == this.b) {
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
        x09 x09Var;
        boolean z;
        y09 y09Var = this;
        ArrayList arrayList2 = y09Var.I;
        if (arrayList2.isEmpty()) {
            return;
        }
        float f5 = 1.0f;
        if (y09Var.e < 1.0f) {
            float f6 = 0.0f;
            if (y09Var.f > 0.0f) {
                k66 k66Var = y09Var.c;
                float x = k66Var.getX();
                float y = k66Var.getY();
                float scaleX = k66Var.getScaleX() * k66Var.getWidth();
                float scaleY = k66Var.getScaleY() * k66Var.getHeight();
                float O = pl.O(96.0f);
                float f7 = 2.0f;
                float min = Math.min(x, (y09Var.getWidth() - O) / 2.0f);
                float B = zt2.B(y09Var.y, O, 2.0f, y);
                float max = Math.max(scaleX, O);
                float max2 = Math.max(scaleY, O);
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, y09Var.getWidth(), y09Var.x);
                float f8 = (max / 2.0f) + min;
                float f9 = (max2 / 2.0f) + B;
                float f10 = (scaleX / 2.0f) + x;
                float f11 = (scaleY / 2.0f) + y;
                float f12 = y09Var.x;
                float f13 = f12 / y09Var.y;
                float l2 = Utilities.l((f12 - (a.getCurrentActionBarHeight() + pl.m)) / pl.M(50.0f));
                boolean z2 = false;
                int i = 0;
                while (i < arrayList2.size()) {
                    x09 x09Var2 = (x09) arrayList2.get(i);
                    float f14 = f7;
                    float e = x09Var2.k.e(z2, f5);
                    float T1 = pl.T1(0.5f, f5, e);
                    float f15 = f6;
                    int i2 = i;
                    float z3 = tg4.z(f5, y09Var.n, (f5 - y09Var.e) * e, l2);
                    int i3 = x09Var2.g;
                    float f16 = 1.6f;
                    float f17 = f5;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                f = l2;
                                M = ((f8 * f14) / 3.0f) - (pl.M(12.0f) * f13);
                                f2 = (B + max2) - pl.M(16.0f);
                            } else if (i3 == 3) {
                                f = l2;
                                M = (pl.M(20.0f) * f13) + (1.5f * f8);
                                M2 = pl.M(13.0f);
                            } else if (i3 != 4) {
                                M = (pl.M(12.0f) * f13) + ((4.0f * f8) / 3.0f);
                                f = l2;
                                f2 = (B + max2) - pl.M(16.0f);
                            } else {
                                f = l2;
                                M = (pl.M(12.0f) * f13) + ((f8 * 4.0f) / 3.0f);
                                f2 = B - pl.M(4.0f);
                            }
                            f16 = 0.9f;
                            float min2 = (!y09Var.h || e >= f17) ? y09Var.f : Math.min(e, y09Var.f);
                            float f18 = f16 * 0.2f;
                            l = min2 >= f17 - f18 ? f17 : Utilities.l(((min2 - 0.32000002f) + f18) / 0.67999995f);
                            if (l < f17) {
                                M = pl.T1(f10, M, y09Var.L.getInterpolation(l));
                                f2 = pl.T1(f11, f2, y09Var.M.getInterpolation(l));
                                T1 = pl.T1(T1 / f14, T1, l);
                            }
                            if (z3 <= f15) {
                                f3 = f11;
                                arrayList = arrayList2;
                                f4 = f15;
                                z = false;
                            } else {
                                float M3 = pl.M(45.0f);
                                float f19 = T1;
                                float f20 = M3 / f14;
                                f3 = f11;
                                arrayList = arrayList2;
                                x09Var2.l.set(M - f20, f2 - f20, M + f20, f2 + f20);
                                canvas.save();
                                canvas.translate(M, f2);
                                f4 = f15;
                                canvas.rotate(f4);
                                float a = x09Var2.m.a(0.1f) * f19;
                                canvas.scale(a, a);
                                x09Var2.f.d();
                                x09Var2.f.b(canvas, x09Var2.d, z3);
                                Paint paint = x09Var2.i;
                                if (paint != null) {
                                    paint.setAlpha((int) (z3 * 255.0f * f17));
                                    float f21 = (-M3) / f14;
                                    x09Var = x09Var2;
                                    z = false;
                                    canvas.drawRect(f21, f21, f20, f20, x09Var2.i);
                                } else {
                                    x09Var = x09Var2;
                                    z = false;
                                }
                                if (x09Var.j != null) {
                                    int M4 = pl.M(24.0f);
                                    int i4 = (-M4) / 2;
                                    int i5 = M4 / 2;
                                    x09Var.j.setBounds(i4, i4, i5, i5);
                                    x09Var.j.setAlpha((int) (z3 * 255.0f));
                                    x09Var.j.draw(canvas);
                                }
                                canvas.restore();
                            }
                            i = i2 + 1;
                            f6 = f4;
                            f7 = f14;
                            z2 = z;
                            f11 = f3;
                            f5 = f17;
                            arrayList2 = arrayList;
                            l2 = f;
                            y09Var = this;
                        } else {
                            f = l2;
                            M = ((f8 * f14) / 3.0f) - (pl.M(6.0f) * f13);
                            f2 = B - pl.M(4.0f);
                        }
                        f16 = f15;
                        if (y09Var.h) {
                        }
                        float f182 = f16 * 0.2f;
                        if (min2 >= f17 - f182) {
                        }
                        if (l < f17) {
                        }
                        if (z3 <= f15) {
                        }
                        i = i2 + 1;
                        f6 = f4;
                        f7 = f14;
                        z2 = z;
                        f11 = f3;
                        f5 = f17;
                        arrayList2 = arrayList;
                        l2 = f;
                        y09Var = this;
                    } else {
                        f = l2;
                        M = (f8 / f14) - (pl.M(20.0f) * f13);
                        M2 = pl.M(13.0f);
                    }
                    f2 = f9 - M2;
                    if (y09Var.h) {
                    }
                    float f1822 = f16 * 0.2f;
                    if (min2 >= f17 - f1822) {
                    }
                    if (l < f17) {
                    }
                    if (z3 <= f15) {
                    }
                    i = i2 + 1;
                    f6 = f4;
                    f7 = f14;
                    z2 = z;
                    f11 = f3;
                    f5 = f17;
                    arrayList2 = arrayList;
                    l2 = f;
                    y09Var = this;
                }
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.a).b(this, rt7.J3);
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((x09) obj).j.b(this);
        }
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.a).n(this, rt7.J3);
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((x09) obj).j.o(this);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x09 x09Var;
        x09 x09Var2;
        if (this.d) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.I;
                if (i >= arrayList.size()) {
                    x09Var = null;
                    break;
                }
                if (((x09) arrayList.get(i)).l.contains(x, y)) {
                    x09Var = (x09) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.N = x09Var;
                if (x09Var != null) {
                    x09Var.m.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                x09 x09Var3 = this.N;
                if (x09Var3 != x09Var && x09Var3 != null) {
                    x09Var3.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 1) {
                x09 x09Var4 = this.N;
                if (x09Var4 != null) {
                    l11.u(getContext(), "https://t.me/nft/" + x09Var4.e);
                    this.N.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 3 && (x09Var2 = this.N) != null) {
                x09Var2.m.c(false);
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
