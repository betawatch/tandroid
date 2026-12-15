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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class w64 implements vf9, bpc, me6, dq5, sd1, zp5, oj9, wz7, bk4, u58, v22, ih9, s6d, o2c, s39 {
    public Object a;

    public w64(byte b) {
        switch (b) {
            case 10:
                this.a = new t68(10);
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
                this.a = new qv4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static re6 j0(Looper looper, Object obj, String str) {
        l7f.i(obj, "Listener must not be null");
        l7f.i(looper, "Looper must not be null");
        return new re6(looper, obj, str);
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

    @Override // o2c
    public final void B(boolean z, float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar != null) {
            gibVar.Z = f;
            gibVar.j = true;
            vpc vpcVar = kv8Var.e;
            if (vpcVar == null || vpcVar.U() == -9223372036854775807L) {
                return;
            }
            kv8Var.m((long) (f * kv8Var.e.U()));
        }
    }

    @Override // s39
    public final void C() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        s98 s98Var = (s98) this.a;
        if (s98Var.getParentActivity() == null || (b32Var = s98Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                b32Var.Y(i);
                s98Var.J1(i);
                return;
            }
            b32Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = s98Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = s98Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            uu6 uu6Var = (uu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            qga qgaVar = new qga();
            String str = uu6Var.h;
            if (str != null) {
                qgaVar.c = str;
            } else {
                qgaVar.c = uu6Var.I;
            }
            arrayList.add(qgaVar);
            uu6Var.e();
        }
        s98Var.K1(arrayList);
    }

    @Override // sd1
    public final long D() {
        return ((zk8) this.a).getCaptionsVideoPosition();
    }

    @Override // oj9
    public final boolean E() {
        return true;
    }

    @Override // o2c
    public final void F(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.s0 = f;
        gibVar.j = true;
        kv8Var.y(true);
    }

    @Override // o2c
    public final void G(boolean z) {
        kv8 kv8Var = (kv8) this.a;
        if (kv8Var.i()) {
            kv8Var.F.getClass();
        }
        kv8Var.x(-4, z);
    }

    @Override // s6d
    public final void H(Canvas canvas, g6d g6dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(g6dVar.a);
        canvas.save();
        canvas.concat(g6dVar.c);
        canvas.drawBitmap(g6dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // o2c
    public final void I(float f, int i) {
        ArrayList arrayList;
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null || (arrayList = gibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((gib) kv8Var.d.T.get(i)).P = f;
    }

    @Override // sd1
    public final FrameLayout J() {
        return (zk8) this.a;
    }

    @Override // sd1
    public final long K() {
        return ((zk8) this.a).getCaptionsTrimEnd();
    }

    @Override // u58
    public final void K1(float f) {
        blb blbVar = (blb) this.a;
        rf8.e(blbVar.g1).k(String.valueOf(e21.a.indexOf(blbVar.p0.getCurrentBrush())), f);
        nqb nqbVar = blbVar.b1;
        nqbVar.c = f;
        blbVar.y0(nqbVar, null, false);
    }

    @Override // o2c
    public final void L(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.P = f;
        kv8Var.b();
    }

    @Override // v22
    public final void M0() {
        bm.w1(((s98) this.a).fragmentView.findFocus());
    }

    @Override // bk4
    public final int N(int i) {
        return 0;
    }

    @Override // bk4
    public final void O(ck4 ck4Var, boolean z) {
        rs1 rs1Var = ((nt7) this.a).x;
        if (rs1Var != null) {
            rs1Var.E(ck4Var.a);
        }
    }

    @Override // o2c
    public final void P(long j) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.r0 = j;
        gibVar.j = true;
        kv8Var.y(true);
    }

    @Override // o2c
    public final void Q(boolean z) {
        oy9 oy9Var;
        xlb xlbVar = ((mlb) ((kv8) this.a)).D0;
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            oy9 oy9Var2 = null;
            if (!z) {
                if (blbVar.getSelectedEntity() instanceof oy9) {
                    xlbVar.w1.x0(null, true);
                    return;
                }
                return;
            }
            if (blbVar.getSelectedEntity() instanceof oy9) {
                return;
            }
            n58 n58Var = xlbVar.w1.s0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= n58Var.getChildCount()) {
                    oy9Var = null;
                    break;
                }
                View childAt = n58Var.getChildAt(i2);
                if (childAt instanceof oy9) {
                    oy9Var = (oy9) childAt;
                    break;
                }
                i2++;
            }
            if (oy9Var != null) {
                blb blbVar2 = xlbVar.w1;
                n58 n58Var2 = blbVar2.s0;
                while (true) {
                    if (i >= n58Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = n58Var2.getChildAt(i);
                    if (childAt2 instanceof oy9) {
                        oy9Var2 = (oy9) childAt2;
                        break;
                    }
                    i++;
                }
                blbVar2.x0(oy9Var2, true);
            }
        }
    }

    @Override // o2c
    public final void R(float f, int i) {
        ArrayList arrayList;
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null || (arrayList = gibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((gib) kv8Var.d.T.get(i)).V = f;
    }

    @Override // ih9
    public final void S(View view, boolean z) {
        if (z == ((ai8) this.a).Y && (view instanceof ug8)) {
            ug8 ug8Var = (ug8) view;
            ug8Var.y.d(ug8Var);
        }
    }

    @Override // sd1
    public final long T() {
        return ((zk8) this.a).getCaptionsTrimStart();
    }

    @Override // o2c
    public final void U(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.F = f;
        gibVar.j = true;
        kv8Var.w(true);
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
        ((zk8) this.a).U(yd1Var);
    }

    @Override // o2c
    public final void X(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.E = f;
        gibVar.j = true;
        kv8Var.w(true);
    }

    @Override // oj9
    public final void Y() {
        yk8 yk8Var = (yk8) this.a;
        yk8Var.b.a.i();
        yk8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = yk8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override // o2c
    public final void Z(float f, int i) {
        ArrayList arrayList;
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null || (arrayList = gibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((gib) kv8Var.d.T.get(i)).W = f;
    }

    @Override // o2c
    public final void a0(float f) {
        gib gibVar = ((kv8) this.a).d;
        if (gibVar == null) {
            return;
        }
        gibVar.a0 = f;
        gibVar.j = true;
    }

    @Override // bk4
    public final boolean b() {
        return !((nt7) this.a).N;
    }

    @Override // o2c
    public final void b0() {
        ((kv8) this.a).p(null);
    }

    @Override // o2c
    public final void c(int i) {
        wn2 wn2Var = ((kv8) this.a).F;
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

    @Override // ih9
    public final boolean c0(int i) {
        ai8 ai8Var = (ai8) this.a;
        ju6 ju6Var = ai8Var.K;
        return ai8Var.b.containsKey(ju6Var != null ? Integer.valueOf(((uu6) ju6Var.e.get(i)).C) : ((yu6) ai8Var.f.get(i)).B);
    }

    @Override // bk4
    public final void d() {
        ((nt7) this.a).w();
    }

    @Override // sd1
    public final void d0(long j) {
        r94 r94Var;
        PhotoViewer photoViewer = ((zk8) this.a).U1;
        vpc vpcVar = photoViewer.G2;
        if (vpcVar == null || (r94Var = vpcVar.d) == null || !r94Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
    }

    @Override // vf9
    public final void e() {
        ((zk4) this.a).j0.finish();
    }

    @Override // o2c
    public final void e0(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.t0 = f;
        gibVar.j = true;
        kv8Var.y(true);
    }

    @Override // me6
    public final void e2(int i, int i2) {
        ((z05) this.a).r1.n(i + 1, i2, null);
    }

    @Override // bk4
    public final boolean f(ek4 ek4Var) {
        return false;
    }

    @Override // o2c
    public final void f0(int i, long j) {
        ArrayList arrayList;
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null || (arrayList = gibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((gib) kv8Var.d.T.get(i)).X = j;
    }

    @Override // vf9
    public final boolean g(float f, float f2, int i, View view) {
        zk4 zk4Var = (zk4) this.a;
        if (view instanceof joa) {
            zk4Var.f(((joa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof moa) {
            zk4Var.f(((moa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof foa) {
            zk4Var.f(((foa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof mz2) {
            zk4Var.f(((mz2) view).getMessageObject(), view, 0);
            return true;
        }
        if (view instanceof ki3) {
            if (!zk4Var.p0.u()) {
                ki3 ki3Var = (ki3) view;
                if (ki3Var.Z(f)) {
                    zk4Var.j0.w(ki3Var);
                    return true;
                }
            }
            zk4Var.f(((ki3) view).getMessage(), view, 0);
        }
        return true;
    }

    @Override // sd1
    public final void g0(h74 h74Var) {
        ((zk8) this.a).m0(h74Var);
    }

    @Override // u58
    public final float get() {
        blb blbVar = (blb) this.a;
        e21 currentBrush = blbVar.p0.getCurrentBrush();
        int i = blbVar.g1;
        return currentBrush == null ? rf8.e(i).i : rf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // vf9
    public final void h(float f) {
        ((zk4) this.a).j0.h(f);
    }

    @Override // oj9
    public final void h0() {
        ((yk8) this.a).x.setViewHidden(true);
    }

    @Override // s39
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
        b36 b36Var = (b36) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(b36.e(entry.getKey()));
            sb.append("=");
            sb.append(b36.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) b36Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(b36.e(entry2.getKey()));
                sb.append("=");
                sb.append(b36.e(entry2.getValue()));
            }
        }
    }

    @Override // bpc
    public final void invalidate() {
        ((up4) this.a).o.invalidate();
    }

    @Override // o2c
    public final void j(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.u0 = f;
        gibVar.j = true;
        kv8Var.b();
    }

    @Override // bk4
    public final boolean k() {
        return false;
    }

    @Override // o2c
    public final void k0(long j) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.D = j;
        gibVar.j = true;
        kv8Var.w(true);
    }

    @Override // sd1
    public final void l(boolean z) {
        zk8 zk8Var = (zk8) this.a;
        PhotoViewer photoViewer = zk8Var.U1;
        vpc vpcVar = photoViewer.G2;
        if (vpcVar != null) {
            if (z) {
                if (vpcVar.c0()) {
                    zk8Var.T1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (zk8Var.T1) {
                zk8Var.T1 = false;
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
        gg8 gg8Var;
        am amVar;
        int i2;
        String str2;
        ig8 ig8Var = (ig8) this.a;
        ArrayList arrayList = ig8Var.B1;
        ArrayList arrayList2 = ig8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            gg8 gg8Var2 = new gg8(activity);
            TextView textView = new TextView(activity);
            gg8Var2.a = textView;
            int i3 = eyb.A6;
            int i4 = ig8.E1;
            ayb aybVar = ig8Var.H0;
            boolean z3 = ig8Var.z1;
            gzb.X(textView, i3, aybVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((ii6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = ii6.a0;
            gg8Var2.addView(textView, j3f.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            gg8Var2.b = textView2;
            gzb.X(textView2, eyb.t6, ig8Var.H0);
            dt8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(ii6.a0 ? 5 : 3);
            boolean z5 = ii6.a0;
            gg8Var2.addView(textView2, j3f.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            gg8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            gzb.s(imageView, eyb.g6, ig8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = ii6.a0;
            gg8Var2.addView(imageView, j3f.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            gg8Var = gg8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                gg8Var2.d = r8;
                int i5 = eyb.G6;
                int i6 = eyb.H6;
                int i7 = eyb.X5;
                r8.d(i5, i6, i7, i7);
                gg8Var2.addView(r8, j3f.d(37, 40.0f, (ii6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                gg8Var = gg8Var2;
            }
        } else {
            ?? hg8Var = new hg8(activity);
            hg8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = ig8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((am) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = ii6.d0(ig8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            ad0 ad0Var = new ad0((ayb) null);
            ad0Var.s(bm.M(30.0f));
            ad0Var.q(tL_userContact_old2);
            mf0 mf0Var = new mf0(activity);
            mf0Var.setRoundRadius(bm.M(40.0f));
            mf0Var.g(tL_userContact_old2, ad0Var);
            hg8Var.addView(mf0Var, j3f.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            dt8.w(textView3, 1, 17.0f);
            gzb.X(textView3, eyb.d5, ig8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(by2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            hg8Var.addView(textView3, j3f.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            gg8Var = hg8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                gzb.X(textView4, eyb.l5, ig8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                hg8Var.addView(textView4, j3f.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                gg8Var = hg8Var;
            }
        }
        if (z2) {
            gg8 gg8Var3 = gg8Var;
            int i8 = ig8Var.v1;
            char c = 2;
            if (i < i8 || i >= ig8Var.w1) {
                amVar = (am) arrayList.get(i - ig8Var.x1);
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
            boolean z7 = i != ig8Var.u1 - 1;
            gg8Var3.a.setText(amVar.c(true));
            TextView textView5 = gg8Var3.b;
            int i10 = amVar.c;
            if (i10 == 4) {
                str2 = ii6.M0(2131751746, null);
            } else if (i10 == 3) {
                str2 = ii6.M0(2131751740, null);
            } else if (i10 == 5) {
                str2 = ii6.M0(2131751762, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(amVar.a(true)) ? ii6.M0(2131751751, null) : ii6.M0(2131751750, null);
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
                                substring = ii6.M0(2131746933, null);
                                break;
                            case 2:
                                substring = ii6.M0(2131746935, null);
                                break;
                            case 3:
                                substring = ii6.M0(2131746934, null);
                                break;
                            case 4:
                                substring = ii6.M0(2131746923, null);
                                break;
                            case 5:
                                substring = ii6.M0(2131746924, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = gg8Var3.d;
            if (r2 != null) {
                r2.c(amVar.d, false);
            }
            gg8Var3.c.setImageResource(i2);
            gg8Var3.e = z7;
            gg8Var3.setWillNotDraw(!z7);
        }
        return gg8Var;
    }

    @Override // me6
    public final void l1(int i, int i2) {
        ((z05) this.a).r1.q(i + 1, i2);
    }

    @Override // ih9
    public final void m(boolean z) {
        gr5 gr5Var;
        ai8 ai8Var = (ai8) this.a;
        ai8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            gr5Var = ((e) ai8Var).parentLayout;
            gr5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        ai8Var.L.i1(true);
    }

    public final void m0() {
        ((gt4) this.a).d.R();
    }

    @Override // o2c
    public final void n(float f) {
        kv8 kv8Var = (kv8) this.a;
        gib gibVar = kv8Var.d;
        if (gibVar == null) {
            return;
        }
        gibVar.G = f;
        gibVar.j = true;
        kv8Var.b();
    }

    public final void n0(e27 e27Var, j17 j17Var, ArrayList arrayList) {
        w55 w55Var = (w55) this.a;
        if (e27Var != w55Var.y || j17Var == null) {
            if (e27Var == w55Var.e) {
                if (j17Var != null) {
                    w55Var.n(w55Var.d, j17Var);
                }
                w55Var.d.n(arrayList);
                return;
            }
            return;
        }
        m27 m27Var = w55Var.x.a;
        String d = j17Var.d();
        n27 n27Var = new n27(m27Var, d, w55Var.b(m27Var, d), false);
        n27Var.i(j17Var);
        if (w55Var.d != n27Var) {
            w55Var.h(w55Var, n27Var, w55Var.y, 3, w55Var.x, arrayList);
            w55Var.x = null;
            w55Var.y = null;
        }
    }

    @Override // sd1
    public final FrameLayout o() {
        return ((zk8) this.a).U1.f0;
    }

    @Override // zp5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ck6) this.a).m(location);
    }

    @Override // o2c
    public final void p(long j, boolean z) {
        kv8 kv8Var = (kv8) this.a;
        if (!z) {
            kv8Var.m(j);
            return;
        }
        vpc vpcVar = kv8Var.e;
        if (vpcVar != null) {
            vpcVar.p0(j, true);
            return;
        }
        if (kv8Var.i()) {
            kv8Var.F.m(j, true);
            return;
        }
        vpc vpcVar2 = kv8Var.E;
        if (vpcVar2 != null) {
            vpcVar2.p0(j, false);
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
    
        lqd.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.f(r6, 10, r9, false);
        r6 = new gs5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lm7 p0(yd3 yd3Var, es5 es5Var, int i) {
        int i2;
        long j = yd3Var.c;
        t68 t68Var = (t68) this.a;
        int i3 = 0;
        lm7 lm7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = t68Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    yd3Var.f(t68Var.a, i6 - i7, i7, false);
                    t68Var.N(i5);
                    t68Var.M(i6);
                    if (t68Var.a() < 3) {
                        h95.k("position=", t68Var.b, ", limit=", t68Var.c);
                        return null;
                    }
                    int D = t68Var.D();
                    t68Var.b -= 3;
                    if (D != 4801587) {
                        if (sqd.a(t68Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        t68Var.O(3);
                        int A = t68Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        t68Var.c(20);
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
        return lm7Var;
    }

    @Override // sd1
    public final ayb q() {
        return ((zk8) this.a).r1;
    }

    @Override // me6
    public final void q0(int i, int i2) {
        ((z05) this.a).r1.p(i + 1, i2);
    }

    @Override // sd1
    public final yd1 r() {
        return ((zk8) this.a).W();
    }

    public final void r0(String str, Bitmap bitmap) {
        Integer num = (Integer) vz6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        cd7 cd7Var = (cd7) this.a;
        vw5 I0 = bm.I0(pddVar, false);
        cd7Var.d = I0;
        cd7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        cd7Var.F.requestLayout();
        return pdd.b;
    }

    @Override // oj9
    public final void s() {
        yk8 yk8Var = (yk8) this.a;
        yk8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new tf6(yk8Var, (byte) 4)).setInterpolator(f73.h);
    }

    public final void s0(long j, String str) {
        Integer num = (Integer) vz6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // ih9
    public final boolean t(int i) {
        return ((ai8) this.a).M.d(i) == 0;
    }

    public final void t0(String str, xb9 xb9Var) {
        Rating rating;
        float f = xb9Var.b;
        Integer num = (Integer) vz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = xb9Var.c;
        if (rating2 == null) {
            boolean b = xb9Var.b();
            int i = xb9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        xb9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        xb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, xb9Var.a());
                        xb9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !xb9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        xb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            xb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void u0(String str, String str2) {
        Integer num = (Integer) vz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void v0(CharSequence charSequence, String str) {
        Integer num = (Integer) vz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            hi6.j(jo4.x("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public final void w0() {
        s89 s89Var = (s89) this.a;
        s89Var.getClass();
        try {
            awd awdVar = (awd) s89Var.b;
            Parcel R = awdVar.R();
            int i = lwd.a;
            R.writeInt(0);
            awdVar.V(R, 2);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override // sd1
    public final yd1 x() {
        e56 e56Var = ((zk8) this.a).A0;
        for (int i = 0; i < e56Var.getChildCount(); i++) {
            if (e56Var.getChildAt(i) instanceof yd1) {
                return (yd1) e56Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void x0() {
        s89 s89Var = (s89) this.a;
        s89Var.getClass();
        try {
            awd awdVar = (awd) s89Var.b;
            Parcel R = awdVar.R();
            int i = lwd.a;
            R.writeInt(0);
            awdVar.V(R, 3);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override // o2c
    public final void y() {
        kv8 kv8Var = (kv8) this.a;
        kv8Var.s(null, null, true);
        xlb xlbVar = ((mlb) kv8Var).D0;
        mlb mlbVar = xlbVar.Y0;
        if (mlbVar != null) {
            mlbVar.s(null, null, true);
        }
        blb blbVar = xlbVar.w1;
        if (blbVar != null) {
            blbVar.h0();
        }
        nlb nlbVar = xlbVar.d1;
        if (nlbVar != null) {
            nlbVar.setHasRoundVideo(false);
        }
        gib gibVar = xlbVar.L1;
        if (gibVar != null) {
            File file = gibVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                gibVar = xlbVar.L1;
                gibVar.o0 = null;
            }
            if (gibVar.p0 != null) {
                try {
                    new File(xlbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                xlbVar.L1.p0 = null;
            }
        }
    }

    public final void y0() {
        s89 s89Var = (s89) this.a;
        s89Var.getClass();
        try {
            awd awdVar = (awd) s89Var.b;
            Parcel R = awdVar.R();
            int i = lwd.a;
            R.writeInt(0);
            awdVar.V(R, 1);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    @Override // me6
    public final void z(int i, int i2) {
        ((z05) this.a).r1.j(i + 1, i2 + 1);
    }

    public final void z0(zo5 zo5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((v9d) this.a).c) {
        }
        throw new g28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), zo5Var);
    }

    @Override // v22
    public final void B0() {
    }

    @Override // oj9
    public final void u() {
    }

    @Override // oj9
    public final void w() {
    }

    @Override // v22
    public final void T0(Object obj) {
    }

    @Override // bk4
    public final void a(float f) {
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
    }

    @Override // bk4
    public final void v(int i) {
    }

    @Override // bk4
    public final void M(int i, int i2) {
    }

    public /* synthetic */ w64(Object obj) {
        this.a = obj;
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
