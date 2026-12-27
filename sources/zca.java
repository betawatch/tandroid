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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zca extends FrameLayout implements m28 {
    public int H;
    public int I;
    public final Activity J;
    public final e K;
    public boolean L;
    public mp4 M;
    public final fp4 N;
    public String O;
    public String P;
    public rca Q;
    public final um9 R;
    public boolean S;
    public boolean T;
    public final ilb a;
    public final uca b;
    public final zc c;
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

    public zca(int i, e eVar) {
        super(eVar.getParentActivity());
        zc zcVar = new zc(this, (byte) 11);
        this.c = zcVar;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        byte b = 0;
        this.N = new fp4(0, 0L);
        this.K = eVar;
        this.J = eVar.getParentActivity();
        this.d = i;
        uca ucaVar = new uca(b, getContext(), this);
        this.b = ucaVar;
        new c76(new i40(this, (byte) 6)).h(ucaVar);
        addView(ucaVar);
        eVar.getParentActivity();
        ucaVar.setLayoutManager(new yt((byte) 15));
        ucaVar.setAdapter(zcVar);
        ucaVar.setOnScrollListener(new nj7(this, (byte) 19));
        kh3 kh3Var = new kh3();
        kh3Var.C = false;
        kh3Var.m = false;
        ucaVar.setItemAnimator(kh3Var);
        ucaVar.setOnItemClickListener(new tca(this, i, b));
        ucaVar.setOnItemLongClickListener(new uj9((Object) this, (byte) 25));
        this.R = new um9(ucaVar, true);
        ht4 ht4Var = new ht4(getContext(), null);
        addView(ht4Var);
        ht4Var.setUseHeaderOffset(true);
        ht4Var.setViewType(3);
        ht4Var.setVisibility(8);
        ilb ilbVar = new ilb(getContext(), ht4Var, 1, null);
        this.a = ilbVar;
        addView(ilbVar);
        ucaVar.setEmptyView(ilbVar);
        gk4.I(i).A(arrayList);
    }

    public final void a() {
        uca ucaVar;
        hh7 message;
        int i = this.d;
        if (aee.h(i).p() || (ucaVar = this.b) == null) {
            return;
        }
        for (int i2 = 0; i2 < ucaVar.getChildCount(); i2++) {
            try {
                View childAt = ucaVar.getChildAt(i2);
                if ((childAt instanceof wca) && (message = ((wca) childAt).a.getMessage()) != null) {
                    int l = gk4.I(i).l(message.W0());
                    if (l != 0) {
                        c(false, l == 2);
                    } else {
                        int n = gk4.I(i).n(message.W0());
                        if (n != 0) {
                            c(true, n == 2);
                        } else {
                            continue;
                        }
                    }
                    return;
                }
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.T = z;
        setPadding(0, i, 0, i2);
        uca ucaVar = this.b;
        if (z) {
            ucaVar.y1(0, i, 0, i2);
        } else {
            ucaVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ucaVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.T = false;
    }

    public final void c(boolean z, boolean z2) {
        if (this.K == null || !this.b.K) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= wp7.w1(this.d).r4.z2.f() * 1000) {
            ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
            if (aee.h(this.d).p() || wp7.w1(this.d).T3()) {
                return;
            }
            int i = this.d;
            SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) (z ? wp7.w1(i).r4.F3.i : wp7.w1(i).r4.G3.i)) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
            spannableString.setSpan(new wae(an.o()), 0, spannableString.length(), 33);
            if (this.K.hasStoryViewer()) {
                return;
            }
            p51 I = w51.b0(this.K).I(R.raw.speed_limit, oo6.M0(z ? 2131743251 : 2131751271, null), an.L2(an.S2(oo6.M0(z ? 2131743250 : 2131751270, null), -1, 2, new sca(this, (byte) 1), null), spannableString, "%d"));
            I.j = 8000;
            I.k(false);
        }
    }

    public final void d(boolean z) {
        zc zcVar = this.c;
        zcVar.m(0, ((zca) zcVar.d).r);
        if (!TextUtils.isEmpty(this.O)) {
            int i = this.d;
            if (!bx3.q(i).K.isEmpty() || !bx3.q(i).L.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                gk4.I(this.d).A(arrayList);
                gk4.I(this.d).S(arrayList2);
                String lowerCase = this.O.toLowerCase();
                boolean equals = lowerCase.equals(this.P);
                this.P = lowerCase;
                Utilities.g.a(this.Q);
                iv3 iv3Var = Utilities.g;
                rca rcaVar = new rca(this, arrayList, lowerCase, arrayList2);
                this.Q = rcaVar;
                iv3Var.c(rcaVar, equals ? 0L : 300L);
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
            this.R.b(0);
        }
        if (this.S) {
            this.h.clear();
            this.n.clear();
        }
        gk4.I(this.d).A(this.h);
        gk4.I(this.d).S(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((hh7) this.e.get(i2)).Y5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((hh7) this.f.get(i3)).Y5(null, true);
        }
        this.P = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(oo6.M0(2131745370, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.k5) {
            if (getVisibility() == 0) {
                bx3.q(this.d).M.clear();
            }
            d(true);
        } else if (i == q28.z3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        qo9 W;
        zc zcVar = this.c;
        if (!z) {
            f(arrayList, arrayList2);
            zcVar.f();
            return;
        }
        int i = this.s;
        int i2 = this.w;
        int i3 = this.x;
        int i4 = this.y;
        int i5 = this.H;
        int i6 = this.I;
        int i7 = this.r;
        ArrayList arrayList3 = new ArrayList(this.e);
        ArrayList arrayList4 = new ArrayList(this.f);
        f(arrayList, arrayList2);
        oae.b(new vca(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(zcVar);
        int i8 = 0;
        while (true) {
            uca ucaVar = this.b;
            if (i8 >= ucaVar.getChildCount()) {
                return;
            }
            View childAt = ucaVar.getChildAt(i8);
            int U = RecyclerView.U(childAt);
            if (U >= 0 && (W = ucaVar.W(childAt)) != null && !W.r()) {
                if (childAt instanceof kh5) {
                    zcVar.t(W, U);
                } else if (childAt instanceof wca) {
                    rwa rwaVar = ((wca) childAt).a;
                    rwaVar.f(true);
                    int i1 = rwaVar.getMessage().i1();
                    long E0 = hh7.E0(rwaVar.getMessage().k);
                    fp4 fp4Var = this.N;
                    fp4Var.a = E0;
                    fp4Var.b = i1;
                    rwaVar.b(this.M.b(fp4Var), true);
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
            hh7 hh7Var = (hh7) obj;
            if (!hh7Var.s4() && !hh7.d5(hh7Var.k)) {
                arrayList3.add(hh7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hh7 hh7Var2 = (hh7) obj2;
            if (!hh7Var2.s4() && !hh7.d5(hh7Var2.k)) {
                arrayList4.add(hh7Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.L = false;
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
                if (gk4.I(this.d).V(((hh7) arrayList3.get(i)).W0())) {
                    this.L = true;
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
        this.H = i7;
        int size4 = arrayList4.size() + i7;
        this.r = size4;
        this.I = size4;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.f(this.d).b(this, q28.k5);
        q28.f(this.d).b(this, q28.z3);
        if (getVisibility() == 0) {
            bx3.q(this.d).M.clear();
        }
        byte b = 0;
        if (!this.S) {
            this.S = true;
            Utilities.g.b(new sca(this, b));
        }
        d(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        q28.f(i).n(this, q28.k5);
        q28.f(i).n(this, q28.z3);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(mp4 mp4Var) {
        this.M = mp4Var;
    }
}
