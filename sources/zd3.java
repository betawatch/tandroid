// default package

import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.TextView;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zd3 implements v08, pq3, mo8, tg9, v8a, ls4, s9, iq5, wg5, ue6, vh8, d79, vc6, g74, eq5, s78, x50 {
    public final /* synthetic */ byte a;
    public Object b;

    public zd3() {
        this.a = (byte) 23;
        this.b = Collections.newSetFromMap(new WeakHashMap());
    }

    public static void n0(cl2 cl2Var, cma cmaVar) {
        String str = cmaVar.a;
        if (str != null) {
            cl2Var.A("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        cl2Var.A("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        cl2Var.A("X-CRASHLYTICS-API-CLIENT-VERSION", "20.1.1");
        cl2Var.A("Accept", "application/json");
        cl2Var.A("X-CRASHLYTICS-DEVICE-MODEL", cmaVar.b);
        String str2 = cmaVar.c;
        if (str2 != null) {
            cl2Var.A("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = cmaVar.d;
        if (str3 != null) {
            cl2Var.A("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = cmaVar.e.c().a;
        if (str4 != null) {
            cl2Var.A("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static zd3 p0(Object obj) {
        if (obj != null) {
            return new zd3(obj, (byte) 19);
        }
        i3g.j("instance cannot be null");
        return null;
    }

    public static ze6 q0(Looper looper, Object obj, String str) {
        ryh.i(obj, "Listener must not be null");
        ryh.i(looper, "Looper must not be null");
        return new ze6(looper, obj, str);
    }

    public static HashMap s0(cma cmaVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", cmaVar.h);
        hashMap.put("display_version", cmaVar.g);
        hashMap.put("source", Integer.toString(cmaVar.i));
        String str = cmaVar.f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    @Override // g74
    public final void A() {
        ((jm8) this.b).n0(null, true);
    }

    @Override // x50
    public final void A0(long j, int i, long j2) {
        c57 c57Var = ((mu6) this.b).e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new n50((Object) c57Var, i, j, j2, (byte) 0));
        }
    }

    @Override // mo8
    public final void B(Rect rect) {
        rect.setEmpty();
    }

    public final void B0() {
        whe wheVar = (whe) this.b;
        wheVar.getClass();
        try {
            hmg hmgVar = (hmg) wheVar.b;
            Parcel R = hmgVar.R();
            int i = smg.a;
            R.writeInt(0);
            hmgVar.V(R, 3);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override // mo8
    public final View C(LaunchActivity launchActivity) {
        return null;
    }

    public final void C0() {
        whe wheVar = (whe) this.b;
        wheVar.getClass();
        try {
            hmg hmgVar = (hmg) wheVar.b;
            Parcel R = hmgVar.R();
            int i = smg.a;
            R.writeInt(0);
            hmgVar.V(R, 1);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override // mo8
    public final boolean E() {
        return false;
    }

    @Override // mo8
    public final View G() {
        return ((hz3) this.b).M1;
    }

    @Override // v08
    public final void G0(Object obj) {
        switch (this.a) {
            case 2:
                ha6 ha6Var = (ha6) obj;
                dj3 dj3Var = (dj3) this.b;
                if (ha6Var != null && dj3Var.v0) {
                    gn4.f(dj3Var, " did not return a View from onCreateView() or this was called before onCreateView().", "Fragment ");
                    break;
                }
                break;
            default:
                CharSequence charSequence = (CharSequence) obj;
                wm4 wm4Var = (wm4) this.b;
                Handler handler = wm4Var.E0;
                ru3 ru3Var = wm4Var.F0;
                handler.removeCallbacks(ru3Var);
                TextView textView = wm4Var.K0;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                handler.postDelayed(ru3Var, 2000L);
                break;
        }
    }

    @Override // mo8
    public final boolean H() {
        return false;
    }

    @Override // s78
    public final void I0(float f) {
        im8 im8Var = (im8) this.b;
        fh8.e(im8Var.a).k("-1", f);
        im8Var.e.setBrushSize(f);
    }

    @Override // mo8
    public final int J() {
        return 0;
    }

    @Override // mo8
    public final int L() {
        return ((hz3) this.b).N1;
    }

    @Override // x50
    public final void M(ach achVar) {
        c57 c57Var = ((mu6) this.b).e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new o50(c57Var, achVar, (byte) 1));
        }
    }

    @Override // ls4
    public final Cursor O(Uri uri, String[] strArr, String[] strArr2) {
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

    @Override // ue6
    public final void O0(int i, int i2) {
        ((gh9) this.b).n(i, i2, null);
    }

    @Override // mo8
    public final boolean P() {
        return false;
    }

    @Override // mo8
    public final boolean Q() {
        return false;
    }

    @Override // x50
    public final void R() {
        ((mu6) this.b).u();
    }

    @Override // mo8
    public final hq8 S() {
        return null;
    }

    @Override // mo8
    public final boolean T() {
        return false;
    }

    @Override // mo8
    public final void U() {
        hz3 hz3Var = (hz3) this.b;
        hz3Var.L1 = null;
        hz3Var.A0();
    }

    @Override // vc6
    public final void V(o2c o2cVar, TLObject tLObject) {
        int i;
        j75 j75Var = ((wz5) this.b).a.c.c2;
        if (j75Var != null) {
            lub lubVar = new lub();
            mvb mvbVar = new mvb();
            mvbVar.new_invite = o2cVar;
            mvbVar.prev_invite = o2cVar;
            lubVar.action = mvbVar;
            lubVar.date = (int) (System.currentTimeMillis() / 1000);
            kh1 kh1Var = (kh1) j75Var.b;
            lubVar.user_id = t9f.h(kh1Var.getAccountInstance().a).n;
            i = ((e) kh1Var).currentAccount;
            if (new dc7(i, lubVar, kh1Var.s0, kh1Var.r0, kh1Var.f, kh1Var.X, true).U != vb2.y) {
                kh1Var.W0();
                kh1Var.I.f();
                kh1Var.g1();
            }
        }
    }

    @Override // x50
    public final void W(Exception exc) {
        tgg.e("MediaCodecAudioRenderer", "Audio sink error", exc);
        c57 c57Var = ((mu6) this.b).e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new l50(c57Var, exc, (byte) 1));
        }
    }

    @Override // mo8
    public final void Y() {
        ((hz3) this.b).B0();
    }

    @Override // ue6
    public final void Z(int i, int i2) {
        ((gh9) this.b).p(i, i2);
    }

    @Override // mo8
    public final int a0() {
        return ((hz3) this.b).O1;
    }

    @Override // mo8
    public final void b() {
        vzf vzfVar = ((hz3) this.b).l1;
        if (vzfVar == null || !vzfVar.x) {
            return;
        }
        vzfVar.a.f0();
        vzfVar.n();
        vzfVar.j0.d(true, true);
    }

    @Override // mo8
    public final sy9 b0() {
        return null;
    }

    @Override // x50
    public final void c(int i) {
        yp6 yp6Var;
        mu6 mu6Var = (mu6) this.b;
        if (Build.VERSION.SDK_INT >= 35 && (yp6Var = mu6Var.g1) != null) {
            yp6Var.d(i);
        }
        c57 c57Var = mu6Var.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new xe((Object) c57Var, i, (byte) 5));
        }
    }

    @Override // x50
    public final void c0() {
        ((mu6) this.b).o1 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ls4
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

    @Override // mo8
    public final float d0() {
        return 0.0f;
    }

    @Override // tg9
    public final boolean e(float f, float f2, int i, View view) {
        vl4 vl4Var = (vl4) this.b;
        if (view instanceof cpa) {
            vl4Var.f(((cpa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof fpa) {
            vl4Var.f(((fpa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof yoa) {
            vl4Var.f(((yoa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof sy2) {
            vl4Var.f(((sy2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof yi3) {
            if (!vl4Var.s0.q()) {
                yi3 yi3Var = (yi3) view;
                if (yi3Var.Z(f)) {
                    vl4Var.m0.B(yi3Var);
                    return true;
                }
            }
            vl4Var.f(((yi3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // x50
    public final void e0(ach achVar) {
        c57 c57Var = ((mu6) this.b).e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new o50(c57Var, achVar, (byte) 0));
        }
    }

    @Override // ue6
    public final void f(int i, int i2) {
        ((gh9) this.b).j(i, i2);
    }

    @Override // v8a
    public final int f0() {
        return 0;
    }

    @Override // mo8
    public final boolean g() {
        return false;
    }

    @Override // s78
    public final float get() {
        im8 im8Var = (im8) this.b;
        o21 currentBrush = im8Var.e.getCurrentBrush();
        int i = im8Var.a;
        return currentBrush == null ? fh8.e(i).i : fh8.e(i).f("-1", currentBrush.c());
    }

    @Override // v8a
    public final CharSequence getContentDescription() {
        cq4 cq4Var = (cq4) this.b;
        float f = cq4Var.b;
        return String.valueOf(Math.round((cq4Var.a.getProgress() * (cq4Var.c - f)) + f));
    }

    @Override // mo8
    public final long getDuration() {
        return 0L;
    }

    @Override // x50
    public final void h(boolean z) {
        c57 c57Var = ((mu6) this.b).e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new s9f(c57Var, z, (byte) 3));
        }
    }

    @Override // g74
    public final o74 h0() {
        return ((jm8) this.b).w0;
    }

    @Override // tg9
    public final void j() {
        ((vl4) this.b).m0.finish();
    }

    @Override // mo8
    public final boolean j0() {
        return false;
    }

    @Override // mo8
    public final long k() {
        return 0L;
    }

    @Override // mo8
    public final boolean k0() {
        return true;
    }

    @Override // mo8
    public final boolean l0() {
        return false;
    }

    @Override // vh8
    public final void m(ArrayList arrayList) {
        ((qu5) this.b).e(arrayList, false);
    }

    @Override // x50
    public final void n(long j) {
        mu6 mu6Var = (mu6) this.b;
        mu6Var.r1 = true;
        c57 c57Var = mu6Var.e1;
        Handler handler = (Handler) c57Var.b;
        if (handler != null) {
            handler.post(new tu((Object) c57Var, j, (byte) 2));
        }
    }

    @Override // v8a
    public final void o(boolean z, float f) {
        cq4 cq4Var = (cq4) this.b;
        float f2 = cq4Var.b;
        float z2 = sh4.z(cq4Var.c, f2, f, f2);
        cq4Var.d = z2;
        if (z) {
            ep epVar = cq4Var.e;
            epVar.getClass();
            epVar.c(null, z2);
        }
        cq4Var.invalidate();
    }

    @Override // x50
    public final void o0() {
        ja4 ja4Var = ((mu6) this.b).b0;
        if (ja4Var != null) {
            ja4Var.a();
        }
    }

    @Override // eq5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((zk6) this.b).m(location);
    }

    @Override // tg9
    public final void p(float f) {
        ((vl4) this.b).m0.e(f);
    }

    @Override // mo8
    public final int q() {
        return 0;
    }

    public final String r0(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            s36 s36Var = (s36) this.b;
            y36 y36Var = new y36(stringWriter, s36Var.a, s36Var.b, s36Var.c, s36Var.d);
            y36Var.h(obj);
            y36Var.j();
            y36Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // mo8
    public final boolean s() {
        return false;
    }

    @Override // x50
    public final void t() {
        ((mu6) this.b).q1 = true;
    }

    @Override // vh8
    public final void t0() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((qu5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 29:
                return "ProviderMetadata{ componentName=" + ((ComponentName) this.b).flattenToShortString() + " }";
            default:
                return super.toString();
        }
    }

    @Override // mo8
    public final boolean u() {
        hz3 hz3Var = (hz3) this.b;
        return (hz3Var.M1 == hz3Var.k1 && hz3Var.w1 && "inapp".equals((String) mk7.w1(hz3Var.a).r4.a1.g)) ? false : true;
    }

    public final JSONObject u0(ep5 ep5Var) {
        String str = (String) this.b;
        int i = ep5Var.b;
        d5i d5iVar = d5i.d;
        d5iVar.j("Settings response code was: " + i);
        if (i == 200 || i == 201 || i == 202 || i == 203) {
            String str2 = ep5Var.c;
            try {
                return new JSONObject(str2);
            } catch (Exception e) {
                d5iVar.k("Failed to parse settings JSON from ".concat(str), e);
                d5iVar.k("Settings response " + str2, null);
                return null;
            }
        }
        String str3 = "Settings request failed; (status: " + i + ") from " + str;
        if (d5iVar.f(6)) {
            Log.e("FirebaseCrashlytics", str3, null);
        }
        return null;
    }

    @Override // s9
    public final void v(Object obj) {
        r9 r9Var = (r9) obj;
        cv4 cv4Var = (cv4) this.b;
        yu4 yu4Var = (yu4) cv4Var.F.pollFirst();
        if (yu4Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = yu4Var.a;
        int i = yu4Var.b;
        au4 n = cv4Var.c.n(str);
        if (n != null) {
            n.x(i, r9Var.a, r9Var.b);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    public final void v0(l37 l37Var, q27 q27Var, ArrayList arrayList) {
        n75 n75Var = (n75) this.b;
        if (l37Var != n75Var.y || q27Var == null) {
            if (l37Var == n75Var.e) {
                if (q27Var != null) {
                    n75Var.n(n75Var.d, q27Var);
                }
                n75Var.d.n(arrayList);
                return;
            }
            return;
        }
        u37 u37Var = n75Var.x.a;
        String d = q27Var.d();
        v37 v37Var = new v37(u37Var, d, n75Var.b(u37Var, d), false);
        v37Var.i(q27Var);
        if (n75Var.d != v37Var) {
            n75Var.h(n75Var, v37Var, n75Var.y, 3, n75Var.x, arrayList);
            n75Var.x = null;
            n75Var.y = null;
        }
    }

    @Override // x50
    public final void w() {
        ja4 ja4Var = ((mu6) this.b).b0;
        if (ja4Var != null) {
            ja4Var.a.m0 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w0(MotionEvent motionEvent) {
        boolean z;
        MotionEvent motionEvent2;
        MotionEvent motionEvent3;
        boolean onFling;
        m05 m05Var;
        boolean z2;
        l05 l05Var = (l05) this.b;
        int i = l05.w;
        m05 m05Var2 = l05Var.f;
        c1 c1Var = l05Var.e;
        int action = motionEvent.getAction();
        VelocityTracker velocityTracker = l05Var.v;
        if (velocityTracker == null) {
            velocityTracker = VelocityTracker.obtain();
            l05Var.v = velocityTracker;
        }
        velocityTracker.addMovement(motionEvent);
        int i2 = action & ex7.d4;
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
            if (l05Var.g != null && m05Var2.a()) {
                boolean hasMessages = c1Var.hasMessages(3);
                if (hasMessages) {
                    c1Var.removeMessages(3);
                }
                MotionEvent motionEvent4 = l05Var.m;
                if (motionEvent4 != null && (motionEvent3 = l05Var.n) != null && hasMessages && l05Var.l && motionEvent.getEventTime() - motionEvent3.getEventTime() <= 220) {
                    int x = ((int) motionEvent4.getX()) - ((int) motionEvent.getX());
                    int y = ((int) motionEvent4.getY()) - ((int) motionEvent.getY());
                    if ((y * y) + (x * x) < l05Var.b) {
                        l05Var.o = true;
                        z = l05Var.g.onDoubleTap(l05Var.m) | l05Var.g.onDoubleTapEvent(motionEvent);
                        l05Var.p = f4;
                        l05Var.r = f4;
                        l05Var.q = f5;
                        l05Var.s = f5;
                        motionEvent2 = l05Var.m;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        l05Var.m = MotionEvent.obtain(motionEvent);
                        l05Var.k = true;
                        l05Var.l = true;
                        l05Var.h = true;
                        l05Var.j = false;
                        l05Var.i = false;
                        if (l05Var.t) {
                            c1Var.removeMessages(2);
                            c1Var.sendEmptyMessageAtTime(2, l05Var.m.getDownTime() + i + l05Var.u);
                        }
                        c1Var.sendEmptyMessageAtTime(1, l05Var.m.getDownTime() + i);
                        return z | m05Var2.onDown(motionEvent);
                    }
                }
                c1Var.sendEmptyMessageDelayed(3, 220L);
            }
            z = false;
            l05Var.p = f4;
            l05Var.r = f4;
            l05Var.q = f5;
            l05Var.s = f5;
            motionEvent2 = l05Var.m;
            if (motionEvent2 != null) {
            }
            l05Var.m = MotionEvent.obtain(motionEvent);
            l05Var.k = true;
            l05Var.l = true;
            l05Var.h = true;
            l05Var.j = false;
            l05Var.i = false;
            if (l05Var.t) {
            }
            c1Var.sendEmptyMessageAtTime(1, l05Var.m.getDownTime() + i);
            return z | m05Var2.onDown(motionEvent);
        }
        if (i2 == 1) {
            l05Var.h = false;
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (l05Var.o) {
                onFling = l05Var.g.onDoubleTapEvent(motionEvent);
            } else {
                if (l05Var.j) {
                    c1Var.removeMessages(3);
                    l05Var.j = false;
                } else if (l05Var.k) {
                    boolean onSingleTapUp = m05Var2.onSingleTapUp(motionEvent);
                    if (l05Var.i && (m05Var = l05Var.g) != null) {
                        m05Var.onSingleTapConfirmed(motionEvent);
                    }
                    onFling = onSingleTapUp;
                } else {
                    VelocityTracker velocityTracker2 = l05Var.v;
                    int pointerId = motionEvent.getPointerId(0);
                    velocityTracker2.computeCurrentVelocity(1000, l05Var.d);
                    float yVelocity = velocityTracker2.getYVelocity(pointerId);
                    float xVelocity = velocityTracker2.getXVelocity(pointerId);
                    if (Math.abs(yVelocity) > l05Var.c || Math.abs(xVelocity) > l05Var.c) {
                        onFling = m05Var2.onFling(l05Var.m, motionEvent, xVelocity, yVelocity);
                    }
                }
                onFling = false;
            }
            MotionEvent motionEvent5 = l05Var.n;
            if (motionEvent5 != null) {
                motionEvent5.recycle();
            }
            l05Var.n = obtain;
            VelocityTracker velocityTracker3 = l05Var.v;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                l05Var.v = null;
            }
            l05Var.o = false;
            l05Var.i = false;
            c1Var.removeMessages(1);
            c1Var.removeMessages(2);
            return onFling;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                l05Var.v.recycle();
                l05Var.v = null;
                l05Var.o = false;
                l05Var.h = false;
                l05Var.k = false;
                l05Var.l = false;
                l05Var.i = false;
                if (l05Var.j) {
                    l05Var.j = false;
                    return false;
                }
            } else if (i2 == 5) {
                l05Var.p = f4;
                l05Var.r = f4;
                l05Var.q = f5;
                l05Var.s = f5;
                c1Var.removeMessages(1);
                c1Var.removeMessages(2);
                c1Var.removeMessages(3);
                l05Var.o = false;
                l05Var.k = false;
                l05Var.l = false;
                l05Var.i = false;
                if (l05Var.j) {
                    l05Var.j = false;
                    return false;
                }
            } else if (i2 == 6) {
                l05Var.p = f4;
                l05Var.r = f4;
                l05Var.q = f5;
                l05Var.s = f5;
                l05Var.v.computeCurrentVelocity(1000, l05Var.d);
                int actionIndex2 = motionEvent.getActionIndex();
                int pointerId2 = motionEvent.getPointerId(actionIndex2);
                float xVelocity2 = l05Var.v.getXVelocity(pointerId2);
                float yVelocity2 = l05Var.v.getYVelocity(pointerId2);
                for (int i4 = 0; i4 < pointerCount; i4++) {
                    if (i4 != actionIndex2) {
                        int pointerId3 = motionEvent.getPointerId(i4);
                        if ((l05Var.v.getYVelocity(pointerId3) * yVelocity2) + (l05Var.v.getXVelocity(pointerId3) * xVelocity2) < 0.0f) {
                            l05Var.v.clear();
                            return false;
                        }
                    }
                }
            }
        } else if (!l05Var.j) {
            float f6 = l05Var.p - f4;
            float f7 = l05Var.q - f5;
            if (l05Var.o) {
                return l05Var.g.onDoubleTapEvent(motionEvent);
            }
            if (l05Var.k) {
                int i5 = (int) (f4 - l05Var.r);
                int i6 = (int) (f5 - l05Var.s);
                int i7 = (i6 * i6) + (i5 * i5);
                if (i7 > l05Var.a) {
                    z2 = m05Var2.onScroll(l05Var.m, motionEvent, f6, f7);
                    l05Var.p = f4;
                    l05Var.q = f5;
                    l05Var.k = false;
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    c1Var.removeMessages(2);
                } else {
                    z2 = false;
                }
                if (i7 > l05Var.a) {
                    l05Var.l = false;
                }
                return z2;
            }
            if (Math.abs(f6) >= 1.0f || Math.abs(f7) >= 1.0f) {
                boolean onScroll = m05Var2.onScroll(l05Var.m, motionEvent, f6, f7);
                l05Var.p = f4;
                l05Var.q = f5;
                return onScroll;
            }
        }
        return false;
    }

    @Override // mo8
    public final boolean x(boolean z, float f, e9a e9aVar) {
        return false;
    }

    public final void x0(GroupCallMessage groupCallMessage) {
        og5 og5Var = (og5) this.b;
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        if ((R instanceof ProfileActivity) && ((ProfileActivity) R).a() == groupCallMessage.fromId) {
            og5Var.dismiss();
            return;
        }
        int B0 = og5Var.B0();
        Bundle bundle = new Bundle();
        long j = groupCallMessage.fromId;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        boolean z = true;
        if (groupCallMessage.fromId == t9f.h(og5Var.m1.a).e()) {
            bundle.putBoolean("my_profile", true);
        }
        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
        if (B0 > 0 && B0 != Integer.MAX_VALUE) {
            z = false;
        }
        R.presentFragment(profileActivity, false, z);
        og5Var.dismiss();
    }

    public final void y0() {
        whe wheVar = (whe) this.b;
        wheVar.getClass();
        try {
            hmg hmgVar = (hmg) wheVar.b;
            Parcel R = hmgVar.R();
            int i = smg.a;
            R.writeInt(0);
            hmgVar.V(R, 2);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override // mo8
    public final boolean z() {
        return false;
    }

    @Override // ue6
    public final void z0(int i, int i2) {
        ((gh9) this.b).q(i, i2);
    }

    public /* synthetic */ zd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ zd3(byte b) {
        this.a = b;
    }

    public zd3(String str, ll2 ll2Var) {
        this.a = (byte) 1;
        this.b = str;
    }

    @Override // mo8
    public final void K() {
    }

    @Override // mo8
    public final void i() {
    }

    @Override // v8a
    public final void y() {
    }

    public zd3(Context context, Uri uri) {
        this.a = (byte) 9;
        this.b = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public zd3(Context context, m05 m05Var) {
        this.a = (byte) 11;
        this.b = new l05(context, m05Var);
    }

    @Override // mo8
    public final void D(View view) {
    }

    @Override // mo8
    public final void F(View view) {
    }

    @Override // mo8
    public final void I(qo8 qo8Var) {
    }

    @Override // mo8
    public final void N(float f) {
    }

    @Override // mo8
    public final void X(View view) {
    }

    @Override // vc6
    public final void a(o2c o2cVar) {
    }

    @Override // mo8
    public final void d(long j) {
    }

    @Override // vc6
    public final void i1(TLObject tLObject) {
    }

    @Override // mo8
    public final void l(View view) {
    }

    @Override // mo8
    public final void m0(int i) {
    }

    @Override // e79
    public final Object get() {
        return this.b;
    }

    @Override // mo8
    public final void g0(int i, ArrayList arrayList) {
    }

    @Override // mo8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // mo8
    public final void i0(Canvas canvas, int i, int i2) {
    }
}
