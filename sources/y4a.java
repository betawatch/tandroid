// default package

import android.app.Activity;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y4a extends FrameLayout implements ov7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public yk4 J;
    public final rk4 K;
    public String L;
    public String M;
    public s4a N;
    public final if9 O;
    public boolean P;
    public boolean Q;
    public final xcb a;
    public final xc9 b;
    public final wy0 c;
    public final int d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public y4a(int i, e eVar) {
        super(eVar.getParentActivity());
        wy0 wy0Var = new wy0(this, (byte) 8);
        this.c = wy0Var;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.K = new rk4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        xc9 xc9Var = new xc9((byte) 1, getContext(), this);
        this.b = xc9Var;
        new z06(new z20(this, (byte) 6)).h(xc9Var);
        addView(xc9Var);
        eVar.getParentActivity();
        xc9Var.setLayoutManager(new ys((byte) 15));
        xc9Var.setAdapter(wy0Var);
        xc9Var.setOnScrollListener(new ap7(this, (byte) 18));
        ve3 ve3Var = new ve3();
        ve3Var.C = false;
        ve3Var.m = false;
        xc9Var.setItemAnimator(ve3Var);
        xc9Var.setOnItemClickListener(new t4a(this, i, (byte) 0));
        xc9Var.setOnItemLongClickListener(new un9(this, (byte) 21));
        this.O = new if9(xc9Var, true);
        ro4 ro4Var = new ro4(getContext(), null);
        addView(ro4Var);
        ro4Var.setUseHeaderOffset(true);
        ro4Var.setViewType(3);
        ro4Var.setVisibility(8);
        xcb xcbVar = new xcb(getContext(), ro4Var, 1, null);
        this.a = xcbVar;
        addView(xcbVar);
        xc9Var.setEmptyView(xcbVar);
        xf4.H(i).z(arrayList);
    }

    public final void a() {
        xc9 xc9Var;
        bb7 message;
        int i = this.d;
        if (glc.h(i).p() || (xc9Var = this.b) == null) {
            return;
        }
        for (int i2 = 0; i2 < xc9Var.getChildCount(); i2++) {
            try {
                View childAt = xc9Var.getChildAt(i2);
                if ((childAt instanceof v4a) && (message = ((v4a) childAt).a.getMessage()) != null) {
                    if (xf4.H(i).l(message.T0())) {
                        c(false);
                    } else if (xf4.H(i).l(message.T0())) {
                        c(true);
                    } else {
                        continue;
                    }
                    return;
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        xc9 xc9Var = this.b;
        if (z) {
            xc9Var.x1(0, i, 0, i2);
        } else {
            xc9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xc9Var.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.Q = false;
    }

    public final void c(boolean z) {
        if (this.H == null || !this.b.H) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= mj7.s1(this.d).n4.s2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (glc.h(this.d).p() || mj7.s1(this.d).N3()) {
                return;
            }
            int i = this.d;
            SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) (z ? mj7.s1(i).n4.y3.i : mj7.s1(i).n4.z3.i)) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
            spannableString.setSpan(new fic(bm.o()), 0, spannableString.length(), 33);
            if (this.H.hasStoryViewer()) {
                return;
            }
            e41 I = m41.b0(this.H).I(R.raw.speed_limit, ii6.M0(z ? 2131743360 : 2131751307, null), bm.J2(bm.Q2(ii6.M0(z ? 2131743359 : 2131751306, null), -1, 2, new ic8((byte) 10, (Object) this, z), null), spannableString, "%d"));
            I.j = 8000;
            I.k(false);
        }
    }

    public final void d(boolean z) {
        wy0 wy0Var = this.c;
        wy0Var.m(0, ((y4a) wy0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!lt3.q(i).H.isEmpty() || !lt3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                xf4.H(this.d).z(arrayList);
                xf4.H(this.d).R(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                tr3 tr3Var = Utilities.g;
                s4a s4aVar = new s4a(this, arrayList, lowerCase, arrayList2);
                this.N = s4aVar;
                tr3Var.c(s4aVar, equals ? 0L : 300L);
                this.n.clear();
                this.h.clear();
                if (equals) {
                    return;
                }
                this.a.e(true, true);
                e(this.h, this.n, z);
                return;
            }
        }
        if (this.r == 0) {
            this.O.b(0);
        }
        if (this.P) {
            this.h.clear();
            this.n.clear();
        }
        xf4.H(this.d).z(this.h);
        xf4.H(this.d).R(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((bb7) this.e.get(i2)).O5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((bb7) this.f.get(i3)).O5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(ii6.M0(2131745448, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.g5) {
            if (getVisibility() == 0) {
                lt3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == sv7.w3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        fh9 V;
        wy0 wy0Var = this.c;
        if (!z) {
            f(arrayList, arrayList2);
            wy0Var.f();
            return;
        }
        int i = this.s;
        int i2 = this.w;
        int i3 = this.x;
        int i4 = this.y;
        int i5 = this.E;
        int i6 = this.F;
        int i7 = this.r;
        ArrayList arrayList3 = new ArrayList(this.e);
        ArrayList arrayList4 = new ArrayList(this.f);
        f(arrayList, arrayList2);
        r68.a(new u4a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(wy0Var);
        int i8 = 0;
        while (true) {
            xc9 xc9Var = this.b;
            if (i8 >= xc9Var.getChildCount()) {
                return;
            }
            View childAt = xc9Var.getChildAt(i8);
            int T = RecyclerView.T(childAt);
            if (T >= 0 && (V = xc9Var.V(childAt)) != null && !V.r()) {
                if (childAt instanceof vb5) {
                    wy0Var.t(V, T);
                } else if (childAt instanceof v4a) {
                    joa joaVar = ((v4a) childAt).a;
                    joaVar.f(true);
                    int f1 = joaVar.getMessage().f1();
                    long B0 = bb7.B0(joaVar.getMessage().k);
                    rk4 rk4Var = this.K;
                    rk4Var.a = B0;
                    rk4Var.b = f1;
                    joaVar.b(this.J.b(rk4Var), true);
                }
            }
            i8++;
        }
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bb7 bb7Var = (bb7) obj;
            if (!bb7Var.i4() && !bb7.T4(bb7Var.k)) {
                arrayList3.add(bb7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            bb7 bb7Var2 = (bb7) obj2;
            if (!bb7Var2.i4() && !bb7.T4(bb7Var2.k)) {
                arrayList4.add(bb7Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.I = false;
        if (!arrayList3.isEmpty()) {
            int i4 = this.r;
            int i5 = i4 + 1;
            this.r = i5;
            this.s = i4;
            this.w = i5;
            int size3 = arrayList3.size() + i5;
            this.r = size3;
            this.x = size3;
            while (true) {
                if (i >= arrayList3.size()) {
                    break;
                }
                if (xf4.H(this.d).U(((bb7) arrayList3.get(i)).T0())) {
                    this.I = true;
                    break;
                }
                i++;
            }
        }
        if (arrayList4.isEmpty()) {
            return;
        }
        int i6 = this.r;
        int i7 = i6 + 1;
        this.r = i7;
        this.y = i6;
        this.E = i7;
        int size4 = arrayList4.size() + i7;
        this.r = size4;
        this.F = size4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.d).b(this, sv7.g5);
        sv7.f(this.d).b(this, sv7.w3);
        if (getVisibility() == 0) {
            lt3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.b(new jv9(this, (byte) 12));
        }
        d(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        sv7.f(i).n(this, sv7.g5);
        sv7.f(i).n(this, sv7.w3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(yk4 yk4Var) {
        this.J = yk4Var;
    }
}
