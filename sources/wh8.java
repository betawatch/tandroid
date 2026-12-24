// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wh8 implements fj9, bad, f5c, ouc, aq9, ft9, vq9, bb4, wsc, l6a, s55, yva, jpa, yqb, p9a, e8a, di8 {
    public final /* synthetic */ byte a;
    public Object b;

    public wh8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = new mnd((byte) 25);
                break;
            case 5:
                break;
            case 16:
                this.b = new HashSet();
                break;
            case 23:
                this.b = new gxf((byte) 17);
                break;
            case 26:
                this.b = new SparseArray();
                break;
            default:
                this.b = new Paint(2);
                break;
        }
    }

    @Override // f5c
    public final void C(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.s0 = f;
        hkbVar.j = true;
        cx8Var.y(true);
    }

    @Override // wsc
    public final void D(boolean z, float[] fArr) {
        ((e9a) this.b).W.d(z, fArr);
    }

    @Override // bad
    public final void D0(Canvas canvas, p9d p9dVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(p9dVar.a);
        canvas.save();
        canvas.concat(p9dVar.c);
        canvas.drawBitmap(p9dVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override // f5c
    public final void E(boolean z) {
        cx8 cx8Var = (cx8) this.b;
        if (cx8Var.i()) {
            cx8Var.F.getClass();
        }
        cx8Var.x(-4, z);
    }

    @Override // vq9
    public final boolean E0(wq9 wq9Var) {
        return false;
    }

    @Override // ft9
    public final void F(vl0 vl0Var) {
        sr9 sr9Var = (sr9) this.b;
        if (vl0Var != null && (vl0Var.b instanceof TL_iv.pageBlockMap) && bm.L1(sr9Var)) {
            u22 u22Var = new u22(sr9Var.getParentActivity(), sr9Var, false, false, false, sr9Var.getResourceProvider());
            u22Var.d3 = new eyf((byte) 24);
            u22Var.Q0 = true;
            u22Var.B2.setVisibility(8);
            u22Var.v4 = new ve8((Object) sr9Var, (Object) vl0Var, (Object) u22Var, (byte) 6);
            u22Var.v0();
            u22Var.show();
        }
    }

    @Override // f5c
    public final void H(float f, int i) {
        ArrayList arrayList;
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null || (arrayList = hkbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((hkb) cx8Var.d.T.get(i)).P = f;
    }

    @Override // vq9
    public final void H1(Editable editable) {
        qw9 qw9Var = (qw9) this.b;
        vl0 vl0Var = qw9Var.a;
        if (vl0Var != null) {
            vl0Var.s = true;
            vl0Var.r = qw9Var.r.r2;
        }
        qw9Var.w();
        ps9 ps9Var = qw9Var.F;
        if (ps9Var == null || qw9Var.a == null) {
            return;
        }
        ps9Var.a();
    }

    @Override // f5c
    public final void I(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.P = f;
        cx8Var.b();
    }

    @Override // vq9
    public final void J(wq9 wq9Var, int i, int i2) {
        ps9 ps9Var;
        qyb textSelectionHelper;
        qw9 qw9Var = (qw9) this.b;
        if (qw9Var.H || i == i2 || (ps9Var = qw9Var.F) == null || (textSelectionHelper = ps9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == qw9Var) {
            return;
        }
        qw9Var.post(new n01((Object) this, (Object) wq9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // ouc
    public final int K(View view) {
        return ni9.y(view) - ((ViewGroup.MarginLayoutParams) ((oi9) view.getLayoutParams())).topMargin;
    }

    @Override // yva
    public final float L() {
        int h;
        switch (this.a) {
            case 21:
                h = oh0.h(((fbb) this.b).c0);
                break;
            default:
                h = oh0.h(((hub) this.b).c0);
                break;
        }
        return o40.d(9.66f, h, 0);
    }

    @Override // aq9
    public final void L1() {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null) {
                    ht9 ht9Var = bt9Var.a;
                    wr9 wr9Var = ht9Var.R3;
                    if (wr9Var != null) {
                        wr9Var.g();
                    }
                    ht9Var.p3.onContentChanged();
                    break;
                }
                break;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null) {
                    ht9 ht9Var2 = at9Var.a;
                    wr9 wr9Var2 = ht9Var2.R3;
                    if (wr9Var2 != null) {
                        wr9Var2.g();
                    }
                    ht9Var2.p3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // e8a
    public final void M(ii3 ii3Var) {
        scc sccVar = ((occ) this.b).w0;
        HashSet hashSet = scc.s1;
        sccVar.R0(ii3Var);
    }

    @Override // l6a
    public final boolean M1(int i) {
        return i == ((qpa) this.b).r;
    }

    @Override // yva
    public final int N() {
        switch (this.a) {
            case 21:
                return ((fbb) this.b).d0;
            default:
                return ((hub) this.b).d0;
        }
    }

    @Override // l6a
    public final kp6 N0() {
        return null;
    }

    @Override // f5c
    public final void O(long j) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.r0 = j;
        hkbVar.j = true;
        cx8Var.y(true);
    }

    @Override // aq9
    public final qyb O0() {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null) {
                    return bt9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null) {
                    return at9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // f5c
    public final void P(boolean z) {
        k0a k0aVar;
        xnb xnbVar = ((nnb) ((cx8) this.b)).D0;
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            k0a k0aVar2 = null;
            if (!z) {
                if (bnbVar.getSelectedEntity() instanceof k0a) {
                    xnbVar.w1.x0(null, true);
                    return;
                }
                return;
            }
            if (bnbVar.getSelectedEntity() instanceof k0a) {
                return;
            }
            h78 h78Var = xnbVar.w1.s0;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= h78Var.getChildCount()) {
                    k0aVar = null;
                    break;
                }
                View childAt = h78Var.getChildAt(i2);
                if (childAt instanceof k0a) {
                    k0aVar = (k0a) childAt;
                    break;
                }
                i2++;
            }
            if (k0aVar != null) {
                bnb bnbVar2 = xnbVar.w1;
                h78 h78Var2 = bnbVar2.s0;
                while (true) {
                    if (i >= h78Var2.getChildCount()) {
                        break;
                    }
                    View childAt2 = h78Var2.getChildAt(i);
                    if (childAt2 instanceof k0a) {
                        k0aVar2 = (k0a) childAt2;
                        break;
                    }
                    i++;
                }
                bnbVar2.x0(k0aVar2, true);
            }
        }
    }

    @Override // jpa
    public final void Q() {
        ((StickersActivity) this.b).e0();
    }

    @Override // ft9
    public final void R(gt9 gt9Var, View view) {
        sr9 sr9Var = (sr9) this.b;
        g16 K = g16.K(sr9Var, view);
        K.h0 = true;
        sr9Var.getParentActivity();
        sr9Var.getResourceProvider();
        sr9Var.y0 = ut9.b(K, sr9Var, gt9Var, false);
    }

    @Override // vq9
    public final boolean S(wq9 wq9Var) {
        return false;
    }

    @Override // f5c
    public final void T(float f, int i) {
        ArrayList arrayList;
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null || (arrayList = hkbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((hkb) cx8Var.d.T.get(i)).V = f;
    }

    @Override // fj9
    public final void U(View view, boolean z) {
        if (z == ((rj8) this.b).Y && (view instanceof li8)) {
            li8 li8Var = (li8) view;
            li8Var.y.c(li8Var);
        }
    }

    @Override // f5c
    public final void V(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.F = f;
        hkbVar.j = true;
        cx8Var.w(true);
    }

    @Override // ft9
    public final void W() {
        sr9 sr9Var = (sr9) this.b;
        sr9Var.A0(false, true);
        int i = sr9Var.J0;
        sr9Var.D0(i != 2 ? i : 0, true);
    }

    @Override // aq9
    public final void W0(CharSequence charSequence) {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null && charSequence != null && charSequence.length() > 0) {
                    bt9Var.a.C4(charSequence.toString());
                    break;
                }
                break;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null && charSequence != null && charSequence.length() > 0) {
                    at9Var.a.C4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // ft9
    public final g16 X(View view) {
        return g16.K((sr9) this.b, view);
    }

    @Override // f5c
    public final void Y(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.E = f;
        hkbVar.j = true;
        cx8Var.w(true);
    }

    @Override // ft9
    public final void Z() {
        sr9 sr9Var = (sr9) this.b;
        sr9Var.F0();
        xk3 xk3Var = sr9Var.z0;
        if (xk3Var == null) {
            return;
        }
        xk3Var.setLocked(sr9Var.j0());
    }

    @Override // ouc
    public final View Z1(int i) {
        return ((ni9) this.b).q(i);
    }

    @Override // ft9
    public final boolean a(float f) {
        sr9 sr9Var = (sr9) this.b;
        FrameLayout frameLayout = sr9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        sr9Var.A0(z, true);
        return z;
    }

    @Override // f5c
    public final void a0(float f, int i) {
        ArrayList arrayList;
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null || (arrayList = hkbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((hkb) cx8Var.d.T.get(i)).W = f;
    }

    @Override // f5c
    public final void b(int i) {
        un2 un2Var = ((cx8) this.b).F;
        if (un2Var != null) {
            ArrayList arrayList = un2Var.h;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                tn2 tn2Var = (tn2) obj;
                if (tn2Var.a == i) {
                    tn2Var.b.f(true, 1.0f);
                    un2Var.invalidate();
                    return;
                }
            }
        }
    }

    @Override // f5c
    public final void b0(float f) {
        hkb hkbVar = ((cx8) this.b).d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.a0 = f;
        hkbVar.j = true;
    }

    @Override // vq9
    public final boolean b2(boolean z) {
        return false;
    }

    @Override // ft9
    public final void c(dx9 dx9Var, String str) {
        sr9 sr9Var = (sr9) this.b;
        qac qacVar = sr9Var.A0;
        if (qacVar == null) {
            qacVar = new qac(new gh9((Object) this, (byte) 5), sr9Var.getResourceProvider());
            sr9Var.A0 = qacVar;
        }
        qacVar.k(dx9Var, str);
    }

    @Override // f5c
    public final void c0() {
        ((cx8) this.b).p(null);
    }

    @Override // aq9, vq9
    public final void d(wq9 wq9Var) {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null) {
                    ht9 ht9Var = bt9Var.a;
                    ht9Var.q4(wq9Var);
                    ht9Var.p3.x(wq9Var, true);
                    break;
                }
                break;
            case 10:
            default:
                ps9 ps9Var = ((qw9) this.b).F;
                if (ps9Var != null) {
                    ht9 ht9Var2 = ps9Var.a;
                    ht9Var2.q4(wq9Var);
                    ht9Var2.p3.x(wq9Var, true);
                    break;
                }
                break;
            case 11:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null) {
                    ht9 ht9Var3 = at9Var.a;
                    ht9Var3.q4(wq9Var);
                    ht9Var3.p3.x(wq9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // ft9
    public final void d0(et9 et9Var, View view) {
        sr9 sr9Var = (sr9) this.b;
        g16 K = g16.K(sr9Var, view);
        K.h0 = true;
        sr9Var.y0 = ut9.c(K, sr9Var, sr9Var.getParentActivity(), sr9Var.getResourceProvider(), et9Var, false);
    }

    @Override // ouc
    public final int d1() {
        ni9 ni9Var = (ni9) this.b;
        return ni9Var.n - ni9Var.B();
    }

    @Override // fj9
    public final void e(boolean z) {
        tr5 tr5Var;
        rj8 rj8Var = (rj8) this.b;
        rj8Var.X = z ? (byte) 1 : (byte) 0;
        if (z) {
            tr5Var = ((e) rj8Var).parentLayout;
            tr5Var.getView().requestDisallowInterceptTouchEvent(true);
        }
        rj8Var.L.j1(true);
    }

    @Override // fj9
    public final boolean e0(int i) {
        rj8 rj8Var = (rj8) this.b;
        mv6 mv6Var = rj8Var.K;
        return rj8Var.b.containsKey(mv6Var != null ? Integer.valueOf(((xv6) mv6Var.e.get(i)).C) : ((bw6) rj8Var.f.get(i)).B);
    }

    @Override // f5c
    public final void f(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.u0 = f;
        hkbVar.j = true;
        cx8Var.b();
    }

    @Override // di8
    public final void f0() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((ko2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // aq9
    public final pyb f1() {
        switch (this.a) {
            case 9:
                return (rp9) this.b;
            default:
                return (eu9) this.b;
        }
    }

    @Override // e8a
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((occ) this.b).w0.finishPreviewFragment();
        }
    }

    @Override // fj9
    public final boolean g(int i) {
        return ((rj8) this.b).M.d(i) == 0;
    }

    @Override // f5c
    public final void g0(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.t0 = f;
        hkbVar.j = true;
        cx8Var.y(true);
    }

    @Override // p9a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // s55
    public final long h() {
        return ((cp7) this.b).i0;
    }

    @Override // f5c
    public final void h0(int i, long j) {
        ArrayList arrayList;
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null || (arrayList = hkbVar.T) == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ((hkb) cx8Var.d.T.get(i)).X = j;
    }

    @Override // ft9
    public final void i(int i) {
        ((sr9) this.b).r0(74, i);
    }

    @Override // f5c
    public final void i0(long j) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.D = j;
        hkbVar.j = true;
        cx8Var.w(true);
    }

    @Override // vq9
    public final void i1(CharSequence charSequence) {
        ps9 ps9Var = ((qw9) this.b).F;
        if (ps9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        ps9Var.a.C4(charSequence.toString());
    }

    @Override // ouc
    public final int i2(View view) {
        return ni9.v(view) + ((ViewGroup.MarginLayoutParams) ((oi9) view.getLayoutParams())).bottomMargin;
    }

    @Override // di8
    public final void j(ArrayList arrayList) {
        ko2 ko2Var = (ko2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            oia oiaVar = (oia) arrayList.get(0);
            if (oiaVar.c != null) {
                ko2Var.f = new File(uf4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = bm.f1();
                Bitmap H = fu5.H(oiaVar.c, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) ko2Var.f));
                ((cad) ko2Var.e).b((File) ko2Var.f, H, true);
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override // bb4
    public final void j0() {
        ((bb4) this.b).j0();
    }

    @Override // f5c
    public final void k(float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar == null) {
            return;
        }
        hkbVar.G = f;
        hkbVar.j = true;
        cx8Var.b();
    }

    public final void k0(gk9 gk9Var) {
        for (int i = 0; i < gk9Var.d; i++) {
            ((HashSet) this.b).add(new lka(((Integer) gk9Var.get(i)).intValue()));
        }
    }

    @Override // p9a
    public final void l(boolean z, float f) {
        k3c k3cVar = (k3c) this.b;
        k3cVar.n1 = f;
        k3cVar.q1();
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
        xh8 xh8Var;
        am amVar;
        int i2;
        String str2;
        zh8 zh8Var = (zh8) this.b;
        ArrayList arrayList = zh8Var.B1;
        ArrayList arrayList2 = zh8Var.C1;
        boolean z2 = i != 0;
        if (z2) {
            xh8 xh8Var2 = new xh8(activity);
            TextView textView = new TextView(activity);
            xh8Var2.a = textView;
            int i3 = p0c.A6;
            int i4 = zh8.E1;
            k0c k0cVar = zh8Var.H0;
            boolean z3 = zh8Var.z1;
            r1c.X(textView, i3, k0cVar);
            textView.setTextSize(1, 16.0f);
            textView.setSingleLine(false);
            textView.setGravity((wi6.a0 ? 5 : 3) | 48);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            boolean z4 = wi6.a0;
            xh8Var2.addView(textView, n6f.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? z3 ? 17 : 64 : 72.0f, 10.0f, z4 ? 72.0f : z3 ? 17 : 64, 0.0f));
            TextView textView2 = new TextView(activity);
            xh8Var2.b = textView2;
            r1c.X(textView2, p0c.t6, zh8Var.H0);
            vu8.x(textView2, 1, 13.0f, 1, 1);
            textView2.setSingleLine(true);
            textView2.setGravity(wi6.a0 ? 5 : 3);
            boolean z5 = wi6.a0;
            xh8Var2.addView(textView2, n6f.d(-2, -2.0f, z5 ? 5 : 3, z5 ? z3 ? 17 : 64 : 72.0f, 35.0f, z5 ? 72.0f : z3 ? 17 : 64, 0.0f));
            ImageView imageView = new ImageView(activity);
            xh8Var2.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            r1c.s(imageView, p0c.g6, zh8Var.H0, PorterDuff.Mode.MULTIPLY);
            boolean z6 = wi6.a0;
            xh8Var2.addView(imageView, n6f.d(-2, -2.0f, (z6 ? 5 : 3) | 48, z6 ? 0.0f : 20.0f, 20.0f, z6 ? 20.0f : 0.0f, 0.0f));
            xh8Var = xh8Var2;
            if (!z3) {
                Switch r8 = new Switch(activity, null);
                xh8Var2.d = r8;
                int i5 = p0c.G6;
                int i6 = p0c.H6;
                int i7 = p0c.X5;
                r8.d(i5, i6, i7, i7);
                xh8Var2.addView(r8, n6f.d(37, 40.0f, (wi6.a0 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
                xh8Var = xh8Var2;
            }
        } else {
            ?? yh8Var = new yh8(activity);
            yh8Var.setOrientation(1);
            TLRPC.TL_userContact_old2 tL_userContact_old2 = zh8Var.D1;
            if (arrayList2.size() == 1 && arrayList.size() == 0) {
                str = ((am) arrayList2.get(0)).c(true);
                z = false;
            } else {
                TLRPC.UserStatus userStatus = tL_userContact_old2.status;
                if (userStatus == null || userStatus.expires == 0) {
                    z = true;
                    str = null;
                } else {
                    str = wi6.d0(zh8Var.a, tL_userContact_old2, null, null);
                    z = true;
                }
            }
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.s(bm.M(30.0f));
            ad0Var.q(tL_userContact_old2);
            mf0 mf0Var = new mf0(activity);
            mf0Var.setRoundRadius(bm.M(40.0f));
            mf0Var.g(tL_userContact_old2, ad0Var);
            yh8Var.addView(mf0Var, n6f.t(80, 80, 49, 0, 32, 0, 0));
            TextView textView3 = new TextView(activity);
            vu8.w(textView3, 1, 17.0f);
            r1c.X(textView3, p0c.d5, zh8Var.H0);
            textView3.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView3.setEllipsize(truncateAt);
            textView3.setText(yx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name));
            yh8Var.addView(textView3, n6f.t(-2, -2, 49, 10, 10, 10, str != null ? 0 : 27));
            xh8Var = yh8Var;
            if (str != null) {
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                r1c.X(textView4, p0c.l5, zh8Var.H0);
                textView4.setSingleLine(true);
                textView4.setEllipsize(truncateAt);
                textView4.setText(str);
                yh8Var.addView(textView4, n6f.t(-2, -2, 49, 10, 3, 10, z ? 27 : 11));
                xh8Var = yh8Var;
            }
        }
        if (z2) {
            xh8 xh8Var3 = xh8Var;
            int i8 = zh8Var.v1;
            char c = 2;
            if (i < i8 || i >= zh8Var.w1) {
                amVar = (am) arrayList.get(i - zh8Var.x1);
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
            boolean z7 = i != zh8Var.u1 - 1;
            xh8Var3.a.setText(amVar.c(true));
            TextView textView5 = xh8Var3.b;
            int i10 = amVar.c;
            if (i10 == 4) {
                str2 = wi6.M0(2131751743, null);
            } else if (i10 == 3) {
                str2 = wi6.M0(2131751737, null);
            } else if (i10 == 5) {
                str2 = wi6.M0(2131751759, null);
            } else if (i10 == 6) {
                str2 = "ORG".equalsIgnoreCase(amVar.a(true)) ? wi6.M0(2131751748, null) : wi6.M0(2131751747, null);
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
                                substring = wi6.M0(2131746884, null);
                                break;
                            case 2:
                                substring = wi6.M0(2131746886, null);
                                break;
                            case 3:
                                substring = wi6.M0(2131746885, null);
                                break;
                            case 4:
                                substring = wi6.M0(2131746874, null);
                                break;
                            case 5:
                                substring = wi6.M0(2131746875, null);
                                break;
                        }
                    } else {
                        substring = substring.substring(2).split(";")[0];
                    }
                    str2 = substring.substring(0, 1).toUpperCase() + substring.substring(1).toLowerCase();
                }
            }
            textView5.setText(str2);
            Switch r2 = xh8Var3.d;
            if (r2 != null) {
                r2.c(amVar.d, false);
            }
            xh8Var3.c.setImageResource(i2);
            xh8Var3.e = z7;
            xh8Var3.setWillNotDraw(!z7);
        }
        return xh8Var;
    }

    @Override // aq9
    public final vl0 l1() {
        switch (this.a) {
            case 9:
                return ((rp9) this.b).a;
            default:
                return ((eu9) this.b).a;
        }
    }

    @Override // vq9
    public final boolean m() {
        qw9 qw9Var = (qw9) this.b;
        ps9 ps9Var = qw9Var.F;
        if (ps9Var == null || qw9Var.a == null) {
            return false;
        }
        return ps9Var.a.d5();
    }

    @Override // p9a
    public final int m0() {
        return 0;
    }

    @Override // l6a
    public final kp6 m1() {
        return null;
    }

    @Override // e8a
    public final void n(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((occ) this.b).w0.movePreviewFragment(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: fj2 | js4 -> 0x0653, TryCatch #3 {fj2 | js4 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final on9 n0(vj2 vj2Var) {
        ql4 ql4Var;
        ql4 ql4Var2;
        ql4 ql4Var3;
        float f;
        float f2;
        fk fkVar;
        float f3;
        float f4;
        float f5;
        byte b;
        ep9[] ep9VarArr;
        fj2 fj2Var;
        al0 al0Var;
        int i;
        lc3 lc3Var;
        int i2;
        kif kifVar;
        on9 on9Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        mnd mndVar = (mnd) this.b;
        al0 al0Var2 = (al0) vj2Var.c;
        if (al0Var2 == null) {
            al0Var2 = ((b57) vj2Var.b).J();
            vj2Var.c = al0Var2;
        }
        d65 d65Var = new d65(al0Var2);
        int i7 = 0;
        sl4 sl4Var = new sl4(al0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) sl4Var.c;
        int i8 = al0Var2.b;
        int i9 = al0Var2.a;
        int i10 = (i8 * 3) / 388;
        int i11 = 3;
        if (i10 < 3) {
            i10 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i12 = i10 - 1;
        boolean z2 = false;
        while (true) {
            int i13 = 4;
            char c2 = c;
            int i14 = 1;
            if (i12 >= i8 || z2) {
                break;
            }
            Arrays.fill(iArr, i7);
            int i15 = i11;
            int i16 = i7;
            while (i16 < i9) {
                int i17 = i7 & 1;
                if (al0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!sl4.s(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (sl4Var.w(i12, i16, iArr)) {
                        if (sl4Var.a) {
                            z2 = sl4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                ql4 ql4Var4 = null;
                                while (true) {
                                    if (i19 >= size) {
                                        i4 = i13;
                                        i5 = 2;
                                        i6 = 0;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i19);
                                    i19++;
                                    i4 = i13;
                                    ql4 ql4Var5 = (ql4) obj;
                                    int i20 = size;
                                    if (ql4Var5.d >= 2) {
                                        if (ql4Var4 != null) {
                                            sl4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(ql4Var4.a - ql4Var5.a) - Math.abs(ql4Var4.b - ql4Var5.b))) / 2;
                                            break;
                                        }
                                        ql4Var4 = ql4Var5;
                                    }
                                    i13 = i4;
                                    size = i20;
                                }
                            } else {
                                i4 = i13;
                                i6 = 0;
                                i5 = 2;
                            }
                            if (i6 > iArr[i5]) {
                                i12 += (i6 - r8) - 2;
                                i16 = i9 - 1;
                            }
                        }
                        i7 = 0;
                        Arrays.fill(iArr, 0);
                        i10 = i5;
                    } else {
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[1] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = 1;
                        iArr[i4] = 0;
                    }
                    i7 = i15;
                } else {
                    i4 = i13;
                    i7++;
                    iArr[i7] = iArr[i7] + 1;
                }
                i16++;
                i13 = i4;
                i14 = 1;
            }
            if (sl4.s(iArr) && sl4Var.w(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (sl4Var.a) {
                    z2 = sl4Var.x();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw gw7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((ql4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, sl4.e);
        ql4[] ql4VarArr = new ql4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            ql4 ql4Var6 = (ql4) arrayList2.get(i22);
            float f6 = ql4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                ql4 ql4Var7 = (ql4) arrayList2.get(i24);
                double J = sl4.J(ql4Var6, ql4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    ql4 ql4Var8 = (ql4) arrayList2.get(i25);
                    if (ql4Var8.c <= 1.4f * f6) {
                        double J2 = sl4.J(ql4Var7, ql4Var8);
                        double J3 = sl4.J(ql4Var6, ql4Var8);
                        if (J < J2) {
                            if (J2 <= J3) {
                                J3 = J2;
                                J2 = J3;
                            } else if (J >= J3) {
                                d = J3;
                                J3 = J;
                                abs = Math.abs(J2 - (d * 2.0d)) + Math.abs(J2 - (J3 * 2.0d));
                                if (abs >= d2) {
                                    ql4VarArr[0] = ql4Var6;
                                    ql4VarArr[1] = ql4Var7;
                                    ql4VarArr[2] = ql4Var8;
                                    d2 = abs;
                                }
                            }
                            d = J;
                            abs = Math.abs(J2 - (d * 2.0d)) + Math.abs(J2 - (J3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (J2 < J3) {
                                d = J2;
                                if (J < J3) {
                                    J2 = J3;
                                    J3 = J;
                                    abs = Math.abs(J2 - (d * 2.0d)) + Math.abs(J2 - (J3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = J3;
                                J3 = J2;
                            }
                            J2 = J;
                            abs = Math.abs(J2 - (d * 2.0d)) + Math.abs(J2 - (J3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw gw7.a();
        }
        float a = ep9.a(ql4VarArr[0], ql4VarArr[1]);
        float a2 = ep9.a(ql4VarArr[1], ql4VarArr[2]);
        float a3 = ep9.a(ql4VarArr[0], ql4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            ql4Var = ql4VarArr[0];
            ql4Var2 = ql4VarArr[1];
            ql4Var3 = ql4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            ql4Var = ql4VarArr[2];
            ql4Var2 = ql4VarArr[0];
            ql4Var3 = ql4VarArr[1];
        } else {
            ql4Var = ql4VarArr[1];
            ql4Var2 = ql4VarArr[0];
            ql4Var3 = ql4VarArr[2];
        }
        float f7 = ql4Var.a;
        float f8 = ql4Var.b;
        if (j47.z(ql4Var2.a, f7, ql4Var3.b - f8, (ql4Var2.b - f8) * (ql4Var3.a - f7)) < 0.0f) {
            ql4 ql4Var9 = ql4Var3;
            ql4Var3 = ql4Var2;
            ql4Var2 = ql4Var9;
        }
        ql4VarArr[0] = ql4Var2;
        ql4VarArr[1] = ql4Var;
        ql4VarArr[2] = ql4Var3;
        float t = d65Var.t(ql4Var, ql4Var3);
        float f9 = ql4Var.a;
        float f10 = ql4Var3.b;
        float f11 = ql4Var3.a;
        float t2 = d65Var.t(ql4Var, ql4Var2);
        float f12 = ql4Var2.b;
        float f13 = ql4Var2.a;
        float f14 = (t2 + t) / 2.0f;
        if (f14 < 1.0f) {
            throw gw7.a();
        }
        float a4 = ep9.a(ql4Var, ql4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = ep9.a(ql4Var, ql4Var2) / f14;
        int i27 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i26) / 2;
        int i28 = i27 + 7;
        int i29 = i28 & 3;
        if (i29 == 0) {
            i28 = i27 + 8;
        } else if (i29 == 2) {
            i28 = i27 + 6;
        } else if (i29 == 3) {
            i28 = i27 + 5;
        }
        int i30 = i28;
        int[] iArr2 = nrc.e;
        if (i30 % 4 != 1) {
            throw js4.a();
        }
        try {
            nrc c3 = nrc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int z3 = (int) ho4.z(f15, f9, f17, f9);
                int z4 = (int) ho4.z(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        fkVar = d65Var.u(f14, i32, z3, z4);
                        break;
                    } catch (gw7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            fkVar = null;
            float f18 = i30 - 3.5f;
            if (fkVar != null) {
                f3 = fkVar.a;
                f4 = fkVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = ql4Var.a;
            float f21 = ql4Var.b;
            float f22 = ql4Var3.a;
            float f23 = ql4Var3.b;
            float f24 = ql4Var2.a;
            float f25 = ql4Var2.b;
            jh8 a6 = jh8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            fk fkVar2 = fkVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            jh8 a7 = jh8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i30 <= 0 || i30 <= 0) {
                throw gw7.a();
            }
            al0 al0Var3 = new al0(i30, i30);
            int i33 = i30 << 1;
            ql4 ql4Var10 = ql4Var;
            float[] fArr = new float[i33];
            int i34 = 0;
            while (i34 < i30) {
                int i35 = i30;
                float f65 = i34 + 0.5f;
                int i36 = 0;
                while (i36 < i33) {
                    int i37 = i36;
                    fArr[i37] = (i37 / 2) + 0.5f;
                    fArr[i37 + 1] = f65;
                    i36 = i37 + 2;
                }
                int i38 = i33 - 1;
                ql4 ql4Var11 = ql4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    ql4 ql4Var12 = ql4Var3;
                    float f68 = xu2.f(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / f68;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / f68;
                    i39 = i41 + 2;
                    ql4Var3 = ql4Var12;
                }
                ql4 ql4Var13 = ql4Var3;
                int i42 = al0Var2.b;
                float f69 = f63;
                int i43 = 0;
                boolean z5 = true;
                while (i43 < i38 && z5) {
                    int i44 = (int) fArr[i43];
                    int i45 = i43 + 1;
                    int i46 = i38;
                    int i47 = (int) fArr[i45];
                    int i48 = i43;
                    if (i44 < -1 || i44 > i9 || i47 < -1 || i47 > i42) {
                        throw gw7.a();
                    }
                    if (i44 == -1) {
                        fArr[i48] = 0.0f;
                    } else if (i44 == i9) {
                        fArr[i48] = i9 - 1;
                    } else {
                        z = false;
                        if (i47 != -1) {
                            fArr[i45] = 0.0f;
                        } else if (i47 == i42) {
                            fArr[i45] = i42 - 1;
                        } else {
                            z5 = z;
                            i43 = i48 + 2;
                            i38 = i46;
                        }
                        z5 = true;
                        i43 = i48 + 2;
                        i38 = i46;
                    }
                    z = true;
                    if (i47 != -1) {
                    }
                    z5 = true;
                    i43 = i48 + 2;
                    i38 = i46;
                }
                int i49 = i33 - 2;
                boolean z6 = true;
                while (i49 >= 0 && z6) {
                    int i50 = (int) fArr[i49];
                    int i51 = i49 + 1;
                    int i52 = i49;
                    int i53 = (int) fArr[i51];
                    if (i50 < -1 || i50 > i9 || i53 < -1 || i53 > i42) {
                        throw gw7.a();
                    }
                    if (i50 == -1) {
                        fArr[i52] = 0.0f;
                    } else if (i50 == i9) {
                        fArr[i52] = i9 - 1;
                    } else {
                        z6 = false;
                        if (i53 != -1) {
                            fArr[i51] = 0.0f;
                        } else if (i53 == i42) {
                            fArr[i51] = i42 - 1;
                        } else {
                            i49 = i52 - 2;
                        }
                        z6 = true;
                        i49 = i52 - 2;
                    }
                    z6 = true;
                    if (i53 != -1) {
                    }
                    z6 = true;
                    i49 = i52 - 2;
                }
                for (int i54 = 0; i54 < i33; i54 += 2) {
                    try {
                        if (al0Var2.b((int) fArr[i54], (int) fArr[i54 + 1])) {
                            al0Var3.c(i54 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw gw7.a();
                    }
                }
                i34++;
                i30 = i35;
                ql4Var2 = ql4Var11;
                f63 = f69;
                ql4Var3 = ql4Var13;
            }
            ql4 ql4Var14 = ql4Var2;
            ql4 ql4Var15 = ql4Var3;
            if (fkVar2 == null) {
                b = 3;
                ep9VarArr = new ep9[]{ql4Var14, ql4Var10, ql4Var15};
            } else {
                b = 3;
                ep9VarArr = new ep9[]{ql4Var14, ql4Var10, ql4Var15, fkVar2};
            }
            ep9[] ep9VarArr2 = ep9VarArr;
            sl4 sl4Var2 = new sl4(al0Var3, b);
            try {
                lc3Var = mndVar.m(sl4Var2);
            } catch (fj2 e) {
                fj2Var = e;
                e = null;
                try {
                    sl4Var2.D();
                    sl4Var2.c = null;
                    sl4Var2.d = null;
                    sl4Var2.a = true;
                    sl4Var2.C();
                    sl4Var2.B();
                    al0Var = (al0) sl4Var2.b;
                    i = 0;
                    while (i < al0Var.a) {
                        int i55 = i + 1;
                        for (int i56 = i55; i56 < al0Var.b; i56++) {
                            if (al0Var.b(i, i56) != al0Var.b(i56, i)) {
                                al0Var.a(i56, i);
                                al0Var.a(i, i56);
                            }
                        }
                        i = i55;
                    }
                    lc3 m = mndVar.m(sl4Var2);
                    m.e = new kif((byte) 24);
                    lc3Var = m;
                    i2 = lc3Var.f;
                    kifVar = lc3Var.e;
                    if (kifVar != null) {
                    }
                    on9Var = new on9(lc3Var.a, ep9VarArr2);
                    arrayList = lc3Var.b;
                    if (arrayList != null) {
                    }
                    str = lc3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        on9Var.L(dp9.d, Integer.valueOf(i3));
                        on9Var.L(dp9.e, Integer.valueOf(i2));
                    }
                    on9Var.L(dp9.c, lc3Var.d);
                    on9Var.L(dp9.f, "]Q" + ((int) lc3Var.h));
                    return on9Var;
                } catch (fj2 | js4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw fj2Var;
                }
            } catch (js4 e2) {
                e = e2;
                fj2Var = null;
                sl4Var2.D();
                sl4Var2.c = null;
                sl4Var2.d = null;
                sl4Var2.a = true;
                sl4Var2.C();
                sl4Var2.B();
                al0Var = (al0) sl4Var2.b;
                i = 0;
                while (i < al0Var.a) {
                }
                lc3 m2 = mndVar.m(sl4Var2);
                m2.e = new kif((byte) 24);
                lc3Var = m2;
                i2 = lc3Var.f;
                kifVar = lc3Var.e;
                if (kifVar != null) {
                }
                on9Var = new on9(lc3Var.a, ep9VarArr2);
                arrayList = lc3Var.b;
                if (arrayList != null) {
                }
                str = lc3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                on9Var.L(dp9.c, lc3Var.d);
                on9Var.L(dp9.f, "]Q" + ((int) lc3Var.h));
                return on9Var;
            }
            i2 = lc3Var.f;
            kifVar = lc3Var.e;
            if (kifVar != null) {
                kifVar.getClass();
                if (ep9VarArr2.length >= 3) {
                    ep9 ep9Var = ep9VarArr2[0];
                    ep9VarArr2[0] = ep9VarArr2[2];
                    ep9VarArr2[2] = ep9Var;
                }
            }
            on9Var = new on9(lc3Var.a, ep9VarArr2);
            arrayList = lc3Var.b;
            if (arrayList != null) {
                on9Var.L(dp9.a, arrayList);
            }
            str = lc3Var.c;
            if (str != null) {
                on9Var.L(dp9.b, str);
            }
            if (i2 >= 0 && (i3 = lc3Var.g) >= 0) {
                on9Var.L(dp9.d, Integer.valueOf(i3));
                on9Var.L(dp9.e, Integer.valueOf(i2));
            }
            on9Var.L(dp9.c, lc3Var.d);
            on9Var.L(dp9.f, "]Q" + ((int) lc3Var.h));
            return on9Var;
        } catch (IllegalArgumentException unused4) {
            throw js4.a();
        }
    }

    @Override // aq9
    public final boolean n1() {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null && bt9Var.a.d5()) {
                    break;
                }
                break;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null && at9Var.a.d5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // yva
    public final void o(boolean z) {
        switch (this.a) {
            case 21:
                fbb fbbVar = (fbb) this.b;
                mn0 mn0Var = fbbVar.Z;
                if (mn0Var != null) {
                    mn0Var.a(z, true);
                }
                r75 r75Var = fbbVar.s;
                if (r75Var != null) {
                    r75Var.invalidate();
                    break;
                }
                break;
            default:
                hub hubVar = (hub) this.b;
                mn0 mn0Var2 = hubVar.Z;
                if (mn0Var2 != null) {
                    mn0Var2.a(z, true);
                }
                r75 r75Var2 = hubVar.s;
                if (r75Var2 != null) {
                    r75Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // ouc
    public final int o0() {
        return ((ni9) this.b).F();
    }

    @Override // ft9
    public final void onContentChanged() {
        sr9 sr9Var = (sr9) this.b;
        if (sr9Var.z0 != null) {
            boolean q3 = sr9Var.Q.q3();
            sr9Var.M0 = q3;
            sr9Var.z0.h(q3);
            sr9Var.z0.invalidate();
        }
        xk3 xk3Var = sr9Var.z0;
        if (xk3Var != null) {
            xk3Var.setLocked(sr9Var.j0());
        }
        Runnable runnable = sr9Var.N0;
        bm.r(runnable);
        bm.h3(runnable, 1000L);
    }

    @Override // f5c
    public final void p(long j, boolean z) {
        cx8 cx8Var = (cx8) this.b;
        if (!z) {
            cx8Var.m(j);
            return;
        }
        ctc ctcVar = cx8Var.e;
        if (ctcVar != null) {
            ctcVar.p0(j, true);
            return;
        }
        if (cx8Var.i()) {
            cx8Var.F.m(j, true);
            return;
        }
        ctc ctcVar2 = cx8Var.E;
        if (ctcVar2 != null) {
            ctcVar2.p0(j, false);
        }
    }

    public final hvc p0(Class cls) {
        String str;
        String a;
        uk2 a2 = pj9.a(cls);
        on9 on9Var = (on9) this.b;
        Map map = uk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = mae.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = mae.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return on9Var.D(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        vi6.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // l6a
    public final void q(int i) {
        qpa qpaVar = (qpa) this.b;
        tpa tpaVar = qpaVar.L;
        qpaVar.s = i;
        if (qpaVar.w != i) {
            qpaVar.d.clear();
        }
        int i2 = qpaVar.K;
        if (qpaVar.b() != 0 || qpaVar.e.e() || qpaVar.J) {
            tpaVar.o2.b(i2);
        } else {
            tpaVar.H1.e(false, true);
        }
        qpaVar.f();
        int i3 = tpa.P2;
        tpaVar.z0(true);
    }

    public final void q0(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // ft9
    public final void r() {
        sr9 sr9Var = (sr9) this.b;
        vs9 vs9Var = sr9Var.Q.v3;
        sr9Var.D0((vs9Var != null && vs9Var.w() && sr9Var.Q.M4()) ? 1 : 0, true);
        sr9Var.E0();
        sr9Var.C0();
    }

    @Override // bb4
    public final wec r0(int i, int i2) {
        wec r0 = ((bb4) this.b).r0(i, i2);
        return i2 != 1 ? r0 : new f2a(r0);
    }

    @Override // aq9
    public final void s() {
        switch (this.a) {
            case 9:
                rp9 rp9Var = (rp9) this.b;
                bt9 bt9Var = rp9Var.P;
                if (bt9Var != null) {
                    bt9Var.a.b4(rp9Var.a);
                    break;
                }
                break;
            default:
                eu9 eu9Var = (eu9) this.b;
                at9 at9Var = eu9Var.O;
                if (at9Var != null) {
                    at9Var.a.b4(eu9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // aq9
    public final void s2() {
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null) {
                    bt9Var.a.e4();
                    break;
                }
                break;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null) {
                    at9Var.a.e4();
                    break;
                }
                break;
        }
    }

    @Override // f5c
    public final void t() {
        cx8 cx8Var = (cx8) this.b;
        cx8Var.s(null, null, true);
        xnb xnbVar = ((nnb) cx8Var).D0;
        nnb nnbVar = xnbVar.Y0;
        if (nnbVar != null) {
            nnbVar.s(null, null, true);
        }
        bnb bnbVar = xnbVar.w1;
        if (bnbVar != null) {
            bnbVar.h0();
        }
        onb onbVar = xnbVar.d1;
        if (onbVar != null) {
            onbVar.setHasRoundVideo(false);
        }
        hkb hkbVar = xnbVar.L1;
        if (hkbVar != null) {
            File file = hkbVar.o0;
            if (file != null) {
                try {
                    file.delete();
                } catch (Exception unused) {
                }
                hkbVar = xnbVar.L1;
                hkbVar.o0 = null;
            }
            if (hkbVar.p0 != null) {
                try {
                    new File(xnbVar.L1.p0).delete();
                } catch (Exception unused2) {
                }
                xnbVar.L1.p0 = null;
            }
        }
    }

    @Override // wsc
    public final boolean u() {
        return ((e9a) this.b).W.i != null;
    }

    @Override // bb4
    public final void u0(v9a v9aVar) {
        ((bb4) this.b).u0(v9aVar);
    }

    @Override // f5c
    public final void v(boolean z, float f) {
        cx8 cx8Var = (cx8) this.b;
        hkb hkbVar = cx8Var.d;
        if (hkbVar != null) {
            hkbVar.Z = f;
            hkbVar.j = true;
            ctc ctcVar = cx8Var.e;
            if (ctcVar == null || ctcVar.U() == -9223372036854775807L) {
                return;
            }
            cx8Var.m((long) (f * cx8Var.e.U()));
        }
    }

    @Override // ft9
    public final void w() {
        sr9 sr9Var = (sr9) this.b;
        sr9Var.J0 = sr9Var.L0;
        sr9Var.A0(false, false);
        sr9Var.D0(2, true);
    }

    @Override // aq9
    public final void w1(int i, int i2) {
        wr9 wr9Var;
        wr9 wr9Var2;
        switch (this.a) {
            case 9:
                bt9 bt9Var = ((rp9) this.b).P;
                if (bt9Var != null && (wr9Var = bt9Var.a.R3) != null) {
                    wr9Var.f(i, i2);
                    break;
                }
                break;
            default:
                at9 at9Var = ((eu9) this.b).O;
                if (at9Var != null && (wr9Var2 = at9Var.a.R3) != null) {
                    wr9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // vq9
    public final void y(int i, int i2) {
        wr9 wr9Var;
        qw9 qw9Var = (qw9) this.b;
        ps9 ps9Var = qw9Var.F;
        if (ps9Var == null || qw9Var.a == null || (wr9Var = ps9Var.a.R3) == null) {
            return;
        }
        wr9Var.f(i, i2);
    }

    @Override // jpa
    public final boolean y0() {
        ((StickersActivity) this.b).e0();
        return true;
    }

    @Override // s55
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        cp7 cp7Var = (cp7) this.b;
        if (!(cp7Var.t != null)) {
            cp7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = cp7Var.getIntrinsicWidth();
        float intrinsicHeight = cp7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((cp7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // p9a
    public final void A() {
    }

    @Override // ft9
    public final void B() {
    }

    @Override // vq9
    public final void F0() {
    }

    @Override // ft9
    public final void G(int i) {
    }

    @Override // vq9
    public final void T1(wq9 wq9Var) {
    }

    @Override // l6a
    public final void k2(ArrayList arrayList) {
    }

    @Override // ft9
    public final void x(wq9 wq9Var, boolean z) {
    }

    public /* synthetic */ wh8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public wh8(View view) {
        this.a = (byte) 20;
        if (Build.VERSION.SDK_INT >= 30) {
            sza szaVar = new sza(view, (byte) 20);
            szaVar.c = view;
            this.b = szaVar;
            return;
        }
        this.b = new hm8(view, (byte) 20);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wh8(lvc lvcVar, kvc kvcVar) {
        this(lvcVar, kvcVar, r43.b);
        this.a = (byte) 28;
        lvcVar.getClass();
    }

    public wh8(lvc lvcVar, kvc kvcVar, t43 t43Var) {
        this.a = (byte) 28;
        lvcVar.getClass();
        kvcVar.getClass();
        t43Var.getClass();
        this.b = new on9(lvcVar, kvcVar, t43Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wh8(ht4 ht4Var) {
        this(ht4Var.f(), ht4Var.c(), ht4Var.d());
        this.a = (byte) 28;
        ht4Var.getClass();
    }
}
