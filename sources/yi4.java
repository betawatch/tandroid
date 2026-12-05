// default package

import android.animation.AnimatorSet;
import android.content.ClipDescription;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.cast.MediaInfo;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yi4 implements jx7, m5a, tq4, s9, ec6, bfa, iy4, cp6, i2a, bmb, lb1, q19, nk8, z53, rf8, gmc, x21 {
    public final /* synthetic */ byte a;
    public Object b;

    public yi4(Context context, y17 y17Var) {
        this.a = (byte) 18;
        x17 x17Var = ((o17) y17Var.b).c;
        DesugarCollections.synchronizedSet(new HashSet());
        if (Build.VERSION.SDK_INT >= 29) {
            this.b = new ht6(context, x17Var);
        } else {
            this.b = new gt6(context, x17Var);
        }
    }

    public static float[] u(ArrayList arrayList) {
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
            arrayList2.add((PointF) a10.g(1, arrayList));
        }
        int i20 = i;
        float f12 = ((PointF) arrayList2.get(i20)).x;
        if (f12 > f3) {
            for (int i21 = (int) f12; i21 >= 0; i21--) {
                arrayList2.add(i20, new PointF(i21, f3));
            }
        }
        float f13 = ((PointF) a10.g(1, arrayList2)).x;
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

    @Override // lb1
    public final boolean C(String str, eb1 eb1Var) {
        return false;
    }

    @Override // jx7
    public final void C0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        el4 el4Var = (el4) this.b;
        Handler handler = el4Var.B0;
        hw3 hw3Var = el4Var.C0;
        handler.removeCallbacks(hw3Var);
        TextView textView = el4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(hw3Var, 2000L);
    }

    @Override // x21
    public final void D(y21 y21Var, i21 i21Var, j21 j21Var, tw twVar) {
        ((jk8) this.b).g(false, i21Var, j21Var, twVar);
    }

    @Override // i2a
    public final boolean D1(int i) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean E(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        ly4 ly4Var;
        boolean z2;
        ky4 ky4Var = (ky4) this.b;
        int i = ky4.w;
        ly4 ly4Var2 = ky4Var.f;
        d1 d1Var = ky4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = ky4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            ky4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & rt7.d4;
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
            if (ky4Var.g != null && ly4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = ky4Var.m;
                if (motionEvent4 != null && (motionEvent3 = ky4Var.n) != null && hasMessages && ky4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < ky4Var.b) {
                        ky4Var.o = true;
                        z = ky4Var.g.onDoubleTap(ky4Var.m) | ky4Var.g.onDoubleTapEvent(motionEvent);
                        ky4Var.p = f4;
                        ky4Var.r = f4;
                        ky4Var.q = f5;
                        ky4Var.s = f5;
                        motionEvent2 = ky4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        ky4Var.m = MotionEvent.obtain(motionEvent);
                        ky4Var.k = true;
                        ky4Var.l = true;
                        ky4Var.h = true;
                        ky4Var.j = false;
                        ky4Var.i = false;
                        if (ky4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, ky4Var.m.getDownTime() + i + ky4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, ky4Var.m.getDownTime() + i);
                        return z | ly4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            ky4Var.p = f4;
            ky4Var.r = f4;
            ky4Var.q = f5;
            ky4Var.s = f5;
            motionEvent2 = ky4Var.m;
            if (motionEvent2 != null) {
            }
            ky4Var.m = MotionEvent.obtain(motionEvent);
            ky4Var.k = true;
            ky4Var.l = true;
            ky4Var.h = true;
            ky4Var.j = false;
            ky4Var.i = false;
            if (ky4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, ky4Var.m.getDownTime() + i);
            return z | ly4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            ky4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (ky4Var.o) {
                onFling = ky4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (ky4Var.j) {
                    d1Var.removeMessages(3);
                    ky4Var.j = false;
                } else if (ky4Var.k) {
                    boolean onSingleTapUp = ly4Var2.onSingleTapUp(motionEvent);
                    if (ky4Var.i && (ly4Var = ky4Var.g) != null) {
                        ly4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = ky4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, ky4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > ky4Var.c || Math.abs(xVelocity) > ky4Var.c) {
                        onFling = ly4Var2.onFling(ky4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = ky4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            ky4Var.n = obtain;
            VelocityTracker velocityTracker3 = ky4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                ky4Var.v = null;
            }
            ky4Var.o = false;
            ky4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                ky4Var.v.recycle();
                ky4Var.v = null;
                ky4Var.o = false;
                ky4Var.h = false;
                ky4Var.k = false;
                ky4Var.l = false;
                ky4Var.i = false;
                if (ky4Var.j) {
                    ky4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                ky4Var.p = f4;
                ky4Var.r = f4;
                ky4Var.q = f5;
                ky4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                ky4Var.o = false;
                ky4Var.k = false;
                ky4Var.l = false;
                ky4Var.i = false;
                if (ky4Var.j) {
                    ky4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                ky4Var.p = f4;
                ky4Var.r = f4;
                ky4Var.q = f5;
                ky4Var.s = f5;
                ky4Var.v.computeCurrentVelocity(1000, ky4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = ky4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = ky4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((ky4Var.v.getYVelocity(pointerId3) * yVelocity2) + (ky4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            ky4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!ky4Var.j) {
            float f6 = ky4Var.p - f4;
            float f7 = ky4Var.q - f5;
            if (ky4Var.o) {
                return ky4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (ky4Var.k) {
                int i5 = (int) (f4 - ky4Var.r);
                int i6 = (int) (f5 - ky4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > ky4Var.a) {
                    z2 = ly4Var2.onScroll(ky4Var.m, motionEvent, f6, f7);
                    ky4Var.p = f4;
                    ky4Var.q = f5;
                    ky4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > ky4Var.a) {
                    ky4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = ly4Var2.onScroll(ky4Var.m, motionEvent, f6, f7);
                ky4Var.p = f4;
                ky4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // i2a
    public final lm6 E0() {
        return null;
    }

    @Override // ec6
    public final void I(int i, int i2) {
        ((yd9) this.b).p(i, i2);
    }

    @Override // nk8
    public final void J(e97 e97Var) {
        ((ljb) ((wc8) this.b).K1).f(false);
    }

    @Override // z53
    public final void O() {
        re8 re8Var = ((se8) this.b).a;
        if (re8Var != null) {
            ((dh8) re8Var).a.f0.invalidate();
        }
    }

    @Override // lb1
    public final String V() {
        return null;
    }

    @Override // ec6
    public final void X(int i, int i2) {
        ((yd9) this.b).q(i, i2);
    }

    @Override // i2a
    public final void Y1(ArrayList arrayList) {
        a67 a67Var = (a67) this.b;
        String str = a67Var.a0;
        if (str != null) {
            a67Var.U(str, a67Var.d0, a67Var.e0, a67Var.c0, a67Var.b0);
        }
    }

    @Override // z53
    public final void Z(boolean z) {
        ((se8) this.b).c.setAspectLock(z);
    }

    @Override // x21
    public final void c(y21 y21Var, i21 i21Var, ts0 ts0Var, j62 j62Var) {
        ((jk8) this.b).g(true, i21Var, ts0Var, j62Var);
    }

    @Override // i2a
    public final lm6 c1() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tq4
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

    @Override // q19
    public final void d() {
        ((vv7) this.b).a();
    }

    @Override // cp6
    public final Object e(Object obj, Object obj2) {
        return ((fv4) this.b).apply(obj2);
    }

    public final ny6 f() {
        ny6 ny6Var = (ny6) this.b;
        if (ny6Var.a == null) {
            zf6.i("media cannot be null.");
            return null;
        }
        if (!Double.isNaN(ny6Var.d) && ny6Var.d < 0.0d) {
            zf6.i("startTime cannot be negative or NaN.");
            return null;
        }
        if (Double.isNaN(ny6Var.e)) {
            zf6.i("playbackDuration cannot be NaN.");
            return null;
        }
        if (!Double.isNaN(ny6Var.f) && ny6Var.f >= 0.0d) {
            return ny6Var;
        }
        zf6.i("preloadTime cannot be negative or Nan.");
        return null;
    }

    @Override // bfa
    public final void g(cfa cfaVar) {
        zk5 zk5Var = (zk5) this.b;
        zk5Var.H.g(zk5Var);
    }

    @Override // m5a
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 2:
                mo4 mo4Var = (mo4) this.b;
                float f = mo4Var.b;
                return String.valueOf(Math.round((mo4Var.a.getProgress() * (mo4Var.c - f)) + f));
            default:
                StringBuilder sb = new StringBuilder();
                m83 m83Var = (m83) this.b;
                sb.append((Object) m83Var.a.getText());
                sb.append(" ");
                sb.append((Object) m83Var.b.getText());
                return sb.toString();
        }
    }

    @Override // iy4
    public final void h() {
        qr1 qr1Var = (qr1) this.b;
        View view = qr1Var.a;
        if (view != null) {
            view.setPressed(false);
            qr1Var.a.setSelected(false);
        }
        View view2 = qr1Var.n;
        if (view2 == null || qr1Var.d) {
            return;
        }
        view2.callOnClick();
        qr1Var.d = true;
    }

    public final String i(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            b16 b16Var = (b16) this.b;
            h16 h16Var = new h16(stringWriter, b16Var.a, b16Var.b, b16Var.c, b16Var.d);
            h16Var.h(obj);
            h16Var.j();
            h16Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // m5a
    public final int i0() {
        byte b = this.a;
        return 0;
    }

    @Override // gmc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // rf8
    public final void j() {
        ag8 ag8Var = (ag8) this.b;
        ag8Var.a.c0();
        ag8Var.b.c0();
    }

    @Override // s9
    public final void k(Object obj) {
        r9 r9Var = (r9) obj;
        lt4 lt4Var = (lt4) this.b;
        ht4 ht4Var = (ht4) lt4Var.F.pollFirst();
        if (ht4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = ht4Var.a;
        int i = ht4Var.b;
        is4 q = lt4Var.c.q(str);
        if (q != null) {
            q.x(i, r9Var.a, r9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // bmb
    public final /* synthetic */ rlb l(int i, int i2, byte[] bArr) {
        return io9.c(this, bArr, i2);
    }

    @Override // bmb
    public final void m(byte[] bArr, int i, int i2, amb ambVar, kv2 kv2Var) {
        l63 a;
        l48 l48Var = (l48) this.b;
        l48Var.L(i2 + i, bArr);
        l48Var.N(i);
        ArrayList arrayList = new ArrayList();
        while (l48Var.a() > 0) {
            q4f.e("Incomplete Mp4Webvtt Top Level box header found.", l48Var.a() >= 8);
            int m = l48Var.m() - 8;
            if (l48Var.m() == 1987343459) {
                CharSequence charSequence = null;
                k63 k63Var = null;
                while (m > 0) {
                    q4f.e("Incomplete vtt cue box header found.", m >= 8);
                    int m2 = l48Var.m();
                    int m3 = l48Var.m();
                    int i3 = m2 - 8;
                    byte[] bArr2 = l48Var.a;
                    int i4 = l48Var.b;
                    String str = wjc.a;
                    String str2 = new String(bArr2, i4, i3, StandardCharsets.UTF_8);
                    l48Var.O(i3);
                    m = (m - 8) - i3;
                    if (m3 == 1937011815) {
                        w7d w7dVar = new w7d();
                        x7d.e(str2, w7dVar);
                        k63Var = w7dVar.a();
                    } else if (m3 == 1885436268) {
                        charSequence = x7d.f(null, str2.trim(), Collections.EMPTY_LIST);
                    }
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (k63Var != null) {
                    k63Var.a = charSequence;
                    k63Var.b = null;
                    a = k63Var.a();
                } else {
                    Pattern pattern = x7d.a;
                    w7d w7dVar2 = new w7d();
                    w7dVar2.c = charSequence;
                    a = w7dVar2.a().a();
                }
                arrayList.add(a);
            } else {
                l48Var.O(m);
            }
        }
        kv2Var.accept(new o63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0069  */
    @Override // m5a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(boolean z, float f) {
        int i;
        float B;
        int i2;
        int i3;
        switch (this.a) {
            case 2:
                mo4 mo4Var = (mo4) this.b;
                float f2 = mo4Var.b;
                float A = tg4.A(mo4Var.c, f2, f, f2);
                mo4Var.d = A;
                if (z) {
                    fo foVar = mo4Var.e;
                    foVar.getClass();
                    foVar.c(null, A);
                }
                mo4Var.invalidate();
                break;
            default:
                m83 m83Var = (m83) this.b;
                if (f > 0.25f) {
                    float f3 = f - 0.25f;
                    if (f3 >= 0.25f) {
                        float f4 = f3 - 0.25f;
                        if (f4 > 0.25f) {
                            i = (int) ((((f4 - 0.25f) / 0.25f) * 1.9922944E9f) + 1.048576E8f);
                            long j = i;
                            m83Var.b.setText(ag6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, pl.j0(j, false, false)));
                            m83Var.d = j;
                            hsb[] hsbVarArr = m83Var.h;
                            AnimatorSet[] animatorSetArr = m83Var.n;
                            i2 = m83Var.e;
                            i3 = m83Var.r.videosRow;
                            if (i2 != i3) {
                                m83Var.f.setText(ag6.a0("AutoDownloadPreloadVideoInfo", null, 2131753795, pl.j0(j, false, false)));
                                boolean z2 = i > 2097152;
                                if (z2 != hsbVarArr[0].isEnabled()) {
                                    ArrayList arrayList = new ArrayList();
                                    hsbVarArr[0].e(arrayList, z2);
                                    AnimatorSet animatorSet = animatorSetArr[0];
                                    if (animatorSet != null) {
                                        animatorSet.cancel();
                                        animatorSetArr[0] = null;
                                    }
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    animatorSetArr[0] = animatorSet2;
                                    animatorSet2.playTogether(arrayList);
                                    animatorSetArr[0].addListener(new ei2(m83Var, (byte) 6));
                                    animatorSetArr[0].setDuration(150L);
                                    animatorSetArr[0].start();
                                    break;
                                }
                            }
                        } else {
                            B = a10.B(f4, 0.25f, 9.437184E7f, 1.048576E7f);
                        }
                    } else {
                        B = a10.B(f3, 0.25f, 9437184.0f, 1048576.0f);
                    }
                } else {
                    B = a10.B(f, 0.25f, 536576.0f, 512000.0f);
                }
                i = (int) B;
                long j2 = i;
                m83Var.b.setText(ag6.a0("AutodownloadSizeLimitUpTo", null, 2131753757, pl.j0(j2, false, false)));
                m83Var.d = j2;
                hsb[] hsbVarArr2 = m83Var.h;
                AnimatorSet[] animatorSetArr2 = m83Var.n;
                i2 = m83Var.e;
                i3 = m83Var.r.videosRow;
                if (i2 != i3) {
                }
                break;
        }
    }

    @Override // i2a
    public final void o(int i) {
        ((a67) this.b).f();
    }

    @Override // iy4
    public final boolean onDown(MotionEvent motionEvent) {
        qr1 qr1Var = (qr1) this.b;
        View view = qr1Var.a;
        if (view != null) {
            view.setPressed(true);
            qr1Var.a.setSelected(true);
            qr1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override // iy4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // iy4
    public final void onLongPress(MotionEvent motionEvent) {
        qr1 qr1Var = (qr1) this.b;
        bw1 bw1Var = qr1Var.x;
        if (qr1Var.a != null) {
            bw1Var.i9 = de0.b(bw1Var, qr1Var.w, bw1Var.l6, bw1Var.c(), bw1Var.Da);
            n8 n8Var = bw1Var.i9;
            if (n8Var != null) {
                qr1Var.b = n8Var;
                n8Var.setOnDismissListener(new y6(qr1Var, (byte) 3));
                bw1Var.A0.G0();
                bw1Var.C0.R = false;
                ImageView imageView = qr1Var.w;
                bw1Var.Ob(imageView);
                bw1Var.y6(false, imageView != bw1Var.y1, 0.3f);
                bw1Var.G7(false);
                mt1 mt1Var = bw1Var.O3;
                if (mt1Var != null) {
                    mt1Var.d(1, true);
                }
                UndoView undoView = bw1Var.N3;
                if (undoView != null) {
                    undoView.d(1, true);
                }
                ns1 ns1Var = bw1Var.a0;
                if (ns1Var == null || ns1Var.getEditField() == null) {
                    return;
                }
                bw1Var.a0.getEditField().setAllowDrawCursor(false);
            }
        }
    }

    @Override // iy4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // iy4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        qr1 qr1Var = (qr1) this.b;
        if (qr1Var.e || (view = qr1Var.a) == null) {
            return false;
        }
        view.callOnClick();
        qr1Var.e = true;
        return true;
    }

    @Override // bmb
    public final int p() {
        return 2;
    }

    @Override // nk8
    public final void q(e97 e97Var) {
        ((ljb) ((wc8) this.b).K1).f(true);
    }

    @Override // z53
    public final void q0(boolean z) {
        re8 re8Var = ((se8) this.b).a;
        if (re8Var != null) {
            ((dh8) re8Var).b(z);
        }
    }

    public final ClipDescription r() {
        return ((ku5) this.b).getDescription();
    }

    @Override // ec6
    public final void s(int i, int i2) {
        ((yd9) this.b).j(i, i2);
    }

    @Override // rf8
    public final void t(String str) {
        ((ag8) this.b).m0(str);
    }

    @Override // lb1
    public final void v(String str) {
        String c = l11.c(str);
        if (TextUtils.isEmpty(c)) {
            pl.e3(new cl6((byte) 6));
        } else {
            kh7.s1(((eq7) this.b).a).a2().a(c, null, new zm0((byte) 19));
        }
    }

    @Override // z53
    public final void v0() {
        re8 re8Var = ((se8) this.b).a;
        if (re8Var != null) {
            PhotoViewer photoViewer = ((dh8) re8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override // nk8
    public final TextureView w() {
        return null;
    }

    @Override // ec6
    public final void w0(int i, int i2) {
        ((yd9) this.b).n(i, i2, null);
    }

    @Override // m5a
    public final void x() {
        byte b = this.a;
    }

    @Override // tq4
    public final Cursor y(Uri uri, String[] strArr, String[] strArr2) {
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

    public final void z() {
        zk5 zk5Var = (zk5) this.b;
        int i = zk5Var.I - 1;
        zk5Var.I = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (yl5 yl5Var : zk5Var.K) {
            yl5Var.g();
            i2 += yl5Var.Z.a;
        }
        f9c[] f9cVarArr = new f9c[i2];
        int i3 = 0;
        for (yl5 yl5Var2 : zk5Var.K) {
            yl5Var2.g();
            int i4 = yl5Var2.Z.a;
            int i5 = 0;
            while (i5 < i4) {
                yl5Var2.g();
                f9cVarArr[i3] = yl5Var2.Z.a(i5);
                i5++;
                i3++;
            }
        }
        zk5Var.J = new g9c(f9cVarArr);
        zk5Var.H.a(zk5Var);
    }

    private final void A() {
    }

    private final void B() {
    }

    @Override // q19
    public final void b(dw7 dw7Var) {
    }

    @Override // lb1
    public final void m0(sm7 sm7Var) {
    }

    @Override // lb1
    public final void onDismiss() {
    }

    @Override // bmb
    public final void reset() {
    }

    public yi4(MediaInfo mediaInfo) {
        this.a = (byte) 19;
        ny6 ny6Var = new ny6(mediaInfo, 0, true, Double.NaN, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo != null) {
            this.b = ny6Var;
        } else {
            zf6.i("media cannot be null.");
            throw null;
        }
    }

    public yi4(JSONObject jSONObject) {
        this.a = (byte) 19;
        this.b = new ny6(jSONObject);
    }

    public yi4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.b = new l48();
                break;
        }
    }

    public yi4(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.a = (byte) 10;
        if (Build.VERSION.SDK_INT >= 25) {
            this.b = new ju5(uri, clipDescription, uri2);
        } else {
            this.b = new oo3((Object) uri, (Object) clipDescription, (Object) uri2, (byte) 12);
        }
    }

    public yi4(Context context, Uri uri) {
        this.a = (byte) 3;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public yi4(Context context, ly4 ly4Var) {
        this.a = (byte) 5;
        this.b = new ky4(context, ly4Var);
    }

    public /* synthetic */ yi4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
