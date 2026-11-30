// default package

import android.app.Activity;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.EOFException;
import java.io.File;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yj3 implements lj2, fu7, l2a, uo4, r9, bm5, z60, d94, i09, j08, u30, dh4, q12, xb9 {
    public final /* synthetic */ byte a;
    public Object b;

    public yj3(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            case 22:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = new ArrayList();
                break;
            case 29:
                this.b = new HashMap();
                break;
            default:
                this.b = sq5.p();
                break;
        }
    }

    public static float[] D(ArrayList arrayList) {
        float f;
        int i;
        int i2;
        float f2;
        double d;
        double d2;
        double[] dArr;
        ArrayList arrayList2;
        float f3;
        int i3;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            f = 255.0f;
            if (i5 >= size) {
                break;
            }
            PointF pointF = (PointF) arrayList.get(i5);
            pointF.x *= 255.0f;
            pointF.y *= 255.0f;
            i5++;
        }
        int size2 = arrayList.size();
        int i6 = 1;
        double d3 = 1.0d;
        if (size2 <= 0 || size2 == 1) {
            i = 0;
            i2 = 1;
            f2 = 255.0f;
            d = 1.0d;
            d2 = 6.0d;
            dArr = null;
        } else {
            char c = 2;
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size2, 3);
            double[] dArr3 = new double[size2];
            double[] dArr4 = dArr2[0];
            dArr4[1] = 1.0d;
            double d4 = 0.0d;
            dArr4[0] = 0.0d;
            dArr4[2] = 0.0d;
            int i7 = 1;
            while (true) {
                i3 = size2 - 1;
                if (i7 >= i3) {
                    break;
                }
                PointF pointF2 = (PointF) arrayList.get(i7 - 1);
                PointF pointF3 = (PointF) arrayList.get(i7);
                int i8 = i7 + 1;
                double d5 = d3;
                PointF pointF4 = (PointF) arrayList.get(i8);
                double[] dArr5 = dArr2[i7];
                char c2 = c;
                float f4 = pointF3.x;
                double d6 = d4;
                int i9 = i4;
                int i10 = i6;
                double d7 = f4 - pointF2.x;
                dArr5[i9] = d7 / 6.0d;
                float f5 = pointF4.x;
                float f6 = f;
                dArr5[i10] = (f5 - r14) / 3.0d;
                double d8 = f5 - f4;
                dArr5[c2] = d8 / 6.0d;
                float f7 = pointF4.y;
                float f8 = pointF3.y;
                dArr3[i7] = ((f7 - f8) / d8) - ((f8 - pointF2.y) / d7);
                i7 = i8;
                c = c2;
                d3 = d5;
                d4 = d6;
                i4 = i9;
                i6 = i10;
                f = f6;
            }
            i = i4;
            i2 = i6;
            f2 = f;
            d = d3;
            char c3 = c;
            double d9 = d4;
            d2 = 6.0d;
            dArr3[i] = d9;
            dArr3[i3] = d9;
            double[] dArr6 = dArr2[i3];
            dArr6[i2] = d;
            dArr6[i] = d9;
            dArr6[c3] = d9;
            for (int i11 = i2; i11 < size2; i11++) {
                double[] dArr7 = dArr2[i11];
                double d10 = dArr7[i];
                int i12 = i11 - 1;
                double[] dArr8 = dArr2[i12];
                double d11 = d10 / dArr8[i2];
                dArr7[i2] = dArr7[i2] - (dArr8[c3] * d11);
                dArr7[i] = d9;
                dArr3[i11] = dArr3[i11] - (d11 * dArr3[i12]);
            }
            for (int i13 = size2 - 2; i13 >= 0; i13--) {
                double[] dArr9 = dArr2[i13];
                double d12 = dArr9[c3];
                int i14 = i13 + 1;
                double[] dArr10 = dArr2[i14];
                double d13 = d12 / dArr10[i2];
                dArr9[i2] = dArr9[i2] - (dArr10[i] * d13);
                dArr9[c3] = d9;
                dArr3[i13] = dArr3[i13] - (d13 * dArr3[i14]);
            }
            dArr = new double[size2];
            for (int i15 = i; i15 < size2; i15++) {
                dArr[i15] = dArr3[i15] / dArr2[i15][i2];
            }
        }
        int length = dArr.length;
        if (length < i2) {
            arrayList2 = null;
            f3 = 0.0f;
        } else {
            arrayList2 = new ArrayList(length + 1);
            int i16 = i;
            while (i16 < length - 1) {
                PointF pointF5 = (PointF) arrayList.get(i16);
                int i17 = i16 + 1;
                PointF pointF6 = (PointF) arrayList.get(i17);
                int i18 = (int) pointF5.x;
                while (true) {
                    float f9 = pointF6.x;
                    if (i18 < ((int) f9)) {
                        float f10 = i18;
                        PointF pointF7 = pointF5;
                        double d14 = f9 - pointF5.x;
                        double d15 = (f10 - r12) / d14;
                        double d16 = d - d15;
                        int i19 = length;
                        double[] dArr11 = dArr;
                        float f11 = (float) (((((((d15 * d15) * d15) - d15) * dArr11[i17]) + ((((d16 * d16) * d16) - d16) * dArr11[i16])) * ((d14 * d14) / d2)) + (pointF6.y * d15) + (pointF7.y * d16));
                        if (f11 > f2) {
                            f11 = f2;
                        } else if (f11 < 0.0f) {
                            f11 = 0.0f;
                        }
                        arrayList2.add(new PointF(f10, f11));
                        i18++;
                        dArr = dArr11;
                        pointF5 = pointF7;
                        length = i19;
                    }
                }
                i16 = i17;
            }
            f3 = 0.0f;
            arrayList2.add((PointF) b00.g(1, arrayList));
        }
        int i20 = i;
        float f12 = ((PointF) arrayList2.get(i20)).x;
        if (f12 > f3) {
            for (int i21 = (int) f12; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f13 = ((PointF) b00.g(1, arrayList2)).x;
        if (f13 < f2) {
            for (int i22 = ((int) f13) + 1; i22 <= 255; i22++) {
                arrayList2.add(new PointF(i22, f2));
            }
        }
        float[] fArr = new float[arrayList2.size()];
        int size3 = arrayList2.size();
        while (i20 < size3) {
            PointF pointF8 = (PointF) arrayList2.get(i20);
            float sqrt = (float) Math.sqrt(Math.pow(pointF8.x - pointF8.y, 2.0d));
            if (pointF8.x > pointF8.y) {
                sqrt = -sqrt;
            }
            fArr[i20] = sqrt;
            i20++;
        }
        return fArr;
    }

    @Override // z60
    public final void A(int i, int i2) {
        ze5 ze5Var = (ze5) this.b;
        ze5Var.X = i;
        hl.W3(ze5Var.b);
    }

    @Override // u30
    public final void A0(long j, int i, long j2) {
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new l30((Object) uh2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        ((h96) this.b).h(f);
    }

    @Override // u30
    public final void C() {
        h74 h74Var = ((ro6) this.b).Y;
        if (h74Var != null) {
            h74Var.a.j0 = true;
        }
    }

    @Override // j08
    public final void E(float f) {
        switch (this.a) {
            case 17:
                of8 of8Var = (of8) this.b;
                fa8.e(of8Var.a).k("-1", f);
                of8Var.e.setBrushSize(f);
                break;
            default:
                ueb uebVar = (ueb) this.b;
                fa8.e(uebVar.v1).k(String.valueOf(w01.a.indexOf(uebVar.E0.getCurrentBrush())), f);
                fkb fkbVar = uebVar.q1;
                fkbVar.c = f;
                uebVar.D0(fkbVar, null, false);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        lw4 lw4Var;
        boolean z2;
        kw4 kw4Var = (kw4) this.b;
        int i = kw4.w;
        lw4 lw4Var2 = kw4Var.f;
        d1 d1Var = kw4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = kw4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            kw4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & lq7.d4;
        boolean z3 = i2 == 6;
        int actionIndex = z3 ? motionEvent.getActionIndex() : -1;
        int pointerCount = motionEvent.getPointerCount();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (actionIndex != i3) {
                f = motionEvent.getX(i3) + f;
                f2 = motionEvent.getY(i3) + f2;
            }
        }
        float f3 = z3 ? pointerCount - 1 : pointerCount;
        float f4 = f / f3;
        float f5 = f2 / f3;
        if (i2 == 0) {
            if (kw4Var.g != null && lw4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = kw4Var.m;
                if (motionEvent4 != null && (motionEvent3 = kw4Var.n) != null && hasMessages && kw4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < kw4Var.b) {
                        kw4Var.o = true;
                        z = kw4Var.g.onDoubleTap(kw4Var.m) | kw4Var.g.onDoubleTapEvent(motionEvent);
                        kw4Var.p = f4;
                        kw4Var.r = f4;
                        kw4Var.q = f5;
                        kw4Var.s = f5;
                        motionEvent2 = kw4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        kw4Var.m = MotionEvent.obtain(motionEvent);
                        kw4Var.k = true;
                        kw4Var.l = true;
                        kw4Var.h = true;
                        kw4Var.j = false;
                        kw4Var.i = false;
                        if (kw4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, kw4Var.m.getDownTime() + i + kw4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, kw4Var.m.getDownTime() + i);
                        return z | lw4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            kw4Var.p = f4;
            kw4Var.r = f4;
            kw4Var.q = f5;
            kw4Var.s = f5;
            motionEvent2 = kw4Var.m;
            if (motionEvent2 != null) {
            }
            kw4Var.m = MotionEvent.obtain(motionEvent);
            kw4Var.k = true;
            kw4Var.l = true;
            kw4Var.h = true;
            kw4Var.j = false;
            kw4Var.i = false;
            if (kw4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, kw4Var.m.getDownTime() + i);
            return z | lw4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            kw4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (kw4Var.o) {
                onFling = kw4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (kw4Var.j) {
                    d1Var.removeMessages(3);
                    kw4Var.j = false;
                } else if (kw4Var.k) {
                    boolean onSingleTapUp = lw4Var2.onSingleTapUp(motionEvent);
                    if (kw4Var.i && (lw4Var = kw4Var.g) != null) {
                        lw4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = kw4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, kw4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > kw4Var.c || Math.abs(xVelocity) > kw4Var.c) {
                        onFling = lw4Var2.onFling(kw4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = kw4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            kw4Var.n = obtain;
            VelocityTracker velocityTracker3 = kw4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                kw4Var.v = null;
            }
            kw4Var.o = false;
            kw4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                kw4Var.v.recycle();
                kw4Var.v = null;
                kw4Var.o = false;
                kw4Var.h = false;
                kw4Var.k = false;
                kw4Var.l = false;
                kw4Var.i = false;
                if (kw4Var.j) {
                    kw4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                kw4Var.p = f4;
                kw4Var.r = f4;
                kw4Var.q = f5;
                kw4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                kw4Var.o = false;
                kw4Var.k = false;
                kw4Var.l = false;
                kw4Var.i = false;
                if (kw4Var.j) {
                    kw4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                kw4Var.p = f4;
                kw4Var.r = f4;
                kw4Var.q = f5;
                kw4Var.s = f5;
                kw4Var.v.computeCurrentVelocity(1000, kw4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = kw4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = kw4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((kw4Var.v.getYVelocity(pointerId3) * yVelocity2) + (kw4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            kw4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!kw4Var.j) {
            float f6 = kw4Var.p - f4;
            float f7 = kw4Var.q - f5;
            if (kw4Var.o) {
                return kw4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (kw4Var.k) {
                int i5 = (int) (f4 - kw4Var.r);
                int i6 = (int) (f5 - kw4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > kw4Var.a) {
                    z2 = lw4Var2.onScroll(kw4Var.m, motionEvent, f6, f7);
                    kw4Var.p = f4;
                    kw4Var.q = f5;
                    kw4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > kw4Var.a) {
                    kw4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = lw4Var2.onScroll(kw4Var.m, motionEvent, f6, f7);
                kw4Var.p = f4;
                kw4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    public final byte H() {
        int read = ((j51) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // q12
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var;
        g48 g48Var = (g48) this.b;
        if (g48Var.getParentActivity() == null || (s12Var = g48Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                s12Var.I(i);
                g48Var.H1(i);
                return;
            }
            s12Var.a(true);
        }
        HashMap<Object, Object> selectedPhotos = g48Var.S0.d2.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = g48Var.S0.d2.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            uq6 uq6Var = (uq6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            jba jbaVar = new jba();
            String str = uq6Var.h;
            if (str != null) {
                jbaVar.c = str;
            } else {
                jbaVar.c = uq6Var.I;
            }
            arrayList.add(jbaVar);
            uq6Var.e();
        }
        g48Var.I1(arrayList);
    }

    @Override // lj2
    public final void I(float f, float f2) {
        zm5 zm5Var;
        zm5Var = ((e) ((zj3) this.b).u0).parentLayout;
        ((ActionBarLayout) zm5Var).p();
    }

    @Override // q12
    public final boolean J() {
        return false;
    }

    public final int K() {
        return ((H() & 255) << 24) | ((H() & 255) << 16) | ((H() & 255) << 8) | (H() & 255);
    }

    @Override // u30
    public final void L(sh5 sh5Var) {
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new m30(uh2Var, sh5Var, (byte) 1));
        }
    }

    public final int M() {
        return ((H() & Byte.MAX_VALUE) << 21) | ((H() & Byte.MAX_VALUE) << 14) | ((H() & Byte.MAX_VALUE) << 7) | (H() & Byte.MAX_VALUE);
    }

    public final void N(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((j51) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // q12
    public final boolean O0() {
        return false;
    }

    @Override // lj2
    public final boolean T0(float f, float f2) {
        return ((zj3) this.b).u0.isInPreviewMode();
    }

    @Override // lj2
    public final boolean W0(View view, float f, float f2) {
        return false;
    }

    @Override // d94
    public final void X(float f, int i) {
        ((h96) this.b).h(f);
    }

    @Override // u30
    public final void Y() {
        ((ro6) this.b).u();
    }

    @Override // lj2
    public final boolean Y1() {
        return false;
    }

    @Override // dh4
    public final boolean b() {
        return !((ep7) this.b).M;
    }

    @Override // q12
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
    }

    public final void c(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            hl.r(runnable2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // uo4
    public final void close() {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient != 0) {
            if (contentProviderClient instanceof AutoCloseable) {
                contentProviderClient.close();
            } else if (contentProviderClient instanceof ExecutorService) {
                a3.h((ExecutorService) contentProviderClient);
            } else {
                contentProviderClient.release();
            }
        }
    }

    @Override // u30
    public final void d(int i) {
        ok6 ok6Var;
        ro6 ro6Var = (ro6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (ok6Var = ro6Var.d1) != null) {
            ok6Var.d(i);
        }
        uh2 uh2Var = ro6Var.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new zd((Object) uh2Var, i, (byte) 4));
        }
    }

    @Override // fu7
    public final void d1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ej4 ej4Var = (ej4) this.b;
        Handler handler = ej4Var.B0;
        l04 l04Var = ej4Var.C0;
        handler.removeCallbacks(l04Var);
        TextView textView = ej4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(l04Var, 2000L);
    }

    @Override // z60
    public final void dismiss() {
        ((ze5) this.b).x.d(true);
    }

    @Override // dh4
    public final void e() {
        ((ep7) this.b).u();
    }

    @Override // lj2
    public final boolean e0() {
        return true;
    }

    @Override // dh4
    public final boolean f(gh4 gh4Var) {
        return false;
    }

    @Override // u30
    public final void g0(Exception exc) {
        xjd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new j30(uh2Var, exc, (byte) 1));
        }
    }

    @Override // j08
    public final float get() {
        switch (this.a) {
            case 17:
                of8 of8Var = (of8) this.b;
                w01 currentBrush = of8Var.e.getCurrentBrush();
                int i = of8Var.a;
                return currentBrush == null ? fa8.e(i).i : fa8.e(i).f("-1", currentBrush.c());
            default:
                ueb uebVar = (ueb) this.b;
                w01 currentBrush2 = uebVar.E0.getCurrentBrush();
                int i2 = uebVar.v1;
                return currentBrush2 == null ? fa8.e(i2).i : fa8.e(i2).f(String.valueOf(w01.a.indexOf(currentBrush2)), currentBrush2.c());
        }
    }

    @Override // l2a
    public final CharSequence getContentDescription() {
        lm4 lm4Var = (lm4) this.b;
        float f = lm4Var.b;
        return String.valueOf(Math.round((lm4Var.a.getProgress() * (lm4Var.c - f)) + f));
    }

    @Override // lj2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // u30
    public final void h(boolean z) {
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new vec((byte) 3, uh2Var, z));
        }
    }

    @Override // dh4
    public final boolean i() {
        return false;
    }

    @Override // l2a
    public final int i0() {
        return 0;
    }

    @Override // u30
    public final void j0() {
        ((ro6) this.b).l1 = true;
    }

    @Override // r9
    public final void k(Object obj) {
        q9 q9Var = (q9) obj;
        mr4 mr4Var = (mr4) this.b;
        ir4 ir4Var = (ir4) mr4Var.F.pollFirst();
        if (ir4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = ir4Var.a;
        int i = ir4Var.b;
        jq4 p = mr4Var.c.p(str);
        if (p != null) {
            p.x(i, q9Var.a, q9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // xb9
    public final void k0(View view, boolean z) {
        if (z == ((qc8) this.b).Y && (view instanceof ib8)) {
            ib8 ib8Var = (ib8) view;
            ib8Var.y.c(ib8Var);
        }
    }

    @Override // q12
    public final void m0() {
        hl.u1(((g48) this.b).fragmentView.findFocus());
    }

    @Override // u30
    public final void n(long j) {
        ro6 ro6Var = (ro6) this.b;
        ro6Var.o1 = true;
        uh2 uh2Var = ro6Var.b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new jt((Object) uh2Var, j, (byte) 2));
        }
    }

    @Override // l2a
    public final void o(boolean z, float f) {
        lm4 lm4Var = (lm4) this.b;
        float f2 = lm4Var.b;
        float A = se4.A(lm4Var.c, f2, f, f2);
        lm4Var.d = A;
        if (z) {
            rn rnVar = lm4Var.e;
            rnVar.getClass();
            rnVar.b(null, A);
        }
        lm4Var.invalidate();
    }

    @Override // dh4
    public final int p(int i) {
        return 0;
    }

    @Override // dh4
    public final void q(eh4 eh4Var, boolean z) {
        kr1 kr1Var = ((ep7) this.b).w;
        if (kr1Var != null) {
            kr1Var.F(eh4Var.a);
        }
    }

    @Override // xb9
    public final boolean q0(int i) {
        qc8 qc8Var = (qc8) this.b;
        kq6 kq6Var = qc8Var.K;
        return qc8Var.b.containsKey(kq6Var != null ? Integer.valueOf(((uq6) kq6Var.e.get(i)).C) : ((yq6) qc8Var.f.get(i)).B);
    }

    @Override // xb9
    public final void s(boolean z) {
        zm5 zm5Var;
        qc8 qc8Var = (qc8) this.b;
        qc8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            zm5Var = ((e) qc8Var).parentLayout;
            zm5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        qc8Var.L.h1(true);
    }

    @Override // u30
    public final void s0() {
        h74 h74Var = ((ro6) this.b).Y;
        if (h74Var != null) {
            h74Var.a();
        }
    }

    @Override // uo4
    public final Cursor t(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = (ContentProviderClient) this.b;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, null, null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 12:
                wgb wgbVar = wgb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((ia) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 20:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // u30
    public final void u(sh5 sh5Var) {
        uh2 uh2Var = ((ro6) this.b).b1;
        Handler handler = (Handler) uh2Var.b;
        if (handler != null) {
            handler.post(new m30(uh2Var, sh5Var, (byte) 0));
        }
    }

    public final void v() {
        switch (this.a) {
            case 22:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (obj != null) {
                        fhc.d();
                        return;
                    }
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        an7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                    }
                }
                arrayList.clear();
                return;
            default:
                HashMap hashMap = (HashMap) this.b;
                Iterator it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    hl.r((Runnable) ((Map.Entry) it.next()).getValue());
                }
                hashMap.clear();
                return;
        }
    }

    @Override // xb9
    public final boolean w(int i) {
        return ((qc8) this.b).M.d(i) == 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0355, code lost:
    
        if (r7.equals("HOME") == false) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ViewGroup y(Activity activity, int i) {
        boolean z;
        String str;
        ua8 ua8Var;
        gl glVar;
        int i2;
        String str2;
        wa8 wa8Var = (wa8) this.b;
        ArrayList arrayList = wa8Var.F1;
        ArrayList arrayList2 = wa8Var.G1;
        boolean z2 = i != 0;
        if (z2) {
            ua8 ua8Var2 = new ua8(activity);
            TextView textView = new TextView(activity);
            ua8Var2.a = textView;
            int i3 = xrb.G6;
            int i4 = wa8.I1;
            trb trbVar = wa8Var.J0;
            boolean z3 = wa8Var.D1;
            vsb.X(textView, i3, trbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((xd6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = xd6.a0;
            ua8Var2.addView(textView, rwe.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            ua8Var2.b = textView2;
            vsb.X(textView2, xrb.z6, wa8Var.J0);
            tn8.w(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(xd6.a0 ? 5 : 3);
            boolean z5 = xd6.a0;
            ua8Var2.addView(textView2, rwe.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            ua8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            vsb.s(imageView, xrb.m6, wa8Var.J0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = xd6.a0;
            ua8Var2.addView(imageView, rwe.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            ua8Var = ua8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                ua8Var2.d = r8;
                int i5 = xrb.M6;
                int i6 = xrb.N6;
                int i7 = xrb.d6;
                r8.d(i5, i6, i7, i7);
                ua8Var2.addView(r8, rwe.d(37, 40.0f, (xd6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                ua8Var = ua8Var2;
            }
        } else {
            ?? va8Var = new va8(activity);
            va8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = wa8Var.H1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((gl) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = xd6.d0(wa8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            rb0 rb0Var = new rb0((trb) null);
            rb0Var.s(hl.M(30.0f));
            rb0Var.q(tL_userContact_old2);
            de0 de0Var = new de0(activity);
            de0Var.setRoundRadius(hl.M(40.0f));
            de0Var.g(tL_userContact_old2, rb0Var);
            va8Var.addView(de0Var, rwe.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            tn8.v(textView3, 1, 17.0f);
            vsb.X(textView3, xrb.j5, wa8Var.J0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(wv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            va8Var.addView(textView3, rwe.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            ua8Var = va8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                vsb.X(textView4, xrb.r5, wa8Var.J0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                va8Var.addView(textView4, rwe.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                ua8Var = va8Var;
            }
        }
        if (z2) {
            ua8 ua8Var3 = ua8Var;
            int i8 = wa8Var.z1;
            char c = 2;
            if (i < i8 || i >= wa8Var.A1) {
                glVar = (gl) arrayList.get(i - wa8Var.B1);
                int i9 = glVar.c;
                if (i9 == 1) {
                    i2 = R.drawable.msg_mention;
                } else if (i9 == 2) {
                    i2 = R.drawable.msg_location;
                } else if (i9 == 3) {
                    i2 = R.drawable.msg_link;
                } else {
                    if (i9 != 4) {
                        if (i9 == 5) {
                            i2 = R.drawable.msg_calendar2;
                        } else if (i9 == 6) {
                            i2 = "ORG".equalsIgnoreCase(glVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                glVar = (gl) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != wa8Var.y1 - 1;
            ua8Var3.a.setText(glVar.c(true));
            TextView textView5 = ua8Var3.b;
            int i10 = glVar.c;
            if (i10 == 4) {
                str2 = xd6.M0(2131751744, null);
            } else if (i10 == 3) {
                str2 = xd6.M0(2131751738, null);
            } else if (i10 == 5) {
                str2 = xd6.M0(2131751760, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(glVar.a(true)) ? xd6.M0(2131751749, null) : xd6.M0(2131751748, null);
            } else {
                int indexOf = glVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = glVar.b.substring(0, indexOf);
                    if (glVar.c != 20) {
                        String[] split = substring.split(";");
                        for (int i11 = 0; i11 < split.length; i11++) {
                            if (split[i11].indexOf(61) < 0) {
                                substring = split[i11];
                            }
                        }
                        if (substring.startsWith("X-")) {
                            substring = substring.substring(2);
                        }
                        switch (substring.hashCode()) {
                            case -2015525726:
                                if (substring.equals("MOBILE")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2064738:
                                if (substring.equals("CELL")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2223327:
                                break;
                            case 2464291:
                                if (substring.equals("PREF")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 2670353:
                                if (substring.equals("WORK")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 75532016:
                                if (substring.equals("OTHER")) {
                                    c = 5;
                                    break;
                                }
                                c = 65535;
                                break;
                            default:
                                c = 65535;
                                break;
                        }
                        switch (c) {
                            case 0:
                            case 1:
                                substring = xd6.M0(2131747010, null);
                                break;
                            case 2:
                                substring = xd6.M0(2131747012, null);
                                break;
                            case 3:
                                substring = xd6.M0(2131747011, null);
                                break;
                            case 4:
                                substring = xd6.M0(2131747000, null);
                                break;
                            case 5:
                                substring = xd6.M0(2131747001, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = ua8Var3.d;
            if (r2 != null) {
                r2.c(glVar.d, false);
            }
            ua8Var3.c.setImageResource(i2);
            ua8Var3.e = z7;
            ua8Var3.setWillNotDraw(!z7);
        }
        return ua8Var;
    }

    @Override // u30
    public final void z() {
        ((ro6) this.b).n1 = true;
    }

    @Override // q12
    public final void E0(TLRPC.User user) {
    }

    @Override // z60
    public final void G() {
    }

    @Override // dh4
    public final void a(float f) {
    }

    @Override // q12
    public final void f0() {
    }

    @Override // dh4
    public final void j(int i) {
    }

    @Override // lj2
    public final void p0() {
    }

    @Override // q12
    public final void v0(Object obj) {
    }

    @Override // l2a
    public final void x() {
    }

    @Override // lj2
    public final void x0() {
    }

    @Override // lj2
    public final void l(float f, float f2) {
    }

    @Override // dh4
    public final void m(int i, int i2) {
    }

    public /* synthetic */ yj3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ yj3(byte b, boolean z) {
        this.a = b;
    }

    public yj3(TextView textView) {
        this.a = (byte) 1;
        this.b = new lz3(textView);
    }

    public yj3(Context context, Uri uri) {
        this.a = (byte) 5;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    @Override // lj2
    public final void D1(View view, float f, float f2) {
    }

    @Override // lj2
    public final void g(View view, float f, float f2) {
    }

    @Override // lj2
    public final void r(View view, float f, float f2) {
    }

    public yj3(Context context, lw4 lw4Var) {
        this.a = (byte) 7;
        this.b = new kw4(context, lw4Var);
    }

    @Override // j09
    public final Object get() {
        return new id6((Context) ((h44) this.b).b);
    }

    @Override // q12
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
