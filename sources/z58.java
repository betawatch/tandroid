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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z58 extends ne0 implements rr3 {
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
    public tk7 S;
    public int T;
    public pvb U;
    public int V;

    @Override // rr3
    public final void B(boolean z) {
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

    @Override // rr3
    public final void N(String str) {
        this.I.o(true, 1.0f);
        TLRPC.TL_wallPaper tL_wallPaper = this.U.a.d.Y0;
        TLRPC.TL_wallPaper tL_wallPaper2 = this.J;
        if (!(tL_wallPaper2 == null && tL_wallPaper == null) && (tL_wallPaper == null || tL_wallPaper2 == null || tL_wallPaper2.id != tL_wallPaper.id)) {
            return;
        }
        v(tL_wallPaper2, false, true);
    }

    @Override // rr3
    public int getObserverTag() {
        return this.T;
    }

    @Override // rr3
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

    @Override // ne0, android.view.View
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
    @Override // ne0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        svb svbVar;
        int i3;
        int i4;
        svb svbVar2;
        int i5;
        int i6;
        svb svbVar3;
        int i7;
        int i8;
        tk7 tk7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.I;
        RectF rectF = this.H;
        Paint paint = this.R;
        pvb pvbVar = this.U;
        float f = pvbVar.a.d.n1;
        this.a.P(null);
        svb svbVar4 = pvbVar.a.d;
        if (svbVar4.b == 2) {
            i = svbVar4.b1;
        } else {
            int C0 = ctb.C0(ctb.Ee);
            i = (int) svbVar4.w.j;
            if (i == 0) {
                i2 = C0;
                svbVar = pvbVar.a.d;
                if (svbVar.b != 2) {
                    i3 = svbVar.d1;
                } else {
                    int C02 = ctb.C0(ctb.Fe);
                    i3 = (int) svbVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        svbVar2 = pvbVar.a.d;
                        if (svbVar2.b == 2) {
                            i5 = svbVar2.e1;
                        } else {
                            int C03 = ctb.C0(ctb.Ge);
                            i5 = (int) svbVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                svbVar3 = pvbVar.a.d;
                                if (svbVar3.b != 2) {
                                    i7 = svbVar3.f1;
                                } else {
                                    int C04 = ctb.C0(ctb.He);
                                    i7 = (int) svbVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                svb svbVar5 = pvbVar.a.d;
                                int i9 = svbVar5.b != 2 ? svbVar5.j1 : svbVar5.w.n;
                                int i10 = svbVar5.m1;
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
                                        tk7 tk7Var2 = this.S;
                                        if (tk7Var2 != null) {
                                            i8 = i2;
                                            tk7Var2.n(false, i8, i4, i6, i7);
                                        } else {
                                            tk7 tk7Var3 = new tk7(i2, i4, i6, i7, true, false);
                                            i8 = i2;
                                            this.S = tk7Var3;
                                            tk7Var3.u(gl.M(6.0f));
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
                                                imageReceiver2.p1 = new PorterDuffColorFilter(pvbVar.a.d.l1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        i8 = i2;
                                        Rect d = ie0.d(ie0.c(i9), getMeasuredWidth(), getMeasuredHeight());
                                        this.L = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i8, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.S = null;
                                        this.a.W(null);
                                    }
                                }
                                tk7Var = this.S;
                                if (tk7Var == null) {
                                    tk7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.S.draw(canvas);
                                } else {
                                    paint.setShader(this.L);
                                    if (this.L == null) {
                                        paint.setColor(i8);
                                    }
                                    rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, gl.M(6.0f), gl.M(6.0f), paint);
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
                        svbVar3 = pvbVar.a.d;
                        if (svbVar3.b != 2) {
                        }
                        svb svbVar52 = pvbVar.a.d;
                        if (svbVar52.b != 2) {
                        }
                        int i102 = svbVar52.m1;
                        if (i4 != 0) {
                        }
                        tk7Var = this.S;
                        if (tk7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                svbVar2 = pvbVar.a.d;
                if (svbVar2.b == 2) {
                }
                i6 = i5;
                svbVar3 = pvbVar.a.d;
                if (svbVar3.b != 2) {
                }
                svb svbVar522 = pvbVar.a.d;
                if (svbVar522.b != 2) {
                }
                int i1022 = svbVar522.m1;
                if (i4 != 0) {
                }
                tk7Var = this.S;
                if (tk7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        svbVar = pvbVar.a.d;
        if (svbVar.b != 2) {
        }
        i4 = i3;
        svbVar2 = pvbVar.a.d;
        if (svbVar2.b == 2) {
        }
        i6 = i5;
        svbVar3 = pvbVar.a.d;
        if (svbVar3.b != 2) {
        }
        svb svbVar5222 = pvbVar.a.d;
        if (svbVar5222.b != 2) {
        }
        int i10222 = svbVar5222.m1;
        if (i4 != 0) {
        }
        tk7Var = this.S;
        if (tk7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(gl.M(100.0f), gl.M(100.0f));
    }

    public void setPattern(TLRPC.TL_wallPaper tL_wallPaper) {
        z58 z58Var;
        this.J = tL_wallPaper;
        if (tL_wallPaper != null) {
            z58Var = this;
            z58Var.i(1, 0L, jq5.c(vd4.x(tL_wallPaper.document.thumbs, gl.M(100.0f), false, null, false), tL_wallPaper.document), null, tL_wallPaper, "100_100", null, "png");
        } else {
            z58Var = this;
            z58Var.setImageDrawable(null);
        }
        z58Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File L;
        String str;
        int i = this.K;
        RadialProgress2 radialProgress2 = this.I;
        if (obj instanceof TLRPC.TL_wallPaper) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String s = vd4.s(null, tL_wallPaper.document);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            vd4.H(i);
            L = vd4.L(tL_wallPaper.document, null, true, true);
            str = s;
        } else {
            if (!(obj instanceof wr6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            wr6 wr6Var = (wr6) obj;
            TLRPC.Photo photo = wr6Var.K;
            if (photo != null) {
                TLRPC.PhotoSize x = vd4.x(photo.sizes, this.V, true, null, false);
                vd4.H(i);
                L = vd4.L(x, null, true, true);
                str = vd4.s(null, x);
            } else {
                L = iq5.w(wr6Var.C);
                str = L.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (L.exists()) {
            tr3.q(i).v(this);
            radialProgress2.o(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        tr3.q(i).a(str, null, this);
        vd4.H(i).U(str);
        Float s2 = iq5.z().s(str);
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

    @Override // rr3
    public final void l(long j, long j2) {
    }
}
