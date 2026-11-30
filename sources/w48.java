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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w48 extends de0 implements wq3 {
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
    public sj7 S;
    public int T;
    public kub U;
    public int V;

    @Override // wq3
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

    @Override // wq3
    public final void M(String str) {
        this.I.o(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // wq3
    public int getObserverTag() {
        return this.T;
    }

    @Override // wq3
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

    @Override // de0, android.view.View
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
    @Override // de0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        nub nubVar;
        int i3;
        int i4;
        nub nubVar2;
        int i5;
        int i6;
        nub nubVar3;
        int i7;
        int i8;
        sj7 sj7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        kub kubVar = this.U;
        float f = kubVar.a.d.n1;
        this.a.P(null);
        nub nubVar4 = kubVar.a.d;
        if (nubVar4.b == 2) {
            i = nubVar4.b1;
        } else {
            int C0 = xrb.C0(xrb.Ee);
            i = (int) nubVar4.w.j;
            if (i == 0) {
                i2 = C0;
                nubVar = kubVar.a.d;
                if (nubVar.b != 2) {
                    i3 = nubVar.d1;
                } else {
                    int C02 = xrb.C0(xrb.Fe);
                    i3 = (int) nubVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        nubVar2 = kubVar.a.d;
                        if (nubVar2.b == 2) {
                            i5 = nubVar2.e1;
                        } else {
                            int C03 = xrb.C0(xrb.Ge);
                            i5 = (int) nubVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                nubVar3 = kubVar.a.d;
                                if (nubVar3.b != 2) {
                                    i7 = nubVar3.f1;
                                } else {
                                    int C04 = xrb.C0(xrb.He);
                                    i7 = (int) nubVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                nub nubVar5 = kubVar.a.d;
                                int i9 = nubVar5.b != 2 ? nubVar5.j1 : nubVar5.w.n;
                                int i10 = nubVar5.m1;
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
                                        sj7 sj7Var2 = this.S;
                                        if (sj7Var2 != null) {
                                            i8 = i2;
                                            sj7Var2.n(false, i8, i4, i6, i7);
                                        } else {
                                            sj7 sj7Var3 = new sj7(i2, i4, i6, i7, true, false);
                                            i8 = i2;
                                            this.S = sj7Var3;
                                            sj7Var3.u(hl.M(6.0f));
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
                                                imageReceiver2.p1 = new PorterDuffColorFilter(kubVar.a.d.l1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        i8 = i2;
                                        Rect d = yd0.d(yd0.c(i9), getMeasuredWidth(), getMeasuredHeight());
                                        this.L = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i8, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.S = null;
                                        this.a.W(null);
                                    }
                                }
                                sj7Var = this.S;
                                if (sj7Var == null) {
                                    sj7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.S.draw(canvas);
                                } else {
                                    paint.setShader(this.L);
                                    if (this.L == null) {
                                        paint.setColor(i8);
                                    }
                                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, hl.M(6.0f), hl.M(6.0f), paint);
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
                        nubVar3 = kubVar.a.d;
                        if (nubVar3.b != 2) {
                        }
                        nub nubVar52 = kubVar.a.d;
                        if (nubVar52.b != 2) {
                        }
                        int i102 = nubVar52.m1;
                        if (i4 != 0) {
                        }
                        sj7Var = this.S;
                        if (sj7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                nubVar2 = kubVar.a.d;
                if (nubVar2.b == 2) {
                }
                i6 = i5;
                nubVar3 = kubVar.a.d;
                if (nubVar3.b != 2) {
                }
                nub nubVar522 = kubVar.a.d;
                if (nubVar522.b != 2) {
                }
                int i1022 = nubVar522.m1;
                if (i4 != 0) {
                }
                sj7Var = this.S;
                if (sj7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        nubVar = kubVar.a.d;
        if (nubVar.b != 2) {
        }
        i4 = i3;
        nubVar2 = kubVar.a.d;
        if (nubVar2.b == 2) {
        }
        i6 = i5;
        nubVar3 = kubVar.a.d;
        if (nubVar3.b != 2) {
        }
        nub nubVar5222 = kubVar.a.d;
        if (nubVar5222.b != 2) {
        }
        int i10222 = nubVar5222.m1;
        if (i4 != 0) {
        }
        sj7Var = this.S;
        if (sj7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hl.M(100.0f), hl.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        w48 w48Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            w48Var = this;
            w48Var.i(1, 0L, mp5.c(zc4.x(tL_wallPaper.document.thumbs, hl.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            w48Var = this;
            w48Var.setImageDrawable(null);
        }
        w48Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File K;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = zc4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            zc4.H(i);
            K = zc4.K(tL_wallPaper.document, null, true, true);
            str = s;
        } else {
            if (!(obj instanceof yq6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            yq6 yq6Var = (yq6) obj;
            TLRPC.Photo photo = yq6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = zc4.x(photo.sizes, this.V, true, null, false);
                zc4.H(i);
                K = zc4.K(x, null, true, true);
                str = zc4.s(null, x);
            } else {
                K = lp5.w(yq6Var.C);
                str = K.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (K.exists()) {
            yq3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        yq3.q(i).a(str, null, this);
        zc4.H(i).T(str);
        Float s2 = lp5.z().s(str);
        if (s2 != null) {
            radialProgress2.o(z2, s2.floatValue());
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

    @Override // wq3
    public final void l(long j, long j2) {
    }
}
