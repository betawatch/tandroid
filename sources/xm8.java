// default package

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.profileinstaller.ProfileInstallReceiver;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class xm8 implements vv7, pkc, pi8, fz8, c49, gj, nq5, ykc, m19, dna, ml0, zia, o18, qp6, o3a, f2a, fc8, me9, icd {
    public final /* synthetic */ byte a;
    public final Object b;

    public xm8(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.b = new SparseArray();
                break;
            default:
                this.b = new ArrayList();
                break;
        }
    }

    @Override // pi8
    public final TextureView B() {
        return null;
    }

    @Override // f2a
    public final void C(tg3 tg3Var) {
        y4c y4cVar = ((u4c) this.b).w0;
        HashSet hashSet = y4c.s1;
        y4cVar.Q0(tg3Var);
    }

    @Override // icd
    public final void C0(int i) {
        udd uddVar = (udd) this.b;
        ReentrantLock reentrantLock = uddVar.o;
        reentrantLock.lock();
        try {
            if (uddVar.n) {
                uddVar.n = false;
                uddVar.b.C0(i);
                uddVar.m = null;
                uddVar.l = null;
            } else {
                uddVar.n = true;
                uddVar.d.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // fz8
    public final void D() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // o18
    public final void F(float f) {
        ((m8b) this.b).setOutlineWidth(f);
    }

    @Override // zia
    public final boolean G() {
        h31 k = ((xza) this.b).j().k(false);
        k.u = true;
        k.j();
        return true;
    }

    @Override // dna
    public final void J() {
        ((foa) this.b).J.a(-1);
    }

    @Override // ml0
    public final int K1() {
        s57 s57Var;
        uqa uqaVar = (uqa) this.b;
        ml0 h = h();
        int K1 = h != null ? h.K1() : 0;
        return (uqaVar.a >= 1.0f || (s57Var = uqaVar.d) == null) ? K1 : yn2.f(uqaVar.a, s57Var.getButtonsGlassBackgroundColor(), K1);
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
        ((jp9) this.b).u0(true);
    }

    @Override // dna
    public final a8 M(String str) {
        sqa sqaVar = ((foa) this.b).J;
        return sqaVar.d(0, 0, null, str, true, true, sqaVar.n0);
    }

    public void T() {
        View view;
        View view2 = (View) this.b;
        if (view2 != null) {
            if (view2.isInEditMode() || view2.onCheckIsTextEditor()) {
                view2.requestFocus();
                view = view2;
            } else {
                view = view2.getRootView().findFocus();
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view == null || !view.hasWindowFocus()) {
                return;
            }
            view.post(new uc(view, (byte) 7));
        }
    }

    @Override // ml0
    public final int V() {
        uqa uqaVar = (uqa) this.b;
        ml0 h = h();
        int V = (h == null || !uqaVar.d.g()) ? 0 : h.V();
        ml0 l = l();
        if (l != null) {
            return yn2.f(uqaVar.a, l.V(), V);
        }
        return V;
    }

    @Override // qp6
    public final void a(int i, m53 m53Var, long j, int i2) {
        ((MediaCodec) this.b).queueSecureInputBuffer(i, 0, m53Var.i, j, i2);
    }

    @Override // me9
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        idd iddVar = (idd) ((ybd) obj).k();
        xbd xbdVar = (xbd) this.b;
        Parcel c = iddVar.c();
        ocd.b(c, xbdVar);
        try {
            iddVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override // qp6
    public final void b(int i, int i2, int i3, long j) {
        ((MediaCodec) this.b).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // c49
    public final void c(String str) {
        l49 l49Var = (l49) this.b;
        if (l49Var.getParentActivity() != null) {
            y01.u(l49Var.getParentActivity(), str);
        }
    }

    @Override // pi8
    public final void c0(z77 z77Var) {
        px8 px8Var = ((ProfileActivity) this.b).n0;
        if (px8Var == null || !px8Var.a) {
            return;
        }
        px8Var.L.e(true, 0.0f);
        px8Var.invalidate();
    }

    @Override // fc8
    public final void d(ArrayList arrayList) {
        dn2 dn2Var = (dn2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            nca ncaVar = (nca) arrayList.get(0);
            if (ncaVar.c != null) {
                dn2Var.f = new File(ud4.A(4), Utilities.b.nextInt() + ".jpg");
                Point c1 = gl.c1();
                Bitmap G = hq5.G(ncaVar.c, null, (float) c1.x, (float) c1.y, true);
                G.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) dn2Var.f));
                ((h1d) dn2Var.e).b((File) dn2Var.f, G, true);
            }
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    @Override // dna
    public final a8 e0(int i, Runnable runnable, String str, boolean z, boolean z2) {
        foa foaVar = (foa) this.b;
        a8 e = foaVar.J.e(0, i, str);
        if (z) {
            int i2 = etb.p7;
            e.d(foaVar.c0(i2), foaVar.c0(i2));
        }
        e.setOnClickListener(new lx2(this, z2, runnable));
        return e;
    }

    @Override // fz8
    public final void f(int i, Serializable serializable) {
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

    @Override // f2a
    public final void finish() {
        Point point = gl.q;
        if (point.x > point.y) {
            ((u4c) this.b).w0.finishPreviewFragment();
        }
    }

    @Override // ykc
    public final void g(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ng8 ng8Var = secretMediaViewer.E;
        if (ng8Var != null) {
            long U = ng8Var.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
            secretMediaViewer.E.g0();
        }
    }

    @Override // ml0
    public final int g0() {
        ml0 h = h();
        ml0 l = l();
        int g0 = h != null ? h.g0() : 0;
        if (l != null) {
            return yn2.f(((uqa) this.b).a, l.g0(), g0);
        }
        return g0;
    }

    @Override // ml0
    public final float g1() {
        ml0 h = h();
        ml0 l = l();
        float g1 = h != null ? h.g1() : 0.0f;
        return l != null ? gl.S1(l.g1(), g1, ((uqa) this.b).a) : g1;
    }

    @Override // n19
    public final Object get() {
        return new xfa((yoa) ((m19) this.b).get());
    }

    @Override // o3a
    public final CharSequence getContentDescription() {
        vtb vtbVar = (vtb) this.b;
        return String.valueOf(Math.round((vtbVar.b.getProgress() * (vtbVar.e - r0)) + vtbVar.d));
    }

    public final ml0 h() {
        s57 s57Var = ((uqa) this.b).d;
        if (s57Var != null) {
            return s57Var.getMenuGlassColorProvider();
        }
        return null;
    }

    @Override // ml0
    public final int h1() {
        ml0 h = h();
        ml0 l = l();
        int h1 = h != null ? h.h1() : 0;
        if (l != null) {
            return yn2.f(((uqa) this.b).a, l.h1(), h1);
        }
        return h1;
    }

    @Override // ykc
    public final void i(float f) {
        SecretMediaViewer secretMediaViewer = (SecretMediaViewer) this.b;
        ng8 ng8Var = secretMediaViewer.E;
        if (ng8Var != null) {
            ng8Var.f0();
            long U = secretMediaViewer.E.U();
            if (U != -9223372036854775807L) {
                secretMediaViewer.E.p0((long) (f * U), false);
            }
        }
    }

    @Override // c49
    public final void j(d49 d49Var) {
        l49 l49Var = (l49) this.b;
        FrameLayout frameLayout = l49Var.f;
        if (frameLayout != null) {
            frameLayout.removeView(d49Var);
        }
        if (l49Var.G == d49Var) {
            l49Var.G = null;
        }
        z49 z49Var = l49Var.d;
        if (z49Var != null) {
            z49Var.setScanHidden(false);
        }
    }

    @Override // o3a
    public final int j0() {
        vtb vtbVar = (vtb) this.b;
        return vtbVar.e - vtbVar.d;
    }

    @Override // icd
    public final void j1(Bundle bundle) {
        udd uddVar = (udd) this.b;
        ReentrantLock reentrantLock = uddVar.o;
        reentrantLock.lock();
        try {
            uddVar.m = zt2.f;
            uddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // f2a
    public final void k(float f) {
        Point point = gl.q;
        if (point.x > point.y) {
            ((u4c) this.b).w0.movePreviewFragment(f);
        }
    }

    public final ml0 l() {
        s57 s57Var;
        uqa uqaVar = (uqa) this.b;
        if (uqaVar.a >= 1.0f || (s57Var = uqaVar.d) == null) {
            return null;
        }
        return s57Var.getButtonsGlassColorProvider();
    }

    public final void m(StringBuilder sb) {
        sb.append(((Boolean) nf4.m(1, (ArrayList) this.b)).booleanValue() ? "</ol>" : "</ul>");
    }

    @Override // o3a
    public final void n(boolean z, float f) {
        vtb vtbVar = (vtb) this.b;
        vtbVar.r.D0(Math.round(((vtbVar.e - r0) * f) + vtbVar.d));
    }

    @Override // pi8
    public final void o(z77 z77Var) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        profileActivity.a.M0(true);
        zv8 zv8Var = profileActivity.O;
        if (zv8Var != null && zv8Var.getCurrentListView() != null) {
            profileActivity.O.getCurrentListView().M0(true);
        }
        profileActivity.d1.setBackgroundColor(yn2.f(0.1f, profileActivity.Y1(profileActivity.Z4.f), etb.v0(etb.a7, profileActivity.A0)));
    }

    @Override // pkc
    public final void onError(rkc rkcVar, Exception exc) {
        byte b = this.a;
    }

    @Override // pkc
    public final void onRenderedFirstFrame() {
        byte b = this.a;
    }

    @Override // pkc
    public final void onSeekFinished(tj tjVar) {
        byte b = this.a;
    }

    @Override // pkc
    public final void onSeekStarted(tj tjVar) {
        byte b = this.a;
    }

    @Override // pkc
    public final void onStateChanged(boolean z, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                er8 er8Var = (er8) obj;
                rkc rkcVar = er8Var.y;
                if (rkcVar != null) {
                    boolean c0 = rkcVar.c0();
                    dr8 dr8Var = er8Var.N;
                    if (!c0) {
                        gl.r(dr8Var);
                        break;
                    } else {
                        gl.d3(dr8Var);
                        break;
                    }
                }
                break;
            default:
                oa9 oa9Var = (oa9) obj;
                if (z && oa9Var.n.S() >= 0) {
                    oa9Var.x = true;
                }
                ck8 ck8Var = oa9Var.f;
                v89 v89Var = oa9Var.y;
                ck8Var.a(z, true);
                gl.r(v89Var);
                if (z) {
                    gl.e3(v89Var, 16L);
                    break;
                }
                break;
        }
    }

    @Override // pkc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        byte b = this.a;
        return false;
    }

    @Override // pkc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        byte b = this.a;
    }

    @Override // pkc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 1:
                ju9 ju9Var = ((er8) this.b).x;
                if (ju9Var != null) {
                    float f2 = i / i2;
                    if (Math.abs(ju9Var.A0 - f2) >= 1.0E-4f) {
                        ju9Var.A0 = f2;
                        ju9Var.requestLayout();
                        break;
                    }
                }
                break;
        }
    }

    @Override // fc8
    public final void p() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((dn2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void q(StringBuilder sb) {
        while (!((ArrayList) this.b).isEmpty()) {
            m(sb);
        }
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        an8 an8Var = (an8) this.b;
        kt5 g = f8dVar.a.g(519);
        an8Var.r = g;
        an8Var.d.setPadding(g.a, g.b, g.c, g.d);
        an8Var.c.requestLayout();
        return f8d.b;
    }

    public final umc r(Class cls) {
        String str;
        String a;
        mj2 a2 = md9.a(cls);
        is9 is9Var = (is9) this.b;
        Map map = mj2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = t1e.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = t1e.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return is9Var.q(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        te6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // ml0
    public final int r1() {
        ml0 h = h();
        ml0 l = l();
        int r1 = h != null ? h.r1() : 0;
        if (l != null) {
            return yn2.f(((uqa) this.b).a, l.r1(), r1);
        }
        return r1;
    }

    public void s() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // qp6
    public final void setParameters(Bundle bundle) {
        ((MediaCodec) this.b).setParameters(bundle);
    }

    public final boolean t() {
        jcd jcdVar = ((wbd) this.b).d;
        return jcdVar != null && jcdVar.g();
    }

    @Override // ml0
    public final int u0() {
        uqa uqaVar = (uqa) this.b;
        ml0 h = h();
        int u0 = (h == null || !uqaVar.d.g()) ? 0 : h.u0();
        ml0 l = l();
        if (l != null) {
            return yn2.f(uqaVar.a, l.u0(), u0);
        }
        return u0;
    }

    @Override // icd
    public final void v(zt2 zt2Var) {
        udd uddVar = (udd) this.b;
        ReentrantLock reentrantLock = uddVar.o;
        reentrantLock.lock();
        try {
            uddVar.m = zt2Var;
            uddVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ml0
    public final float w0() {
        uqa uqaVar = (uqa) this.b;
        ml0 h = h();
        ml0 l = l();
        float w0 = h != null ? h.w0() : -1.0f;
        float w02 = l != null ? l.w0() : w0;
        return (w02 < 0.0f || w0 < 0.0f) ? uqaVar.a < 0.5f ? w02 : w0 : gl.S1(w02, w0, uqaVar.a);
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        ((rl9) this.b).w0(i, i2, z);
    }

    @Override // ml0
    public final float y0() {
        uqa uqaVar = (uqa) this.b;
        ml0 h = h();
        ml0 l = l();
        float y0 = h != null ? h.y0() : -1.0f;
        float y02 = l != null ? l.y0() : y0;
        return (y02 < 0.0f || y0 < 0.0f) ? uqaVar.a < 0.5f ? y02 : y0 : gl.S1(y02, y0, uqaVar.a);
    }

    @Override // pkc
    public final void onRenderedFirstFrame(tj tjVar) {
        byte b = this.a;
    }

    @Override // o18
    public final float get() {
        return ((m8b) this.b).G;
    }

    private final void A() {
    }

    private final void H() {
    }

    @Override // qp6
    public final void e() {
    }

    @Override // qp6
    public final void flush() {
    }

    @Override // qp6
    public final void shutdown() {
    }

    @Override // qp6
    public final void start() {
    }

    @Override // zia
    public final void w() {
    }

    @Override // o3a
    public final void x() {
    }

    private final void E(tj tjVar) {
    }

    private final void I(tj tjVar) {
    }

    private final void K(tj tjVar) {
    }

    private final void N(tj tjVar) {
    }

    private final void O(tj tjVar) {
    }

    private final void P(tj tjVar) {
    }

    private final void Q(SurfaceTexture surfaceTexture) {
    }

    private final void R(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ xm8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xm8(ymc ymcVar, xmc xmcVar) {
        this(ymcVar, xmcVar, g33.b);
        this.a = (byte) 24;
        ymcVar.getClass();
    }

    public xm8(ymc ymcVar, xmc xmcVar, i33 i33Var) {
        this.a = (byte) 24;
        ymcVar.getClass();
        xmcVar.getClass();
        i33Var.getClass();
        this.b = new is9(ymcVar, xmcVar, i33Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public xm8(ir4 ir4Var) {
        this(ir4Var.f(), ir4Var.c(), ir4Var.d());
        this.a = (byte) 24;
        ir4Var.getClass();
    }

    private final void u(rkc rkcVar, Exception exc) {
    }

    private final void z(rkc rkcVar, Exception exc) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }

    private final void S(int i, int i2, float f, int i3) {
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
