// default package

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z38 extends df0 implements qr3 {
    public RectF H;
    public RadialProgress2 I;
    public TLRPC.TL_wallPaper J;
    public int K;
    public LinearGradient L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public Paint R;
    public lj7 S;
    public int T;
    public ptb U;
    public int V;

    @Override // qr3
    public final void A(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        if (z) {
            this.I.setIcon(4, false, true);
        } else {
            v(tL_wallPaper2, true, z);
        }
    }

    @Override // qr3
    public final void N(String str) {
        this.I.o(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // qr3
    public int getObserverTag() {
        return this.T;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.o(true, Math.min(1.0f, j / j2));
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if ((!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // df0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    @Override // df0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        stb stbVar;
        int i3;
        int i4;
        stb stbVar2;
        int i5;
        int i6;
        stb stbVar3;
        int i7;
        int i8;
        lj7 lj7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        ptb ptbVar = this.U;
        float f = ptbVar.a.d.n1;
        this.a.P(null);
        stb stbVar4 = ptbVar.a.d;
        if (stbVar4.b == 2) {
            i = stbVar4.b1;
        } else {
            int C0 = brb.C0(brb.Ee);
            i = (int) stbVar4.w.j;
            if (i == 0) {
                i2 = C0;
                stbVar = ptbVar.a.d;
                if (stbVar.b != 2) {
                    i3 = stbVar.d1;
                } else {
                    int C02 = brb.C0(brb.Fe);
                    i3 = (int) stbVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        stbVar2 = ptbVar.a.d;
                        if (stbVar2.b == 2) {
                            i5 = stbVar2.e1;
                        } else {
                            int C03 = brb.C0(brb.Ge);
                            i5 = (int) stbVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                stbVar3 = ptbVar.a.d;
                                if (stbVar3.b != 2) {
                                    i7 = stbVar3.f1;
                                } else {
                                    int C04 = brb.C0(brb.He);
                                    i7 = (int) stbVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                stb stbVar5 = ptbVar.a.d;
                                int i9 = stbVar5.b != 2 ? stbVar5.j1 : stbVar5.w.n;
                                int i10 = stbVar5.m1;
                                if (i4 != 0) {
                                    i8 = i2;
                                    this.L = null;
                                    this.S = null;
                                    this.a.W(null);
                                } else if (this.L != null && i2 == this.M && i4 == this.N && i6 == this.O && i7 == this.P && i9 == this.Q) {
                                    i8 = i2;
                                } else {
                                    this.M = i2;
                                    this.N = i4;
                                    this.O = i6;
                                    this.P = i7;
                                    this.Q = i9;
                                    if (i6 != 0) {
                                        this.L = null;
                                        lj7 lj7Var2 = this.S;
                                        if (lj7Var2 != null) {
                                            i8 = i2;
                                            lj7Var2.n(false, i8, i4, i6, i7);
                                        } else {
                                            lj7 lj7Var3 = new lj7(i2, i4, i6, i7, true, false);
                                            i8 = i2;
                                            this.S = lj7Var3;
                                            lj7Var3.u(hm.L(6.0f));
                                            this.S.p(this);
                                        }
                                        ImageReceiver imageReceiver = this.a;
                                        if (f < 0.0f) {
                                            imageReceiver.W(this.S.k);
                                        } else {
                                            imageReceiver.W(null);
                                            int i11 = Build.VERSION.SDK_INT;
                                            ImageReceiver imageReceiver2 = this.a;
                                            if (i11 >= 29) {
                                                blendMode = BlendMode.SOFT_LIGHT;
                                                imageReceiver2.P(blendMode);
                                            } else {
                                                imageReceiver2.p1 = new PorterDuffColorFilter(ptbVar.a.d.l1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        i8 = i2;
                                        Rect d = ye0.d(ye0.c(i9), getMeasuredWidth(), getMeasuredHeight());
                                        this.L = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i8, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.S = null;
                                        this.a.W(null);
                                    }
                                }
                                lj7Var = this.S;
                                if (lj7Var == null) {
                                    lj7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.S.draw(canvas);
                                } else {
                                    paint.setShader(this.L);
                                    if (this.L == null) {
                                        paint.setColor(i8);
                                    }
                                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, hm.L(6.0f), hm.L(6.0f), paint);
                                }
                                super.onDraw(canvas);
                                if (radialProgress2.i.q == 4) {
                                    radialProgress2.setColors(i10, i10, -1, -1);
                                    radialProgress2.draw(canvas);
                                    return;
                                }
                                return;
                            }
                        }
                        i6 = i5;
                        stbVar3 = ptbVar.a.d;
                        if (stbVar3.b != 2) {
                        }
                        stb stbVar52 = ptbVar.a.d;
                        if (stbVar52.b != 2) {
                        }
                        int i102 = stbVar52.m1;
                        if (i4 != 0) {
                        }
                        lj7Var = this.S;
                        if (lj7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                stbVar2 = ptbVar.a.d;
                if (stbVar2.b == 2) {
                }
                i6 = i5;
                stbVar3 = ptbVar.a.d;
                if (stbVar3.b != 2) {
                }
                stb stbVar522 = ptbVar.a.d;
                if (stbVar522.b != 2) {
                }
                int i1022 = stbVar522.m1;
                if (i4 != 0) {
                }
                lj7Var = this.S;
                if (lj7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        stbVar = ptbVar.a.d;
        if (stbVar.b != 2) {
        }
        i4 = i3;
        stbVar2 = ptbVar.a.d;
        if (stbVar2.b == 2) {
        }
        i6 = i5;
        stbVar3 = ptbVar.a.d;
        if (stbVar3.b != 2) {
        }
        stb stbVar5222 = ptbVar.a.d;
        if (stbVar5222.b != 2) {
        }
        int i10222 = stbVar5222.m1;
        if (i4 != 0) {
        }
        lj7Var = this.S;
        if (lj7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hm.L(100.0f), hm.L(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        z38 z38Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            z38Var = this;
            z38Var.i(1, 0L, ep5.c(ad4.w(tL_wallPaper.document.thumbs, hm.L(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            z38Var = this;
            z38Var.setImageDrawable(null);
        }
        z38Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File J;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String r = ad4.r(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(r)) {
                return;
            }
            ad4.G(i);
            J = ad4.J(tL_wallPaper.document, null, true, true);
            str = r;
        } else {
            if (!(obj instanceof pq6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            pq6 pq6Var = (pq6) obj;
            TLRPC.Photo photo = pq6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize w = ad4.w(photo.sizes, this.V, true, null, false);
                ad4.G(i);
                J = ad4.J(w, null, true, true);
                str = ad4.r(null, w);
            } else {
                J = dp5.w(pq6Var.C);
                str = J.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (J.exists()) {
            sr3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        sr3.q(i).a(str, null, this);
        ad4.G(i).S(str);
        Float s = dp5.z().s(str);
        if (s != null) {
            radialProgress2.o(z2, s.floatValue());
        } else {
            radialProgress2.o(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            this.I.setIcon(4, false, z);
        } else {
            v(tL_wallPaper, false, z);
        }
        super.invalidate();
    }

    @Override // qr3
    public final void l(long j, long j2) {
    }
}
