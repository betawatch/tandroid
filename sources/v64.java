// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.media.Rating;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.EOFException;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class v64 implements uf9, zoc, le6, cq5, sd1, yp5, nj9, vz7, ak4, t58, v22, hh9, q6d, m2c, r39 {
    public Object a;

    public v64(byte b) {
        switch (b) {
            case 10:
                this.a = new s68(10);
                break;
            case 13:
                this.a = Collections.newSetFromMap(new WeakHashMap());
                break;
            case 18:
                this.a = new Bundle();
                break;
            case 27:
                this.a = new Paint(2);
                break;
            default:
                this.a = new pv4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static qe6 j0(Looper looper, Object obj, String str) {
        j7f.i(obj, "Listener must not be null");
        j7f.i(looper, "Looper must not be null");
        return new qe6(looper, obj, str);
    }

    public static void o0(String str, TreeMap treeMap) {
        String[] split = str.split(":", 2);
        if (split.length < 2) {
            return;
        }
        String trim = split[0].trim();
        String trim2 = split[1].trim();
        List list = (List) treeMap.get(trim);
        if (list == null) {
            list = new ArrayList();
            treeMap.put(trim, list);
        }
        list.add(trim2);
    }

    @Override // v22
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override // m2c
    public final void B(boolean z, float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar != null) {
            dibVar.Z = f;
            dibVar.j = true;
            tpc tpcVar = jv8Var.e;
            if (tpcVar == null || tpcVar.U() == -9223372036854775807L) {
                return;
            }
            jv8Var.m((long) (f * jv8Var.e.U()));
        }
    }

    @Override // r39
    public final void C() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        r98 r98Var = (r98) this.a;
        if (r98Var.getParentActivity() == null || (b32Var = r98Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                b32Var.Y(i);
                r98Var.J1(i);
                return;
            }
            b32Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = r98Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = r98Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            tu6 tu6Var = (tu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            pga pgaVar = new pga();
            String str = tu6Var.h;
            if (str != null) {
                pgaVar.c = str;
            } else {
                pgaVar.c = tu6Var.I;
            }
            arrayList.add(pgaVar);
            tu6Var.e();
        }
        r98Var.K1(arrayList);
    }

    @Override // sd1
    public final long D() {
        return ((yk8) this.a).getCaptionsVideoPosition();
    }

    @Override // nj9
    public final boolean E() {
        return true;
    }

    @Override // m2c
    public final void F(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.s0 = f;
        dibVar.j = true;
        jv8Var.y(true);
    }

    @Override // m2c
    public final void G(boolean z) {
        jv8 jv8Var = (jv8) this.a;
        if (jv8Var.i()) {
            jv8Var.F.getClass();
        }
        jv8Var.x(-4, z);
    }

    @Override // q6d
    public final void H(Canvas canvas, e6d e6dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(e6dVar.a);
        canvas.save();
        canvas.concat(e6dVar.c);
        canvas.drawBitmap(e6dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // m2c
    public final void I(float f, int i) {
        ArrayList arrayList;
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null || (arrayList = dibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((dib) jv8Var.d.T.get(i)).P = f;
    }

    @Override // sd1
    public final FrameLayout J() {
        return (yk8) this.a;
    }

    @Override // sd1
    public final long K() {
        return ((yk8) this.a).getCaptionsTrimEnd();
    }

    @Override // t58
    public final void K1(float f) {
        ykb ykbVar = (ykb) this.a;
        qf8.e(ykbVar.g1).k(String.valueOf(e21.a.indexOf(ykbVar.p0.getCurrentBrush())), f);
        jqb jqbVar = ykbVar.b1;
        jqbVar.c = f;
        ykbVar.y0(jqbVar, null, false);
    }

    @Override // m2c
    public final void L(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.P = f;
        jv8Var.b();
    }

    @Override // v22
    public final void M0() {
        bm.w1(((r98) this.a).fragmentView.findFocus());
    }

    @Override // ak4
    public final int N(int i) {
        return 0;
    }

    @Override // ak4
    public final void O(bk4 bk4Var, boolean z) {
        rs1 rs1Var = ((mt7) this.a).x;
        if (rs1Var != null) {
            rs1Var.E(bk4Var.a);
        }
    }

    @Override // m2c
    public final void P(long j) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.r0 = j;
        dibVar.j = true;
        jv8Var.y(true);
    }

    @Override // m2c
    public final void Q(boolean z) {
        ny9 ny9Var;
        ulb ulbVar = ((jlb) ((jv8) this.a)).D0;
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            ny9 ny9Var2 = null;
            if (!z) {
                if (ykbVar.getSelectedEntity() instanceof ny9) {
                    ulbVar.w1.x0(null, true);
                    return;
                }
                return;
            }
            if (ykbVar.getSelectedEntity() instanceof ny9) {
                return;
            }
            m58 m58Var = ulbVar.w1.s0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= m58Var.getChildCount()) {
                    ny9Var = null;
                    break;
                }
                View childAt = m58Var.getChildAt(i2);
                if (childAt instanceof ny9) {
                    ny9Var = (ny9) childAt;
                    break;
                }
                i2++;
            }
            if (ny9Var != null) {
                ykb ykbVar2 = ulbVar.w1;
                m58 m58Var2 = ykbVar2.s0;
                while (true) {
                    if (i >= m58Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = m58Var2.getChildAt(i);
                    if (childAt2 instanceof ny9) {
                        ny9Var2 = (ny9) childAt2;
                        break;
                    }
                    i++;
                }
                ykbVar2.x0(ny9Var2, true);
            }
        }
    }

    @Override // m2c
    public final void R(float f, int i) {
        ArrayList arrayList;
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null || (arrayList = dibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((dib) jv8Var.d.T.get(i)).V = f;
    }

    @Override // hh9
    public final void S(View view, boolean z) {
        if (z == ((zh8) this.a).Y && (view instanceof tg8)) {
            tg8 tg8Var = (tg8) view;
            tg8Var.y.d(tg8Var);
        }
    }

    @Override // sd1
    public final long T() {
        return ((yk8) this.a).getCaptionsTrimStart();
    }

    @Override // m2c
    public final void U(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.F = f;
        dibVar.j = true;
        jv8Var.w(true);
    }

    @Override // v22
    public final boolean U1() {
        return false;
    }

    @Override // v22
    public final boolean V() {
        return false;
    }

    @Override // sd1
    public final void W(yd1 yd1Var) {
        ((yk8) this.a).U(yd1Var);
    }

    @Override // m2c
    public final void X(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.E = f;
        dibVar.j = true;
        jv8Var.w(true);
    }

    @Override // nj9
    public final void Y() {
        xk8 xk8Var = (xk8) this.a;
        xk8Var.b.a.i();
        xk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = xk8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override // m2c
    public final void Z(float f, int i) {
        ArrayList arrayList;
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null || (arrayList = dibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((dib) jv8Var.d.T.get(i)).W = f;
    }

    @Override // m2c
    public final void a0(float f) {
        dib dibVar = ((jv8) this.a).d;
        if (dibVar == null) {
            return;
        }
        dibVar.a0 = f;
        dibVar.j = true;
    }

    @Override // ak4
    public final boolean b() {
        return !((mt7) this.a).N;
    }

    @Override // m2c
    public final void b0() {
        ((jv8) this.a).p(null);
    }

    @Override // m2c
    public final void c(int i) {
        wn2 wn2Var = ((jv8) this.a).F;
        if (wn2Var != null) {
            ArrayList arrayList = wn2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                vn2 vn2Var = (vn2) obj;
                if (vn2Var.a == i) {
                    vn2Var.b.e(true, 1.0f);
                    wn2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // hh9
    public final boolean c0(int i) {
        zh8 zh8Var = (zh8) this.a;
        iu6 iu6Var = zh8Var.K;
        return zh8Var.b.containsKey(iu6Var != null ? Integer.valueOf(((tu6) iu6Var.e.get(i)).C) : ((xu6) zh8Var.f.get(i)).B);
    }

    @Override // ak4
    public final void d() {
        ((mt7) this.a).w();
    }

    @Override // sd1
    public final void d0(long j) {
        q94 q94Var;
        PhotoViewer photoViewer = ((yk8) this.a).U1;
        tpc tpcVar = photoViewer.G2;
        if (tpcVar == null || (q94Var = tpcVar.d) == null || !q94Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
    }

    @Override // uf9
    public final void e() {
        ((yk4) this.a).j0.finish();
    }

    @Override // m2c
    public final void e0(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.t0 = f;
        dibVar.j = true;
        jv8Var.y(true);
    }

    @Override // le6
    public final void e2(int i, int i2) {
        ((y05) this.a).r1.n(i + 1, i2, null);
    }

    @Override // ak4
    public final boolean f(dk4 dk4Var) {
        return false;
    }

    @Override // m2c
    public final void f0(int i, long j) {
        ArrayList arrayList;
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null || (arrayList = dibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((dib) jv8Var.d.T.get(i)).X = j;
    }

    @Override // uf9
    public final boolean g(float f, float f2, int i, View view) {
        yk4 yk4Var = (yk4) this.a;
        if (view instanceof ioa) {
            yk4Var.f(((ioa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof loa) {
            yk4Var.f(((loa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof eoa) {
            yk4Var.f(((eoa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof mz2) {
            yk4Var.f(((mz2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof ki3) {
            if (!yk4Var.p0.u()) {
                ki3 ki3Var = (ki3) view;
                if (ki3Var.Z(f)) {
                    yk4Var.j0.w(ki3Var);
                    return true;
                }
            }
            yk4Var.f(((ki3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // sd1
    public final void g0(g74 g74Var) {
        ((yk8) this.a).m0(g74Var);
    }

    @Override // t58
    public final float get() {
        ykb ykbVar = (ykb) this.a;
        e21 currentBrush = ykbVar.p0.getCurrentBrush();
        int i = ykbVar.g1;
        return currentBrush == null ? qf8.e(i).i : qf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // uf9
    public final void h(float f) {
        ((yk4) this.a).j0.h(f);
    }

    @Override // nj9
    public final void h0() {
        ((xk8) this.a).x.setViewHidden(true);
    }

    @Override // r39
    public final void i(int i, Serializable serializable) {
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
        ((ProfileInstallReceiver) this.a).setResultCode(i);
    }

    public final void i0(StringBuilder sb, Iterator it) {
        a36 a36Var = (a36) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(a36.e(entry.getKey()));
            sb.append("=");
            sb.append(a36.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) a36Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(a36.e(entry2.getKey()));
                sb.append("=");
                sb.append(a36.e(entry2.getValue()));
            }
        }
    }

    @Override // zoc
    public final void invalidate() {
        ((tp4) this.a).o.invalidate();
    }

    @Override // m2c
    public final void j(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.u0 = f;
        dibVar.j = true;
        jv8Var.b();
    }

    @Override // ak4
    public final boolean k() {
        return false;
    }

    @Override // m2c
    public final void k0(long j) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.D = j;
        dibVar.j = true;
        jv8Var.w(true);
    }

    @Override // sd1
    public final void l(boolean z) {
        yk8 yk8Var = (yk8) this.a;
        PhotoViewer photoViewer = yk8Var.U1;
        tpc tpcVar = photoViewer.G2;
        if (tpcVar != null) {
            if (z) {
                if (tpcVar.c0()) {
                    yk8Var.T1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (yk8Var.T1) {
                yk8Var.T1 = false;
                if (photoViewer.H2 || photoViewer.T0()) {
                    return;
                }
                photoViewer.G2.g0();
            }
        }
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
    public final ViewGroup l0(Activity activity, int i) {
        boolean z;
        String str;
        fg8 fg8Var;
        am amVar;
        int i2;
        String str2;
        hg8 hg8Var = (hg8) this.a;
        ArrayList arrayList = hg8Var.B1;
        ArrayList arrayList2 = hg8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            fg8 fg8Var2 = new fg8(activity);
            TextView textView = new TextView(activity);
            fg8Var2.a = textView;
            int i3 = cyb.A6;
            int i4 = hg8.E1;
            yxb yxbVar = hg8Var.H0;
            boolean z3 = hg8Var.z1;
            ezb.X(textView, i3, yxbVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((hi6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = hi6.a0;
            fg8Var2.addView(textView, h3f.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            fg8Var2.b = textView2;
            ezb.X(textView2, cyb.t6, hg8Var.H0);
            ct8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(hi6.a0 ? 5 : 3);
            boolean z5 = hi6.a0;
            fg8Var2.addView(textView2, h3f.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            fg8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            ezb.s(imageView, cyb.g6, hg8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = hi6.a0;
            fg8Var2.addView(imageView, h3f.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            fg8Var = fg8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                fg8Var2.d = r8;
                int i5 = cyb.G6;
                int i6 = cyb.H6;
                int i7 = cyb.X5;
                r8.d(i5, i6, i7, i7);
                fg8Var2.addView(r8, h3f.d(37, 40.0f, (hi6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                fg8Var = fg8Var2;
            }
        } else {
            ?? gg8Var = new gg8(activity);
            gg8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = hg8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((am) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = hi6.d0(hg8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            ad0 ad0Var = new ad0((yxb) null);
            ad0Var.s(bm.M(30.0f));
            ad0Var.q(tL_userContact_old2);
            mf0 mf0Var = new mf0(activity);
            mf0Var.setRoundRadius(bm.M(40.0f));
            mf0Var.g(tL_userContact_old2, ad0Var);
            gg8Var.addView(mf0Var, h3f.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            ct8.w(textView3, 1, 17.0f);
            ezb.X(textView3, cyb.d5, hg8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(by2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            gg8Var.addView(textView3, h3f.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            fg8Var = gg8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                ezb.X(textView4, cyb.l5, hg8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                gg8Var.addView(textView4, h3f.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                fg8Var = gg8Var;
            }
        }
        if (z2) {
            fg8 fg8Var3 = fg8Var;
            int i8 = hg8Var.v1;
            char c = 2;
            if (i < i8 || i >= hg8Var.w1) {
                amVar = (am) arrayList.get(i - hg8Var.x1);
                int i9 = amVar.c;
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
                            i2 = "ORG".equalsIgnoreCase(amVar.a(true)) ? R.drawable.msg_work : R.drawable.msg_jobtitle;
                        }
                    }
                    i2 = R.drawable.msg_info;
                }
            } else {
                amVar = (am) arrayList2.get(i - i8);
                i2 = R.drawable.msg_calls;
            }
            boolean z7 = i != hg8Var.u1 - 1;
            fg8Var3.a.setText(amVar.c(true));
            TextView textView5 = fg8Var3.b;
            int i10 = amVar.c;
            if (i10 == 4) {
                str2 = hi6.M0(2131751746, null);
            } else if (i10 == 3) {
                str2 = hi6.M0(2131751740, null);
            } else if (i10 == 5) {
                str2 = hi6.M0(2131751762, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(amVar.a(true)) ? hi6.M0(2131751751, null) : hi6.M0(2131751750, null);
            } else {
                int indexOf = amVar.b.indexOf(58);
                if (indexOf < 0) {
                    str2 = "";
                } else {
                    String substring = amVar.b.substring(0, indexOf);
                    if (amVar.c != 20) {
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
                                substring = hi6.M0(2131746933, null);
                                break;
                            case 2:
                                substring = hi6.M0(2131746935, null);
                                break;
                            case 3:
                                substring = hi6.M0(2131746934, null);
                                break;
                            case 4:
                                substring = hi6.M0(2131746923, null);
                                break;
                            case 5:
                                substring = hi6.M0(2131746924, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = fg8Var3.d;
            if (r2 != null) {
                r2.c(amVar.d, false);
            }
            fg8Var3.c.setImageResource(i2);
            fg8Var3.e = z7;
            fg8Var3.setWillNotDraw(!z7);
        }
        return fg8Var;
    }

    @Override // le6
    public final void l1(int i, int i2) {
        ((y05) this.a).r1.q(i + 1, i2);
    }

    @Override // hh9
    public final void m(boolean z) {
        fr5 fr5Var;
        zh8 zh8Var = (zh8) this.a;
        zh8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            fr5Var = ((e) zh8Var).parentLayout;
            fr5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        zh8Var.L.i1(true);
    }

    public final void m0() {
        ((ft4) this.a).d.R();
    }

    @Override // m2c
    public final void n(float f) {
        jv8 jv8Var = (jv8) this.a;
        dib dibVar = jv8Var.d;
        if (dibVar == null) {
            return;
        }
        dibVar.G = f;
        dibVar.j = true;
        jv8Var.b();
    }

    public final void n0(d27 d27Var, i17 i17Var, ArrayList arrayList) {
        v55 v55Var = (v55) this.a;
        if (d27Var != v55Var.y || i17Var == null) {
            if (d27Var == v55Var.e) {
                if (i17Var != null) {
                    v55Var.n(v55Var.d, i17Var);
                }
                v55Var.d.n(arrayList);
                return;
            }
            return;
        }
        l27 l27Var = v55Var.x.a;
        String d = i17Var.d();
        m27 m27Var = new m27(l27Var, d, v55Var.b(l27Var, d), false);
        m27Var.i(i17Var);
        if (v55Var.d != m27Var) {
            v55Var.h(v55Var, m27Var, v55Var.y, 3, v55Var.x, arrayList);
            v55Var.x = null;
            v55Var.y = null;
        }
    }

    @Override // sd1
    public final FrameLayout o() {
        return ((yk8) this.a).U1.f0;
    }

    @Override // yp5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((bk6) this.a).m(location);
    }

    @Override // m2c
    public final void p(long j, boolean z) {
        jv8 jv8Var = (jv8) this.a;
        if (!z) {
            jv8Var.m(j);
            return;
        }
        tpc tpcVar = jv8Var.e;
        if (tpcVar != null) {
            tpcVar.p0(j, true);
            return;
        }
        if (jv8Var.i()) {
            jv8Var.F.m(j, true);
            return;
        }
        tpc tpcVar2 = jv8Var.E;
        if (tpcVar2 != null) {
            tpcVar2.p0(j, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r3.N(r9);
        r8 = r3.b;
        r3.O(6);
        r9 = r3.z();
        r10 = r9 + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r1 == (-1)) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if ((r17.g() + r9) <= r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
    
        jqd.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.f(r6, 10, r9, false);
        r6 = new fs5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final km7 p0(yd3 yd3Var, ds5 ds5Var, int i) {
        int i2;
        long j = yd3Var.c;
        s68 s68Var = (s68) this.a;
        int i3 = 0;
        km7 km7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = s68Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    yd3Var.f(s68Var.a, i6 - i7, i7, false);
                    s68Var.N(i5);
                    s68Var.M(i6);
                    if (s68Var.a() < 3) {
                        g95.k("position=", s68Var.b, ", limit=", s68Var.c);
                        return null;
                    }
                    int D = s68Var.D();
                    s68Var.b -= 3;
                    if (D != 4801587) {
                        if (qqd.a(s68Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        s68Var.O(3);
                        int A = s68Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        s68Var.c(20);
                    }
                    i4++;
                    if (i4 > i) {
                        break loop0;
                    }
                } catch (EOFException unused) {
                }
            }
            i3 += i2;
        }
        yd3Var.f = 0;
        yd3Var.a(i3, false);
        return km7Var;
    }

    @Override // sd1
    public final yxb q() {
        return ((yk8) this.a).r1;
    }

    @Override // le6
    public final void q0(int i, int i2) {
        ((y05) this.a).r1.p(i + 1, i2);
    }

    @Override // sd1
    public final yd1 r() {
        return ((yk8) this.a).W();
    }

    public final void r0(String str, Bitmap bitmap) {
        Integer num = (Integer) uz6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            gi6.j(io4.x("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // vz7
    public final ndd r1(View view, ndd nddVar) {
        bd7 bd7Var = (bd7) this.a;
        uw5 I0 = bm.I0(nddVar, false);
        bd7Var.d = I0;
        bd7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        bd7Var.F.requestLayout();
        return ndd.b;
    }

    @Override // nj9
    public final void s() {
        xk8 xk8Var = (xk8) this.a;
        xk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new sf6(xk8Var, (byte) 4)).setInterpolator(f73.h);
    }

    public final void s0(long j, String str) {
        Integer num = (Integer) uz6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            gi6.j(io4.x("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // hh9
    public final boolean t(int i) {
        return ((zh8) this.a).M.d(i) == 0;
    }

    public final void t0(String str, wb9 wb9Var) {
        Rating rating;
        float f = wb9Var.b;
        Integer num = (Integer) uz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            gi6.j(io4.x("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = wb9Var.c;
        if (rating2 == null) {
            boolean b = wb9Var.b();
            int i = wb9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        wb9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        wb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, wb9Var.a());
                        wb9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !wb9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        wb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            wb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void u0(String str, String str2) {
        Integer num = (Integer) uz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            gi6.j(io4.x("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void v0(CharSequence charSequence, String str) {
        Integer num = (Integer) uz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            gi6.j(io4.x("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public final void w0() {
        r89 r89Var = (r89) this.a;
        r89Var.getClass();
        try {
            yvd yvdVar = (yvd) r89Var.b;
            Parcel R = yvdVar.R();
            int i = jwd.a;
            R.writeInt(0);
            yvdVar.V(R, 2);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    @Override // sd1
    public final yd1 x() {
        d56 d56Var = ((yk8) this.a).A0;
        for (int i = 0; i < d56Var.getChildCount(); i++) {
            if (d56Var.getChildAt(i) instanceof yd1) {
                return (yd1) d56Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void x0() {
        r89 r89Var = (r89) this.a;
        r89Var.getClass();
        try {
            yvd yvdVar = (yvd) r89Var.b;
            Parcel R = yvdVar.R();
            int i = jwd.a;
            R.writeInt(0);
            yvdVar.V(R, 3);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    @Override // m2c
    public final void y() {
        jv8 jv8Var = (jv8) this.a;
        jv8Var.s(null, null, true);
        ulb ulbVar = ((jlb) jv8Var).D0;
        jlb jlbVar = ulbVar.Y0;
        if (jlbVar != null) {
            jlbVar.s(null, null, true);
        }
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            ykbVar.h0();
        }
        klb klbVar = ulbVar.d1;
        if (klbVar != null) {
            klbVar.setHasRoundVideo(false);
        }
        dib dibVar = ulbVar.L1;
        if (dibVar != null) {
            File file = dibVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                dibVar = ulbVar.L1;
                dibVar.o0 = null;
            }
            if (dibVar.p0 != null) {
                try {
                    new File(ulbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                ulbVar.L1.p0 = null;
            }
        }
    }

    public final void y0() {
        r89 r89Var = (r89) this.a;
        r89Var.getClass();
        try {
            yvd yvdVar = (yvd) r89Var.b;
            Parcel R = yvdVar.R();
            int i = jwd.a;
            R.writeInt(0);
            yvdVar.V(R, 1);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    @Override // le6
    public final void z(int i, int i2) {
        ((y05) this.a).r1.j(i + 1, i2 + 1);
    }

    public final void z0(yo5 yo5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((t9d) this.a).c) {
        }
        throw new f28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), yo5Var);
    }

    @Override // v22
    public final void B0() {
    }

    @Override // nj9
    public final void u() {
    }

    @Override // nj9
    public final void w() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // ak4
    public final void a(float f) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // ak4
    public final void v(int i) {
    }

    @Override // ak4
    public final void M(int i, int i2) {
    }

    public /* synthetic */ v64(Object obj) {
        this.a = obj;
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
