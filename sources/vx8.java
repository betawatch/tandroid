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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vx8 extends View implements hq7 {
    public final mm E;
    public float F;
    public v0b G;
    public final ArrayList H;
    public final ArrayList I;
    public final HashSet J;
    public int K;
    public final DecelerateInterpolator L;
    public final LinearInterpolator M;
    public ux8 N;
    public final int a;
    public final long b;
    public final i46 c;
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

    public vx8(Context context, int i, long j, i46 i46Var) {
        super(context);
        this.d = true;
        this.E = new mm(this, 0L, 350L, v43.h);
        this.F = 1.0f;
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.J = new HashSet();
        this.L = new DecelerateInterpolator();
        this.M = new LinearInterpolator();
        this.a = i;
        this.b = j;
        this.c = i46Var;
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
        vx8 vx8Var;
        ArrayList arrayList;
        int i2;
        int i3;
        ux8 ux8Var;
        ux8 ux8Var2;
        vx8 vx8Var2;
        if (!ef7.s1(this.a).l4.U1.f) {
            return;
        }
        this.K = ef7.s1(this.a).l4.S1.f();
        this.H.clear();
        this.H.addAll(this.I);
        this.I.clear();
        this.J.clear();
        long j = this.b;
        int i4 = this.a;
        if (j >= 0) {
            TLRPC.User X1 = ef7.s1(i4).X1(Long.valueOf(this.b));
            if (X1 != null) {
                emojiStatus = X1.emoji_status;
            }
            emojiStatus = null;
        } else {
            TLRPC.User X12 = ef7.s1(i4).X1(Long.valueOf(-this.b));
            if (X12 != null) {
                emojiStatus = X12.emoji_status;
            }
            emojiStatus = null;
        }
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            this.J.add(Long.valueOf(((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id));
        }
        v0b D = e1b.v(this.a, false).D(this.b, true);
        this.G = D;
        if (D != null) {
            for (int i5 = 0; i5 < this.G.l.size(); i5++) {
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.G.l.get(i5);
                if (!savedStarGift.unsaved && savedStarGift.pinned_to_top) {
                    TL_stars.StarGift starGift = savedStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        ux8 ux8Var3 = new ux8(this, (TL_stars.TL_starGiftUnique) starGift);
                        if (!this.J.contains(Long.valueOf(ux8Var3.a))) {
                            this.I.add(ux8Var3);
                            this.J.add(Long.valueOf(ux8Var3.a));
                        }
                    }
                }
            }
        }
        if (this.I.size() == this.H.size()) {
            for (int i6 = 0; i6 < this.I.size(); i6++) {
                ux8 ux8Var4 = (ux8) this.I.get(i6);
                ux8 ux8Var5 = (ux8) this.H.get(i6);
                if (ux8Var5 == null) {
                    ux8Var4.getClass();
                } else if (ux8Var5.a == ux8Var4.a) {
                }
            }
            z = false;
            i = 0;
            while (i < this.I.size()) {
                ux8 ux8Var6 = (ux8) this.I.get(i);
                int i7 = 0;
                while (true) {
                    if (i7 >= this.H.size()) {
                        ux8Var2 = null;
                        break;
                    } else {
                        if (((ux8) this.H.get(i7)).a == ux8Var6.a) {
                            ux8Var2 = (ux8) this.H.get(i7);
                            break;
                        }
                        i7++;
                    }
                }
                if (ux8Var2 != null) {
                    ux8Var6.getClass();
                    ux8Var6.h = ux8Var2.h;
                    ux8Var6.j = ux8Var2.j;
                    ux8Var6.i = ux8Var2.i;
                    ux8Var6.k = ux8Var2.k;
                    ux8Var6.f = ux8Var2.f;
                    ux8Var6.g = ux8Var2.g;
                    vx8Var2 = this;
                } else {
                    float M = hl.M(22.5f);
                    int i8 = ux8Var6.d;
                    ux8Var6.h = new RadialGradient(0.0f, 0.0f, M, new int[]{i8, xrb.p1(0.0f, i8)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                    Paint paint = new Paint(1);
                    ux8Var6.i = paint;
                    paint.setShader(ux8Var6.h);
                    TLRPC.Document document = ux8Var6.b;
                    int i9 = this.a;
                    if (document != null) {
                        ux8Var6.j = wl.l(i9, 0, document);
                    } else {
                        ux8Var6.j = wl.m(i9, ux8Var6.c, null, 0);
                    }
                    vx8Var2 = this;
                    mm mmVar = new mm(vx8Var2, 0L, 320L, (Interpolator) null);
                    ux8Var6.k = mmVar;
                    mmVar.e(true, 0.0f);
                    if (vx8Var2.isAttachedToWindow()) {
                        ux8Var6.j.b(vx8Var2);
                    }
                }
                i++;
                this = vx8Var2;
            }
            vx8Var = this;
            arrayList = new ArrayList();
            for (i2 = 0; i2 < vx8Var.K; i2 = se4.g(i2, i2, 1, arrayList)) {
            }
            for (i3 = 0; i3 < vx8Var.H.size(); i3++) {
                ux8 ux8Var7 = (ux8) vx8Var.H.get(i3);
                int i10 = 0;
                while (true) {
                    if (i10 >= vx8Var.I.size()) {
                        ux8Var = null;
                        break;
                    } else {
                        if (((ux8) vx8Var.I.get(i10)).a == ux8Var7.a) {
                            ux8Var = (ux8) vx8Var.I.get(i10);
                            break;
                        }
                        i10++;
                    }
                }
                if (ux8Var == null) {
                    ux8Var7.j.o(vx8Var);
                    ux8Var7.j = null;
                    ux8Var7.h = null;
                } else {
                    arrayList.remove(Integer.valueOf(ux8Var7.g));
                }
            }
            if (!arrayList.isEmpty()) {
                ge0 ge0Var = new ge0(arrayList);
                for (int i11 = 0; i11 < vx8Var.I.size(); i11++) {
                    ux8 ux8Var8 = (ux8) vx8Var.I.get(i11);
                    if (ux8Var8.g == -1) {
                        ux8Var8.g = ((Integer) ge0Var.b()).intValue();
                    }
                }
            }
            if (z) {
                return;
            }
            vx8Var.invalidate();
            return;
        }
        z = true;
        i = 0;
        while (i < this.I.size()) {
        }
        vx8Var = this;
        arrayList = new ArrayList();
        while (i2 < vx8Var.K) {
        }
        while (i3 < vx8Var.H.size()) {
        }
        if (!arrayList.isEmpty()) {
        }
        if (z) {
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.H3 && ((Long) objArr[0]).longValue() == this.b) {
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
        ux8 ux8Var;
        boolean z;
        vx8 vx8Var = this;
        ArrayList arrayList2 = vx8Var.I;
        if (arrayList2.isEmpty()) {
            return;
        }
        float f5 = 1.0f;
        if (vx8Var.e < 1.0f) {
            float f6 = 0.0f;
            if (vx8Var.f > 0.0f) {
                i46 i46Var = vx8Var.c;
                float x = i46Var.getX();
                float y = i46Var.getY();
                float scaleX = i46Var.getScaleX() * i46Var.getWidth();
                float scaleY = i46Var.getScaleY() * i46Var.getHeight();
                float O = hl.O(96.0f);
                float f7 = 2.0f;
                float min = Math.min(x, (vx8Var.getWidth() - O) / 2.0f);
                float f8 = dp1.f(vx8Var.y, O, 2.0f, y);
                float max = Math.max(scaleX, O);
                float max2 = Math.max(scaleY, O);
                canvas.save();
                canvas.clipRect(0.0f, 0.0f, vx8Var.getWidth(), vx8Var.x);
                float f9 = (max / 2.0f) + min;
                float f10 = (max2 / 2.0f) + f8;
                float f11 = (scaleX / 2.0f) + x;
                float f12 = (scaleY / 2.0f) + y;
                float f13 = vx8Var.x;
                float f14 = f13 / vx8Var.y;
                float l2 = Utilities.l((f13 - (a.getCurrentActionBarHeight() + hl.m)) / hl.M(50.0f));
                boolean z2 = false;
                int i = 0;
                while (i < arrayList2.size()) {
                    ux8 ux8Var2 = (ux8) arrayList2.get(i);
                    float f15 = f7;
                    float e = ux8Var2.k.e(z2, f5);
                    float S1 = hl.S1(0.5f, f5, e);
                    float f16 = f6;
                    int i2 = i;
                    float z3 = se4.z(f5, vx8Var.n, (f5 - vx8Var.e) * e, l2);
                    int i3 = ux8Var2.g;
                    float f17 = 1.6f;
                    float f18 = f5;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 == 2) {
                                f = l2;
                                M = ((f9 * f15) / 3.0f) - (hl.M(12.0f) * f14);
                                f2 = (f8 + max2) - hl.M(16.0f);
                            } else if (i3 == 3) {
                                f = l2;
                                M = (hl.M(20.0f) * f14) + (1.5f * f9);
                                M2 = hl.M(13.0f);
                            } else if (i3 != 4) {
                                M = (hl.M(12.0f) * f14) + ((4.0f * f9) / 3.0f);
                                f = l2;
                                f2 = (f8 + max2) - hl.M(16.0f);
                            } else {
                                f = l2;
                                M = (hl.M(12.0f) * f14) + ((f9 * 4.0f) / 3.0f);
                                f2 = f8 - hl.M(4.0f);
                            }
                            f17 = 0.9f;
                            float min2 = (!vx8Var.h || e >= f18) ? vx8Var.f : Math.min(e, vx8Var.f);
                            float f19 = f17 * 0.2f;
                            l = min2 >= f18 - f19 ? f18 : Utilities.l(((min2 - 0.32000002f) + f19) / 0.67999995f);
                            if (l < f18) {
                                M = hl.S1(f11, M, vx8Var.L.getInterpolation(l));
                                f2 = hl.S1(f12, f2, vx8Var.M.getInterpolation(l));
                                S1 = hl.S1(S1 / f15, S1, l);
                            }
                            if (z3 <= f16) {
                                f3 = f12;
                                arrayList = arrayList2;
                                f4 = f16;
                                z = false;
                            } else {
                                float M3 = hl.M(45.0f);
                                float f20 = S1;
                                float f21 = M3 / f15;
                                f3 = f12;
                                arrayList = arrayList2;
                                ux8Var2.l.set(M - f21, f2 - f21, M + f21, f2 + f21);
                                canvas.save();
                                canvas.translate(M, f2);
                                f4 = f16;
                                canvas.rotate(f4);
                                float a = ux8Var2.m.a(0.1f) * f20;
                                canvas.scale(a, a);
                                ux8Var2.f.d();
                                ux8Var2.f.b(canvas, ux8Var2.d, z3);
                                Paint paint = ux8Var2.i;
                                if (paint != null) {
                                    paint.setAlpha((int) (z3 * 255.0f * f18));
                                    float f22 = (-M3) / f15;
                                    ux8Var = ux8Var2;
                                    z = false;
                                    canvas.drawRect(f22, f22, f21, f21, ux8Var2.i);
                                } else {
                                    ux8Var = ux8Var2;
                                    z = false;
                                }
                                if (ux8Var.j != null) {
                                    int M4 = hl.M(24.0f);
                                    int i4 = (-M4) / 2;
                                    int i5 = M4 / 2;
                                    ux8Var.j.setBounds(i4, i4, i5, i5);
                                    ux8Var.j.setAlpha((int) (z3 * 255.0f));
                                    ux8Var.j.draw(canvas);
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
                            vx8Var = this;
                        } else {
                            f = l2;
                            M = ((f9 * f15) / 3.0f) - (hl.M(6.0f) * f14);
                            f2 = f8 - hl.M(4.0f);
                        }
                        f17 = f16;
                        if (vx8Var.h) {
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
                        vx8Var = this;
                    } else {
                        f = l2;
                        M = (f9 / f15) - (hl.M(20.0f) * f14);
                        M2 = hl.M(13.0f);
                    }
                    f2 = f10 - M2;
                    if (vx8Var.h) {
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
                    vx8Var = this;
                }
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.a).b(this, lq7.H3);
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ux8) obj).j.b(this);
        }
        a();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.a).n(this, lq7.H3);
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ux8) obj).j.o(this);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ux8 ux8Var;
        ux8 ux8Var2;
        if (this.d) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                ArrayList arrayList = this.I;
                if (i >= arrayList.size()) {
                    ux8Var = null;
                    break;
                }
                if (((ux8) arrayList.get(i)).l.contains(x, y)) {
                    ux8Var = (ux8) arrayList.get(i);
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                this.N = ux8Var;
                if (ux8Var != null) {
                    ux8Var.m.c(true);
                }
            } else if (motionEvent.getAction() == 2) {
                ux8 ux8Var3 = this.N;
                if (ux8Var3 != ux8Var && ux8Var3 != null) {
                    ux8Var3.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 1) {
                ux8 ux8Var4 = this.N;
                if (ux8Var4 != null) {
                    n01.u(getContext(), "https://t.me/nft/" + ux8Var4.e);
                    this.N.m.c(false);
                    this.N = null;
                }
            } else if (motionEvent.getAction() == 3 && (ux8Var2 = this.N) != null) {
                ux8Var2.m.c(false);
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
