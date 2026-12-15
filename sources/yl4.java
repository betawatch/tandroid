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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class yl4 implements jz7, s7a, pr4, u9, dtc, bq5, iq5, i80, qb4, z59, u58, d50, sd1, yb1, jna, q7, zh8, dqc, s6d, tpc {
    public final /* synthetic */ byte a;
    public Object b;

    public yl4(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            case 28:
                this.b = new Paint();
                break;
            default:
                this.b = zu5.p();
                break;
        }
    }

    @Override // jz7
    public final void A2(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        bm4 bm4Var = (bm4) this.b;
        Handler handler = bm4Var.B0;
        ex3 ex3Var = bm4Var.C0;
        handler.removeCallbacks(ex3Var);
        TextView textView = bm4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(ex3Var, 2000L);
    }

    @Override // q7
    public final void B() {
        ai8 ai8Var = (ai8) this.b;
        ai8Var.R.setText(ii6.M0(ai8Var.Z ? 2131744980 : 2131744979, null));
        ai8Var.R.setIcon(ai8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // d50
    public final void C(am5 am5Var) {
        vj2 vj2Var = ((dt6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, am5Var, (byte) 0));
        }
    }

    @Override // sd1
    public final long D() {
        mlb mlbVar = ((blb) this.b).H1;
        if (mlbVar != null) {
            return mlbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // qb4
    public final void E(float f, int i) {
        ((sd6) this.b).h(f);
    }

    @Override // d50
    public final void F1() {
        ((dt6) this.b).l1 = true;
    }

    public final byte G() {
        int read = ((u61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // s6d
    public final void H(Canvas canvas, g6d g6dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(g6dVar.j);
        paint.setAlpha(g6dVar.a);
        canvas.drawRect(g6dVar.b, paint);
    }

    @Override // sd1
    public final FrameLayout J() {
        return (blb) this.b;
    }

    @Override // sd1
    public final long K() {
        gib gibVar = ((blb) this.b).M1;
        if (gibVar == null) {
            return 0L;
        }
        return (long) (gibVar.a0 * gibVar.h0);
    }

    @Override // u58
    public final void K1(float f) {
        yk8 yk8Var = (yk8) this.b;
        rf8.e(yk8Var.a).k("-1", f);
        yk8Var.e.setBrushSize(f);
    }

    @Override // d50
    public final void L() {
        ((dt6) this.b).n1 = true;
    }

    public final int M() {
        return ((G() & 255) << 24) | ((G() & 255) << 16) | ((G() & 255) << 8) | (G() & 255);
    }

    public final int N() {
        return ((G() & Byte.MAX_VALUE) << 21) | ((G() & Byte.MAX_VALUE) << 14) | ((G() & Byte.MAX_VALUE) << 7) | (G() & Byte.MAX_VALUE);
    }

    @Override // d50
    public final void O() {
        v94 v94Var = ((dt6) this.b).Y;
        if (v94Var != null) {
            v94Var.a.j0 = true;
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
    public final void P1(so7 so7Var) {
        s98 s98Var = (s98) this.b;
        if (!TextUtils.isEmpty(so7Var.b)) {
            s98Var.Z[0].setText(so7Var.b);
        }
        if (!TextUtils.isEmpty(so7Var.d)) {
            s98Var.Z[1].setText(so7Var.d);
        }
        if (!TextUtils.isEmpty(so7Var.c)) {
            s98Var.Z[2].setText(so7Var.c);
        }
        int i = so7Var.n;
        if (i != 0) {
            if (i == 1) {
                s98Var.x = "male";
                s98Var.Z[4].setText(ii6.M0(2131747150, null));
            } else if (i == 2) {
                s98Var.x = "female";
                s98Var.Z[4].setText(ii6.M0(2131747211, null));
            }
        }
        if (!TextUtils.isEmpty(so7Var.m)) {
            String str = so7Var.m;
            s98Var.s = str;
            String str2 = (String) s98Var.Z0.get(str);
            if (str2 != null) {
                s98Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(so7Var.l)) {
            String str3 = so7Var.l;
            s98Var.w = str3;
            String str4 = (String) s98Var.Z0.get(str3);
            if (str4 != null) {
                s98Var.Z[6].setText(str4);
            }
        }
        int i2 = so7Var.k;
        if (i2 <= 0 || so7Var.j <= 0 || so7Var.i <= 0) {
            return;
        }
        s98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(so7Var.j), Integer.valueOf(so7Var.i)));
    }

    @Override // sd1
    public final long T() {
        gib gibVar = ((blb) this.b).M1;
        if (gibVar == null) {
            return 0L;
        }
        return (long) (gibVar.Z * gibVar.h0);
    }

    @Override // sd1
    public final void W(yd1 yd1Var) {
        ((blb) this.b).U(yd1Var);
    }

    @Override // dtc
    public final boolean b() {
        return true;
    }

    @Override // dtc
    public final void c(int i, boolean z) {
        q35 q35Var = (q35) this.b;
        if (q35Var.h2 == i) {
            return;
        }
        q35Var.k2 = true;
        q35Var.h2 = i;
        q35Var.Z1.g();
        q35Var.P1.O(true);
    }

    @Override // yb1
    public final String c1() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pr4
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

    @Override // zh8
    public final void d() {
        ii8 ii8Var = (ii8) this.b;
        ii8Var.a.d0();
        ii8Var.b.d0();
    }

    @Override // sd1
    public final void d0(long j) {
        r94 r94Var;
        mlb mlbVar = ((blb) this.b).H1;
        if (mlbVar != null) {
            vpc vpcVar = mlbVar.e;
            if (vpcVar == null || ((r94Var = vpcVar.d) != null && r94Var.c0())) {
                mlbVar.m(j);
            }
        }
    }

    @Override // i80
    public final void dismiss() {
        ((hj5) this.b).closeOpenMenuOverlay(true);
    }

    @Override // d50
    public final void e(int i) {
        ap6 ap6Var;
        dt6 dt6Var = (dt6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (ap6Var = dt6Var.d1) != null) {
            ap6Var.d(i);
        }
        vj2 vj2Var = dt6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be((Object) vj2Var, i, (byte) 5));
        }
    }

    @Override // dqc
    public final void f(float f) {
        gl8 gl8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((gl8Var = photoViewer.g0) != null && gl8Var.y)) {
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
        iu4 iu4Var = (iu4) this.b;
        eu4 eu4Var = (eu4) iu4Var.F.pollFirst();
        if (eu4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = eu4Var.a;
        int i = eu4Var.b;
        et4 x = iu4Var.c.x(str);
        if (x != null) {
            x.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // sd1
    public final void g0(h74 h74Var) {
        ((blb) this.b).v0(h74Var);
    }

    @Override // u58
    public final float get() {
        yk8 yk8Var = (yk8) this.b;
        e21 currentBrush = yk8Var.e.getCurrentBrush();
        int i = yk8Var.a;
        return currentBrush == null ? rf8.e(i).i : rf8.e(i).f("-1", currentBrush.c());
    }

    @Override // s7a
    public final CharSequence getContentDescription() {
        ip4 ip4Var = (ip4) this.b;
        float f = ip4Var.b;
        return String.valueOf(Math.round((ip4Var.a.getProgress() * (ip4Var.c - f)) + f));
    }

    @Override // dqc
    public final void h(float f) {
        rk8 rk8Var;
        rk8 rk8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        gl8 gl8Var = photoViewer.g0;
        if (gl8Var != null && gl8Var.y && (rk8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - eqc.S;
            rk8Var2.O = gl8Var;
            if (rk8Var2.a0 != 0) {
                rk8Var2.a0 = 0L;
                rk8Var2.g0 = null;
                rk8Var2.f0 = null;
                rk8Var2.e0 = null;
                rk8Var2.b(-1);
            }
            if (i != 0) {
                rk8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (rk8Var2.n != i2) {
                    rk8Var2.n = i2;
                }
            }
            rk8Var2.E = bm.h0((int) (((long) (gl8Var.getVideoDuration() * f)) / 1000), false, false);
            rk8Var2.F = (int) Math.ceil(rk8Var2.G.measureText(r0));
            rk8Var2.invalidate();
            if (rk8Var2.f != null) {
                Utilities.e.a(rk8Var2.f);
            }
            double videoDuration = (f * gl8Var.getVideoDuration()) / 1000.0d;
            rk8Var2.P = videoDuration;
            String b = gl8Var.b((int) videoDuration);
            if (b != null) {
                rk8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (rk8Var = photoViewer.s3) != null) {
            rk8Var.e(photoViewer.S4, f, photoViewer.q3.h - eqc.S);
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
        ((dt6) this.b).u();
    }

    @Override // d50
    public final void j(boolean z) {
        vj2 vj2Var = ((dt6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new elc((byte) 3, vj2Var, z));
        }
    }

    @Override // s7a
    public final void k(boolean z, float f) {
        ip4 ip4Var = (ip4) this.b;
        float f2 = ip4Var.b;
        float z2 = jo4.z(ip4Var.c, f2, f, f2);
        ip4Var.d = z2;
        if (z) {
            so soVar = ip4Var.e;
            soVar.getClass();
            soVar.c(null, z2);
        }
        ip4Var.invalidate();
    }

    @Override // sd1
    public final void l(boolean z) {
        mlb mlbVar = ((blb) this.b).H1;
        if (mlbVar != null) {
            mlbVar.x(-8713, z);
        }
    }

    @Override // zh8
    public final void n(String str) {
        ((ii8) this.b).n0(str);
    }

    @Override // d50
    public final void n2() {
        v94 v94Var = ((dt6) this.b).Y;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override // sd1
    public final FrameLayout o() {
        return ((blb) this.b).n1;
    }

    @Override // tpc
    public final void onStateChanged(boolean z, int i) {
        kv8 kv8Var = (kv8) this.b;
        iv8 iv8Var = kv8Var.M;
        bm.r(iv8Var);
        vpc vpcVar = kv8Var.E;
        if (vpcVar == null || !vpcVar.c0()) {
            return;
        }
        bm.f3(iv8Var);
    }

    @Override // tpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // tpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((kv8) this.b).h();
    }

    @Override // d50
    public final void p(long j) {
        dt6 dt6Var = (dt6) this.b;
        dt6Var.o1 = true;
        vj2 vj2Var = dt6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu((Object) vj2Var, j, (byte) 2));
        }
    }

    @Override // s7a
    public final int p0() {
        return 0;
    }

    @Override // sd1
    public final ayb q() {
        return ((blb) this.b).h1;
    }

    @Override // jna
    public final boolean q0() {
        ((ff8) this.b).C0();
        return true;
    }

    @Override // sd1
    public final yd1 r() {
        blb blbVar = (blb) this.b;
        blbVar.Q1 = true;
        return blbVar.Y();
    }

    @Override // dtc
    public final boolean s(int i) {
        return false;
    }

    @Override // pr4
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
                dnb dnbVar = dnb.e;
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

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        ((sd6) this.b).h(f);
    }

    @Override // i80
    public final void v(int i, int i2) {
        hj5 hj5Var = (hj5) this.b;
        hj5Var.V = i;
        bm.Y3(hj5Var.b);
    }

    @Override // d50
    public final void v0(am5 am5Var) {
        vj2 vj2Var = ((dt6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, am5Var, (byte) 1));
        }
    }

    @Override // sd1
    public final yd1 x() {
        n58 n58Var = ((blb) this.b).s0;
        for (int i = 0; i < n58Var.getChildCount(); i++) {
            if (n58Var.getChildAt(i) instanceof yd1) {
                return (yd1) n58Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // d50
    public final void x1(Exception exc) {
        lqd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((dt6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override // d50
    public final void x2(long j, int i, long j2) {
        vj2 vj2Var = ((dt6) this.b).b1;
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
        kz4 kz4Var;
        boolean z2;
        jz4 jz4Var = (jz4) this.b;
        int i = jz4.w;
        kz4 kz4Var2 = jz4Var.f;
        d1 d1Var = jz4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = jz4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            jz4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & sv7.d4;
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
            if (jz4Var.g != null && kz4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = jz4Var.m;
                if (motionEvent4 != null && (motionEvent3 = jz4Var.n) != null && hasMessages && jz4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < jz4Var.b) {
                        jz4Var.o = true;
                        z = jz4Var.g.onDoubleTap(jz4Var.m) | jz4Var.g.onDoubleTapEvent(motionEvent);
                        jz4Var.p = f4;
                        jz4Var.r = f4;
                        jz4Var.q = f5;
                        jz4Var.s = f5;
                        motionEvent2 = jz4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        jz4Var.m = MotionEvent.obtain(motionEvent);
                        jz4Var.k = true;
                        jz4Var.l = true;
                        jz4Var.h = true;
                        jz4Var.j = false;
                        jz4Var.i = false;
                        if (jz4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, jz4Var.m.getDownTime() + i + jz4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, jz4Var.m.getDownTime() + i);
                        return z | kz4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            jz4Var.p = f4;
            jz4Var.r = f4;
            jz4Var.q = f5;
            jz4Var.s = f5;
            motionEvent2 = jz4Var.m;
            if (motionEvent2 != null) {
            }
            jz4Var.m = MotionEvent.obtain(motionEvent);
            jz4Var.k = true;
            jz4Var.l = true;
            jz4Var.h = true;
            jz4Var.j = false;
            jz4Var.i = false;
            if (jz4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, jz4Var.m.getDownTime() + i);
            return z | kz4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            jz4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (jz4Var.o) {
                onFling = jz4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (jz4Var.j) {
                    d1Var.removeMessages(3);
                    jz4Var.j = false;
                } else if (jz4Var.k) {
                    boolean onSingleTapUp = kz4Var2.onSingleTapUp(motionEvent);
                    if (jz4Var.i && (kz4Var = jz4Var.g) != null) {
                        kz4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = jz4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, jz4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > jz4Var.c || Math.abs(xVelocity) > jz4Var.c) {
                        onFling = kz4Var2.onFling(jz4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = jz4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            jz4Var.n = obtain;
            VelocityTracker velocityTracker3 = jz4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                jz4Var.v = null;
            }
            jz4Var.o = false;
            jz4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                jz4Var.v.recycle();
                jz4Var.v = null;
                jz4Var.o = false;
                jz4Var.h = false;
                jz4Var.k = false;
                jz4Var.l = false;
                jz4Var.i = false;
                if (jz4Var.j) {
                    jz4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                jz4Var.p = f4;
                jz4Var.r = f4;
                jz4Var.q = f5;
                jz4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                jz4Var.o = false;
                jz4Var.k = false;
                jz4Var.l = false;
                jz4Var.i = false;
                if (jz4Var.j) {
                    jz4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                jz4Var.p = f4;
                jz4Var.r = f4;
                jz4Var.q = f5;
                jz4Var.s = f5;
                jz4Var.v.computeCurrentVelocity(1000, jz4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = jz4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = jz4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((jz4Var.v.getYVelocity(pointerId3) * yVelocity2) + (jz4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            jz4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!jz4Var.j) {
            float f6 = jz4Var.p - f4;
            float f7 = jz4Var.q - f5;
            if (jz4Var.o) {
                return jz4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (jz4Var.k) {
                int i5 = (int) (f4 - jz4Var.r);
                int i6 = (int) (f5 - jz4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > jz4Var.a) {
                    z2 = kz4Var2.onScroll(jz4Var.m, motionEvent, f6, f7);
                    jz4Var.p = f4;
                    jz4Var.q = f5;
                    jz4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > jz4Var.a) {
                    jz4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = kz4Var2.onScroll(jz4Var.m, motionEvent, f6, f7);
                jz4Var.p = f4;
                jz4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // tpc
    public final void onRenderedFirstFrame() {
    }

    @Override // s7a
    public final void A() {
    }

    @Override // dtc
    public final void F() {
    }

    @Override // jna
    public final void S() {
    }

    @Override // dtc
    public final void i() {
    }

    @Override // q7
    public final void m() {
    }

    @Override // yb1
    public final void onDismiss() {
    }

    @Override // i80
    public final void w() {
    }

    @Override // yb1
    public final void I(String str) {
    }

    @Override // dtc
    public final void a(float f) {
    }

    @Override // tpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // tpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // tpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // dtc
    public final void z(ArrayList arrayList) {
    }

    @Override // a69
    public final Object get() {
        return new th6((Context) ((yw5) this.b).a);
    }

    @Override // tpc
    public final void onError(vpc vpcVar, Exception exc) {
    }

    public /* synthetic */ yl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ yl4(byte b, boolean z) {
        this.a = b;
    }

    public yl4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public yl4(Context context, kz4 kz4Var) {
        this.a = (byte) 4;
        this.b = new jz4(context, kz4Var);
    }

    @Override // tpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
