// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zp8 implements q7, fq8, rjd, ao0, bc9, dh9, k2d, cl, b06, me9, qka, le9, z0b, tn6, ddc, cha, fb5, h9, x5d {
    public final /* synthetic */ byte a;
    public Object b;

    public zp8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new HashMap();
                break;
            case 28:
                break;
            default:
                this.b = new Paint();
                break;
        }
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        ((ly9) this.b).E0(i, i2, z);
    }

    @Override // ao0
    public final int B1() {
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                no0 no0Var = profileActivity.X5;
                return l8c.q1(profileActivity.t2(), no0Var.a(no0Var.b));
            default:
                ao0 D = D();
                ao0 E = E();
                int B1 = D != null ? D.B1() : 0;
                if (E != null) {
                    return or2.f(((e5b) this.b).a, E.B1(), B1);
                }
                return B1;
        }
    }

    @Override // dh9
    public final void C(eh9 eh9Var) {
        mh9 mh9Var = (mh9) this.b;
        FrameLayout frameLayout = mh9Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(eh9Var);
        }
        if (mh9Var.J == eh9Var) {
            mh9Var.J = null;
        }
        bi9 bi9Var = mh9Var.d;
        if (bi9Var != null) {
            bi9Var.setScanHidden(false);
        }
    }

    public final ao0 D() {
        zf7 zf7Var = ((e5b) this.b).d;
        if (zf7Var != null) {
            return zf7Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // z0b
    public final c8 D0(String str) {
        c5b c5bVar = ((a2b) this.b).h;
        return c5bVar.d(0, 0, null, str, true, true, c5bVar.q0);
    }

    public final ao0 E() {
        zf7 zf7Var;
        e5b e5bVar = (e5b) this.b;
        if (e5bVar.a >= 1.0f || (zf7Var = e5bVar.d) == null) {
            return null;
        }
        return zf7Var.getButtonsGlassColorProvider();
    }

    @Override // tn6
    public final void F(wn6 wn6Var, long j, long j2, int i) {
        switch (this.a) {
            case 21:
                break;
            default:
                df8 df8Var = (df8) wn6Var;
                a36 a36Var = (a36) this.b;
                if (a36Var.a) {
                    rn6 a = a36.a(df8Var, j, j2);
                    lr lrVar = (lr) a36Var.g;
                    lrVar.getClass();
                    lrVar.v(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
                    break;
                }
                break;
        }
    }

    @Override // ao0
    public final int F0() {
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                no0 no0Var = profileActivity.X5;
                return or2.f(profileActivity.t2(), 352321535, no0Var.a(no0Var.d));
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                int F0 = (D == null || !e5bVar.d.h()) ? 0 : D.F0();
                ao0 E = E();
                if (E != null) {
                    return or2.f(e5bVar.a, E.F0(), F0);
                }
                return F0;
        }
    }

    @Override // ddc
    public final void H(boolean z, float f) {
        ((zib) this.b).a(Boolean.FALSE, Float.valueOf(f));
    }

    @Override // ao0
    public final float J0() {
        switch (this.a) {
            case 6:
                return -1.0f;
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                ao0 E = E();
                float J0 = D != null ? D.J0() : -1.0f;
                float J02 = E != null ? E.J0() : J0;
                return (J02 < 0.0f || J0 < 0.0f) ? e5bVar.a < 0.5f ? J02 : J0 : cn.V1(J02, J0, e5bVar.a);
        }
    }

    public final void K(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            cn.r(runnable2);
        }
    }

    @Override // ao0
    public final float K0() {
        switch (this.a) {
            case 6:
                return -1.0f;
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                ao0 E = E();
                float K0 = D != null ? D.K0() : -1.0f;
                float K02 = E != null ? E.K0() : K0;
                return (K02 < 0.0f || K0 < 0.0f) ? e5bVar.a < 0.5f ? K02 : K0 : cn.V1(K02, K0, e5bVar.a);
        }
    }

    public final void L() {
        HashMap hashMap = (HashMap) this.b;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            cn.r((Runnable) ((Map.Entry) it.next()).getValue());
        }
        hashMap.clear();
    }

    public final void Q(float f) {
        lt8 lt8Var;
        switch (this.a) {
            case 2:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                if (photoViewer.J2 != null || ((lt8Var = photoViewer.j0) != null && lt8Var.y)) {
                    if (!photoViewer.L8 && photoViewer.b8.getVisibility() == 0) {
                        f = ((photoViewer.c8.getRightProgress() - photoViewer.c8.getLeftProgress()) * f) + photoViewer.c8.getLeftProgress();
                    }
                    if (photoViewer.A0() == -9223372036854775807L) {
                        photoViewer.d3 = f;
                    } else {
                        photoViewer.D1((int) (f * r4));
                    }
                    photoViewer.m2(false);
                    photoViewer.x3 = false;
                    break;
                }
                break;
            default:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
                ys8 ys8Var = secretMediaViewer.H;
                if (ys8Var != null) {
                    long U = ys8Var.U();
                    if (U != -9223372036854775807L) {
                        secretMediaViewer.H.p0((long) (f * U), false);
                    }
                    secretMediaViewer.H.g0();
                    break;
                }
                break;
        }
    }

    @Override // tn6
    public final un6 V(wn6 wn6Var, long j, long j2, IOException iOException, int i) {
        long j3;
        switch (this.a) {
            case 21:
                ((kb3) this.b).a.y(iOException);
                return bb7.y;
            default:
                df8 df8Var = (df8) wn6Var;
                un6 un6Var = bb7.y;
                a36 a36Var = (a36) this.b;
                if (a36Var.a) {
                    int i2 = iOException instanceof yu5 ? ((yu5) iOException).c : ConnectionsManager.DEFAULT_DATACENTER_ID;
                    boolean z = false;
                    if (i2 == 410) {
                        bb7 bb7Var = (bb7) a36Var.j;
                        bb7Var.getClass();
                        bb7Var.l0(null);
                        h1c h1cVar = (h1c) a36Var.i;
                        h1cVar.getClass();
                        h1cVar.h();
                        j3 = -9223372036854775807L;
                    } else {
                        j3 = 300000;
                        if (i2 == 429) {
                            List list = (List) df8Var.d.d.get("Retry-After");
                            if (list != null) {
                                try {
                                    j3 = 1000 * Long.parseLong((String) list.get(0));
                                } catch (NumberFormatException unused) {
                                    j3e.g("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                                }
                            }
                        } else {
                            ylb ylbVar = (ylb) a36Var.h;
                            if (ylbVar != null) {
                                long j4 = ylbVar.b;
                                if (j4 != -9223372036854775807L) {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                    byte b = 1;
                    if (j3 != -9223372036854775807L) {
                        h1c h1cVar2 = (h1c) a36Var.i;
                        h1cVar2.getClass();
                        h1cVar2.g(new zlb(a36Var, b), j3);
                    } else {
                        z = true;
                    }
                    ((h1c) a36Var.d).f(new ad8(this, iOException, z));
                    rn6 a = a36.a(df8Var, j, j2);
                    lr lrVar = (lr) a36Var.g;
                    lrVar.getClass();
                    lrVar.t(a, 8, iOException, z);
                }
                return un6Var;
        }
    }

    @Override // z0b
    public final c8 X1(int i, Runnable runnable, String str, boolean z, boolean z2) {
        a2b a2bVar = (a2b) this.b;
        c8 e = a2bVar.h.e(0, i, str);
        if (z) {
            int i2 = l8c.j7;
            e.d(a2bVar.d0(i2), a2bVar.d0(i2));
        }
        e.setOnClickListener(new f13(this, z2, runnable));
        return e;
    }

    @Override // x5d
    public final void a(float f) {
        z5d z5dVar = (z5d) this.b;
        View[] viewArr = z5dVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                z5dVar.G();
                z5dVar.h.put(z5dVar.f[1], viewArr[1]);
                z5dVar.removeView(viewArr[1]);
                z5dVar.F(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            z5dVar.A(z5dVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (z5dVar.H) {
            z5dVar.F(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            z5dVar.F(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            z5dVar.F(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            z5dVar.F(viewArr[0], r0.getMeasuredWidth() * f);
        }
        z5dVar.x(false);
    }

    @Override // x5d
    public final boolean b() {
        z5d z5dVar = (z5d) this.b;
        return (z5dVar.y || z5dVar.L) ? false : true;
    }

    @Override // fq8
    public final void c() {
        oq8 oq8Var = (oq8) this.b;
        oq8Var.a.j0();
        oq8Var.b.j0();
    }

    @Override // x5d
    public final void d(int i, boolean z) {
        z5d z5dVar = (z5d) this.b;
        z5dVar.H = z;
        z5dVar.d = i;
        z5dVar.K(1);
        z5dVar.z(i, z);
        View[] viewArr = z5dVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                z5dVar.F(view2, measuredWidth);
            } else {
                z5dVar.F(view2, -measuredWidth);
            }
        }
    }

    @Override // x5d
    public final void e() {
        ((z5d) this.b).q();
    }

    @Override // dh9
    public final void f(String str) {
        mh9 mh9Var = (mh9) this.b;
        if (mh9Var.getParentActivity() != null) {
            m31.u(mh9Var.getParentActivity(), str);
        }
    }

    @Override // cha
    public final int f0() {
        return ((w8c) this.b).b;
    }

    @Override // bc9
    public final void g(int i, Serializable serializable) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.b).setResultCode(i);
    }

    @Override // me9
    public final Object get() {
        switch (this.a) {
            case 15:
                return new lca(lca.d, (Context) ((v9) this.b).a, "com.google.android.datatransport.events");
            default:
                return new wta((s2b) ((le9) this.b).get());
        }
    }

    @Override // cha
    public final CharSequence getContentDescription() {
        return String.valueOf(Math.round((((w8c) this.b).a.getProgress() * r1.b) + 0.0f));
    }

    @Override // bc9
    public final void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // ao0
    public final int i() {
        zf7 zf7Var;
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                no0 no0Var = profileActivity.X5;
                return l8c.q1(profileActivity.t2(), no0Var.a(no0Var.e));
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                int i = D != null ? D.i() : 0;
                return (e5bVar.a >= 1.0f || (zf7Var = e5bVar.d) == null) ? i : or2.f(e5bVar.a, zf7Var.getButtonsGlassBackgroundColor(), i);
        }
    }

    @Override // x5d
    public final boolean j(int i) {
        r5d r5dVar = ((z5d) this.b).P;
        if (r5dVar == null) {
            return false;
        }
        return r5dVar.c(i);
    }

    @Override // fq8
    public final void k(String str) {
        ((oq8) this.b).t0(str);
    }

    @Override // ao0
    public final int k0() {
        switch (this.a) {
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                no0 no0Var = profileActivity.X5;
                return or2.f(profileActivity.t2(), 553648127, no0Var.a(no0Var.c));
            default:
                e5b e5bVar = (e5b) this.b;
                ao0 D = D();
                int k0 = (D == null || !e5bVar.d.h()) ? 0 : D.k0();
                ao0 E = E();
                if (E != null) {
                    return or2.f(e5bVar.a, E.k0(), k0);
                }
                return k0;
        }
    }

    @Override // tn6
    public final void l(wn6 wn6Var, long j, long j2, boolean z) {
        switch (this.a) {
            case 21:
                break;
            default:
                df8 df8Var = (df8) wn6Var;
                a36 a36Var = (a36) this.b;
                if (a36Var.a) {
                    rn6 a = a36.a(df8Var, j, j2);
                    lr lrVar = (lr) a36Var.g;
                    lrVar.getClass();
                    lrVar.p(a, 8, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
                    break;
                }
                break;
        }
    }

    @Override // ao0
    public final float l1() {
        switch (this.a) {
            case 6:
                return 0.0f;
            default:
                ao0 D = D();
                ao0 E = E();
                float l1 = D != null ? D.l1() : 0.0f;
                return E != null ? cn.V1(E.l1(), l1, ((e5b) this.b).a) : l1;
        }
    }

    @Override // ao0
    public final int m1() {
        switch (this.a) {
            case 6:
                return 0;
            default:
                ao0 D = D();
                ao0 E = E();
                int m1 = D != null ? D.m1() : 0;
                if (E != null) {
                    return or2.f(((e5b) this.b).a, E.m1(), m1);
                }
                return m1;
        }
    }

    @Override // cha
    public final void n(boolean z, float f) {
        ((w8c) this.b).e.L0(Math.round((r0.b * f) + 0.0f), false);
    }

    @Override // fb5
    public final long o() {
        return ((dv7) this.b).i0;
    }

    @Override // k2d
    public final void onStateChanged(boolean z, int i) {
        pn9 pn9Var = (pn9) this.b;
        if (z && pn9Var.n.S() >= 0) {
            pn9Var.x = true;
        }
        mw8 mw8Var = pn9Var.f;
        h99 h99Var = pn9Var.y;
        mw8Var.a(z, true);
        cn.r(h99Var);
        if (z) {
            cn.h3(h99Var, 16L);
        }
    }

    @Override // k2d
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
        ((b2a) this.b).u0(true);
    }

    @Override // q7
    public final void t() {
        gq8 gq8Var = (gq8) this.b;
        gq8Var.U.setText(xo6.M0(gq8Var.c0 ? 2131744899 : 2131744898, null));
        gq8Var.U.setIcon(gq8Var.c0 ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // tn6
    public final void u(wn6 wn6Var, long j, long j2) {
        boolean z;
        switch (this.a) {
            case 21:
                kb3 kb3Var = (kb3) this.b;
                synchronized (x5e.b) {
                    z = x5e.c;
                }
                if (z) {
                    kb3Var.a();
                    return;
                } else {
                    kb3Var.a.y(new IOException(new ConcurrentModificationException()));
                    return;
                }
            default:
                df8 df8Var = (df8) wn6Var;
                if (((a36) this.b).a) {
                    ylb ylbVar = (ylb) df8Var.f;
                    ylbVar.getClass();
                    a36 a36Var = (a36) this.b;
                    a36Var.h = ylbVar;
                    ((h1c) a36Var.d).f(new abb((Object) this, (Object) ylbVar, (byte) 20));
                    a36 a36Var2 = (a36) this.b;
                    Uri uri = (Uri) a36Var2.e;
                    uri.getClass();
                    Uri uri2 = ylbVar.c;
                    byte b = 0;
                    if (uri2 != null) {
                        String uri3 = uri2.toString();
                        uri = (uri3 == null || brf.a(uri3)[0] == -1) ? brf.d(uri.toString(), uri2.toString()) : uri2;
                    }
                    a36Var2.e = uri;
                    long j3 = ylbVar.b;
                    if (j3 == -9223372036854775807L) {
                        j3 = 300000;
                    }
                    h1c h1cVar = (h1c) ((a36) this.b).i;
                    h1cVar.getClass();
                    h1cVar.g(new zlb((a36) this.b, b), j3);
                    rn6 a = a36.a(df8Var, j, j2);
                    lr lrVar = (lr) ((a36) this.b).g;
                    lrVar.getClass();
                    lrVar.q(a, 8);
                    return;
                }
                return;
        }
    }

    @Override // rjd
    public final void u0(Canvas canvas, fjd fjdVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(fjdVar.j);
        paint.setAlpha(fjdVar.a);
        canvas.drawRect(fjdVar.b, paint);
    }

    @Override // x5d
    public final void x(ArrayList arrayList) {
        r5d r5dVar = ((z5d) this.b).P;
        if (r5dVar == null) {
            return;
        }
        r5dVar.a(arrayList);
    }

    @Override // ao0
    public final int y0() {
        switch (this.a) {
            case 6:
                return 0;
            default:
                ao0 D = D();
                ao0 E = E();
                int y0 = D != null ? D.y0() : 0;
                if (E != null) {
                    return or2.f(((e5b) this.b).a, E.y0(), y0);
                }
                return y0;
        }
    }

    @Override // fb5
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        ((dv7) this.b).e(i, i2, 0.0f, f, f2, matrix);
    }

    @Override // z0b
    public final void z0() {
        ((a2b) this.b).h.a(-1);
    }

    @Override // k2d
    public final void onRenderedFirstFrame() {
    }

    @Override // ddc
    public final void G() {
    }

    @Override // x5d
    public final void I() {
    }

    @Override // q7
    public final void q() {
    }

    @Override // ddc
    public final void r0() {
    }

    @Override // cha
    public final void w() {
    }

    @Override // ddc
    public final void A0(long j) {
    }

    @Override // ddc
    public final void J(float f) {
    }

    @Override // ddc
    public final void O(boolean z) {
    }

    @Override // ddc
    public final void S(float f) {
    }

    @Override // ddc
    public final void Z(long j) {
    }

    @Override // ddc
    public final void a0(boolean z) {
    }

    @Override // ddc
    public final void e0(float f) {
    }

    @Override // ddc
    public final void i0(float f) {
    }

    @Override // ddc
    public final void m(int i) {
    }

    @Override // k2d
    public final void onRenderedFirstFrame(pl plVar) {
    }

    @Override // k2d
    public final void onSeekFinished(pl plVar) {
    }

    @Override // k2d
    public final void onSeekStarted(pl plVar) {
    }

    @Override // k2d
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // ddc
    public final void p(float f) {
    }

    @Override // ddc
    public final void q0(float f) {
    }

    @Override // ddc
    public final void t0(float f) {
    }

    @Override // ddc
    public final void v(float f) {
    }

    public /* synthetic */ zp8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
    }

    @Override // ddc
    public final void P(float f, int i) {
    }

    @Override // ddc
    public final void c0(float f, int i) {
    }

    @Override // k2d
    public final void onError(m2d m2dVar, Exception exc) {
    }

    @Override // ddc
    public final void p0(float f, int i) {
    }

    @Override // ddc
    public final void x0(int i, long j) {
    }

    @Override // ddc
    public final void y(long j, boolean z) {
    }

    private final void M(wn6 wn6Var, long j, long j2, boolean z) {
    }

    private final void N(wn6 wn6Var, long j, long j2, int i) {
    }

    @Override // k2d
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
