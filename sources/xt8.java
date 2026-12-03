// default package

import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.text.Editable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xt8 implements yl0, cib, vmc, a4a, oj, rk9, ll9, oja, kw7, jlc, yca, rna, i83, jqa, gkb, d4a, toc, WebMessageListenerBoundaryInterface, bf9 {
    public final /* synthetic */ byte a;
    public Object b;

    public xt8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT < 30) {
            this.b = new xc9((Object) view, (byte) 10);
            return;
        }
        tta ttaVar = new tta(view, (byte) 10);
        ttaVar.c = view;
        this.b = ttaVar;
    }

    @Override // vmc
    public final int A() {
        return ((zc9) this.b).C();
    }

    @Override // toc
    public final boolean B(int i) {
        noc nocVar = ((voc) this.b).M;
        if (nocVar == null) {
            return false;
        }
        return nocVar.c(i);
    }

    @Override // yl0
    public final float B0() {
        return -1.0f;
    }

    @Override // rk9
    public final void B1() {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null) {
            xn9 xn9Var = ((tn9) mo9Var).a;
            km9 km9Var = xn9Var.R3;
            if (km9Var != null) {
                km9Var.g();
            }
            xn9Var.p3.onContentChanged();
        }
    }

    @Override // cib
    public final void C(long j, int i, va8 va8Var) {
        tv8 tv8Var = (tv8) this.b;
        int i2 = ProfileStoriesView.t0;
        tv8Var.f(true, false);
        va8Var.run();
    }

    @Override // oja
    public final boolean D() {
        switch (this.a) {
            case 11:
                if (ol.D3()) {
                    ((nw9) this.b).J.k(0L, 33, null, null, null, null);
                    break;
                }
                break;
            default:
                ((StickersActivity) this.b).e0();
                break;
        }
        return true;
    }

    @Override // yca
    public final void E() {
        cda cdaVar = (cda) this.b;
        HashMap hashMap = cdaVar.n;
        cdaVar.getNotificationCenter().k(ds7.R0, new HashMap(hashMap));
        hashMap.clear();
    }

    @Override // rk9
    public final yrb E0() {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null) {
            return ((tn9) mo9Var).a.getTextSelectionHelper();
        }
        return null;
    }

    @Override // ll9
    public final boolean F(ml9 ml9Var) {
        return false;
    }

    @Override // i83
    public final boolean H() {
        return true;
    }

    @Override // rna
    public final void I() {
        ((by5) this.b).k();
    }

    @Override // rna
    public final a8 J(String str) {
        a8 g = ((by5) this.b).g();
        g.setText(str);
        return g;
    }

    @Override // vmc
    public final int K() {
        zc9 zc9Var = (zc9) this.b;
        return zc9Var.m - zc9Var.D();
    }

    @Override // toc
    public final void L(ArrayList arrayList) {
        noc nocVar = ((voc) this.b).M;
        if (nocVar == null) {
            return;
        }
        nocVar.a(arrayList);
    }

    @Override // rk9
    public final void L0(CharSequence charSequence) {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null) {
            tn9 tn9Var = (tn9) mo9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            tn9Var.a.B4(charSequence.toString());
        }
    }

    @Override // yca
    public final void N(Location location) {
        cda cdaVar = (cda) this.b;
        TLRPC.TL_messageMediaGeo tL_messageMediaGeo = new TLRPC.TL_messageMediaGeo();
        TLRPC.TL_geoPoint tL_geoPoint = new TLRPC.TL_geoPoint();
        tL_messageMediaGeo.geo = tL_geoPoint;
        tL_geoPoint.lat = ol.c0(location.getLatitude());
        tL_messageMediaGeo.geo._long = ol.c0(location.getLongitude());
        HashMap hashMap = cdaVar.n;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            s87 s87Var = (s87) ((Map.Entry) it.next()).getValue();
            cdaVar.q0(ada.d(tL_messageMediaGeo, s87.B0(s87Var.k), s87Var, null, null, null, true, 0));
        }
        hashMap.clear();
    }

    @Override // ll9
    public final void O(Editable editable) {
        ((yq9) this.b).g();
    }

    @Override // ll9
    public final void P(ml9 ml9Var) {
        jl0 jl0Var;
        yq9 yq9Var = (yq9) this.b;
        wq9 wq9Var = yq9Var.s;
        if (wq9Var == null || (jl0Var = yq9Var.a) == null) {
            return;
        }
        xn9 xn9Var = ((en9) wq9Var).a;
        ArrayList arrayList = xn9Var.t3;
        long j = jl0Var.t;
        if (j != 0) {
            int i = -1;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((jl0) arrayList.get(i2)).k.contains(Long.valueOf(j))) {
                    i = i2;
                }
            }
            if (i >= 0) {
                km9 km9Var = xn9Var.R3;
                if (km9Var != null) {
                    km9Var.d();
                }
                jl0 jl0Var2 = new jl0(new TL_iv.pageBlockParagraph(), 0, 0);
                ArrayList arrayList2 = jl0Var.k;
                ArrayList arrayList3 = jl0Var2.k;
                arrayList3.addAll(arrayList2);
                if (!arrayList3.isEmpty()) {
                    ig4.v(1, arrayList3);
                }
                arrayList.add(i + 1, jl0Var2);
                xn9Var.A4();
                xn9Var.g3.O(false);
                km9 km9Var2 = xn9Var.R3;
                if (km9Var2 != null) {
                    km9Var2.h();
                }
                xn9Var.post(new rm9(xn9Var, jl0Var2, (byte) 26));
            }
        }
    }

    @Override // i83
    public final long Q() {
        return 0L;
    }

    @Override // yl0
    public final int Q1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        lm0 lm0Var = profileActivity.M5;
        return wtb.p1(profileActivity.f2(), lm0Var.a(lm0Var.e));
    }

    @Override // vmc
    public final View R(int i) {
        return ((zc9) this.b).q(i);
    }

    @Override // ll9
    public final boolean S(boolean z) {
        return false;
    }

    @Override // rk9
    public final xrb S0() {
        return (oo9) this.b;
    }

    @Override // vmc
    public final int T(View view) {
        return zc9.x(view) + ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).rightMargin;
    }

    @Override // yl0
    public final int V() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        lm0 lm0Var = profileActivity.M5;
        return lo2.f(profileActivity.f2(), 553648127, lm0Var.a(lm0Var.c));
    }

    @Override // i83
    public final long W(long j) {
        return 1L;
    }

    @Override // rna
    public final a8 X(int i, Runnable runnable, String str, boolean z, boolean z2) {
        by5 by5Var = (by5) this.b;
        int A = by5Var.A();
        by5Var.b(i, str, new rv6((Object) runnable, z2, (Object) by5Var, (byte) 22), z);
        View z3 = by5Var.z(A);
        if (z3 instanceof a8) {
            return (a8) z3;
        }
        return null;
    }

    @Override // i83
    public final long Y(long j, long j2) {
        return 1L;
    }

    @Override // rk9
    public final jl0 Y0() {
        return ((oo9) this.b).a;
    }

    public final void Z() {
        wf9 wf9Var = ((yf9) this.b).d;
        if (wf9Var != null) {
            vf9 vf9Var = wf9Var.s;
            if (vf9Var != null) {
                wf9Var.cancelRunnable(vf9Var);
                wf9Var.s = null;
            }
            vf9 vf9Var2 = new vf9(wf9Var, (byte) 2);
            wf9Var.s = vf9Var2;
            wf9Var.postRunnable(vf9Var2, 1L);
        }
    }

    @Override // toc, ui4
    public final void a(float f) {
        voc vocVar = (voc) this.b;
        View[] viewArr = vocVar.e;
        if (f == 1.0f) {
            if (viewArr[1] != null) {
                vocVar.F();
                vocVar.h.put(vocVar.f[1], viewArr[1]);
                vocVar.removeView(viewArr[1]);
                vocVar.E(viewArr[0], 0.0f);
                viewArr[1] = null;
            }
            vocVar.z(vocVar.b);
            return;
        }
        View view = viewArr[1];
        if (view == null) {
            return;
        }
        if (vocVar.E) {
            vocVar.E(view, (1.0f - f) * viewArr[0].getMeasuredWidth());
            vocVar.E(viewArr[0], (-r0.getMeasuredWidth()) * f);
        } else {
            vocVar.E(view, (1.0f - f) * (-viewArr[0].getMeasuredWidth()));
            vocVar.E(viewArr[0], r0.getMeasuredWidth() * f);
        }
        vocVar.w(false);
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        ied iedVar = (ied) ((qed) obj).k();
        fqb fqbVar = (fqb) this.b;
        Parcel c = iedVar.c();
        mdd.b(c, fqbVar);
        try {
            iedVar.b.transact(1, c, null, 1);
            c.recycle();
            taskCompletionSource.setResult(null);
        } catch (Throwable th) {
            c.recycle();
            throw th;
        }
    }

    @Override // toc, ui4
    public final boolean b() {
        voc vocVar = (voc) this.b;
        return (vocVar.y || vocVar.I) ? false : true;
    }

    public final tga b0(JSONObject jSONObject) {
        kha gl2Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            gl2Var = new wgf((byte) 17);
        } else {
            gl2Var = new gl2((byte) 26);
        }
        return gl2Var.t0((qaf) this.b, jSONObject);
    }

    @Override // toc
    public final void c(int i, boolean z) {
        voc vocVar = (voc) this.b;
        vocVar.E = z;
        vocVar.d = i;
        vocVar.J(1);
        vocVar.y(i, z);
        View[] viewArr = vocVar.e;
        View view = viewArr[0];
        int measuredWidth = view != null ? view.getMeasuredWidth() : 0;
        View view2 = viewArr[1];
        if (view2 != null) {
            if (z) {
                vocVar.E(view2, measuredWidth);
            } else {
                vocVar.E(view2, -measuredWidth);
            }
        }
    }

    public final void c0(od9 od9Var, v59 v59Var, v59 v59Var2) {
        int i;
        int i2;
        boolean z;
        od9 U;
        int i3;
        RecyclerView recyclerView = (RecyclerView) this.b;
        recyclerView.b.l(od9Var);
        recyclerView.h(od9Var);
        od9Var.q(false);
        rra rraVar = (rra) recyclerView.d0;
        rraVar.getClass();
        int i4 = v59Var.b;
        int i5 = v59Var.c;
        View view = od9Var.a;
        if (v59Var2 == null) {
            i2 = view.getLeft();
            i = view.getTop();
        } else {
            int i6 = v59Var2.b;
            i = v59Var2.c;
            i2 = i6;
        }
        if (od9Var.j() || (i4 == i2 && i5 == i)) {
            int i7 = od9Var.h;
            int i8 = -1;
            if (i7 != -1) {
                for (int i9 = 0; i9 < recyclerView.getChildCount(); i9++) {
                    View childAt = recyclerView.getChildAt(i9);
                    if (childAt != null && (U = recyclerView.U(childAt)) != null && !U.j() && (i3 = U.h) >= 0 && i3 < i7 && i3 > i8) {
                        i8 = i3;
                    }
                }
            }
            od9Var.i = (od9Var.h - i8) + (i8 * 1000);
            rraVar.s(od9Var, v59Var);
            z = true;
        } else {
            view.layout(i2, i, view.getWidth() + i2, view.getHeight() + i);
            z = rraVar.r(od9Var, v59Var, i4, i5, i2, i);
        }
        if (z) {
            recyclerView.p0();
        }
    }

    @Override // toc
    public final void d() {
        ((voc) this.b).p();
    }

    @Override // jqa
    public final float d0() {
        int h;
        switch (this.a) {
            case 19:
                h = ch0.h(((e5b) this.b).c0);
                break;
            default:
                h = ch0.h(((onb) this.b).c0);
                break;
        }
        return z00.d(9.66f, h, 0);
    }

    @Override // rk9
    public final boolean d1() {
        mo9 mo9Var = ((oo9) this.b).H;
        return mo9Var != null && ((tn9) mo9Var).a.c5();
    }

    @Override // rk9, ll9
    public final void e(ml9 ml9Var) {
        switch (this.a) {
            case 9:
                mo9 mo9Var = ((oo9) this.b).H;
                if (mo9Var != null) {
                    xn9 xn9Var = ((tn9) mo9Var).a;
                    xn9Var.p4(ml9Var);
                    xn9Var.p3.g(ml9Var, true);
                    break;
                }
                break;
            default:
                wq9 wq9Var = ((yq9) this.b).s;
                if (wq9Var != null) {
                    xn9 xn9Var2 = ((en9) wq9Var).a;
                    xn9Var2.p4(ml9Var);
                    xn9Var2.p3.g(ml9Var, true);
                    break;
                }
                break;
        }
    }

    public final void e0(od9 od9Var) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        zc9 zc9Var = recyclerView.y;
        View view = od9Var.a;
        dj2 dj2Var = recyclerView.b;
        n17 n17Var = zc9Var.a;
        fw8 fw8Var = (fw8) n17Var.b;
        int indexOfChild = ((RecyclerView) fw8Var.b).indexOfChild(view);
        if (indexOfChild >= 0) {
            if (((oi2) n17Var.c).A(indexOfChild)) {
                n17Var.C0(view);
            }
            fw8Var.V(indexOfChild);
        }
        dj2Var.h(view);
    }

    @Override // i83
    public final long f(long j) {
        return 0L;
    }

    @Override // rk9
    public final void f2() {
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var != null) {
            ((tn9) mo9Var).a.d4();
        }
    }

    @Override // a4a
    public final void g(float f) {
        hk9 hk9Var = (hk9) this.b;
        s87 s87Var = hk9Var.Q;
        if (s87Var == null) {
            return;
        }
        s87Var.b0 = f;
        MediaController.y().j0(hk9Var.Q, f);
    }

    @Override // d4a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // ll9
    public final boolean h() {
        return false;
    }

    @Override // jqa
    public final int h0() {
        switch (this.a) {
            case 19:
                return ((e5b) this.b).d0;
            default:
                return ((onb) this.b).d0;
        }
    }

    @Override // a4a
    public final void i(float f) {
        s87 s87Var = ((hk9) this.b).Q;
        if (s87Var == null) {
            return;
        }
        s87Var.b0 = f;
    }

    @Override // d4a
    public final int i0() {
        return 0;
    }

    @Override // i83
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override // cib
    public final boolean m(long j, int i, int i2, int i3, dib dibVar) {
        ImageReceiver imageReceiver;
        r09 r09Var;
        r09 r09Var2;
        dibVar.b = null;
        dibVar.c = null;
        tv8 tv8Var = (tv8) this.b;
        qv8 qv8Var = tv8Var.h;
        ArrayList arrayList = tv8Var.x;
        if (tv8Var.O < 0.2f) {
            dibVar.b = qv8Var.getImageReceiver();
            dibVar.c = null;
            dibVar.a = qv8Var;
            dibVar.h = 0.0f;
            dibVar.i = ol.q.y;
            dibVar.g = (View) tv8Var.getParent();
            dibVar.d = tv8Var.E;
            dibVar.n = true;
            return true;
        }
        int i4 = 0;
        while (true) {
            if (i4 >= arrayList.size()) {
                imageReceiver = null;
                r09Var = null;
                r09Var2 = null;
                break;
            }
            r09 r09Var3 = (r09) arrayList.get(i4);
            if (r09Var3.e < 1.0f || r09Var3.a != i2) {
                i4++;
            } else {
                int i5 = i4 - 1;
                int i6 = i4 - 2;
                r09 d = ProfileStoriesView.d(i5 >= 0 ? (r09) arrayList.get(i5) : null, i6 >= 0 ? (r09) arrayList.get(i6) : null, r09Var3);
                imageReceiver = r09Var3.b;
                r09Var2 = d;
                r09Var = r09Var3;
            }
        }
        if (imageReceiver == null) {
            return false;
        }
        dibVar.c = imageReceiver;
        dibVar.b = null;
        dibVar.a = tv8Var;
        dibVar.h = 0.0f;
        dibVar.i = ol.q.y;
        dibVar.g = (View) tv8Var.getParent();
        if (r09Var == null || r09Var2 == null) {
            dibVar.f = null;
            return true;
        }
        dibVar.f = new eh(this, new RectF(r09Var.m), r09Var, new RectF(r09Var2.m), r09Var2);
        return true;
    }

    @Override // yl0
    public final int m0() {
        return 0;
    }

    @Override // yl0
    public final float m1() {
        return 0.0f;
    }

    @Override // d4a
    public final void n(boolean z, float f) {
        mwb mwbVar = (mwb) this.b;
        mwbVar.n1 = f;
        mwbVar.p1();
    }

    @Override // i83
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // rk9
    public final void o1(int i, int i2) {
        km9 km9Var;
        mo9 mo9Var = ((oo9) this.b).H;
        if (mo9Var == null || (km9Var = ((tn9) mo9Var).a.R3) == null) {
            return;
        }
        km9Var.f(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z, InvocationHandler invocationHandler2) {
        dy dyVar;
        dy dyVar2;
        WebMessageBoundaryInterface webMessageBoundaryInterface = (WebMessageBoundaryInterface) nz0.a(WebMessageBoundaryInterface.class, invocationHandler);
        InvocationHandler[] ports = webMessageBoundaryInterface.getPorts();
        fw8[] fw8VarArr = new fw8[ports.length];
        for (int i = 0; i < ports.length; i++) {
            InvocationHandler invocationHandler3 = ports[i];
            fw8 fw8Var = new fw8((byte) 23);
            fw8Var.b = (WebMessagePortBoundaryInterface) nz0.a(WebMessagePortBoundaryInterface.class, invocationHandler3);
            fw8VarArr[i] = fw8Var;
        }
        if (s5d.a.b()) {
            WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) nz0.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
            int type = webMessagePayloadBoundaryInterface.getType();
            if (type == 0) {
                dyVar = new dy(webMessagePayloadBoundaryInterface.getAsString());
            } else {
                if (type != 1) {
                    dyVar2 = null;
                    if (dyVar2 == null) {
                        JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) nz0.a(JsReplyProxyBoundaryInterface.class, invocationHandler2);
                        ((o5d) this.b).j(webView, dyVar2, uri, z, (yy5) jsReplyProxyBoundaryInterface.getOrCreatePeer(new tk(jsReplyProxyBoundaryInterface, (byte) 2)));
                        return;
                    }
                    return;
                }
                dyVar = new dy(webMessagePayloadBoundaryInterface.getAsArrayBuffer());
            }
        } else {
            dyVar = new dy(webMessageBoundaryInterface.getData());
        }
        dyVar2 = dyVar;
        if (dyVar2 == null) {
        }
    }

    @Override // jlc
    public final void onRenderedFirstFrame() {
        ol.d3(new e1a(this, (byte) 6));
    }

    @Override // jlc
    public final void onStateChanged(boolean z, int i) {
        u3a u3aVar = (u3a) this.b;
        if (i == 4) {
            u3aVar.dismiss();
        } else {
            ol.r(u3aVar.a0);
            ol.e3(u3aVar.a0, 16L);
        }
    }

    @Override // jlc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        switch (this.a) {
            case 12:
                eu5 I0 = ol.I0(d9dVar, false);
                vz9 vz9Var = (vz9) this.b;
                vz9Var.w.setPadding(I0.a, I0.b, I0.c, I0.d);
                vz9Var.s.requestLayout();
                break;
            default:
                izb izbVar = (izb) this.b;
                eu5 g = d9dVar.a.g(519);
                izbVar.n = g;
                izbVar.c.setPadding(g.a, g.b, g.c, g.d);
                izbVar.b.requestLayout();
                break;
        }
        return d9d.b;
    }

    @Override // yl0
    public final int p1() {
        return 0;
    }

    @Override // rk9
    public final void q() {
        oo9 oo9Var = (oo9) this.b;
        mo9 mo9Var = oo9Var.H;
        if (mo9Var != null) {
            ((tn9) mo9Var).a.a4(oo9Var.a);
        }
    }

    @Override // vmc
    public final int r(View view) {
        return zc9.w(view) - ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).leftMargin;
    }

    @Override // ll9
    public final void s(ml9 ml9Var, int i, int i2) {
        wq9 wq9Var;
        yrb textSelectionHelper;
        yq9 yq9Var = (yq9) this.b;
        if (yq9Var.x || i == i2 || (wq9Var = yq9Var.s) == null || (textSelectionHelper = ((en9) wq9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        ml9Var.post(new f01((Object) this, (Object) ml9Var, i2, (Object) textSelectionHelper, i, (byte) 4));
    }

    @Override // jqa
    public final void t(boolean z) {
        switch (this.a) {
            case 19:
                e5b e5bVar = (e5b) this.b;
                cn0 cn0Var = e5bVar.Z;
                if (cn0Var != null) {
                    cn0Var.a(z, true);
                }
                u45 u45Var = e5bVar.s;
                if (u45Var != null) {
                    u45Var.invalidate();
                    break;
                }
                break;
            default:
                onb onbVar = (onb) this.b;
                cn0 cn0Var2 = onbVar.Z;
                if (cn0Var2 != null) {
                    cn0Var2.a(z, true);
                }
                u45 u45Var2 = onbVar.s;
                if (u45Var2 != null) {
                    u45Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // oja
    public final void u() {
        switch (this.a) {
            case 11:
                break;
            default:
                ((StickersActivity) this.b).e0();
                break;
        }
    }

    @Override // i83
    public final w79 v(long j) {
        return (w79) this.b;
    }

    @Override // yl0
    public final int v0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        lm0 lm0Var = profileActivity.M5;
        return lo2.f(profileActivity.f2(), 352321535, lm0Var.a(lm0Var.d));
    }

    @Override // i83
    public final long w(long j, long j2) {
        return 0L;
    }

    @Override // yl0
    public final float x0() {
        return -1.0f;
    }

    @Override // yl0
    public final int x1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        lm0 lm0Var = profileActivity.M5;
        return wtb.p1(profileActivity.f2(), lm0Var.a(lm0Var.b));
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        gm9 gm9Var = (gm9) this.b;
        gm9Var.w0(i, i2, z);
        sa7 sa7Var = gm9Var.P0;
        if (sa7Var != null) {
            sa7Var.g();
            gm9Var.P0 = null;
        }
    }

    @Override // ll9
    public final boolean z(ml9 ml9Var) {
        return false;
    }

    @Override // jlc
    public final void onRenderedFirstFrame(bk bkVar) {
    }

    private final void a0() {
    }

    @Override // ll9
    public final void G() {
    }

    @Override // toc
    public final void U() {
    }

    @Override // d4a
    public final void x() {
    }

    @Override // ll9
    public final void M(CharSequence charSequence) {
    }

    @Override // cib
    public final void j(boolean z) {
    }

    @Override // jlc
    public final void onSeekFinished(bk bkVar) {
    }

    @Override // jlc
    public final void onSeekStarted(bk bkVar) {
    }

    @Override // jlc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public /* synthetic */ xt8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public xt8(byte b) {
        this.a = b;
        switch (b) {
            case 25:
                break;
            default:
                this.b = new lpf((byte) 17);
                break;
        }
    }

    @Override // i83
    public final long k(long j, long j2) {
        return j2;
    }

    @Override // jlc
    public final void onError(llc llcVar, Exception exc) {
    }

    @Override // ll9
    public final void p(int i, int i2) {
    }

    @Override // jlc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
    }
}
