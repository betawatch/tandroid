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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class w64 implements xf9, dpc, oe6, fq5, sd1, bq5, qj9, yz7, bk4, w58, v22, kh9, u6d, q2c, u39 {
    public Object a;

    public w64(byte b) {
        switch (b) {
            case 10:
                this.a = new v68(10);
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
                this.a = new sv4(5, 1.0f, false, (byte) 0);
                break;
        }
    }

    public static te6 j0(Looper looper, Object obj, String str) {
        n7f.i(obj, "Listener must not be null");
        n7f.i(looper, "Looper must not be null");
        return new te6(looper, obj, str);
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

    @Override // q2c
    public final void B(boolean z, float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar != null) {
            iibVar.Z = f;
            iibVar.j = true;
            xpc xpcVar = mv8Var.e;
            if (xpcVar == null || xpcVar.U() == -9223372036854775807L) {
                return;
            }
            mv8Var.m((long) (f * mv8Var.e.U()));
        }
    }

    @Override // u39
    public final void C() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        b32 b32Var;
        u98 u98Var = (u98) this.a;
        if (u98Var.getParentActivity() == null || (b32Var = u98Var.S0) == null) {
            return;
        }
        if (i != 8) {
            if (i != 7) {
                b32Var.Y(i);
                u98Var.J1(i);
                return;
            }
            b32Var.W(true);
        }
        HashMap<Object, Object> selectedPhotos = u98Var.S0.p1.getSelectedPhotos();
        ArrayList<Object> selectedPhotosOrder = u98Var.S0.p1.getSelectedPhotosOrder();
        if (selectedPhotos.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < selectedPhotosOrder.size(); i4++) {
            wu6 wu6Var = (wu6) selectedPhotos.get(selectedPhotosOrder.get(i4));
            sga sgaVar = new sga();
            String str = wu6Var.h;
            if (str != null) {
                sgaVar.c = str;
            } else {
                sgaVar.c = wu6Var.I;
            }
            arrayList.add(sgaVar);
            wu6Var.e();
        }
        u98Var.K1(arrayList);
    }

    @Override // sd1
    public final long D() {
        return ((bl8) this.a).getCaptionsVideoPosition();
    }

    @Override // qj9
    public final boolean E() {
        return true;
    }

    @Override // q2c
    public final void F(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.s0 = f;
        iibVar.j = true;
        mv8Var.y(true);
    }

    @Override // q2c
    public final void G(boolean z) {
        mv8 mv8Var = (mv8) this.a;
        if (mv8Var.i()) {
            mv8Var.F.getClass();
        }
        mv8Var.x(-4, z);
    }

    @Override // u6d
    public final void H(Canvas canvas, i6d i6dVar) {
        Paint paint = (Paint) this.a;
        paint.setAlpha(i6dVar.a);
        canvas.save();
        canvas.concat(i6dVar.c);
        canvas.drawBitmap(i6dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // q2c
    public final void I(float f, int i) {
        ArrayList arrayList;
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null || (arrayList = iibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((iib) mv8Var.d.T.get(i)).P = f;
    }

    @Override // sd1
    public final FrameLayout J() {
        return (bl8) this.a;
    }

    @Override // sd1
    public final long K() {
        return ((bl8) this.a).getCaptionsTrimEnd();
    }

    @Override // w58
    public final void K1(float f) {
        dlb dlbVar = (dlb) this.a;
        tf8.e(dlbVar.g1).k(String.valueOf(e21.a.indexOf(dlbVar.p0.getCurrentBrush())), f);
        pqb pqbVar = dlbVar.b1;
        pqbVar.c = f;
        dlbVar.y0(pqbVar, null, false);
    }

    @Override // q2c
    public final void L(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.P = f;
        mv8Var.b();
    }

    @Override // v22
    public final void M0() {
        bm.w1(((u98) this.a).fragmentView.findFocus());
    }

    @Override // bk4
    public final int N(int i) {
        return 0;
    }

    @Override // bk4
    public final void O(ck4 ck4Var, boolean z) {
        rs1 rs1Var = ((pt7) this.a).x;
        if (rs1Var != null) {
            rs1Var.E(ck4Var.a);
        }
    }

    @Override // q2c
    public final void P(long j) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.r0 = j;
        iibVar.j = true;
        mv8Var.y(true);
    }

    @Override // q2c
    public final void Q(boolean z) {
        qy9 qy9Var;
        zlb zlbVar = ((olb) ((mv8) this.a)).D0;
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            qy9 qy9Var2 = null;
            if (!z) {
                if (dlbVar.getSelectedEntity() instanceof qy9) {
                    zlbVar.w1.x0(null, true);
                    return;
                }
                return;
            }
            if (dlbVar.getSelectedEntity() instanceof qy9) {
                return;
            }
            p58 p58Var = zlbVar.w1.s0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= p58Var.getChildCount()) {
                    qy9Var = null;
                    break;
                }
                View childAt = p58Var.getChildAt(i2);
                if (childAt instanceof qy9) {
                    qy9Var = (qy9) childAt;
                    break;
                }
                i2++;
            }
            if (qy9Var != null) {
                dlb dlbVar2 = zlbVar.w1;
                p58 p58Var2 = dlbVar2.s0;
                while (true) {
                    if (i >= p58Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = p58Var2.getChildAt(i);
                    if (childAt2 instanceof qy9) {
                        qy9Var2 = (qy9) childAt2;
                        break;
                    }
                    i++;
                }
                dlbVar2.x0(qy9Var2, true);
            }
        }
    }

    @Override // q2c
    public final void R(float f, int i) {
        ArrayList arrayList;
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null || (arrayList = iibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((iib) mv8Var.d.T.get(i)).V = f;
    }

    @Override // kh9
    public final void S(View view, boolean z) {
        if (z == ((ci8) this.a).Y && (view instanceof wg8)) {
            wg8 wg8Var = (wg8) view;
            wg8Var.y.d(wg8Var);
        }
    }

    @Override // sd1
    public final long T() {
        return ((bl8) this.a).getCaptionsTrimStart();
    }

    @Override // q2c
    public final void U(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.F = f;
        iibVar.j = true;
        mv8Var.w(true);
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
        ((bl8) this.a).U(yd1Var);
    }

    @Override // q2c
    public final void X(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.E = f;
        iibVar.j = true;
        mv8Var.w(true);
    }

    @Override // qj9
    public final void Y() {
        al8 al8Var = (al8) this.a;
        al8Var.b.a.i();
        al8Var.x.setViewHidden(false);
        PhotoViewer photoViewer = al8Var.L;
        Drawable[] drawableArr = PhotoViewer.f9;
        photoViewer.g2(true, true);
    }

    @Override // q2c
    public final void Z(float f, int i) {
        ArrayList arrayList;
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null || (arrayList = iibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((iib) mv8Var.d.T.get(i)).W = f;
    }

    @Override // q2c
    public final void a0(float f) {
        iib iibVar = ((mv8) this.a).d;
        if (iibVar == null) {
            return;
        }
        iibVar.a0 = f;
        iibVar.j = true;
    }

    @Override // bk4
    public final boolean b() {
        return !((pt7) this.a).N;
    }

    @Override // q2c
    public final void b0() {
        ((mv8) this.a).p(null);
    }

    @Override // q2c
    public final void c(int i) {
        wn2 wn2Var = ((mv8) this.a).F;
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

    @Override // kh9
    public final boolean c0(int i) {
        ci8 ci8Var = (ci8) this.a;
        lu6 lu6Var = ci8Var.K;
        return ci8Var.b.containsKey(lu6Var != null ? Integer.valueOf(((wu6) lu6Var.e.get(i)).C) : ((av6) ci8Var.f.get(i)).B);
    }

    @Override // bk4
    public final void d() {
        ((pt7) this.a).w();
    }

    @Override // sd1
    public final void d0(long j) {
        r94 r94Var;
        PhotoViewer photoViewer = ((bl8) this.a).U1;
        xpc xpcVar = photoViewer.G2;
        if (xpcVar == null || (r94Var = xpcVar.d) == null || !r94Var.c0()) {
            return;
        }
        photoViewer.G2.o0(j);
    }

    @Override // xf9
    public final void e() {
        ((zk4) this.a).j0.finish();
    }

    @Override // q2c
    public final void e0(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.t0 = f;
        iibVar.j = true;
        mv8Var.y(true);
    }

    @Override // oe6
    public final void e2(int i, int i2) {
        ((b15) this.a).r1.n(i + 1, i2, null);
    }

    @Override // bk4
    public final boolean f(ek4 ek4Var) {
        return false;
    }

    @Override // q2c
    public final void f0(int i, long j) {
        ArrayList arrayList;
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null || (arrayList = iibVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((iib) mv8Var.d.T.get(i)).X = j;
    }

    @Override // xf9
    public final boolean g(float f, float f2, int i, View view) {
        zk4 zk4Var = (zk4) this.a;
        if (view instanceof loa) {
            zk4Var.f(((loa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof ooa) {
            zk4Var.f(((ooa) view).getMessage(), view, 0);
            return true;
        }
        if (view instanceof hoa) {
            zk4Var.f(((hoa) view).getMessage(), view, 0);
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
        ((bl8) this.a).m0(h74Var);
    }

    @Override // w58
    public final float get() {
        dlb dlbVar = (dlb) this.a;
        e21 currentBrush = dlbVar.p0.getCurrentBrush();
        int i = dlbVar.g1;
        return currentBrush == null ? tf8.e(i).i : tf8.e(i).f(String.valueOf(e21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override // xf9
    public final void h(float f) {
        ((zk4) this.a).j0.h(f);
    }

    @Override // qj9
    public final void h0() {
        ((al8) this.a).x.setViewHidden(true);
    }

    @Override // u39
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
        d36 d36Var = (d36) this.a;
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(d36.e(entry.getKey()));
            sb.append("=");
            sb.append(d36.e(entry.getValue()));
            while (it.hasNext()) {
                sb.append((CharSequence) d36Var.b);
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(d36.e(entry2.getKey()));
                sb.append("=");
                sb.append(d36.e(entry2.getValue()));
            }
        }
    }

    @Override // dpc
    public final void invalidate() {
        ((up4) this.a).o.invalidate();
    }

    @Override // q2c
    public final void j(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.u0 = f;
        iibVar.j = true;
        mv8Var.b();
    }

    @Override // bk4
    public final boolean k() {
        return false;
    }

    @Override // q2c
    public final void k0(long j) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.D = j;
        iibVar.j = true;
        mv8Var.w(true);
    }

    @Override // sd1
    public final void l(boolean z) {
        bl8 bl8Var = (bl8) this.a;
        PhotoViewer photoViewer = bl8Var.U1;
        xpc xpcVar = photoViewer.G2;
        if (xpcVar != null) {
            if (z) {
                if (xpcVar.c0()) {
                    bl8Var.T1 = true;
                    photoViewer.m();
                    photoViewer.G2.f0();
                    return;
                }
                return;
            }
            if (bl8Var.T1) {
                bl8Var.T1 = false;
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
        ig8 ig8Var;
        am amVar;
        int i2;
        String str2;
        kg8 kg8Var = (kg8) this.a;
        ArrayList arrayList = kg8Var.B1;
        ArrayList arrayList2 = kg8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            ig8 ig8Var2 = new ig8(activity);
            TextView textView = new TextView(activity);
            ig8Var2.a = textView;
            int i3 = gyb.A6;
            int i4 = kg8.E1;
            cyb cybVar = kg8Var.H0;
            boolean z3 = kg8Var.z1;
            izb.X(textView, i3, cybVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((ki6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = ki6.a0;
            ig8Var2.addView(textView, l3f.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            ig8Var2.b = textView2;
            izb.X(textView2, gyb.t6, kg8Var.H0);
            ft8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(ki6.a0 ? 5 : 3);
            boolean z5 = ki6.a0;
            ig8Var2.addView(textView2, l3f.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            ig8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            izb.s(imageView, gyb.g6, kg8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = ki6.a0;
            ig8Var2.addView(imageView, l3f.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            ig8Var = ig8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                ig8Var2.d = r8;
                int i5 = gyb.G6;
                int i6 = gyb.H6;
                int i7 = gyb.X5;
                r8.d(i5, i6, i7, i7);
                ig8Var2.addView(r8, l3f.d(37, 40.0f, (ki6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                ig8Var = ig8Var2;
            }
        } else {
            ?? jg8Var = new jg8(activity);
            jg8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = kg8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((am) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = ki6.d0(kg8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            ad0 ad0Var = new ad0((cyb) null);
            ad0Var.s(bm.M(30.0f));
            ad0Var.q(tL_userContact_old2);
            mf0 mf0Var = new mf0(activity);
            mf0Var.setRoundRadius(bm.M(40.0f));
            mf0Var.g(tL_userContact_old2, ad0Var);
            jg8Var.addView(mf0Var, l3f.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            ft8.w(textView3, 1, 17.0f);
            izb.X(textView3, gyb.d5, kg8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(by2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            jg8Var.addView(textView3, l3f.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            ig8Var = jg8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                izb.X(textView4, gyb.l5, kg8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                jg8Var.addView(textView4, l3f.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                ig8Var = jg8Var;
            }
        }
        if (z2) {
            ig8 ig8Var3 = ig8Var;
            int i8 = kg8Var.v1;
            char c = 2;
            if (i < i8 || i >= kg8Var.w1) {
                amVar = (am) arrayList.get(i - kg8Var.x1);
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
            boolean z7 = i != kg8Var.u1 - 1;
            ig8Var3.a.setText(amVar.c(true));
            TextView textView5 = ig8Var3.b;
            int i10 = amVar.c;
            if (i10 == 4) {
                str2 = ki6.M0(2131751746, null);
            } else if (i10 == 3) {
                str2 = ki6.M0(2131751740, null);
            } else if (i10 == 5) {
                str2 = ki6.M0(2131751762, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(amVar.a(true)) ? ki6.M0(2131751751, null) : ki6.M0(2131751750, null);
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
                                substring = ki6.M0(2131746933, null);
                                break;
                            case 2:
                                substring = ki6.M0(2131746935, null);
                                break;
                            case 3:
                                substring = ki6.M0(2131746934, null);
                                break;
                            case 4:
                                substring = ki6.M0(2131746923, null);
                                break;
                            case 5:
                                substring = ki6.M0(2131746924, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = ig8Var3.d;
            if (r2 != null) {
                r2.c(amVar.d, false);
            }
            ig8Var3.c.setImageResource(i2);
            ig8Var3.e = z7;
            ig8Var3.setWillNotDraw(!z7);
        }
        return ig8Var;
    }

    @Override // oe6
    public final void l1(int i, int i2) {
        ((b15) this.a).r1.q(i + 1, i2);
    }

    @Override // kh9
    public final void m(boolean z) {
        ir5 ir5Var;
        ci8 ci8Var = (ci8) this.a;
        ci8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            ir5Var = ((e) ci8Var).parentLayout;
            ir5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        ci8Var.L.i1(true);
    }

    public final void m0() {
        ((gt4) this.a).d.R();
    }

    @Override // q2c
    public final void n(float f) {
        mv8 mv8Var = (mv8) this.a;
        iib iibVar = mv8Var.d;
        if (iibVar == null) {
            return;
        }
        iibVar.G = f;
        iibVar.j = true;
        mv8Var.b();
    }

    public final void n0(g27 g27Var, l17 l17Var, ArrayList arrayList) {
        y55 y55Var = (y55) this.a;
        if (g27Var != y55Var.y || l17Var == null) {
            if (g27Var == y55Var.e) {
                if (l17Var != null) {
                    y55Var.n(y55Var.d, l17Var);
                }
                y55Var.d.n(arrayList);
                return;
            }
            return;
        }
        o27 o27Var = y55Var.x.a;
        String d = l17Var.d();
        p27 p27Var = new p27(o27Var, d, y55Var.b(o27Var, d), false);
        p27Var.i(l17Var);
        if (y55Var.d != p27Var) {
            y55Var.h(y55Var, p27Var, y55Var.y, 3, y55Var.x, arrayList);
            y55Var.x = null;
            y55Var.y = null;
        }
    }

    @Override // sd1
    public final FrameLayout o() {
        return ((bl8) this.a).U1.f0;
    }

    @Override // bq5
    public final void onLocationChanged(Location location) {
        if (location == null) {
            return;
        }
        ((ek6) this.a).m(location);
    }

    @Override // q2c
    public final void p(long j, boolean z) {
        mv8 mv8Var = (mv8) this.a;
        if (!z) {
            mv8Var.m(j);
            return;
        }
        xpc xpcVar = mv8Var.e;
        if (xpcVar != null) {
            xpcVar.p0(j, true);
            return;
        }
        if (mv8Var.i()) {
            mv8Var.F.m(j, true);
            return;
        }
        xpc xpcVar2 = mv8Var.E;
        if (xpcVar2 != null) {
            xpcVar2.p0(j, false);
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
    
        nqd.f("Id3Peeker", "Skipping ID3 tag with tagLength=" + r10 + " greater than input length=" + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r6 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        r6 = new byte[r10];
        java.lang.System.arraycopy(r3.a, r8, r6, 0, 10);
        r17.f(r6, 10, r9, false);
        r6 = new is5(r18).c(r10, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a7, code lost:
    
        r17.a(r9, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nm7 p0(yd3 yd3Var, gs5 gs5Var, int i) {
        int i2;
        long j = yd3Var.c;
        v68 v68Var = (v68) this.a;
        int i3 = 0;
        nm7 nm7Var = null;
        loop0: while (true) {
            int i4 = 0;
            while (true) {
                int i5 = i4 % 10;
                int i6 = i5 + 10;
                if (i5 == 0 && i4 != 0) {
                    byte[] bArr = v68Var.a;
                    System.arraycopy(bArr, 10, bArr, 0, 9);
                }
                int i7 = i4 == 0 ? 10 : 1;
                try {
                    yd3Var.f(v68Var.a, i6 - i7, i7, false);
                    v68Var.N(i5);
                    v68Var.M(i6);
                    if (v68Var.a() < 3) {
                        j95.k("position=", v68Var.b, ", limit=", v68Var.c);
                        return null;
                    }
                    int D = v68Var.D();
                    v68Var.b -= 3;
                    if (D != 4801587) {
                        if (uqd.a(v68Var.i()) != -1) {
                            break loop0;
                        }
                    } else {
                        v68Var.O(3);
                        int A = v68Var.A();
                        if (A >= 2 && A <= 4) {
                            break;
                        }
                    }
                    if (i4 == 0) {
                        v68Var.c(20);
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
        return nm7Var;
    }

    @Override // sd1
    public final cyb q() {
        return ((bl8) this.a).r1;
    }

    @Override // oe6
    public final void q0(int i, int i2) {
        ((b15) this.a).r1.p(i + 1, i2);
    }

    @Override // sd1
    public final yd1 r() {
        return ((bl8) this.a).W();
    }

    public final void r0(String str, Bitmap bitmap) {
        Integer num = (Integer) xz6.c.get(str);
        if (num == null || num.intValue() == 2) {
            ((Bundle) this.a).putParcelable(str, bitmap);
        } else {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a Bitmap"));
        }
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        ed7 ed7Var = (ed7) this.a;
        xw5 I0 = bm.I0(rddVar, false);
        ed7Var.d = I0;
        ed7Var.G.setPadding(I0.a, I0.b, I0.c, I0.d);
        ed7Var.F.requestLayout();
        return rdd.b;
    }

    @Override // qj9
    public final void s() {
        al8 al8Var = (al8) this.a;
        al8Var.e.animate().alpha(1.0f).setDuration(320L).setUpdateListener(new vf6(al8Var, (byte) 4)).setInterpolator(f73.h);
    }

    public final void s0(long j, String str) {
        Integer num = (Integer) xz6.c.get(str);
        if (num == null || num.intValue() == 0) {
            ((Bundle) this.a).putLong(str, j);
        } else {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a long"));
        }
    }

    @Override // kh9
    public final boolean t(int i) {
        return ((ci8) this.a).M.d(i) == 0;
    }

    public final void t0(String str, zb9 zb9Var) {
        Rating rating;
        float f = zb9Var.b;
        Integer num = (Integer) xz6.c.get(str);
        if (num != null && num.intValue() != 3) {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a Rating"));
            return;
        }
        Bundle bundle = (Bundle) this.a;
        Rating rating2 = zb9Var.c;
        if (rating2 == null) {
            boolean b = zb9Var.b();
            int i = zb9Var.a;
            if (b) {
                switch (i) {
                    case 1:
                        rating2 = Rating.newHeartRating(i == 1 && f == 1.0f);
                        zb9Var.c = rating2;
                        break;
                    case 2:
                        rating2 = Rating.newThumbRating(i == 2 && f == 1.0f);
                        zb9Var.c = rating2;
                        break;
                    case 3:
                    case 4:
                    case 5:
                        rating2 = Rating.newStarRating(i, zb9Var.a());
                        zb9Var.c = rating2;
                        break;
                    case 6:
                        if (i != 6 || !zb9Var.b()) {
                            f = -1.0f;
                        }
                        rating2 = Rating.newPercentageRating(f);
                        zb9Var.c = rating2;
                        break;
                    default:
                        rating = null;
                        break;
                }
                bundle.putParcelable(str, rating);
            }
            rating2 = Rating.newUnratedRating(i);
            zb9Var.c = rating2;
        }
        rating = rating2;
        bundle.putParcelable(str, rating);
    }

    public final void u0(String str, String str2) {
        Integer num = (Integer) xz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, str2);
        } else {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a String"));
        }
    }

    public final void v0(CharSequence charSequence, String str) {
        Integer num = (Integer) xz6.c.get(str);
        if (num == null || num.intValue() == 1) {
            ((Bundle) this.a).putCharSequence(str, charSequence);
        } else {
            ji6.j(jo4.x("The ", str, " key cannot be used to put a CharSequence"));
        }
    }

    public final void w0() {
        u89 u89Var = (u89) this.a;
        u89Var.getClass();
        try {
            cwd cwdVar = (cwd) u89Var.b;
            Parcel R = cwdVar.R();
            int i = nwd.a;
            R.writeInt(0);
            cwdVar.V(R, 2);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    @Override // sd1
    public final yd1 x() {
        g56 g56Var = ((bl8) this.a).A0;
        for (int i = 0; i < g56Var.getChildCount(); i++) {
            if (g56Var.getChildAt(i) instanceof yd1) {
                return (yd1) g56Var.getChildAt(i);
            }
        }
        return null;
    }

    public final void x0() {
        u89 u89Var = (u89) this.a;
        u89Var.getClass();
        try {
            cwd cwdVar = (cwd) u89Var.b;
            Parcel R = cwdVar.R();
            int i = nwd.a;
            R.writeInt(0);
            cwdVar.V(R, 3);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    @Override // q2c
    public final void y() {
        mv8 mv8Var = (mv8) this.a;
        mv8Var.s(null, null, true);
        zlb zlbVar = ((olb) mv8Var).D0;
        olb olbVar = zlbVar.Y0;
        if (olbVar != null) {
            olbVar.s(null, null, true);
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            dlbVar.h0();
        }
        plb plbVar = zlbVar.d1;
        if (plbVar != null) {
            plbVar.setHasRoundVideo(false);
        }
        iib iibVar = zlbVar.L1;
        if (iibVar != null) {
            File file = iibVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                iibVar = zlbVar.L1;
                iibVar.o0 = null;
            }
            if (iibVar.p0 != null) {
                try {
                    new File(zlbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                zlbVar.L1.p0 = null;
            }
        }
    }

    public final void y0() {
        u89 u89Var = (u89) this.a;
        u89Var.getClass();
        try {
            cwd cwdVar = (cwd) u89Var.b;
            Parcel R = cwdVar.R();
            int i = nwd.a;
            R.writeInt(0);
            cwdVar.V(R, 1);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    @Override // oe6
    public final void z(int i, int i2) {
        ((b15) this.a).r1.j(i + 1, i2 + 1);
    }

    public final void z0(bp5 bp5Var, TreeMap treeMap) {
        String str;
        List list = (List) treeMap.get("Sec-WebSocket-Protocol");
        if (list == null || (str = (String) list.get(0)) == null || str.length() == 0) {
            return;
        }
        synchronized (((x9d) this.a).c) {
        }
        throw new i28(19, "The protocol contained in the Sec-WebSocket-Protocol header is not supported: ".concat(str), bp5Var);
    }

    @Override // v22
    public final void B0() {
    }

    @Override // qj9
    public final void u() {
    }

    @Override // qj9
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
