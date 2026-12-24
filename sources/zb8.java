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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zb8 extends mf0 implements mt3 {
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
    public cp7 S;
    public int T;
    public h3c U;
    public int V;

    @Override // mt3
    public final void C(boolean z) {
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

    @Override // mt3
    public final void N(String str) {
        this.I.n(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // mt3
    public int getObserverTag() {
        return this.T;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        RadialProgress2 radialProgress2 = this.I;
        radialProgress2.n(true, Math.min(1.0f, j / j2));
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if ((!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // mf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    @Override // mf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        k3c k3cVar;
        int i3;
        int i4;
        k3c k3cVar2;
        int i5;
        int i6;
        k3c k3cVar3;
        int i7;
        float f;
        cp7 cp7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        h3c h3cVar = this.U;
        float f2 = h3cVar.a.d.n1;
        this.a.O(null);
        k3c k3cVar4 = h3cVar.a.d;
        if (k3cVar4.b == 2) {
            i = k3cVar4.b1;
        } else {
            int C0 = p0c.C0(p0c.ye);
            i = (int) k3cVar4.w.j;
            if (i == 0) {
                i2 = C0;
                k3cVar = h3cVar.a.d;
                if (k3cVar.b != 2) {
                    i3 = k3cVar.d1;
                } else {
                    int C02 = p0c.C0(p0c.ze);
                    i3 = (int) k3cVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        k3cVar2 = h3cVar.a.d;
                        if (k3cVar2.b == 2) {
                            i5 = k3cVar2.e1;
                        } else {
                            int C03 = p0c.C0(p0c.Ae);
                            i5 = (int) k3cVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                k3cVar3 = h3cVar.a.d;
                                if (k3cVar3.b != 2) {
                                    i7 = k3cVar3.f1;
                                } else {
                                    int C04 = p0c.C0(p0c.Be);
                                    i7 = (int) k3cVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                k3c k3cVar5 = h3cVar.a.d;
                                int i8 = k3cVar5.b != 2 ? k3cVar5.j1 : k3cVar5.w.n;
                                int i9 = k3cVar5.m1;
                                if (i4 != 0) {
                                    f = 0.0f;
                                    this.L = null;
                                    this.S = null;
                                    this.a.U(null);
                                } else if (this.L != null && i2 == this.M && i4 == this.N && i6 == this.O && i7 == this.P && i8 == this.Q) {
                                    f = 0.0f;
                                } else {
                                    this.M = i2;
                                    this.N = i4;
                                    this.O = i6;
                                    this.P = i7;
                                    this.Q = i8;
                                    if (i6 != 0) {
                                        this.L = null;
                                        cp7 cp7Var2 = this.S;
                                        if (cp7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            cp7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            cp7 cp7Var3 = new cp7(false, i2, i4, i6, i11);
                                            this.S = cp7Var3;
                                            cp7Var3.U = bm.M(6.0f);
                                            cp7Var3.i();
                                            this.S.t(this);
                                        }
                                        ImageReceiver imageReceiver = this.a;
                                        if (f2 < f) {
                                            imageReceiver.U(this.S.h);
                                        } else {
                                            imageReceiver.U(null);
                                            int i12 = Build.VERSION.SDK_INT;
                                            ImageReceiver imageReceiver2 = this.a;
                                            if (i12 >= 29) {
                                                blendMode = BlendMode.SOFT_LIGHT;
                                                imageReceiver2.O(blendMode);
                                            } else {
                                                imageReceiver2.o1 = new PorterDuffColorFilter(h3cVar.a.d.l1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = hf0.d(hf0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.L = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.S = null;
                                        this.a.U(null);
                                    }
                                }
                                cp7Var = this.S;
                                if (cp7Var == null) {
                                    cp7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.S.draw(canvas);
                                } else {
                                    paint.setShader(this.L);
                                    if (this.L == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, bm.M(6.0f), bm.M(6.0f), paint);
                                }
                                super.onDraw(canvas);
                                if (radialProgress2.i.q == 4) {
                                    radialProgress2.setColors(i9, i9, -1, -1);
                                    radialProgress2.draw(canvas);
                                    return;
                                }
                                return;
                            }
                        }
                        i6 = i5;
                        k3cVar3 = h3cVar.a.d;
                        if (k3cVar3.b != 2) {
                        }
                        k3c k3cVar52 = h3cVar.a.d;
                        if (k3cVar52.b != 2) {
                        }
                        int i92 = k3cVar52.m1;
                        if (i4 != 0) {
                        }
                        cp7Var = this.S;
                        if (cp7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                k3cVar2 = h3cVar.a.d;
                if (k3cVar2.b == 2) {
                }
                i6 = i5;
                k3cVar3 = h3cVar.a.d;
                if (k3cVar3.b != 2) {
                }
                k3c k3cVar522 = h3cVar.a.d;
                if (k3cVar522.b != 2) {
                }
                int i922 = k3cVar522.m1;
                if (i4 != 0) {
                }
                cp7Var = this.S;
                if (cp7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        k3cVar = h3cVar.a.d;
        if (k3cVar.b != 2) {
        }
        i4 = i3;
        k3cVar2 = h3cVar.a.d;
        if (k3cVar2.b == 2) {
        }
        i6 = i5;
        k3cVar3 = h3cVar.a.d;
        if (k3cVar3.b != 2) {
        }
        k3c k3cVar5222 = h3cVar.a.d;
        if (k3cVar5222.b != 2) {
        }
        int i9222 = k3cVar5222.m1;
        if (i4 != 0) {
        }
        cp7Var = this.S;
        if (cp7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(bm.M(100.0f), bm.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        zb8 zb8Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            zb8Var = this;
            zb8Var.i(1, 0L, gu5.c(uf4.y(tL_wallPaper.document.thumbs, bm.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            zb8Var = this;
            zb8Var.setImageDrawable(null);
        }
        zb8Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String t = uf4.t(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            uf4.I(i);
            M = uf4.M(tL_wallPaper.document, null, true, true);
            str = t;
        } else {
            if (!(obj instanceof bw6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            bw6 bw6Var = (bw6) obj;
            TLRPC.Photo photo = bw6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize y = uf4.y(photo.sizes, this.V, true, null, false);
                uf4.I(i);
                M = uf4.M(y, null, true, true);
                str = uf4.t(null, y);
            } else {
                M = fu5.w(bw6Var.C);
                str = M.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (M.exists()) {
            ot3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        ot3.q(i).a(str, null, this);
        uf4.I(i).V(str);
        Float s = fu5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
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

    @Override // mt3
    public final void m(long j, long j2) {
    }
}
