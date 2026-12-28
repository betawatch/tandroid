// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z44 extends jf9 {
    public b04 I;
    public boolean J;
    public int K;
    public int L;
    public boolean O;
    public final /* synthetic */ t54 P;
    public final Context c;
    public final boolean d;
    public final b54 e;
    public final int f;
    public int h;
    public qzc n;
    public String r;
    public boolean s;
    public boolean w;
    public String x;
    public final ArrayList y = new ArrayList();
    public final HashMap H = new HashMap();
    public int M = -1;
    public int N = -1;

    public z44(t54 t54Var, Context context, boolean z, int i) {
        this.P = t54Var;
        this.c = context;
        this.d = z;
        this.f = i;
        this.e = z ? null : new b54(t54Var, context);
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return kg9Var.f == 0;
    }

    public final void E(String str, String str2, boolean z, boolean z2, boolean z3, String str3, TLObject tLObject) {
        t54 t54Var = this.P;
        j34 j34Var = t54Var.l0;
        HashMap hashMap = t54Var.p0;
        z44 z44Var = t54Var.r0;
        if (str == null || !str.equals(this.x)) {
            return;
        }
        this.h = 0;
        if (z3 && (!(tLObject instanceof kad) || ((kad) tLObject).results.isEmpty())) {
            F(str, str2, z, z2, false);
            return;
        }
        HashMap hashMap2 = this.H;
        boolean z4 = this.d;
        ArrayList arrayList = this.y;
        if (!z4 && TextUtils.isEmpty(str2)) {
            arrayList.clear();
            hashMap2.clear();
            t54Var.s0.d(false);
        }
        if (tLObject instanceof kad) {
            int size = arrayList.size();
            kad kadVar = (kad) tLObject;
            if (!hashMap.containsKey(str3)) {
                hashMap.put(str3, kadVar);
            }
            if (!z3 && kadVar.cache_time != 0) {
                xl7.b0(t54Var.g1).A1(str3, kadVar);
            }
            this.r = kadVar.next_offset;
            int i = 0;
            for (int i2 = 0; i2 < kadVar.results.size(); i2++) {
                frb frbVar = kadVar.results.get(i2);
                if (!hashMap2.containsKey(frbVar.id)) {
                    frbVar.query_id = kadVar.query_id;
                    arrayList.add(frbVar);
                    hashMap2.put(frbVar.id, frbVar);
                    i++;
                }
            }
            this.s = size == arrayList.size() || TextUtils.isEmpty(this.r);
            if (i != 0) {
                if (z2 && size == 0) {
                    f();
                } else {
                    I();
                    if (z4) {
                        int i3 = this.L;
                        if (size != 0) {
                            z44Var.getClass();
                            g(i3 + size);
                            int i4 = this.L;
                            z44Var.getClass();
                            p(i4 + size + 1, i);
                        } else {
                            z44Var.getClass();
                            p(i3, i + 1);
                        }
                    } else {
                        if (size != 0) {
                            g(size);
                        }
                        z44Var.getClass();
                        p(size, i);
                    }
                }
            } else if (arrayList.isEmpty()) {
                f();
            }
        } else {
            f();
        }
        if (z4) {
            return;
        }
        if (j34Var.getAdapter() != this) {
            j34Var.setAdapter(this);
        }
        if (z2 && !TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            t54Var.m0.g1(0, 0);
            t54Var.C(2);
        }
    }

    public final void F(final String str, final String str2, final boolean z, final boolean z2, final boolean z3) {
        t54 t54Var = this.P;
        HashMap hashMap = t54Var.p0;
        j34 j34Var = t54Var.l0;
        h34 h34Var = t54Var.s0;
        int i = t54Var.g1;
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.x = str;
        this.w = z2;
        b54 b54Var = this.e;
        if (b54Var != null) {
            b54Var.c(z2);
        }
        TLObject g2 = gj7.w1(i).g2(gj7.w1(i).u3);
        boolean z4 = g2 instanceof qzc;
        boolean z5 = this.d;
        if (!z4) {
            if (z) {
                if (!this.J) {
                    this.J = true;
                    qtd qtdVar = new qtd();
                    qtdVar.username = gj7.w1(i).u3;
                    ConnectionsManager.getInstance(i).sendRequest(qtdVar, new fg(this, (byte) 24));
                }
                if (z5) {
                    return;
                }
                h34Var.d(true);
                return;
            }
            return;
        }
        if (!z5 && TextUtils.isEmpty(str2)) {
            h34Var.d(true);
        }
        this.n = (qzc) g2;
        final String p = ss6.p("gif_search_", str, "_", str2);
        RequestDelegate requestDelegate = new RequestDelegate() { // from class: x44
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                final z44 z44Var = z44.this;
                final String str3 = str;
                final String str4 = str2;
                final boolean z6 = z;
                final boolean z7 = z2;
                final boolean z8 = z3;
                final String str5 = p;
                nm.h3(new Runnable() { // from class: y44
                    @Override // java.lang.Runnable
                    public final void run() {
                        z44.this.E(str3, str4, z6, z7, z8, str5, tLObject);
                    }
                });
            }
        };
        if (!z3 && !z5 && z2 && TextUtils.isEmpty(str2)) {
            this.y.clear();
            this.H.clear();
            if (j34Var.getAdapter() != this) {
                j34Var.setAdapter(this);
            }
            f();
            t54Var.m0.g1(0, 0);
            t54Var.C(2);
        }
        if (z3 && hashMap.containsKey(p)) {
            E(str, str2, z, z2, true, p, (TLObject) hashMap.get(p));
            return;
        }
        if (t54Var.o0.a.contains(p)) {
            return;
        }
        if (z3) {
            this.h = -1;
            xl7.b0(i).O(p, requestDelegate);
            return;
        }
        wyd wydVar = new wyd();
        if (str == null) {
            str = "";
        }
        wydVar.query = str;
        wydVar.bot = gj7.w1(i).u1(this.n);
        wydVar.offset = str2;
        wydVar.peer = new x5c();
        this.h = ConnectionsManager.getInstance(i).sendRequest(wydVar, requestDelegate);
    }

    public final void G(String str, boolean z) {
        t54 t54Var = this.P;
        j34 j34Var = t54Var.l0;
        int i = t54Var.g1;
        if (this.d) {
            return;
        }
        int i2 = this.h;
        if (i2 != 0) {
            if (i2 >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.h, true);
            }
            this.h = 0;
        }
        this.w = false;
        b54 b54Var = this.e;
        if (b54Var != null) {
            b54Var.c(false);
        }
        b04 b04Var = this.I;
        if (b04Var != null) {
            nm.r(b04Var);
        }
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase();
            this.x = lowerCase;
            if (TextUtils.isEmpty(lowerCase)) {
                return;
            }
            b04 b04Var2 = new b04(this, str, (byte) 8);
            this.I = b04Var2;
            nm.i3(b04Var2, z ? 300L : 0L);
            return;
        }
        this.x = null;
        if (this.O) {
            F("", "", true, true, true);
            return;
        }
        int currentPosition = t54Var.t0.getCurrentPosition();
        if (currentPosition != t54Var.v0 && currentPosition != t54Var.w0) {
            H((String) gj7.w1(i).D3.get(currentPosition - t54Var.x0));
            return;
        }
        of9 adapter = j34Var.getAdapter();
        z44 z44Var = t54Var.r0;
        if (adapter != z44Var) {
            j34Var.setAdapter(z44Var);
        }
    }

    public final void H(String str) {
        if (this.w && TextUtils.equals(this.x, str)) {
            this.P.m0.g1(0, 0);
        } else {
            F(str, "", true, true, true);
        }
    }

    public final void I() {
        this.M = -1;
        this.N = -1;
        this.K = 0;
        boolean z = this.d;
        if (z) {
            this.K = this.L;
        }
        ArrayList arrayList = this.y;
        if (arrayList.isEmpty()) {
            if (z) {
                return;
            }
            this.K++;
            return;
        }
        if (z && this.L > 0) {
            int i = this.K;
            this.K = i + 1;
            this.M = i;
        }
        int i2 = this.K;
        this.N = i2;
        this.K = arrayList.size() + i2;
    }

    @Override // of9
    public final int b() {
        return this.K;
    }

    @Override // of9
    public final int d(int i) {
        return this.d ? i == this.M ? 2 : 0 : this.y.isEmpty() ? 3 : 0;
    }

    @Override // of9
    public final void f() {
        int i;
        t54 t54Var = this.P;
        j34 j34Var = t54Var.l0;
        if (this.d && (i = this.f) != 0) {
            if (i == Integer.MAX_VALUE) {
                this.L = t54Var.m1.size();
            } else {
                a54 a54Var = t54Var.m0;
                if (j34Var.getMeasuredWidth() != 0) {
                    int measuredWidth = j34Var.getMeasuredWidth();
                    int i2 = a54Var.J;
                    int M = nm.M(100.0f);
                    this.L = 0;
                    int size = t54Var.m1.size();
                    int i3 = i2;
                    int i4 = 0;
                    int i5 = 0;
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.Document document = (TLRPC.Document) t54Var.m1.get(i6);
                        uua A1 = hb4.A1(a54Var.D1(document, document.attributes));
                        int min = Math.min(i2, (int) Math.floor((((A1.a / A1.b) * M) / measuredWidth) * i2));
                        if (i3 < min) {
                            this.L += i4;
                            i5++;
                            if (i5 == i) {
                                break;
                            }
                            i3 = i2;
                            i4 = 0;
                        }
                        i4++;
                        i3 -= min;
                    }
                    if (i5 < i) {
                        this.L += i4;
                    }
                }
            }
        }
        I();
        super.f();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        if (kg9Var.f != 0) {
            return;
        }
        qy2 qy2Var = (qy2) kg9Var.a;
        int i2 = this.N;
        if (i2 >= 0 && i >= i2) {
            qy2Var.e((frb) this.y.get(i - i2), this.n, true, false, false, true);
            return;
        }
        TLRPC.Document document = (TLRPC.Document) this.P.m1.get(i);
        qy2Var.getClass();
        qy2Var.d(0, "gif" + document, document);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        if (i != 0) {
            t54 t54Var = this.P;
            if (i == 1) {
                view = new View(t54Var.getContext());
                view.setLayoutParams(new wf9(-1, t54Var.f1));
            } else if (i != 2) {
                wf9 wf9Var = new wf9(-1, -2);
                view = this.e;
                view.setLayoutParams(wf9Var);
            } else {
                vbb vbbVar = new vbb(this.c, false, false, t54Var.d2, t54Var.l2);
                vbbVar.a(0, ki6.M0(2131750757, null));
                wf9 wf9Var2 = new wf9(-1, -2);
                ((ViewGroup.MarginLayoutParams) wf9Var2).topMargin = nm.M(2.5f);
                ((ViewGroup.MarginLayoutParams) wf9Var2).bottomMargin = nm.M(5.5f);
                vbbVar.setLayoutParams(wf9Var2);
                view = vbbVar;
            }
        } else {
            qy2 qy2Var = new qy2(this.c);
            qy2Var.setIsKeyboard(true);
            qy2Var.setCanPreviewGif(true);
            view = qy2Var;
        }
        return new ue9(view);
    }
}
