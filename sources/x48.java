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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x48 extends vf0 implements ar3 {
    public RectF K;
    public RadialProgress2 L;
    public qbd M;
    public int N;
    public LinearGradient O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public Paint U;
    public gi7 V;
    public int W;
    public cla a0;
    public int b0;

    @Override // ar3
    public final void F(boolean z) {
        qbd qbdVar = ((mxe) this.a0.b).d.b1;
        qbd qbdVar2 = this.M;
        if (!(qbdVar2 == null && qbdVar == null) && (qbdVar == null || qbdVar2 == null || qbdVar2.id != qbdVar.id)) {
            return;
        }
        if (z) {
            this.L.setIcon(4, false, true);
        } else {
            v(qbdVar2, true, z);
        }
    }

    @Override // ar3
    public final void T(String str) {
        this.L.n(true, 1.0f);
        qbd qbdVar = ((mxe) this.a0.b).d.b1;
        qbd qbdVar2 = this.M;
        if (!(qbdVar2 == null && qbdVar == null) && (qbdVar == null || qbdVar2 == null || qbdVar2.id != qbdVar.id)) {
            return;
        }
        v(qbdVar2, false, true);
    }

    @Override // ar3
    public final void f(long j, long j2) {
        RadialProgress2 radialProgress2 = this.L;
        radialProgress2.n(true, Math.min(1.0f, j / j2));
        qbd qbdVar = ((mxe) this.a0.b).d.b1;
        qbd qbdVar2 = this.M;
        if ((!(qbdVar2 == null && qbdVar == null) && (qbdVar == null || qbdVar2 == null || qbdVar2.id != qbdVar.id)) || radialProgress2.i.q == 10) {
            return;
        }
        v(qbdVar2, false, true);
    }

    @Override // ar3
    public int getObserverTag() {
        return this.W;
    }

    @Override // vf0, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        w(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003d  */
    @Override // vf0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        oxe oxeVar;
        int i3;
        int i4;
        oxe oxeVar2;
        int i5;
        int i6;
        oxe oxeVar3;
        int i7;
        float f;
        gi7 gi7Var;
        BlendMode blendMode;
        RadialProgress2 radialProgress2 = this.L;
        RectF rectF = this.K;
        Paint paint = this.U;
        cla claVar = this.a0;
        float f2 = ((mxe) claVar.b).d.q1;
        this.a.O(null);
        mxe mxeVar = (mxe) claVar.b;
        oxe oxeVar4 = mxeVar.d;
        if (oxeVar4.b == 2) {
            i = oxeVar4.e1;
        } else {
            int C0 = eve.C0(eve.ye);
            i = (int) oxeVar4.w.j;
            if (i == 0) {
                i2 = C0;
                oxeVar = mxeVar.d;
                if (oxeVar.b != 2) {
                    i3 = oxeVar.g1;
                } else {
                    int C02 = eve.C0(eve.ze);
                    i3 = (int) oxeVar.w.k;
                    if (i3 == 0) {
                        i4 = C02;
                        oxeVar2 = mxeVar.d;
                        if (oxeVar2.b == 2) {
                            i5 = oxeVar2.h1;
                        } else {
                            int C03 = eve.C0(eve.Ae);
                            i5 = (int) oxeVar2.w.l;
                            if (i5 == 0) {
                                i6 = C03;
                                oxeVar3 = mxeVar.d;
                                if (oxeVar3.b != 2) {
                                    i7 = oxeVar3.i1;
                                } else {
                                    int C04 = eve.C0(eve.Be);
                                    i7 = (int) oxeVar3.w.m;
                                    if (i7 == 0) {
                                        i7 = C04;
                                    }
                                }
                                oxe oxeVar5 = mxeVar.d;
                                int i8 = oxeVar5.b != 2 ? oxeVar5.m1 : oxeVar5.w.n;
                                int i9 = oxeVar5.p1;
                                if (i4 != 0) {
                                    f = 0.0f;
                                    this.O = null;
                                    this.V = null;
                                    this.a.U(null);
                                } else if (this.O != null && i2 == this.P && i4 == this.Q && i6 == this.R && i7 == this.S && i8 == this.T) {
                                    f = 0.0f;
                                } else {
                                    this.P = i2;
                                    this.Q = i4;
                                    this.R = i6;
                                    this.S = i7;
                                    this.T = i8;
                                    if (i6 != 0) {
                                        this.O = null;
                                        gi7 gi7Var2 = this.V;
                                        if (gi7Var2 != null) {
                                            int i10 = i7;
                                            f = 0.0f;
                                            gi7Var2.q(false, i2, i4, i6, i10);
                                        } else {
                                            int i11 = i7;
                                            f = 0.0f;
                                            gi7 gi7Var3 = new gi7(false, i2, i4, i6, i11);
                                            this.V = gi7Var3;
                                            gi7Var3.U = pm.M(6.0f);
                                            gi7Var3.i();
                                            this.V.t(this);
                                        }
                                        ImageReceiver imageReceiver = this.a;
                                        if (f2 < f) {
                                            imageReceiver.U(this.V.h);
                                        } else {
                                            imageReceiver.U(null);
                                            int i12 = Build.VERSION.SDK_INT;
                                            ImageReceiver imageReceiver2 = this.a;
                                            if (i12 >= 29) {
                                                blendMode = BlendMode.SOFT_LIGHT;
                                                imageReceiver2.O(blendMode);
                                            } else {
                                                imageReceiver2.r1 = new PorterDuffColorFilter(mxeVar.d.o1, PorterDuff.Mode.SRC_IN);
                                            }
                                        }
                                    } else {
                                        f = 0.0f;
                                        Rect d = pf0.d(pf0.c(i8), getMeasuredWidth(), getMeasuredHeight());
                                        this.O = new LinearGradient(d.left, d.top, d.right, d.bottom, new int[]{i2, i4}, (float[]) null, Shader.TileMode.CLAMP);
                                        this.V = null;
                                        this.a.U(null);
                                    }
                                }
                                gi7Var = this.V;
                                if (gi7Var == null) {
                                    gi7Var.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
                                    this.V.draw(canvas);
                                } else {
                                    paint.setShader(this.O);
                                    if (this.O == null) {
                                        paint.setColor(i2);
                                    }
                                    rectF.set(f, f, getMeasuredWidth(), getMeasuredHeight());
                                    canvas.drawRoundRect(rectF, pm.M(6.0f), pm.M(6.0f), paint);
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
                        oxeVar3 = mxeVar.d;
                        if (oxeVar3.b != 2) {
                        }
                        oxe oxeVar52 = mxeVar.d;
                        if (oxeVar52.b != 2) {
                        }
                        int i92 = oxeVar52.p1;
                        if (i4 != 0) {
                        }
                        gi7Var = this.V;
                        if (gi7Var == null) {
                        }
                        super.onDraw(canvas);
                        if (radialProgress2.i.q == 4) {
                        }
                    }
                }
                i4 = i3;
                oxeVar2 = mxeVar.d;
                if (oxeVar2.b == 2) {
                }
                i6 = i5;
                oxeVar3 = mxeVar.d;
                if (oxeVar3.b != 2) {
                }
                oxe oxeVar522 = mxeVar.d;
                if (oxeVar522.b != 2) {
                }
                int i922 = oxeVar522.p1;
                if (i4 != 0) {
                }
                gi7Var = this.V;
                if (gi7Var == null) {
                }
                super.onDraw(canvas);
                if (radialProgress2.i.q == 4) {
                }
            }
        }
        i2 = i;
        oxeVar = mxeVar.d;
        if (oxeVar.b != 2) {
        }
        i4 = i3;
        oxeVar2 = mxeVar.d;
        if (oxeVar2.b == 2) {
        }
        i6 = i5;
        oxeVar3 = mxeVar.d;
        if (oxeVar3.b != 2) {
        }
        oxe oxeVar5222 = mxeVar.d;
        if (oxeVar5222.b != 2) {
        }
        int i9222 = oxeVar5222.p1;
        if (i4 != 0) {
        }
        gi7Var = this.V;
        if (gi7Var == null) {
        }
        super.onDraw(canvas);
        if (radialProgress2.i.q == 4) {
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pm.M(100.0f), pm.M(100.0f));
    }

    public void setPattern(qbd qbdVar) {
        x48 x48Var;
        this.M = qbdVar;
        if (qbdVar != null) {
            x48Var = this;
            x48Var.i(1, 0L, vo5.c(sc4.y(qbdVar.document.thumbs, pm.M(100.0f), false, null, false), qbdVar.document), null, qbdVar, "100_100", null, "png");
        } else {
            x48Var = this;
            x48Var.setImageDrawable(null);
        }
        x48Var.w(false);
    }

    public final void v(Object obj, boolean z, boolean z2) {
        File M;
        String str;
        int i = this.N;
        RadialProgress2 radialProgress2 = this.L;
        if (obj instanceof qbd) {
            qbd qbdVar = (qbd) obj;
            String t = sc4.t(null, qbdVar.document);
            if (TextUtils.isEmpty(t)) {
                return;
            }
            sc4.I(i);
            M = sc4.M(qbdVar.document, null, true, true);
            str = t;
        } else {
            if (!(obj instanceof zp6)) {
                radialProgress2.setIcon(6, z, z2);
                return;
            }
            zp6 zp6Var = (zp6) obj;
            TLRPC.Photo photo = zp6Var.K;
            if (photo != null) {
                qnc y = sc4.y(photo.sizes, this.b0, true, null, false);
                sc4.I(i);
                M = sc4.M(y, null, true, true);
                str = sc4.t(null, y);
            } else {
                M = uo5.w(zp6Var.C);
                str = M.getName();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
        }
        if (M.exists()) {
            cr3.q(i).v(this);
            radialProgress2.n(z2, 1.0f);
            radialProgress2.setIcon(6, z, z2);
            return;
        }
        cr3.q(i).a(str, null, this);
        sc4.I(i).V(str);
        Float s = uo5.z().s(str);
        if (s != null) {
            radialProgress2.n(z2, s.floatValue());
        } else {
            radialProgress2.n(z2, 0.0f);
        }
        radialProgress2.setIcon(10, z, z2);
    }

    public final void w(boolean z) {
        qbd qbdVar = ((mxe) this.a0.b).d.b1;
        qbd qbdVar2 = this.M;
        if (!(qbdVar2 == null && qbdVar == null) && (qbdVar == null || qbdVar2 == null || qbdVar2.id != qbdVar.id)) {
            this.L.setIcon(4, false, z);
        } else {
            v(qbdVar, false, z);
        }
        super.invalidate();
    }

    @Override // ar3
    public final void o(long j, long j2) {
    }
}
