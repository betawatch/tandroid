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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vl4 implements fz7, o7a, mr4, u9, tsc, yp5, fq5, i80, nb4, v59, q58, d50, sd1, yb1, fna, q7, vh8, tpc, g6d, kpc {
    public final /* synthetic */ byte a;
    public Object b;

    public vl4(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                this.b = new LinkedHashMap(0, 0.75f, true);
                break;
            case 28:
                this.b = new Paint();
                break;
            default:
                this.b = wu5.p();
                break;
        }
    }

    @Override // fz7
    public final void A2(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        yl4 yl4Var = (yl4) this.b;
        Handler handler = yl4Var.B0;
        bx3 bx3Var = yl4Var.C0;
        handler.removeCallbacks(bx3Var);
        TextView textView = yl4Var.H0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(bx3Var, 2000L);
    }

    @Override // q7
    public final void B() {
        wh8 wh8Var = (wh8) this.b;
        wh8Var.R.setText(fi6.M0(wh8Var.Z ? 2131744980 : 2131744979, null));
        wh8Var.R.setIcon(wh8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // d50
    public final void C(xl5 xl5Var) {
        vj2 vj2Var = ((at6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, xl5Var, (byte) 0));
        }
    }

    @Override // sd1
    public final long D() {
        clb clbVar = ((rkb) this.b).H1;
        if (clbVar != null) {
            return clbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // nb4
    public final void F(float f, int i) {
        ((pd6) this.b).h(f);
    }

    @Override // d50
    public final void F1() {
        ((at6) this.b).l1 = true;
    }

    public final byte G() {
        int read = ((u61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // g6d
    public final void H(Canvas canvas, u5d u5dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(u5dVar.j);
        paint.setAlpha(u5dVar.a);
        canvas.drawRect(u5dVar.b, paint);
    }

    @Override // sd1
    public final FrameLayout J() {
        return (rkb) this.b;
    }

    @Override // sd1
    public final long K() {
        whb whbVar = ((rkb) this.b).M1;
        if (whbVar == null) {
            return 0L;
        }
        return (long) (whbVar.a0 * whbVar.h0);
    }

    @Override // q58
    public final void K1(float f) {
        uk8 uk8Var = (uk8) this.b;
        nf8.e(uk8Var.a).k("-1", f);
        uk8Var.e.setBrushSize(f);
    }

    @Override // d50
    public final void L() {
        ((at6) this.b).n1 = true;
    }

    public final int M() {
        return ((G() & 255) << 24) | ((G() & 255) << 16) | ((G() & 255) << 8) | (G() & 255);
    }

    public final int N() {
        return ((G() & Byte.MAX_VALUE) << 21) | ((G() & Byte.MAX_VALUE) << 14) | ((G() & Byte.MAX_VALUE) << 7) | (G() & Byte.MAX_VALUE);
    }

    @Override // d50
    public final void O() {
        s94 s94Var = ((at6) this.b).Y;
        if (s94Var != null) {
            s94Var.a.j0 = true;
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
    public final void P1(oo7 oo7Var) {
        o98 o98Var = (o98) this.b;
        if (!TextUtils.isEmpty(oo7Var.b)) {
            o98Var.Z[0].setText(oo7Var.b);
        }
        if (!TextUtils.isEmpty(oo7Var.d)) {
            o98Var.Z[1].setText(oo7Var.d);
        }
        if (!TextUtils.isEmpty(oo7Var.c)) {
            o98Var.Z[2].setText(oo7Var.c);
        }
        int i = oo7Var.n;
        if (i != 0) {
            if (i == 1) {
                o98Var.x = "male";
                o98Var.Z[4].setText(fi6.M0(2131747150, null));
            } else if (i == 2) {
                o98Var.x = "female";
                o98Var.Z[4].setText(fi6.M0(2131747211, null));
            }
        }
        if (!TextUtils.isEmpty(oo7Var.m)) {
            String str = oo7Var.m;
            o98Var.s = str;
            String str2 = (String) o98Var.Z0.get(str);
            if (str2 != null) {
                o98Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(oo7Var.l)) {
            String str3 = oo7Var.l;
            o98Var.w = str3;
            String str4 = (String) o98Var.Z0.get(str3);
            if (str4 != null) {
                o98Var.Z[6].setText(str4);
            }
        }
        int i2 = oo7Var.k;
        if (i2 <= 0 || oo7Var.j <= 0 || oo7Var.i <= 0) {
            return;
        }
        o98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(oo7Var.j), Integer.valueOf(oo7Var.i)));
    }

    @Override // sd1
    public final long T() {
        whb whbVar = ((rkb) this.b).M1;
        if (whbVar == null) {
            return 0L;
        }
        return (long) (whbVar.Z * whbVar.h0);
    }

    @Override // sd1
    public final void W(yd1 yd1Var) {
        ((rkb) this.b).U(yd1Var);
    }

    @Override // tsc
    public final boolean b() {
        return true;
    }

    @Override // tsc
    public final void c(int i, boolean z) {
        n35 n35Var = (n35) this.b;
        if (n35Var.h2 == i) {
            return;
        }
        n35Var.k2 = true;
        n35Var.h2 = i;
        n35Var.Z1.g();
        n35Var.P1.O(true);
    }

    @Override // yb1
    public final String c1() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mr4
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

    @Override // vh8
    public final void d() {
        ei8 ei8Var = (ei8) this.b;
        ei8Var.a.d0();
        ei8Var.b.d0();
    }

    @Override // sd1
    public final void d0(long j) {
        o94 o94Var;
        clb clbVar = ((rkb) this.b).H1;
        if (clbVar != null) {
            mpc mpcVar = clbVar.e;
            if (mpcVar == null || ((o94Var = mpcVar.d) != null && o94Var.c0())) {
                clbVar.m(j);
            }
        }
    }

    @Override // i80
    public final void dismiss() {
        ((ej5) this.b).closeOpenMenuOverlay(true);
    }

    @Override // d50
    public final void e(int i) {
        xo6 xo6Var;
        at6 at6Var = (at6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (xo6Var = at6Var.d1) != null) {
            xo6Var.d(i);
        }
        vj2 vj2Var = at6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be((Object) vj2Var, i, (byte) 5));
        }
    }

    @Override // tpc
    public final void f(float f) {
        cl8 cl8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((cl8Var = photoViewer.g0) != null && cl8Var.y)) {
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
        fu4 fu4Var = (fu4) this.b;
        bu4 bu4Var = (bu4) fu4Var.F.pollFirst();
        if (bu4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = bu4Var.a;
        int i = bu4Var.b;
        bt4 y = fu4Var.c.y(str);
        if (y != null) {
            y.x(i, t9Var.a, t9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    @Override // sd1
    public final void g0(e74 e74Var) {
        ((rkb) this.b).v0(e74Var);
    }

    @Override // q58
    public final float get() {
        uk8 uk8Var = (uk8) this.b;
        e21 currentBrush = uk8Var.e.getCurrentBrush();
        int i = uk8Var.a;
        return currentBrush == null ? nf8.e(i).i : nf8.e(i).f("-1", currentBrush.c());
    }

    @Override // o7a
    public final CharSequence getContentDescription() {
        fp4 fp4Var = (fp4) this.b;
        float f = fp4Var.b;
        return String.valueOf(Math.round((fp4Var.a.getProgress() * (fp4Var.c - f)) + f));
    }

    @Override // tpc
    public final void h(float f) {
        nk8 nk8Var;
        nk8 nk8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        cl8 cl8Var = photoViewer.g0;
        if (cl8Var != null && cl8Var.y && (nk8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - upc.S;
            nk8Var2.O = cl8Var;
            if (nk8Var2.a0 != 0) {
                nk8Var2.a0 = 0L;
                nk8Var2.g0 = null;
                nk8Var2.f0 = null;
                nk8Var2.e0 = null;
                nk8Var2.b(-1);
            }
            if (i != 0) {
                nk8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (nk8Var2.n != i2) {
                    nk8Var2.n = i2;
                }
            }
            nk8Var2.E = bm.h0((int) (((long) (cl8Var.getVideoDuration() * f)) / 1000), false, false);
            nk8Var2.F = (int) Math.ceil(nk8Var2.G.measureText(r0));
            nk8Var2.invalidate();
            if (nk8Var2.f != null) {
                Utilities.e.a(nk8Var2.f);
            }
            double videoDuration = (f * cl8Var.getVideoDuration()) / 1000.0d;
            nk8Var2.P = videoDuration;
            String b = cl8Var.b((int) videoDuration);
            if (b != null) {
                nk8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (nk8Var = photoViewer.s3) != null) {
            nk8Var.e(photoViewer.S4, f, photoViewer.q3.h - upc.S);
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
        ((at6) this.b).u();
    }

    @Override // d50
    public final void j(boolean z) {
        vj2 vj2Var = ((at6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new vkc((byte) 3, vj2Var, z));
        }
    }

    @Override // o7a
    public final void k(boolean z, float f) {
        fp4 fp4Var = (fp4) this.b;
        float f2 = fp4Var.b;
        float z2 = go4.z(fp4Var.c, f2, f, f2);
        fp4Var.d = z2;
        if (z) {
            so soVar = fp4Var.e;
            soVar.getClass();
            soVar.c(null, z2);
        }
        fp4Var.invalidate();
    }

    @Override // sd1
    public final void l(boolean z) {
        clb clbVar = ((rkb) this.b).H1;
        if (clbVar != null) {
            clbVar.x(-8713, z);
        }
    }

    @Override // vh8
    public final void n(String str) {
        ((ei8) this.b).n0(str);
    }

    @Override // d50
    public final void n2() {
        s94 s94Var = ((at6) this.b).Y;
        if (s94Var != null) {
            s94Var.a();
        }
    }

    @Override // sd1
    public final FrameLayout o() {
        return ((rkb) this.b).n1;
    }

    @Override // kpc
    public final void onStateChanged(boolean z, int i) {
        gv8 gv8Var = (gv8) this.b;
        ev8 ev8Var = gv8Var.M;
        bm.r(ev8Var);
        mpc mpcVar = gv8Var.E;
        if (mpcVar == null || !mpcVar.c0()) {
            return;
        }
        bm.f3(ev8Var);
    }

    @Override // kpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // kpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((gv8) this.b).h();
    }

    @Override // d50
    public final void p(long j) {
        at6 at6Var = (at6) this.b;
        at6Var.o1 = true;
        vj2 vj2Var = at6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu((Object) vj2Var, j, (byte) 2));
        }
    }

    @Override // o7a
    public final int p0() {
        return 0;
    }

    @Override // sd1
    public final rxb q() {
        return ((rkb) this.b).h1;
    }

    @Override // fna
    public final boolean q0() {
        ((bf8) this.b).C0();
        return true;
    }

    @Override // sd1
    public final yd1 r() {
        rkb rkbVar = (rkb) this.b;
        rkbVar.Q1 = true;
        return rkbVar.Y();
    }

    @Override // tsc
    public final boolean s(int i) {
        return false;
    }

    @Override // mr4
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
                tmb tmbVar = tmb.e;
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

    @Override // i80
    public final void u(int i, int i2) {
        ej5 ej5Var = (ej5) this.b;
        ej5Var.V = i;
        bm.Y3(ej5Var.b);
    }

    @Override // d50
    public final void v0(xl5 xl5Var) {
        vj2 vj2Var = ((at6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, xl5Var, (byte) 1));
        }
    }

    @Override // nb4
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        ((pd6) this.b).h(f);
    }

    @Override // sd1
    public final yd1 x() {
        j58 j58Var = ((rkb) this.b).s0;
        for (int i = 0; i < j58Var.getChildCount(); i++) {
            if (j58Var.getChildAt(i) instanceof yd1) {
                return (yd1) j58Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // d50
    public final void x1(Exception exc) {
        zpd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((at6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override // d50
    public final void x2(long j, int i, long j2) {
        vj2 vj2Var = ((at6) this.b).b1;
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
        hz4 hz4Var;
        boolean z2;
        gz4 gz4Var = (gz4) this.b;
        int i = gz4.w;
        hz4 hz4Var2 = gz4Var.f;
        d1 d1Var = gz4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = gz4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            gz4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & ov7.d4;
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
            if (gz4Var.g != null && hz4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = gz4Var.m;
                if (motionEvent4 != null && (motionEvent3 = gz4Var.n) != null && hasMessages && gz4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < gz4Var.b) {
                        gz4Var.o = true;
                        z = gz4Var.g.onDoubleTap(gz4Var.m) | gz4Var.g.onDoubleTapEvent(motionEvent);
                        gz4Var.p = f4;
                        gz4Var.r = f4;
                        gz4Var.q = f5;
                        gz4Var.s = f5;
                        motionEvent2 = gz4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        gz4Var.m = MotionEvent.obtain(motionEvent);
                        gz4Var.k = true;
                        gz4Var.l = true;
                        gz4Var.h = true;
                        gz4Var.j = false;
                        gz4Var.i = false;
                        if (gz4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, gz4Var.m.getDownTime() + i + gz4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, gz4Var.m.getDownTime() + i);
                        return z | hz4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            gz4Var.p = f4;
            gz4Var.r = f4;
            gz4Var.q = f5;
            gz4Var.s = f5;
            motionEvent2 = gz4Var.m;
            if (motionEvent2 != null) {
            }
            gz4Var.m = MotionEvent.obtain(motionEvent);
            gz4Var.k = true;
            gz4Var.l = true;
            gz4Var.h = true;
            gz4Var.j = false;
            gz4Var.i = false;
            if (gz4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, gz4Var.m.getDownTime() + i);
            return z | hz4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            gz4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (gz4Var.o) {
                onFling = gz4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (gz4Var.j) {
                    d1Var.removeMessages(3);
                    gz4Var.j = false;
                } else if (gz4Var.k) {
                    boolean onSingleTapUp = hz4Var2.onSingleTapUp(motionEvent);
                    if (gz4Var.i && (hz4Var = gz4Var.g) != null) {
                        hz4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = gz4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, gz4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > gz4Var.c || Math.abs(xVelocity) > gz4Var.c) {
                        onFling = hz4Var2.onFling(gz4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = gz4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            gz4Var.n = obtain;
            VelocityTracker velocityTracker3 = gz4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                gz4Var.v = null;
            }
            gz4Var.o = false;
            gz4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                gz4Var.v.recycle();
                gz4Var.v = null;
                gz4Var.o = false;
                gz4Var.h = false;
                gz4Var.k = false;
                gz4Var.l = false;
                gz4Var.i = false;
                if (gz4Var.j) {
                    gz4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                gz4Var.p = f4;
                gz4Var.r = f4;
                gz4Var.q = f5;
                gz4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                gz4Var.o = false;
                gz4Var.k = false;
                gz4Var.l = false;
                gz4Var.i = false;
                if (gz4Var.j) {
                    gz4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                gz4Var.p = f4;
                gz4Var.r = f4;
                gz4Var.q = f5;
                gz4Var.s = f5;
                gz4Var.v.computeCurrentVelocity(1000, gz4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = gz4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = gz4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((gz4Var.v.getYVelocity(pointerId3) * yVelocity2) + (gz4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            gz4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!gz4Var.j) {
            float f6 = gz4Var.p - f4;
            float f7 = gz4Var.q - f5;
            if (gz4Var.o) {
                return gz4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (gz4Var.k) {
                int i5 = (int) (f4 - gz4Var.r);
                int i6 = (int) (f5 - gz4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > gz4Var.a) {
                    z2 = hz4Var2.onScroll(gz4Var.m, motionEvent, f6, f7);
                    gz4Var.p = f4;
                    gz4Var.q = f5;
                    gz4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > gz4Var.a) {
                    gz4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = hz4Var2.onScroll(gz4Var.m, motionEvent, f6, f7);
                gz4Var.p = f4;
                gz4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // kpc
    public final void onRenderedFirstFrame() {
    }

    @Override // o7a
    public final void A() {
    }

    @Override // tsc
    public final void E() {
    }

    @Override // fna
    public final void S() {
    }

    @Override // tsc
    public final void i() {
    }

    @Override // q7
    public final void m() {
    }

    @Override // yb1
    public final void onDismiss() {
    }

    @Override // i80
    public final void v() {
    }

    @Override // yb1
    public final void I(String str) {
    }

    @Override // tsc
    public final void a(float f) {
    }

    @Override // kpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // kpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // kpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // tsc
    public final void z(ArrayList arrayList) {
    }

    @Override // w59
    public final Object get() {
        return new qh6((Context) ((vw5) this.b).a);
    }

    @Override // kpc
    public final void onError(mpc mpcVar, Exception exc) {
    }

    public /* synthetic */ vl4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ vl4(byte b, boolean z) {
        this.a = b;
    }

    public vl4(Context context, Uri uri) {
        this.a = (byte) 2;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public vl4(Context context, hz4 hz4Var) {
        this.a = (byte) 4;
        this.b = new gz4(context, hz4Var);
    }

    @Override // kpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
