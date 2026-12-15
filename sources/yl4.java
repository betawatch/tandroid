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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class yl4 implements lz7, u7a, pr4, u9, ftc, dq5, kq5, i80, qb4, b69, w58, d50, sd1, yb1, lna, q7, bi8, fqc, u6d, vpc {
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
                this.b = bv5.p();
                break;
        }
    }

    @Override // lz7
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
        ci8 ci8Var = (ci8) this.b;
        ci8Var.R.setText(ki6.M0(ci8Var.Z ? 2131744980 : 2131744979, null));
        ci8Var.R.setIcon(ci8Var.Z ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // d50
    public final void C(cm5 cm5Var) {
        vj2 vj2Var = ((ft6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, cm5Var, (byte) 0));
        }
    }

    @Override // sd1
    public final long D() {
        olb olbVar = ((dlb) this.b).H1;
        if (olbVar != null) {
            return olbVar.getCurrentPosition();
        }
        return 0L;
    }

    @Override // qb4
    public final void E(float f, int i) {
        ((ud6) this.b).h(f);
    }

    @Override // d50
    public final void F1() {
        ((ft6) this.b).l1 = true;
    }

    public final byte G() {
        int read = ((u61) this.b).read();
        if (read >= 0) {
            return (byte) read;
        }
        throw new EOFException();
    }

    @Override // u6d
    public final void H(Canvas canvas, i6d i6dVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(i6dVar.j);
        paint.setAlpha(i6dVar.a);
        canvas.drawRect(i6dVar.b, paint);
    }

    @Override // sd1
    public final FrameLayout J() {
        return (dlb) this.b;
    }

    @Override // sd1
    public final long K() {
        iib iibVar = ((dlb) this.b).M1;
        if (iibVar == null) {
            return 0L;
        }
        return (long) (iibVar.a0 * iibVar.h0);
    }

    @Override // w58
    public final void K1(float f) {
        al8 al8Var = (al8) this.b;
        tf8.e(al8Var.a).k("-1", f);
        al8Var.e.setBrushSize(f);
    }

    @Override // d50
    public final void L() {
        ((ft6) this.b).n1 = true;
    }

    public final int M() {
        return ((G() & 255) << 24) | ((G() & 255) << 16) | ((G() & 255) << 8) | (G() & 255);
    }

    public final int N() {
        return ((G() & Byte.MAX_VALUE) << 21) | ((G() & Byte.MAX_VALUE) << 14) | ((G() & Byte.MAX_VALUE) << 7) | (G() & Byte.MAX_VALUE);
    }

    @Override // d50
    public final void O() {
        v94 v94Var = ((ft6) this.b).Y;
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
    public final void P1(uo7 uo7Var) {
        u98 u98Var = (u98) this.b;
        if (!TextUtils.isEmpty(uo7Var.b)) {
            u98Var.Z[0].setText(uo7Var.b);
        }
        if (!TextUtils.isEmpty(uo7Var.d)) {
            u98Var.Z[1].setText(uo7Var.d);
        }
        if (!TextUtils.isEmpty(uo7Var.c)) {
            u98Var.Z[2].setText(uo7Var.c);
        }
        int i = uo7Var.n;
        if (i != 0) {
            if (i == 1) {
                u98Var.x = "male";
                u98Var.Z[4].setText(ki6.M0(2131747150, null));
            } else if (i == 2) {
                u98Var.x = "female";
                u98Var.Z[4].setText(ki6.M0(2131747211, null));
            }
        }
        if (!TextUtils.isEmpty(uo7Var.m)) {
            String str = uo7Var.m;
            u98Var.s = str;
            String str2 = (String) u98Var.Z0.get(str);
            if (str2 != null) {
                u98Var.Z[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(uo7Var.l)) {
            String str3 = uo7Var.l;
            u98Var.w = str3;
            String str4 = (String) u98Var.Z0.get(str3);
            if (str4 != null) {
                u98Var.Z[6].setText(str4);
            }
        }
        int i2 = uo7Var.k;
        if (i2 <= 0 || uo7Var.j <= 0 || uo7Var.i <= 0) {
            return;
        }
        u98Var.Z[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(uo7Var.j), Integer.valueOf(uo7Var.i)));
    }

    @Override // sd1
    public final long T() {
        iib iibVar = ((dlb) this.b).M1;
        if (iibVar == null) {
            return 0L;
        }
        return (long) (iibVar.Z * iibVar.h0);
    }

    @Override // sd1
    public final void W(yd1 yd1Var) {
        ((dlb) this.b).U(yd1Var);
    }

    @Override // ftc
    public final boolean b() {
        return true;
    }

    @Override // ftc
    public final void c(int i, boolean z) {
        s35 s35Var = (s35) this.b;
        if (s35Var.h2 == i) {
            return;
        }
        s35Var.k2 = true;
        s35Var.h2 = i;
        s35Var.Z1.g();
        s35Var.P1.O(true);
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

    @Override // bi8
    public final void d() {
        ki8 ki8Var = (ki8) this.b;
        ki8Var.a.d0();
        ki8Var.b.d0();
    }

    @Override // sd1
    public final void d0(long j) {
        r94 r94Var;
        olb olbVar = ((dlb) this.b).H1;
        if (olbVar != null) {
            xpc xpcVar = olbVar.e;
            if (xpcVar == null || ((r94Var = xpcVar.d) != null && r94Var.c0())) {
                olbVar.m(j);
            }
        }
    }

    @Override // i80
    public final void dismiss() {
        ((jj5) this.b).closeOpenMenuOverlay(true);
    }

    @Override // d50
    public final void e(int i) {
        cp6 cp6Var;
        ft6 ft6Var = (ft6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (cp6Var = ft6Var.d1) != null) {
            cp6Var.d(i);
        }
        vj2 vj2Var = ft6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new be((Object) vj2Var, i, (byte) 5));
        }
    }

    @Override // fqc
    public final void f(float f) {
        jl8 jl8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.G2 != null || ((jl8Var = photoViewer.g0) != null && jl8Var.y)) {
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
        ((dlb) this.b).v0(h74Var);
    }

    @Override // w58
    public final float get() {
        al8 al8Var = (al8) this.b;
        e21 currentBrush = al8Var.e.getCurrentBrush();
        int i = al8Var.a;
        return currentBrush == null ? tf8.e(i).i : tf8.e(i).f("-1", currentBrush.c());
    }

    @Override // u7a
    public final CharSequence getContentDescription() {
        ip4 ip4Var = (ip4) this.b;
        float f = ip4Var.b;
        return String.valueOf(Math.round((ip4Var.a.getProgress() * (ip4Var.c - f)) + f));
    }

    @Override // fqc
    public final void h(float f) {
        tk8 tk8Var;
        tk8 tk8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        jl8 jl8Var = photoViewer.g0;
        if (jl8Var != null && jl8Var.y && (tk8Var2 = photoViewer.s3) != null) {
            int i = photoViewer.q3.h - gqc.S;
            tk8Var2.O = jl8Var;
            if (tk8Var2.a0 != 0) {
                tk8Var2.a0 = 0L;
                tk8Var2.g0 = null;
                tk8Var2.f0 = null;
                tk8Var2.e0 = null;
                tk8Var2.b(-1);
            }
            if (i != 0) {
                tk8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (tk8Var2.n != i2) {
                    tk8Var2.n = i2;
                }
            }
            tk8Var2.E = bm.h0((int) (((long) (jl8Var.getVideoDuration() * f)) / 1000), false, false);
            tk8Var2.F = (int) Math.ceil(tk8Var2.G.measureText(r0));
            tk8Var2.invalidate();
            if (tk8Var2.f != null) {
                Utilities.e.a(tk8Var2.f);
            }
            double videoDuration = (f * jl8Var.getVideoDuration()) / 1000.0d;
            tk8Var2.P = videoDuration;
            String b = jl8Var.b((int) videoDuration);
            if (b != null) {
                tk8Var2.R.e0(b, null, null, null, 0L);
            }
        } else if (photoViewer.G2 != null && (tk8Var = photoViewer.s3) != null) {
            tk8Var.e(photoViewer.S4, f, photoViewer.q3.h - gqc.S);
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
        ((ft6) this.b).u();
    }

    @Override // d50
    public final void j(boolean z) {
        vj2 vj2Var = ((ft6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new glc((byte) 3, vj2Var, z));
        }
    }

    @Override // u7a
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
        olb olbVar = ((dlb) this.b).H1;
        if (olbVar != null) {
            olbVar.x(-8713, z);
        }
    }

    @Override // bi8
    public final void n(String str) {
        ((ki8) this.b).n0(str);
    }

    @Override // d50
    public final void n2() {
        v94 v94Var = ((ft6) this.b).Y;
        if (v94Var != null) {
            v94Var.a();
        }
    }

    @Override // sd1
    public final FrameLayout o() {
        return ((dlb) this.b).n1;
    }

    @Override // vpc
    public final void onStateChanged(boolean z, int i) {
        mv8 mv8Var = (mv8) this.b;
        kv8 kv8Var = mv8Var.M;
        bm.r(kv8Var);
        xpc xpcVar = mv8Var.E;
        if (xpcVar == null || !xpcVar.c0()) {
            return;
        }
        bm.f3(kv8Var);
    }

    @Override // vpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // vpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((mv8) this.b).h();
    }

    @Override // d50
    public final void p(long j) {
        ft6 ft6Var = (ft6) this.b;
        ft6Var.o1 = true;
        vj2 vj2Var = ft6Var.b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new hu((Object) vj2Var, j, (byte) 2));
        }
    }

    @Override // u7a
    public final int p0() {
        return 0;
    }

    @Override // sd1
    public final cyb q() {
        return ((dlb) this.b).h1;
    }

    @Override // lna
    public final boolean q0() {
        ((hf8) this.b).C0();
        return true;
    }

    @Override // sd1
    public final yd1 r() {
        dlb dlbVar = (dlb) this.b;
        dlbVar.Q1 = true;
        return dlbVar.Y();
    }

    @Override // ftc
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
                fnb fnbVar = fnb.e;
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
        ((ud6) this.b).h(f);
    }

    @Override // i80
    public final void v(int i, int i2) {
        jj5 jj5Var = (jj5) this.b;
        jj5Var.V = i;
        bm.Y3(jj5Var.b);
    }

    @Override // d50
    public final void v0(cm5 cm5Var) {
        vj2 vj2Var = ((ft6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new v40(vj2Var, cm5Var, (byte) 1));
        }
    }

    @Override // sd1
    public final yd1 x() {
        p58 p58Var = ((dlb) this.b).s0;
        for (int i = 0; i < p58Var.getChildCount(); i++) {
            if (p58Var.getChildAt(i) instanceof yd1) {
                return (yd1) p58Var.getChildAt(i);
            }
        }
        return null;
    }

    @Override // d50
    public final void x1(Exception exc) {
        nqd.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        vj2 vj2Var = ((ft6) this.b).b1;
        Handler handler = (Handler) vj2Var.b;
        if (handler != null) {
            handler.post(new s40(vj2Var, exc, (byte) 1));
        }
    }

    @Override // d50
    public final void x2(long j, int i, long j2) {
        vj2 vj2Var = ((ft6) this.b).b1;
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
        mz4 mz4Var;
        boolean z2;
        lz4 lz4Var = (lz4) this.b;
        int i = lz4.w;
        mz4 mz4Var2 = lz4Var.f;
        d1 d1Var = lz4Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = lz4Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            lz4Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & uv7.d4;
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
            if (lz4Var.g != null && mz4Var2.a()) {
                boolean hasMessages = d1Var.hasMessages(3);
                if (hasMessages) {
                    d1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = lz4Var.m;
                if (motionEvent4 != null && (motionEvent3 = lz4Var.n) != null && hasMessages && lz4Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < lz4Var.b) {
                        lz4Var.o = true;
                        z = lz4Var.g.onDoubleTap(lz4Var.m) | lz4Var.g.onDoubleTapEvent(motionEvent);
                        lz4Var.p = f4;
                        lz4Var.r = f4;
                        lz4Var.q = f5;
                        lz4Var.s = f5;
                        motionEvent2 = lz4Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        lz4Var.m = MotionEvent.obtain(motionEvent);
                        lz4Var.k = true;
                        lz4Var.l = true;
                        lz4Var.h = true;
                        lz4Var.j = false;
                        lz4Var.i = false;
                        if (lz4Var.t) {
                            d1Var.removeMessages(2);
                            d1Var.sendEmptyMessageAtTime(2, lz4Var.m.getDownTime() + i + lz4Var.u);
                        }
                        d1Var.sendEmptyMessageAtTime(1, lz4Var.m.getDownTime() + i);
                        return z | mz4Var2.onDown(motionEvent);
                    }
                }
                d1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            lz4Var.p = f4;
            lz4Var.r = f4;
            lz4Var.q = f5;
            lz4Var.s = f5;
            motionEvent2 = lz4Var.m;
            if (motionEvent2 != null) {
            }
            lz4Var.m = MotionEvent.obtain(motionEvent);
            lz4Var.k = true;
            lz4Var.l = true;
            lz4Var.h = true;
            lz4Var.j = false;
            lz4Var.i = false;
            if (lz4Var.t) {
            }
            d1Var.sendEmptyMessageAtTime(1, lz4Var.m.getDownTime() + i);
            return z | mz4Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            lz4Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (lz4Var.o) {
                onFling = lz4Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (lz4Var.j) {
                    d1Var.removeMessages(3);
                    lz4Var.j = false;
                } else if (lz4Var.k) {
                    boolean onSingleTapUp = mz4Var2.onSingleTapUp(motionEvent);
                    if (lz4Var.i && (mz4Var = lz4Var.g) != null) {
                        mz4Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = lz4Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, lz4Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > lz4Var.c || Math.abs(xVelocity) > lz4Var.c) {
                        onFling = mz4Var2.onFling(lz4Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = lz4Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            lz4Var.n = obtain;
            VelocityTracker velocityTracker3 = lz4Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                lz4Var.v = null;
            }
            lz4Var.o = false;
            lz4Var.i = false;
            d1Var.removeMessages(1);
            d1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                lz4Var.v.recycle();
                lz4Var.v = null;
                lz4Var.o = false;
                lz4Var.h = false;
                lz4Var.k = false;
                lz4Var.l = false;
                lz4Var.i = false;
                if (lz4Var.j) {
                    lz4Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                lz4Var.p = f4;
                lz4Var.r = f4;
                lz4Var.q = f5;
                lz4Var.s = f5;
                d1Var.removeMessages(1);
                d1Var.removeMessages(2);
                d1Var.removeMessages(3);
                lz4Var.o = false;
                lz4Var.k = false;
                lz4Var.l = false;
                lz4Var.i = false;
                if (lz4Var.j) {
                    lz4Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                lz4Var.p = f4;
                lz4Var.r = f4;
                lz4Var.q = f5;
                lz4Var.s = f5;
                lz4Var.v.computeCurrentVelocity(1000, lz4Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = lz4Var.v.getXVelocity(pointerId2);
                float yVelocity2 = lz4Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((lz4Var.v.getYVelocity(pointerId3) * yVelocity2) + (lz4Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            lz4Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!lz4Var.j) {
            float f6 = lz4Var.p - f4;
            float f7 = lz4Var.q - f5;
            if (lz4Var.o) {
                return lz4Var.g.onDoubleTapEvent(motionEvent);
            }
            if (lz4Var.k) {
                int i5 = (int) (f4 - lz4Var.r);
                int i6 = (int) (f5 - lz4Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > lz4Var.a) {
                    z2 = mz4Var2.onScroll(lz4Var.m, motionEvent, f6, f7);
                    lz4Var.p = f4;
                    lz4Var.q = f5;
                    lz4Var.k = false;
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    d1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > lz4Var.a) {
                    lz4Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = mz4Var2.onScroll(lz4Var.m, motionEvent, f6, f7);
                lz4Var.p = f4;
                lz4Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // vpc
    public final void onRenderedFirstFrame() {
    }

    @Override // u7a
    public final void A() {
    }

    @Override // ftc
    public final void F() {
    }

    @Override // lna
    public final void S() {
    }

    @Override // ftc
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

    @Override // ftc
    public final void a(float f) {
    }

    @Override // vpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    @Override // vpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // vpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // ftc
    public final void z(ArrayList arrayList) {
    }

    @Override // c69
    public final Object get() {
        return new vh6((Context) ((ax5) this.b).a);
    }

    @Override // vpc
    public final void onError(xpc xpcVar, Exception exc) {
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

    public yl4(Context context, mz4 mz4Var) {
        this.a = (byte) 4;
        this.b = new lz4(context, mz4Var);
    }

    @Override // vpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
