// default package

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xl4 implements iz7, r7a, or4, u9, btc, aq5, hq5, i80, pb4, y59, t58, d50, sd1, yb1, ina, q7, yh8, bqc, q6d, rpc {
    public final /* synthetic */ byte a;
    public Object b;

    public xl4(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            case 28:
                this.b = new Paint();
                break;
            default:
                this.b = yu5.p();
                break;
        }
    }

    @Override // iz7
    public final void A2(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        am4 am4Var = (am4) this.b;
        Handler handler = am4Var.B0;
        dx3 dx3Var = am4Var.C0;
        handler.removeCallbacks(dx3Var);
        TextView textView = am4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(dx3Var, 2000L);
    }

    @Override // q7
    public final void B() {
        zh8 zh8Var = (zh8) this.b;
        zh8Var.R.setText(hi6.M0(zh8Var.Z ? 2131744980 : 2131744979, null));
        zh8Var.R.setIcon(zh8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // d50
    public final void C(zl5 zl5Var) {
        vj2 vj2Var = ((ct6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, zl5Var, (byte) 0));
        }
    }

    @Override // sd1
    public final long D() {
        jlb jlbVar = ((ykb) this.b).H1;
        if (jlbVar != null) {
            return jlbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // pb4
    public final void E(float f, int i) {
        ((rd6) this.b).h(f);
    }

    @Override // d50
    public final void F1() {
        ((ct6) this.b).l1 = true;
    }

    public final byte G() {
        int read = ((u61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // q6d
    public final void H(Canvas canvas, e6d e6dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(e6dVar.j);
        paint.setAlpha(e6dVar.a);
        canvas.drawRect(e6dVar.b, paint);
    }

    @Override // sd1
    public final FrameLayout J() {
        return (ykb) this.b;
    }

    @Override // sd1
    public final long K() {
        dib dibVar = ((ykb) this.b).M1;
        if (dibVar == null) {
            return 0L;
        }
        return (long) (dibVar.a0 * dibVar.h0);
    }

    @Override // t58
    public final void K1(float f) {
        xk8 xk8Var = (xk8) this.b;
        qf8.e(xk8Var.a).k("-1", f);
        xk8Var.e.setBrushSize(f);
    }

    @Override // d50
    public final void L() {
        ((ct6) this.b).n1 = true;
    }

    public final int M() {
        return ((G() & 255) << 24) | ((G() & 255) << 16) | ((G() & 255) << 8) | (G() & 255);
    }

    public final int N() {
        return ((G() & Byte.MAX_VALUE) << 21) | ((G() & Byte.MAX_VALUE) << 14) | ((G() & Byte.MAX_VALUE) << 7) | (G() & Byte.MAX_VALUE);
    }

    @Override // d50
    public final void O() {
        u94 u94Var = ((ct6) this.b).Y;
        if (u94Var != null) {
            u94Var.a.j0 = true;
        }
    }

    public final void P(long j) {
        long j2 = 0;
        while (j2 < j) {
            long skip = ((u61) this.b).skip(j - j2);
            if (skip <= 0) {
                throw new EOFException();
            }
            j2 += skip;
        }
    }

    @Override // yb1
    public final void P1(ro7 ro7Var) {
        r98 r98Var = (r98) this.b;
        if (!TextUtils.isEmpty(ro7Var.b)) {
            r98Var.Z[0].setText(ro7Var.b);
        }
        if (!TextUtils.isEmpty(ro7Var.d)) {
            r98Var.Z[1].setText(ro7Var.d);
        }
        if (!TextUtils.isEmpty(ro7Var.c)) {
            r98Var.Z[2].setText(ro7Var.c);
        }
        int i = ro7Var.n;
        if (i != 0) {
            if (i == 1) {
                r98Var.x = "male";
                r98Var.Z[4].setText(hi6.M0(2131747150, null));
            } else if (i == 2) {
                r98Var.x = "female";
                r98Var.Z[4].setText(hi6.M0(2131747211, null));
            }
        }
        if (!TextUtils.isEmpty(ro7Var.m)) {
            String str = ro7Var.m;
            r98Var.s = str;
            String str2 = (String) r98Var.Z0.get(str);
            if (str2 != null) {
                r98Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(ro7Var.l)) {
            String str3 = ro7Var.l;
            r98Var.w = str3;
            String str4 = (String) r98Var.Z0.get(str3);
            if (str4 != null) {
                r98Var.Z[6].setText(str4);
            }
        }
        int i2 = ro7Var.k;
        if (i2 <= 0 || ro7Var.j <= 0 || ro7Var.i <= 0) {
            return;
        }
        r98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(ro7Var.j), Integer.valueOf(ro7Var.i)));
    }

    @Override // sd1
    public final long T() {
        dib dibVar = ((ykb) this.b).M1;
        if (dibVar == null) {
            return 0L;
        }
        return (long) (dibVar.Z * dibVar.h0);
    }

    @Override // sd1
    public final void W(yd1 yd1Var) {
        ((ykb) this.b).U(yd1Var);
    }

    @Override // btc
    public final boolean b() {
        return true;
    }

    @Override // btc
    public final void c(int i, boolean z) {
        p35 p35Var = (p35) this.b;
        if (p35Var.h2 == i) {
            return;
        }
        p35Var.k2 = true;
        p35Var.h2 = i;
        p35Var.Z1.g();
        p35Var.P1.O(true);
    }

    @Override // yb1
    public final String c1() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // or4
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

    @Override // yh8
    public final void d() {
        hi8 hi8Var = (hi8) this.b;
        hi8Var.a.d0();
        hi8Var.b.d0();
    }

    @Override // sd1
    public final void d0(long j) {
        q94 q94Var;
        jlb jlbVar = ((ykb) this.b).H1;
        if (jlbVar != null) {
            tpc tpcVar = jlbVar.e;
            if (tpcVar == null || ((q94Var = tpcVar.d) != null && q94Var.c0())) {
                jlbVar.m(j);
            }
        }
    }

    @Override // i80
    public final void dismiss() {
        ((gj5) this.b).closeOpenMenuOverlay(true);
    }

    @Override // d50
    public final void e(int i) {
        zo6 zo6Var;
        ct6 ct6Var = (ct6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (zo6Var = ct6Var.d1) != null) {
            zo6Var.d(i);
        }
        vj2 vj2Var = ct6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be((Object) vj2Var, i, (byte) 5));
        }
    }

    @Override // bqc
    public final void f(float f) {
        fl8 fl8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((fl8Var = photoViewer.g0) != null && fl8Var.y)) {
            if (!photoViewer.I8 && photoViewer.Y7.getVisibility() == 0) {
                f = ((photoViewer.Z7.getRightProgress() - photoViewer.Z7.getLeftProgress()) * f) + photoViewer.Z7.getLeftProgress();
            }
            if (photoViewer.z0() == -9223372036854775807L) {
                photoViewer.a3 = f;
            } else {
                photoViewer.C1((int) (f * r0));
            }
            photoViewer.l2(false);
            photoViewer.u3 = false;
        }
    }

    @Override // u9
    public final void g(Object obj) {
        t9 t9Var = (t9) obj;
        hu4 hu4Var = (hu4) this.b;
        du4 du4Var = (du4) hu4Var.F.pollFirst();
        if (du4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = du4Var.a;
        int i = du4Var.b;
        dt4 x = hu4Var.c.x(str);
        if (x != null) {
            x.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // sd1
    public final void g0(g74 g74Var) {
        ((ykb) this.b).v0(g74Var);
    }

    @Override // t58
    public final float get() {
        xk8 xk8Var = (xk8) this.b;
        e21 currentBrush = xk8Var.e.getCurrentBrush();
        int i = xk8Var.a;
        return currentBrush == null ? qf8.e(i).i : qf8.e(i).f("-1", currentBrush.c());
    }

    @Override // r7a
    public final CharSequence getContentDescription() {
        hp4 hp4Var = (hp4) this.b;
        float f = hp4Var.b;
        return String.valueOf(Math.round((hp4Var.a.getProgress() * (hp4Var.c - f)) + f));
    }

    @Override // bqc
    public final void h(float f) {
        qk8 qk8Var;
        qk8 qk8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        fl8 fl8Var = photoViewer.g0;
        if (fl8Var != null && fl8Var.y && (qk8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - cqc.S;
            qk8Var2.O = fl8Var;
            if (qk8Var2.a0 != 0) {
                qk8Var2.a0 = 0L;
                qk8Var2.g0 = null;
                qk8Var2.f0 = null;
                qk8Var2.e0 = null;
                qk8Var2.b(-1);
            }
            if (i != 0) {
                qk8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (qk8Var2.n != i2) {
                    qk8Var2.n = i2;
                }
            }
            qk8Var2.E = bm.h0((int) (((long) (fl8Var.getVideoDuration() * f)) / 1000), false, false);
            qk8Var2.F = (int) Math.ceil(qk8Var2.G.measureText(r0));
            qk8Var2.invalidate();
            if (qk8Var2.f != null) {
                Utilities.e.a(qk8Var2.f);
            }
            double videoDuration = (f * fl8Var.getVideoDuration()) / 1000.0d;
            qk8Var2.P = videoDuration;
            String b = fl8Var.b((int) videoDuration);
            if (b != null) {
                qk8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (qk8Var = photoViewer.s3) != null) {
            qk8Var.e(photoViewer.S4, f, photoViewer.q3.h - cqc.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override // yb1
    public final boolean h0(String str, rb1 rb1Var) {
        return false;
    }

    @Override // d50
    public final void h1() {
        ((ct6) this.b).u();
    }

    @Override // d50
    public final void j(boolean z) {
        vj2 vj2Var = ((ct6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new clc((byte) 3, vj2Var, z));
        }
    }

    @Override // r7a
    public final void k(boolean z, float f) {
        hp4 hp4Var = (hp4) this.b;
        float f2 = hp4Var.b;
        float z2 = io4.z(hp4Var.c, f2, f, f2);
        hp4Var.d = z2;
        if (z) {
            so soVar = hp4Var.e;
            soVar.getClass();
            soVar.c(null, z2);
        }
        hp4Var.invalidate();
    }

    @Override // sd1
    public final void l(boolean z) {
        jlb jlbVar = ((ykb) this.b).H1;
        if (jlbVar != null) {
            jlbVar.x(-8713, z);
        }
    }

    @Override // yh8
    public final void n(String str) {
        ((hi8) this.b).n0(str);
    }

    @Override // d50
    public final void n2() {
        u94 u94Var = ((ct6) this.b).Y;
        if (u94Var != null) {
            u94Var.a();
        }
    }

    @Override // sd1
    public final FrameLayout o() {
        return ((ykb) this.b).n1;
    }

    @Override // rpc
    public final void onStateChanged(boolean z, int i) {
        jv8 jv8Var = (jv8) this.b;
        hv8 hv8Var = jv8Var.M;
        bm.r(hv8Var);
        tpc tpcVar = jv8Var.E;
        if (tpcVar == null || !tpcVar.c0()) {
            return;
        }
        bm.f3(hv8Var);
    }

    @Override // rpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // rpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((jv8) this.b).h();
    }

    @Override // d50
    public final void p(long j) {
        ct6 ct6Var = (ct6) this.b;
        ct6Var.o1 = true;
        vj2 vj2Var = ct6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu((Object) vj2Var, j, (byte) 2));
        }
    }

    @Override // r7a
    public final int p0() {
        return 0;
    }

    @Override // sd1
    public final yxb q() {
        return ((ykb) this.b).h1;
    }

    @Override // ina
    public final boolean q0() {
        ((ef8) this.b).C0();
        return true;
    }

    @Override // sd1
    public final yd1 r() {
        ykb ykbVar = (ykb) this.b;
        ykbVar.Q1 = true;
        return ykbVar.Y();
    }

    @Override // btc
    public final boolean s(int i) {
        return false;
    }

    @Override // or4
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
            case 10:
                anb anbVar = anb.e;
                StringBuffer stringBuffer = new StringBuffer("execution(");
                stringBuffer.append(((la) this.b).m());
                stringBuffer.append(")");
                return stringBuffer.toString();
            case 18:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        ((rd6) this.b).h(f);
    }

    @Override // i80
    public final void v(int i, int i2) {
        gj5 gj5Var = (gj5) this.b;
        gj5Var.V = i;
        bm.Y3(gj5Var.b);
    }

    @Override // d50
    public final void v0(zl5 zl5Var) {
        vj2 vj2Var = ((ct6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, zl5Var, (byte) 1));
        }
    }

    @Override // sd1
    public final yd1 x() {
        m58 m58Var = ((ykb) this.b).s0;
        for (int i = 0; i < m58Var.getChildCount(); i++) {
            if (m58Var.getChildAt(i) instanceof yd1) {
                return (yd1) m58Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // d50
    public final void x1(Exception exc) {
        jqd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((ct6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override // d50
    public final void x2(long j, int i, long j2) {
        vj2 vj2Var = ((ct6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new u40((Object) vj2Var, i, j, j2, (byte) 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        jz4 jz4Var;
        boolean z2;
        iz4 iz4Var = (iz4) this.b;
        int i = iz4.w;
        jz4 jz4Var2 = iz4Var.f;
        d1 d1Var = iz4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = iz4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            iz4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & rv7.d4;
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
            if (iz4Var.g != null && jz4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = iz4Var.m;
                if (motionEvent4 != null && (motionEvent3 = iz4Var.n) != null && hasMessages && iz4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < iz4Var.b) {
                        iz4Var.o = true;
                        z = iz4Var.g.onDoubleTap(iz4Var.m) | iz4Var.g.onDoubleTapEvent(motionEvent);
                        iz4Var.p = f4;
                        iz4Var.r = f4;
                        iz4Var.q = f5;
                        iz4Var.s = f5;
                        motionEvent2 = iz4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        iz4Var.m = MotionEvent.obtain(motionEvent);
                        iz4Var.k = true;
                        iz4Var.l = true;
                        iz4Var.h = true;
                        iz4Var.j = false;
                        iz4Var.i = false;
                        if (iz4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, iz4Var.m.getDownTime() + i + iz4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, iz4Var.m.getDownTime() + i);
                        return z | jz4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            iz4Var.p = f4;
            iz4Var.r = f4;
            iz4Var.q = f5;
            iz4Var.s = f5;
            motionEvent2 = iz4Var.m;
            if (motionEvent2 != null) {
            }
            iz4Var.m = MotionEvent.obtain(motionEvent);
            iz4Var.k = true;
            iz4Var.l = true;
            iz4Var.h = true;
            iz4Var.j = false;
            iz4Var.i = false;
            if (iz4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, iz4Var.m.getDownTime() + i);
            return z | jz4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            iz4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (iz4Var.o) {
                onFling = iz4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (iz4Var.j) {
                    d1Var.removeMessages(3);
                    iz4Var.j = false;
                } else if (iz4Var.k) {
                    boolean onSingleTapUp = jz4Var2.onSingleTapUp(motionEvent);
                    if (iz4Var.i && (jz4Var = iz4Var.g) != null) {
                        jz4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = iz4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, iz4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > iz4Var.c || Math.abs(xVelocity) > iz4Var.c) {
                        onFling = jz4Var2.onFling(iz4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = iz4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            iz4Var.n = obtain;
            VelocityTracker velocityTracker3 = iz4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                iz4Var.v = null;
            }
            iz4Var.o = false;
            iz4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                iz4Var.v.recycle();
                iz4Var.v = null;
                iz4Var.o = false;
                iz4Var.h = false;
                iz4Var.k = false;
                iz4Var.l = false;
                iz4Var.i = false;
                if (iz4Var.j) {
                    iz4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                iz4Var.p = f4;
                iz4Var.r = f4;
                iz4Var.q = f5;
                iz4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                iz4Var.o = false;
                iz4Var.k = false;
                iz4Var.l = false;
                iz4Var.i = false;
                if (iz4Var.j) {
                    iz4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                iz4Var.p = f4;
                iz4Var.r = f4;
                iz4Var.q = f5;
                iz4Var.s = f5;
                iz4Var.v.computeCurrentVelocity(1000, iz4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = iz4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = iz4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((iz4Var.v.getYVelocity(pointerId3) * yVelocity2) + (iz4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            iz4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!iz4Var.j) {
            float f6 = iz4Var.p - f4;
            float f7 = iz4Var.q - f5;
            if (iz4Var.o) {
                return iz4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (iz4Var.k) {
                int i5 = (int) (f4 - iz4Var.r);
                int i6 = (int) (f5 - iz4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > iz4Var.a) {
                    z2 = jz4Var2.onScroll(iz4Var.m, motionEvent, f6, f7);
                    iz4Var.p = f4;
                    iz4Var.q = f5;
                    iz4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > iz4Var.a) {
                    iz4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = jz4Var2.onScroll(iz4Var.m, motionEvent, f6, f7);
                iz4Var.p = f4;
                iz4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // rpc
    public final void onRenderedFirstFrame() {
    }

    @Override // r7a
    public final void A() {
    }

    @Override // btc
    public final void F() {
    }

    @Override // yb1
    public final void I(String str) {
    }

    @Override // ina
    public final void S() {
    }

    @Override // btc
    public final void a(float f) {
    }

    @Override // btc
    public final void i() {
    }

    @Override // q7
    public final void m() {
    }

    @Override // yb1
    public final void onDismiss() {
    }

    @Override // rpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // rpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // rpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // i80
    public final void w() {
    }

    @Override // btc
    public final void z(ArrayList arrayList) {
    }

    @Override // z59
    public final Object get() {
        return new sh6((Context) ((xw5) this.b).a);
    }

    public /* synthetic */ xl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ xl4(byte b, boolean z) {
        this.a = b;
    }

    public xl4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public xl4(Context context, jz4 jz4Var) {
        this.a = (byte) 4;
        this.b = new iz4(context, jz4Var);
    }

    @Override // rpc
    public final void onError(tpc tpcVar, Exception exc) {
    }

    @Override // rpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
