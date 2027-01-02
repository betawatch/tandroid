// default package

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zx2 extends nz0 implements s84 {
    public static final /* synthetic */ int l2 = 0;
    public final t84 R1;
    public final wn0 S1;
    public final HashMap T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public String W1;
    public jgf X1;
    public final e61 Y1;
    public final w8 Z1;
    public final up0 a2;
    public final fr4 b2;
    public final u85 c2;
    public final HashMap d2;
    public mm9 e2;
    public int f2;
    public final int g2;
    public final FrameLayout h2;
    public HashSet i2;
    public final Rect j2;
    public we5 k2;

    public zx2(Context context, ave aveVar) {
        super(2, 0, aveVar, context, true);
        q33 q33Var = q33.h;
        this.R1 = new t84(3, this, q33Var, 350L);
        this.S1 = new wn0(4, this, q33Var, 320L, false);
        this.T1 = new HashMap();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.d2 = new HashMap();
        this.j2 = new Rect();
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.u1 = false;
        this.g2 = rd7.w1(this.a).r4.Z.f();
        pm.T(getWindow());
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, pm.M(68.0f) + pm.n);
        this.m1.setClipToPadding(false);
        byte b = 5;
        this.m1.l(new un2(this, b));
        this.m1.setOnItemClickListener(new wx2(this, aveVar, context));
        e61 e61Var = new e61(aveVar, context, true);
        this.Y1 = e61Var;
        e61Var.f();
        e61Var.setCountFilled(true);
        e61Var.setText(md6.M0(2131745475, null));
        e61Var.setOnClickListener(new tx2(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.Z1 = w8Var;
        fwe.X(w8Var, eve.Bi, aveVar);
        w8Var.setText(md6.M0(2131745475, null));
        w8Var.setTypeface(pm.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        w8Var.setVisibility(8);
        bai.a(w8Var);
        this.n1.y().addView(w8Var, f2i.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new tx2(this, (byte) 1));
        br4 br4Var = new br4(context, aveVar);
        String M0 = md6.M0(2131746658, null);
        n7 n7Var = br4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new u(this, (byte) 21));
        fr4 fr4Var = new fr4(context, this.a);
        this.b2 = fr4Var;
        fr4Var.setDelegate(new ux2(this));
        up0 up0Var = new up0(this, aveVar, context);
        this.a2 = up0Var;
        int i2 = this.v0;
        up0Var.setPadding(i2, 0, i2, 0);
        up0Var.addView(br4Var, f2i.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        up0Var.addView(fr4Var, f2i.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        u85 u85Var = new u85(18, aveVar, context);
        this.c2 = u85Var;
        u85Var.setTranslationY(pm.M(48.0f));
        u85Var.b(md6.M0(2131745339, null), md6.M0(2131751380, null), new tx2(this, (byte) 2));
        up0Var.addView(u85Var, f2i.e(-1, 32, 48));
        this.b.addView(up0Var, f2i.e(-1, jq7.s3, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pm.M(10.0f) + this.v0, pm.M(10.0f), pm.M(10.0f) + this.v0, pm.M(10.0f) + pm.n);
        frameLayout.addView(e61Var, f2i.c(48.0f, -1));
        this.b.addView(frameLayout, f2i.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        frameLayout2.setTranslationY((-pm.n) - pm.M(68.0f));
        this.b.addView(frameLayout2, f2i.e(-1, jq7.f2, 80));
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33Var);
        wb3Var.C = false;
        wb3Var.m = false;
        this.m1.setItemAnimator(wb3Var);
        this.m1.i(new xx2(this, aveVar));
        fe2 fe2Var = new fe2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
        y6e y6eVar = new y6e();
        y6eVar.lang_code = md6.D0().B != null ? md6.D0().B.c() : Locale.getDefault().getCountry();
        connectionsManager.sendRequest(y6eVar, new jg(fe2Var, b));
        ey0 ey0Var = this.c;
        ux2 ux2Var = new ux2(this);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(ey0Var, ux2Var);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new i82(this, (byte) 13), this.K0);
        this.X1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131753243, null);
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i != 3) {
            if (i == 4) {
                jq4.d(this.Z1, f);
            }
        } else {
            U0();
            this.c2.setTranslationY(pm.M(48.0f) + f);
            this.a2.invalidate();
        }
    }

    public final void U0() {
        int M = pm.M(56.0f) + a.getCurrentActionBarHeight() + pm.m + ((int) this.R1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - pm.n) - pm.M(34.0f);
        Rect rect = this.j2;
        boolean z = (rect.top == M && rect.bottom == measuredHeight) ? false : true;
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        a89 a89Var = this.m1;
        a89Var.setClipBounds(rect);
        if (z) {
            a89Var.invalidate();
        }
    }

    public final void V0() {
        a89 a89Var;
        float f = pm.q.y;
        int i = 0;
        while (true) {
            a89Var = this.m1;
            if (i >= a89Var.getChildCount()) {
                break;
            }
            View childAt = a89Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + pm.m, f + pm.M(8.0f));
        up0 up0Var = this.a2;
        if (up0Var.getTranslationY() != max) {
            up0Var.setTranslationY(max);
            a89Var.invalidate();
        }
    }

    public final void W0(Pair pair) {
        Map map = (Map) pair.first;
        HashMap hashMap = this.T1;
        hashMap.putAll(map);
        Collection collection = (Collection) pair.second;
        ArrayList arrayList = this.U1;
        arrayList.addAll(collection);
        Map.-EL.forEach(hashMap, new vx2(this, (byte) 0));
        HashSet hashSet = this.i2;
        HashMap hashMap2 = this.d2;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        r8 = null;
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    for (ujd ujdVar : (List) hashMap.get((String) obj)) {
                        if (TextUtils.equals(str, ujdVar.iso2)) {
                            break;
                        }
                    }
                }
                if (ujdVar != null) {
                    we5 we5Var = new we5(getContext(), ujdVar);
                    we5Var.setOnClickListener(new tx2(this, (byte) 3));
                    this.b2.a(we5Var);
                    hashMap2.put(ujdVar.iso2, we5Var);
                }
            }
        }
        this.X1.O(true);
        this.Y1.c(hashMap2.size(), true);
    }

    public final void X0(View view) {
        we5 we5Var = (we5) view;
        if (!we5Var.H) {
            we5 we5Var2 = this.k2;
            if (we5Var2 != null) {
                we5Var2.a();
            }
            this.k2 = we5Var;
            we5Var.b();
            return;
        }
        this.k2 = null;
        this.b2.c(we5Var);
        String countryIso2 = we5Var.getCountryIso2();
        HashMap hashMap = this.d2;
        hashMap.remove(countryIso2);
        this.Y1.c(hashMap.size(), true);
        this.X1.O(true);
    }

    @Override // ny0
    public final void Y() {
        U0();
        V0();
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
