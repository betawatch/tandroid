// default package

import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class xo3 extends jf9 {
    public String A0;
    public xo6 B0;
    public final ArrayList C0;
    public boolean D0;
    public ll4 E0;
    public int F0;
    public boolean G0;
    public String H;
    public int H0;
    public oje I0;
    public int J0;
    public boolean K0;
    public boolean L0;
    public String Q;
    public boolean R;
    public int T;
    public String V;
    public int W;
    public int X;
    public dl3 Y;
    public final byte Z;
    public boolean a0;
    public boolean b0;
    public boolean d;
    public String d0;
    public final Activity e;
    public byte e0;
    public io3 f;
    public String f0;
    public int g0;
    public io3 h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public final int l0;
    public final qe3 m0;
    public final qo3 n0;
    public qje o0;
    public final long p0;
    public ll7 r;
    public long r0;
    public View s0;
    public zg3 t0;
    public ArrayList u0;
    public final zm3 v0;
    public int w;
    public final int w0;
    public int x;
    public ArrayList x0;
    public final ArrayList y0;
    public final ArrayList z0;
    public uo3 c = uo3.d;
    public int n = -1;
    public ArrayList s = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList I = new ArrayList();
    public final ArrayList J = new ArrayList();
    public ArrayList K = new ArrayList();
    public final ArrayList L = new ArrayList();
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final HashSet P = new HashSet();
    public int S = 0;
    public int U = 0;
    public int c0 = -1;
    public boolean q0 = false;

    /* JADX WARN: Multi-variable type inference failed */
    public xo3(Activity activity, zm3 zm3Var, int i, int i2, qe3 qe3Var, boolean z) {
        int i3 = b6f.w0;
        this.w0 = i3;
        this.x0 = new ArrayList();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = null;
        this.B0 = new xo6();
        this.C0 = new ArrayList();
        this.J0 = -1;
        this.K0 = true;
        this.L0 = true;
        this.m0 = qe3Var;
        this.v0 = zm3Var;
        i5a i5aVar = (i5a) this;
        qo3 qo3Var = new qo3(i5aVar);
        this.n0 = qo3Var;
        qo3Var.a = new bf3(i5aVar, (byte) 2);
        qo3Var.p = z;
        this.e = activity;
        this.Z = i;
        this.l0 = i2;
        this.p0 = b6f.h(i3).e();
        if (i2 != 15) {
            xl7.b0(i3).a.b(new mu(i3, i2, (Object) new po3(this), (byte) 5));
        }
        sy6.e0(i3).Q0(true);
    }

    public static boolean X(String str, String str2) {
        if (str2 != null && str != null) {
            String[] split = str.toLowerCase().split(" ");
            for (int i = 0; i < split.length; i++) {
                String str3 = split[i];
                if (str3 != null && (str3.startsWith(str2) || str2.startsWith(split[i]))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return (i == 1 || i == 4 || i == 10) ? false : true;
    }

    public final void E() {
        StringBuilder sb;
        boolean z = this.R;
        ArrayList arrayList = this.y0;
        ArrayList arrayList2 = this.z0;
        if (z) {
            sb = null;
            while (arrayList2.size() > 0) {
                wo3 wo3Var = (wo3) arrayList2.remove(0);
                this.x0.remove(wo3Var);
                arrayList.remove(wo3Var);
                this.B0.l(wo3Var.c);
                if (sb == null) {
                    sb = new StringBuilder("did IN (");
                    sb.append(wo3Var.c);
                } else {
                    sb.append(", ");
                    sb.append(wo3Var.c);
                }
            }
            if (sb == null) {
                sb = new StringBuilder("1");
            } else {
                sb.append(")");
            }
        } else {
            arrayList2.clear();
            arrayList.clear();
            this.x0.clear();
            this.B0.b();
            sb = new StringBuilder("1");
        }
        String str = this.Q;
        G(str != null ? str.trim() : null);
        f();
        boolean z2 = this.R;
        int i = this.w0;
        if (z2) {
            xl7.b0(i).a.b(new zg3((i5a) this, sb, (byte) 12));
        } else {
            xl7.b0(i).a.b(new wx0(i, (byte) 4));
        }
    }

    public final boolean F(Object obj) {
        if (this.l0 != 14) {
            return true;
        }
        boolean z = obj instanceof qzc;
        zm3 zm3Var = this.v0;
        if (z) {
            return ((qzc) obj).bot ? zm3Var.F2 : zm3Var.E2;
        }
        if (!(obj instanceof tub)) {
            return false;
        }
        tub tubVar = (tub) obj;
        return pe2.T(tubVar) ? zm3Var.D2 : pe2.n0(tubVar) ? zm3Var.A2 || zm3Var.B2 : zm3Var.A2 || zm3Var.C2;
    }

    public final void G(String str) {
        dl3 dl3Var;
        String str2;
        String str3;
        this.A0 = str;
        ArrayList arrayList = this.z0;
        arrayList.clear();
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList2 = this.y0;
            arrayList2.clear();
            int size = this.x0.size();
            for (int i = 0; i < size; i++) {
                dl3 dl3Var2 = this.Y;
                if ((dl3Var2 == null || dl3Var2.a() != ((wo3) this.x0.get(i)).c) && F(((wo3) this.x0.get(i)).a)) {
                    arrayList2.add((wo3) this.x0.get(i));
                }
            }
            return;
        }
        String lowerCase = str.toLowerCase();
        int size2 = this.x0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            wo3 wo3Var = (wo3) this.x0.get(i2);
            if (wo3Var != null && wo3Var.a != null && (((dl3Var = this.Y) == null || dl3Var.a() != wo3Var.c) && F(((wo3) this.x0.get(i2)).a))) {
                TLObject tLObject = wo3Var.a;
                if (tLObject instanceof tub) {
                    tub tubVar = (tub) tLObject;
                    str2 = tubVar.monoforum ? kt4.i(this.w0, tubVar, false) : tubVar.title;
                    str3 = ((tub) wo3Var.a).username;
                } else if (tLObject instanceof qzc) {
                    str2 = n6f.r((qzc) tLObject);
                    str3 = ((qzc) wo3Var.a).username;
                } else if (tLObject instanceof dwb) {
                    str2 = ((dwb) tLObject).title;
                    str3 = null;
                } else {
                    str2 = null;
                    str3 = null;
                }
                if ((str2 != null && X(str2.toLowerCase(), lowerCase)) || (str3 != null && X(str3.toLowerCase(), lowerCase))) {
                    arrayList.add(wo3Var);
                }
                if (arrayList.size() >= 5) {
                    return;
                }
            }
        }
    }

    public final SpannableStringBuilder H(uo3 uo3Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(uo3Var.c, null));
        spannableStringBuilder.append((CharSequence) "v");
        spannableStringBuilder.setSpan(new so2(R.drawable.arrows_select, 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    /* JADX WARN: Type inference failed for: r1v14, types: [boolean] */
    public final Object I(int i) {
        int i2;
        int i3;
        tub O0;
        int i4;
        ArrayList arrayList = this.y;
        if (!arrayList.isEmpty()) {
            if (i > 0 && i - 1 < arrayList.size()) {
                return arrayList.get(i4);
            }
            i = du2.l(1, i, arrayList);
        }
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            if (i > 0) {
                return arrayList2.get(i - 1);
            }
            return null;
        }
        if (O()) {
            ?? L = L();
            ArrayList arrayList3 = this.R ? this.z0 : this.y0;
            if (i > L && (i3 = (i - 1) - (L == true ? 1 : 0)) < arrayList3.size()) {
                TLObject tLObject = ((wo3) arrayList3.get(i3)).a;
                boolean z = tLObject instanceof qzc;
                int i5 = this.w0;
                if (!z) {
                    return (!(tLObject instanceof tub) || (O0 = gj7.w1(i5).O0(Long.valueOf(((tub) tLObject).id))) == null) ? tLObject : O0;
                }
                qzc b2 = gj7.w1(i5).b2(Long.valueOf(((qzc) tLObject).id));
                return b2 != null ? b2 : tLObject;
            }
            i -= J();
        }
        ArrayList arrayList4 = this.J;
        if (!arrayList4.isEmpty()) {
            if (i > 0 && i <= arrayList4.size()) {
                return arrayList4.get(i - 1);
            }
            i = du2.l(1, i, arrayList4);
        }
        ArrayList arrayList5 = this.I;
        if (!arrayList5.isEmpty()) {
            if (i > 0 && i <= arrayList5.size()) {
                return arrayList5.get(i - 1);
            }
            i = du2.l(1, i, arrayList5);
        }
        qo3 qo3Var = this.n0;
        ArrayList arrayList6 = qo3Var.e;
        ArrayList arrayList7 = qo3Var.d;
        ArrayList arrayList8 = qo3Var.j;
        int size = this.s.size();
        int size2 = arrayList7.size();
        if (size + size2 > 0 && (J() > 0 || !arrayList4.isEmpty() || !arrayList.isEmpty())) {
            if (i == 0) {
                return null;
            }
            i--;
        }
        int size3 = arrayList8.size();
        if (size3 > 3 && this.L0) {
            size3 = 3;
        }
        int size4 = arrayList6.size();
        int i6 = (size4 <= 3 || !this.K0) ? size4 : 3;
        boolean isEmpty = arrayList6.isEmpty();
        int i7 = 0;
        ArrayList arrayList9 = this.O;
        int size5 = (isEmpty && arrayList9.isEmpty()) ? 0 : arrayList9.size() + i6 + 1;
        if (i >= 0 && i < size) {
            return this.s.get(i);
        }
        int i8 = i - size;
        if (i8 >= 0 && i8 < size2) {
            return arrayList7.get(i8);
        }
        int i9 = i8 - size2;
        if (i9 >= 0 && i9 < size3) {
            return arrayList8.get(i9);
        }
        int i10 = i9 - size3;
        if (i10 <= 0 || i10 >= size5) {
            i2 = i10 - size5;
        } else {
            int i11 = i10 - 1;
            if (i11 >= 0 && i11 < arrayList9.size()) {
                return arrayList9.get(i11);
            }
            i2 = i11 - arrayList9.size();
            if (i2 >= 0 && i2 < arrayList6.size()) {
                return arrayList6.get(i2);
            }
        }
        ArrayList arrayList10 = this.L;
        int size6 = arrayList10.isEmpty() ? 0 : arrayList10.size() + 1;
        if (i2 > 0 && i2 <= arrayList10.size()) {
            return arrayList10.get(i2 - 1);
        }
        if (!this.b0 && !arrayList10.isEmpty()) {
            i7 = 1;
        }
        int i12 = i2 - (size6 + i7);
        ArrayList arrayList11 = this.M;
        if (!arrayList11.isEmpty()) {
            arrayList11.size();
        }
        if (i12 <= 0 || i12 > arrayList11.size()) {
            return null;
        }
        return arrayList11.get(i12 - 1);
    }

    public final int J() {
        ArrayList arrayList = this.R ? this.z0 : this.y0;
        return (L() ? 1 : 0) + (!arrayList.isEmpty() ? arrayList.size() + 1 : 0);
    }

    public final int K() {
        if (this.H0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        int size = arrayList.isEmpty() ? 0 : arrayList.size() + 1;
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + size;
        }
        if (O()) {
            size += J();
            if (!this.R) {
                return size;
            }
        }
        ArrayList arrayList3 = this.J;
        if (!arrayList3.isEmpty()) {
            size = size + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.I;
        if (!arrayList4.isEmpty()) {
            size += arrayList4.size() + 1;
        }
        int size2 = this.s.size();
        int size3 = this.n0.d.size();
        int i = size + size2 + size3;
        return size2 + size3 > 0 ? (J() <= 0 && arrayList3.isEmpty() && arrayList.isEmpty()) ? i : i + 1 : i;
    }

    public final boolean L() {
        if (this.R || sy6.e0(this.w0).m1.isEmpty()) {
            return false;
        }
        return this.l0 != 14 || this.v0.E2;
    }

    public final boolean M() {
        return R() && J() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v9, types: [boolean] */
    public final boolean N(int i) {
        int i2;
        int i3;
        if (this.R && this.N.isEmpty()) {
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                i = du2.l(1, i, arrayList);
            }
            if (O()) {
                ?? L = L();
                ArrayList arrayList2 = this.R ? this.z0 : this.y0;
                if (i <= L || (i - 1) - (L == true ? 1 : 0) >= arrayList2.size()) {
                    i -= J();
                }
            }
            qo3 qo3Var = this.n0;
            ArrayList arrayList3 = qo3Var.e;
            ArrayList arrayList4 = qo3Var.d;
            int size = this.s.size();
            int size2 = arrayList4.size();
            int size3 = qo3Var.j.size();
            if (size3 > 3 && this.L0) {
                size3 = 3;
            }
            int size4 = arrayList3.size();
            int i4 = (size4 <= 3 || !this.K0) ? size4 : 3;
            boolean isEmpty = arrayList3.isEmpty();
            ArrayList arrayList5 = this.O;
            int size5 = (isEmpty && arrayList5.isEmpty()) ? 0 : arrayList5.size() + i4 + 1;
            int size6 = this.I.size();
            if (size6 > 0) {
                if (i < 0 || i >= size6) {
                    i -= size6 + 1;
                }
            }
            if (size + size2 > 0 && (J() > 0 || !this.J.isEmpty() || !arrayList.isEmpty())) {
                if (i != 0) {
                    i--;
                }
            }
            if ((i < 0 || i >= size) && (((i2 = i - size) < 0 || i2 >= size2) && ((i3 = i2 - size2) <= 0 || i3 >= size3))) {
                int i5 = i3 - size3;
                if (i5 > 0 && i5 < size5) {
                    return true;
                }
                int i6 = i5 - size5;
                ArrayList arrayList6 = this.L;
                int size7 = arrayList6.isEmpty() ? 0 : arrayList6.size() + 1;
                if (i6 <= 0 || i6 >= size7) {
                    ArrayList arrayList7 = this.M;
                    if (!arrayList7.isEmpty()) {
                        arrayList7.size();
                    }
                    if (this.c != uo3.d || this.d) {
                        arrayList7.isEmpty();
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final boolean O() {
        return this.Z != 2 && M();
    }

    public final void P() {
        if ((this.U == 0 || this.S == 0) && this.k0 == this.h0) {
            dl3 dl3Var = this.Y;
            if (dl3Var == null || dl3Var.a() == 0 || this.b0) {
                V(this.k0, this.d0);
            } else {
                U(this.k0, this.d0);
            }
        }
    }

    public final void Q(long j, TLObject tLObject) {
        wo3 wo3Var = (wo3) this.B0.f(j);
        if (wo3Var == null) {
            wo3Var = new wo3();
            this.B0.k(j, wo3Var);
        } else {
            this.x0.remove(wo3Var);
        }
        this.x0.add(0, wo3Var);
        wo3Var.c = j;
        wo3Var.a = tLObject;
        wo3Var.b = (int) (System.currentTimeMillis() / 1000);
        String str = this.Q;
        G(str != null ? str.trim() : null);
        f();
        int i = this.w0;
        xl7.b0(i).a.b(new bo0(i, j, (byte) 2));
    }

    public final boolean R() {
        int i = this.l0;
        return (i == 2 || i == 4 || i == 5 || i == 6 || i == 1 || i == 11 || i == 15) ? false : true;
    }

    public final void S() {
        int K;
        ArrayList arrayList = this.O;
        if (arrayList.isEmpty() || (K = K()) >= b()) {
            return;
        }
        int size = arrayList.size();
        arrayList.clear();
        q(K + 1, size);
        int size2 = this.n0.e.size();
        if (this.K0) {
            size2 = Math.min(3, size2);
        }
        if (size2 <= 0) {
            s(K);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void T(int i, String str) {
        String str2;
        if (str != null && str.equals(this.Q) && (i == this.G0 || TextUtils.isEmpty(str))) {
            return;
        }
        this.Q = str;
        this.G0 = i;
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        io3 io3Var = this.h;
        if (io3Var != null) {
            nm.r(io3Var);
            this.h = null;
        }
        ll7 ll7Var = this.r;
        if (ll7Var != null) {
            nm.r(ll7Var);
            this.r = null;
        }
        if (this.n >= 0) {
            ConnectionsManager.getInstance(this.w0).cancelRequest(this.n, true);
            this.n = -1;
        }
        String trim = str != null ? str.trim() : null;
        G(trim);
        byte b = 0;
        if (!TextUtils.equals(this.V, trim)) {
            this.V = trim;
            this.O.clear();
            if (this.W != 0) {
                ConnectionsManager.getInstance(this.w0).cancelRequest(this.W, true);
                this.W = 0;
            }
            if (trim == null || trim.length() < 4 || (b6f.h(this.w0).p() && gj7.w1(this.w0).N2())) {
                this.V = null;
            } else {
                htd htdVar = new htd();
                this.V = trim;
                htdVar.q = trim;
                this.W = ConnectionsManager.getInstance(this.w0).sendRequest(htdVar, new fg((i5a) this, (byte) 19));
            }
        }
        if (TextUtils.isEmpty(trim)) {
            this.A0 = null;
            this.n0.s = false;
            this.s.clear();
            this.K.clear();
            this.N.clear();
            this.w = 0;
            this.x = 0;
            this.H = null;
            this.y.clear();
            this.n0.f(null, null);
            int i2 = this.l0;
            if (i2 != 15) {
                qo3 qo3Var = this.n0;
                boolean z = i2 != 11;
                boolean z2 = z;
                boolean z3 = i2 == 2 || i2 == 11;
                boolean z4 = i2 == 0;
                dl3 dl3Var = this.Y;
                qo3Var.h(null, true, true, z, z2, z3, 0L, z4, 0, 0, dl3Var != null ? dl3Var.a() : 0L, null);
            }
            this.R = false;
            this.h0 = 0;
            this.H0 = 0;
            this.K0 = true;
            this.L0 = true;
            dl3 dl3Var2 = this.Y;
            if (dl3Var2 != null) {
                dl3Var2.e(false, true);
            }
            if (this.l0 != 15) {
                W(null);
                V(0, null);
                U(0, null);
            }
            f();
            this.C0.clear();
            this.D0 = false;
            ll4 ll4Var = this.E0;
            if (ll4Var != null) {
                ((hk3) ll4Var).h(false, null, this.C0, false);
                return;
            }
            return;
        }
        this.n0.f(this.s, this.z0);
        this.w = 0;
        this.x = 0;
        this.H = null;
        this.y.clear();
        if (this.Z != 2 && trim.startsWith("#") && trim.length() == 1) {
            this.a0 = true;
            qo3 qo3Var2 = this.n0;
            if (qo3Var2.s) {
                this.M.clear();
                this.N.clear();
                ArrayList arrayList = this.n0.q;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    this.N.add(((t3a) arrayList.get(i3)).a);
                }
                this.K0 = true;
                this.L0 = true;
                this.H0 = 0;
                f();
                dl3 dl3Var3 = this.Y;
                if (dl3Var3 != null) {
                    dl3Var3.e(false, false);
                }
            } else {
                xl7.b0(qo3Var2.m).a.b(new s3a(qo3Var2, b));
            }
        } else {
            this.N.clear();
        }
        int i4 = this.h0 + 1;
        this.h0 = i4;
        this.H0 = 3;
        this.K0 = true;
        this.L0 = true;
        f();
        dl3 dl3Var4 = this.Y;
        if (dl3Var4 != null) {
            dl3Var4.e(true, false);
        }
        if (trim != null) {
            String trim2 = trim.trim();
            if (trim2.length() > 1 && (trim2.charAt(0) == '#' || trim2.charAt(0) == '$')) {
                int indexOf = trim2.indexOf(64);
                String substring = trim2.substring(1);
                if (indexOf >= 0) {
                    trim2.substring(indexOf + 1);
                }
                str2 = substring;
                is3 is3Var = Utilities.g;
                i5a i5aVar = (i5a) this;
                io3 io3Var2 = new io3(i5aVar, trim, i4, str, (byte) 0);
                this.f = io3Var2;
                is3Var.c(io3Var2, 300L);
                if (str2 == null) {
                    this.H0++;
                    ll7 ll7Var2 = new ll7((Object) i5aVar, i4, (Object) str2, (byte) 20);
                    this.r = ll7Var2;
                    nm.i3(ll7Var2, 300L);
                    return;
                }
                return;
            }
        }
        str2 = null;
        is3 is3Var2 = Utilities.g;
        i5a i5aVar2 = (i5a) this;
        io3 io3Var22 = new io3(i5aVar2, trim, i4, str, (byte) 0);
        this.f = io3Var22;
        is3Var2.c(io3Var22, 300L);
        if (str2 == null) {
        }
    }

    public final void U(int i, String str) {
        dl3 dl3Var = this.Y;
        if (dl3Var == null || dl3Var.a() == 0 || this.Z == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.d0) && TextUtils.isEmpty(str)) {
            return;
        }
        int i2 = this.U;
        int i3 = this.w0;
        if (i2 != 0) {
            ConnectionsManager.getInstance(i3).cancelRequest(this.U, true);
            this.U = 0;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.L;
        if (isEmpty) {
            this.A0 = null;
            this.M.clear();
            arrayList.clear();
            this.X = 0;
            this.d0 = null;
            this.R = false;
            f();
            return;
        }
        if (this.l0 != 15) {
            long a = this.Y.a();
            n2e n2eVar = new n2e();
            n2eVar.limit = 20;
            n2eVar.q = str;
            n2eVar.filter = new bgc((byte) 2);
            n2eVar.peer = gj7.w1(i3).n1(a);
            if (str.equals(this.d0) && !arrayList.isEmpty()) {
                n2eVar.add_offset = arrayList.size();
            }
            this.d0 = str;
            int i4 = 1 + this.X;
            this.X = i4;
            this.U = ConnectionsManager.getInstance(i3).sendRequest(n2eVar, new mo3(this, str, i4, i, n2eVar, (byte) 0), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(int i, String str) {
        if (this.Z != 0) {
            if (TextUtils.isEmpty(this.d0) && TextUtils.isEmpty(str)) {
                return;
            }
            int i2 = this.S;
            int i3 = this.w0;
            if (i2 != 0) {
                ConnectionsManager.getInstance(i3).cancelRequest(this.S, true);
                this.S = 0;
            }
            boolean isEmpty = TextUtils.isEmpty(str);
            ArrayList arrayList = this.M;
            if (isEmpty || this.Y.a() != 0) {
                this.A0 = null;
                arrayList.clear();
                this.L.clear();
                this.T = 0;
                this.d0 = null;
                this.e0 = (byte) 0;
                this.R = false;
                f();
                return;
            }
            G(str);
            this.n0.f(this.s, this.z0);
            if (this.l0 == 15) {
                int i4 = this.H0 - 1;
                this.H0 = i4;
                dl3 dl3Var = this.Y;
                if (dl3Var != null) {
                    dl3Var.e(i4 > 0, true);
                    this.Y.c();
                    return;
                }
                return;
            }
            q2e q2eVar = new q2e();
            byte b = this.c.a;
            q2eVar.broadcasts_only = (b & 2) != 0;
            q2eVar.groups_only = (b & 4) != 0;
            q2eVar.users_only = (b & 8) != 0;
            q2eVar.limit = 20;
            q2eVar.q = str;
            q2eVar.filter = new bgc((byte) 2);
            q2eVar.flags |= 1;
            q2eVar.folder_id = this.G0 ? 1 : 0;
            if (!str.equals(this.d0)) {
                this.d = false;
            }
            if (str.equals(this.d0) && this.e0 == this.c.a && !arrayList.isEmpty() && this.k0 == this.h0) {
                xa7 xa7Var = (xa7) h50.g(1, arrayList);
                q2eVar.offset_id = xa7Var.j1();
                q2eVar.offset_rate = this.g0;
                q2eVar.offset_peer = gj7.w1(i3).n1(xa7.G1(xa7Var.k.peer_id));
            } else {
                q2eVar.offset_rate = 0;
                q2eVar.offset_id = 0;
                q2eVar.offset_peer = new x5c();
            }
            this.d0 = str;
            this.e0 = this.c.a;
            int i5 = this.T + 1;
            this.T = i5;
            this.S = ConnectionsManager.getInstance(i3).sendRequest(q2eVar, new mo3(this, str, i5, i, q2eVar, (byte) 1), 2);
        }
    }

    public final void W(String str) {
        ArrayList arrayList = this.J;
        arrayList.clear();
        dl3 dl3Var = this.Y;
        if (dl3Var == null || dl3Var.a() == 0) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            ArrayList m = gj7.w1(this.w0).m4.m(-this.Y.a());
            String trim = str.trim();
            for (int i = 0; i < m.size(); i++) {
                if (m.get(i) != null && ((TLRPC.TL_forumTopic) m.get(i)).title.toLowerCase().contains(trim)) {
                    arrayList.add((TLRPC.TL_forumTopic) m.get(i));
                    ((TLRPC.TL_forumTopic) m.get(i)).searchQuery = trim;
                }
            }
        }
        f();
    }

    @Override // of9
    public final int b() {
        if (this.H0 == 3) {
            return 0;
        }
        ArrayList arrayList = this.y;
        int size = !arrayList.isEmpty() ? arrayList.size() + 1 : 0;
        ArrayList arrayList2 = this.N;
        if (!arrayList2.isEmpty()) {
            return arrayList2.size() + 1 + size;
        }
        if (O()) {
            size += J();
            if (!this.R) {
                return size;
            }
        }
        ArrayList arrayList3 = this.J;
        if (!arrayList3.isEmpty()) {
            size = size + 1 + arrayList3.size();
        }
        ArrayList arrayList4 = this.I;
        if (!arrayList4.isEmpty()) {
            size += arrayList4.size() + 1;
        }
        int size2 = this.s.size();
        qo3 qo3Var = this.n0;
        int size3 = qo3Var.d.size();
        int i = size + size2 + size3;
        int size4 = qo3Var.e.size();
        if (size4 > 3 && this.K0) {
            size4 = 3;
        }
        int size5 = this.O.size() + size4;
        int size6 = qo3Var.j.size();
        if (size6 > 3 && this.L0) {
            size6 = 3;
        }
        if (size2 + size3 > 0 && (J() > 0 || !arrayList3.isEmpty() || !arrayList.isEmpty())) {
            i++;
        }
        if (size5 != 0) {
            i += size5 + 1;
        }
        if (size6 != 0) {
            i += size6;
        }
        ArrayList arrayList5 = this.L;
        int size7 = arrayList5.size();
        if (size7 != 0) {
            i += size7 + 1 + (!this.b0 ? 1 : 0);
        }
        if (!this.b0) {
            this.c0 = i;
        }
        ArrayList arrayList6 = this.M;
        int size8 = arrayList6.size();
        if ((this.c != uo3.d || this.d) && arrayList6.isEmpty()) {
            size8 = this.d ? 3 : 1;
        }
        int i2 = (arrayList5.isEmpty() || this.b0) ? size8 : 0;
        if (i2 != 0) {
            i += i2 + 1 + (!this.a0 ? 1 : 0);
        }
        if (this.b0) {
            this.c0 = i;
        }
        this.F0 = i;
        return i;
    }

    @Override // of9
    public final long c(int i) {
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0142, code lost:
    
        if (r14 == 0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0144, code lost:
    
        if (r14 != r6) goto L134;
     */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean] */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        int i2;
        if (this.N.isEmpty()) {
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                if (i != 0) {
                    int i3 = i - 1;
                    if (i3 < arrayList.size()) {
                        return 9;
                    }
                    i = i3 - arrayList.size();
                }
            }
            if (O()) {
                ?? L = L();
                if (i < L) {
                    return 6;
                }
                if (i != L) {
                    if (i >= J()) {
                        i -= J();
                    }
                    return 0;
                }
            }
            ArrayList arrayList2 = this.J;
            if (!arrayList2.isEmpty()) {
                if (i != 0) {
                    if (i <= arrayList2.size()) {
                        return 3;
                    }
                    i = du2.l(1, i, arrayList2);
                }
            }
            ArrayList arrayList3 = this.I;
            if (!arrayList3.isEmpty()) {
                if (i != 0) {
                    if (i <= arrayList3.size()) {
                        return 8;
                    }
                    i = du2.l(1, i, arrayList3);
                }
            }
            qo3 qo3Var = this.n0;
            ArrayList arrayList4 = qo3Var.e;
            int size = this.s.size();
            int size2 = qo3Var.d.size();
            if (size + size2 > 0 && (J() > 0 || !arrayList2.isEmpty() || !arrayList.isEmpty())) {
                if (i != 0) {
                    i--;
                }
            }
            int size3 = qo3Var.j.size();
            if (size3 > 3 && this.L0) {
                size3 = 3;
            }
            int size4 = arrayList4.size();
            int i4 = (size4 <= 3 || !this.K0) ? size4 : 3;
            ArrayList arrayList5 = this.O;
            int size5 = (arrayList5.isEmpty() && arrayList4.isEmpty()) ? 0 : arrayList5.size() + i4 + 1;
            ArrayList arrayList6 = this.M;
            int size6 = arrayList6.isEmpty() ? 0 : arrayList6.size() + 1;
            uo3 uo3Var = this.c;
            uo3 uo3Var2 = uo3.d;
            if ((uo3Var != uo3Var2 || this.d) && arrayList6.isEmpty()) {
                size6 = this.d ? 4 : 2;
            }
            ArrayList arrayList7 = this.L;
            if (!arrayList7.isEmpty() && !this.b0) {
                size6 = 0;
            }
            int size7 = arrayList7.isEmpty() ? 0 : arrayList7.size() + 1;
            if ((i < 0 || i >= size) && ((i2 = i - size) < 0 || i2 >= size2)) {
                int i5 = i2 - size2;
                if (i5 < 0 || i5 >= size3) {
                    int i6 = i5 - size3;
                    if (i6 < 0 || i6 >= size5) {
                        int i7 = i6 - size5;
                        if (size7 > 0) {
                            if (i7 >= 0) {
                                if (this.b0) {
                                }
                            }
                            i7 -= size7 + (!this.b0 ? 1 : 0);
                        }
                        if (i7 >= 0 && i7 < size6) {
                            if (i7 != 0) {
                                if (!this.d || !arrayList6.isEmpty()) {
                                    return (this.c == uo3Var2 || !arrayList6.isEmpty()) ? 2 : 10;
                                }
                            }
                        }
                        return 4;
                    }
                    if (i6 != 0) {
                    }
                } else {
                    Object I = I(i5);
                    if (I instanceof String) {
                        if (!"section".equals((String) I)) {
                            return 7;
                        }
                    }
                }
            }
            return 0;
        }
        if (i != 0) {
            return 5;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0342  */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v69, types: [java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r11v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13, types: [tub] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        long j;
        boolean z;
        boolean z2;
        ArrayList<g1d> arrayList;
        qzc qzcVar;
        tub tubVar;
        String str;
        ?? r7;
        TLRPC.EncryptedChat encryptedChat;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        int size;
        int size2;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        Object obj;
        dpc dpcVar;
        CharSequence charSequence4;
        boolean z6;
        CharSequence charSequence5;
        byte b;
        boolean z7;
        boolean z8;
        CharSequence charSequence6;
        int i3;
        String str2;
        int C1;
        boolean z9;
        tub tubVar2;
        String p;
        ArrayList<g1d> arrayList2;
        int i4;
        int i5;
        String str3;
        String str4;
        final id5 id5Var;
        final byte b2;
        ?? r72;
        Runnable runnable;
        SpannableStringBuilder spannableStringBuilder;
        boolean z10;
        ?? r0;
        char c;
        String str5;
        Object obj2;
        Runnable runnable2;
        String str6;
        int i6 = i;
        int i7 = kg9Var.f;
        View view = kg9Var.a;
        ArrayList arrayList3 = this.L;
        ArrayList arrayList4 = this.N;
        ArrayList arrayList5 = this.O;
        ArrayList arrayList6 = this.y;
        int i8 = this.w0;
        ArrayList arrayList7 = this.J;
        qo3 qo3Var = this.n0;
        final byte b3 = 1;
        switch (i7) {
            case 0:
                t39 t39Var = (t39) view;
                cke.h(aje.X5, null, t39Var);
                long dialogId = t39Var.getDialogId();
                boolean N = N(i6);
                Object I = I(i6);
                boolean z11 = I instanceof dpc;
                if (z11) {
                    dpc dpcVar2 = (dpc) I;
                    HashSet hashSet = this.P;
                    Iterator it = hashSet.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            z9 = N;
                            if (!Arrays.equals((byte[]) it.next(), dpcVar2.random_id)) {
                                N = z9;
                            }
                        } else {
                            z9 = N;
                            hashSet.add(dpcVar2.random_id);
                            m4e m4eVar = new m4e();
                            m4eVar.random_id = dpcVar2.random_id;
                            ConnectionsManager.getInstance(i8).sendRequest(m4eVar, null);
                        }
                    }
                    j = dialogId;
                    long n = fj3.n(dpcVar2.peer);
                    if (n >= 0) {
                        qzcVar = gj7.w1(i8).b2(Long.valueOf(n));
                        if (qzcVar != null) {
                            ArrayList<g1d> arrayList8 = qzcVar.usernames;
                            p = fj3.p(this.f0, qzcVar);
                            arrayList2 = arrayList8;
                            tubVar2 = null;
                            String str7 = p;
                            tubVar = tubVar2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str7;
                            z2 = z9;
                        } else {
                            tubVar2 = null;
                            arrayList2 = null;
                            p = null;
                            String str72 = p;
                            tubVar = tubVar2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str72;
                            z2 = z9;
                        }
                    } else {
                        tub O0 = gj7.w1(i8).O0(Long.valueOf(-n));
                        if (O0 != null) {
                            ArrayList<g1d> arrayList9 = O0.usernames;
                            p = fj3.p(this.f0, O0);
                            arrayList2 = arrayList9;
                            tubVar2 = O0;
                            qzcVar = null;
                            String str722 = p;
                            tubVar = tubVar2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str722;
                            z2 = z9;
                        } else {
                            tubVar2 = O0;
                            qzcVar = null;
                            arrayList2 = null;
                            p = null;
                            String str7222 = p;
                            tubVar = tubVar2;
                            arrayList = arrayList2;
                            z = z11;
                            str = str7222;
                            z2 = z9;
                        }
                    }
                    if (arrayList6.isEmpty()) {
                        z3 = true;
                    } else {
                        z3 = true;
                        i6 = du2.l(1, i6, arrayList6);
                    }
                    if (O()) {
                        if (i6 < J()) {
                            t39Var.P = i6 != J() + (-1);
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i6 -= J();
                    } else {
                        z4 = false;
                    }
                    if (arrayList7.isEmpty()) {
                        z5 = z;
                    } else {
                        z5 = z;
                        i6 = du2.l(1, i6, arrayList7);
                    }
                    ArrayList arrayList10 = qo3Var.e;
                    int i9 = i6;
                    ArrayList arrayList11 = qo3Var.j;
                    int size3 = this.s.size();
                    int size4 = qo3Var.d.size();
                    i2 = (size3 + size4 > 0 || (J() <= 0 && arrayList7.isEmpty() && arrayList6.isEmpty())) ? i9 : i9 - 1;
                    size = arrayList11.size();
                    if (size > 3 && this.L0) {
                        size = 3;
                    }
                    int i10 = (size > 0 || !(arrayList11.get(size + (-1)) instanceof String)) ? size : size - 2;
                    size2 = arrayList10.size();
                    int i11 = i10;
                    if (size2 > 3 && this.K0) {
                        size2 = 3;
                    }
                    int size5 = (arrayList10.isEmpty() || !arrayList5.isEmpty()) ? arrayList5.size() + size2 + 1 : 0;
                    if (!z4) {
                        t39Var.P = (i2 == (b() - J()) + (-1) || i2 == ((size3 + i11) + size4) + (-1) || i2 == (((size3 + size5) + size) + size4) + (-1)) ? false : true;
                    }
                    if (i2 >= 0 || i2 >= this.s.size() || qzcVar != null) {
                        charSequence = null;
                    } else {
                        charSequence = (CharSequence) this.K.get(i2);
                        String p2 = n6f.p(qzcVar);
                        if (charSequence == null || qzcVar == null || p2 == null || !charSequence.toString().startsWith("@".concat(p2))) {
                            charSequence2 = charSequence;
                            charSequence = null;
                            if (charSequence == null) {
                                String str8 = z4 ? this.A0 : qo3Var.c;
                                if (!TextUtils.isEmpty(str8)) {
                                    String m = qzcVar != null ? hx2.m(0, qzcVar.first_name, qzcVar.last_name) : r7 != 0 ? r7.monoforum ? kt4.i(i8, r7, false) : r7.title : null;
                                    if (m == null || (C1 = nm.C1(m, str8)) == -1) {
                                        charSequence3 = charSequence;
                                        charSequence2 = charSequence2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                                        charSequence3 = charSequence;
                                        spannableStringBuilder2.setSpan(new at4(aje.k6, null), C1, str8.length() + C1, 33);
                                        charSequence2 = spannableStringBuilder2;
                                    }
                                    if (arrayList == null || arrayList.size() <= 1) {
                                        obj = I;
                                    } else {
                                        String substring = str8.startsWith("@") ? str8.substring(1) : str8;
                                        int size6 = arrayList.size();
                                        int i12 = 0;
                                        while (true) {
                                            if (i12 < size6) {
                                                g1d g1dVar = arrayList.get(i12);
                                                i12++;
                                                g1d g1dVar2 = g1dVar;
                                                obj = I;
                                                if (g1dVar2.active && g1dVar2.username.startsWith(substring)) {
                                                    str2 = g1dVar2.username;
                                                } else {
                                                    I = obj;
                                                }
                                            } else {
                                                obj = I;
                                                str2 = null;
                                            }
                                        }
                                        if (str2 == null) {
                                            int size7 = arrayList.size();
                                            int i13 = 0;
                                            while (true) {
                                                if (i13 < size7) {
                                                    g1d g1dVar3 = arrayList.get(i13);
                                                    i13++;
                                                    g1d g1dVar4 = g1dVar3;
                                                    ArrayList<g1d> arrayList12 = arrayList;
                                                    if (g1dVar4.active && g1dVar4.username.contains(substring)) {
                                                        str2 = g1dVar4.username;
                                                    } else {
                                                        arrayList = arrayList12;
                                                    }
                                                }
                                            }
                                        }
                                        if (str2 != null) {
                                            str = str2;
                                        }
                                    }
                                    if (str != null && (qzcVar == null || z2)) {
                                        if (str8.startsWith("@")) {
                                            str8 = str8.substring(1);
                                        }
                                        try {
                                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                            spannableStringBuilder3.append((CharSequence) "@");
                                            spannableStringBuilder3.append((CharSequence) str);
                                            int C12 = nm.C1(str, str8);
                                            if (C12 != -1) {
                                                int length = str8.length();
                                                if (C12 == 0) {
                                                    length++;
                                                } else {
                                                    C12++;
                                                }
                                                spannableStringBuilder3.setSpan(new at4(aje.k6, null), C12, length + C12, 33);
                                            }
                                            charSequence3 = spannableStringBuilder3;
                                        } catch (Exception e) {
                                            tg4.g(e, true);
                                            charSequence3 = str;
                                        }
                                    }
                                    t39Var.v(false, false);
                                    if (qzcVar == null && qzcVar.id == this.p0 && this.l0 != 16) {
                                        dpcVar = null;
                                        charSequence4 = null;
                                        z6 = true;
                                        charSequence5 = ki6.M0(2131745463, null);
                                    } else {
                                        dpcVar = null;
                                        charSequence4 = charSequence3;
                                        z6 = false;
                                        charSequence5 = charSequence2;
                                    }
                                    CharSequence charSequence7 = charSequence5;
                                    if (r7 != 0 || r7.participants_count == 0) {
                                        if (qzcVar != null && qzcVar.bot && (i3 = qzcVar.bot_active_users) != 0) {
                                            String H = ki6.H(' ', "BotUsersShort", i3);
                                            if (!(charSequence4 instanceof SpannableStringBuilder)) {
                                                ((SpannableStringBuilder) charSequence4).append((CharSequence) ", ").append((CharSequence) H);
                                            } else if (TextUtils.isEmpty(charSequence4)) {
                                                b = 2;
                                                z7 = true;
                                                z8 = false;
                                                charSequence6 = H;
                                            } else {
                                                z8 = false;
                                                z7 = true;
                                                b = 2;
                                                charSequence4 = TextUtils.concat(charSequence4, ", ", H);
                                                charSequence6 = charSequence4;
                                            }
                                        }
                                        b = 2;
                                        z7 = true;
                                        z8 = false;
                                        charSequence6 = charSequence4;
                                    } else {
                                        String H2 = (!pe2.T(r7) || r7.megagroup) ? ki6.H(' ', "Members", r7.participants_count) : ki6.H(' ', "Subscribers", r7.participants_count);
                                        if (charSequence4 instanceof SpannableStringBuilder) {
                                            ((SpannableStringBuilder) charSequence4).append((CharSequence) ", ").append((CharSequence) H2);
                                        } else {
                                            charSequence4 = !TextUtils.isEmpty(charSequence4) ? TextUtils.concat(charSequence4, ", ", H2) : H2;
                                        }
                                        charSequence6 = charSequence4;
                                        b = 2;
                                        z7 = true;
                                        z8 = false;
                                    }
                                    en3 en3Var = new en3(this, b);
                                    t39Var.F0 = z4;
                                    t39Var.G0 = en3Var;
                                    t39Var.setOnSponsoredOptionsClick(new fa2(this, (byte) 21));
                                    t39Var.setAd(z5 ? (dpc) obj : dpcVar);
                                    t39Var.w(qzcVar != null ? qzcVar : r7, encryptedChat, charSequence7, charSequence6, true, z6);
                                    t39Var.v(this.Y.a.N2.contains(Long.valueOf(t39Var.getDialogId())), j == t39Var.getDialogId() ? z7 : z8);
                                    break;
                                }
                            }
                            charSequence3 = charSequence;
                            obj = I;
                            t39Var.v(false, false);
                            if (qzcVar == null) {
                            }
                            dpcVar = null;
                            charSequence4 = charSequence3;
                            z6 = false;
                            charSequence5 = charSequence2;
                            CharSequence charSequence72 = charSequence5;
                            if (r7 != 0) {
                            }
                            if (qzcVar != null) {
                                String H3 = ki6.H(' ', "BotUsersShort", i3);
                                if (!(charSequence4 instanceof SpannableStringBuilder)) {
                                }
                            }
                            b = 2;
                            z7 = true;
                            z8 = false;
                            charSequence6 = charSequence4;
                            en3 en3Var2 = new en3(this, b);
                            t39Var.F0 = z4;
                            t39Var.G0 = en3Var2;
                            t39Var.setOnSponsoredOptionsClick(new fa2(this, (byte) 21));
                            t39Var.setAd(z5 ? (dpc) obj : dpcVar);
                            t39Var.w(qzcVar != null ? qzcVar : r7, encryptedChat, charSequence72, charSequence6, true, z6);
                            t39Var.v(this.Y.a.N2.contains(Long.valueOf(t39Var.getDialogId())), j == t39Var.getDialogId() ? z7 : z8);
                        }
                    }
                    charSequence2 = null;
                    if (charSequence == null) {
                    }
                    charSequence3 = charSequence;
                    obj = I;
                    t39Var.v(false, false);
                    if (qzcVar == null) {
                    }
                    dpcVar = null;
                    charSequence4 = charSequence3;
                    z6 = false;
                    charSequence5 = charSequence2;
                    CharSequence charSequence722 = charSequence5;
                    if (r7 != 0) {
                    }
                    if (qzcVar != null) {
                    }
                    b = 2;
                    z7 = true;
                    z8 = false;
                    charSequence6 = charSequence4;
                    en3 en3Var22 = new en3(this, b);
                    t39Var.F0 = z4;
                    t39Var.G0 = en3Var22;
                    t39Var.setOnSponsoredOptionsClick(new fa2(this, (byte) 21));
                    t39Var.setAd(z5 ? (dpc) obj : dpcVar);
                    t39Var.w(qzcVar != null ? qzcVar : r7, encryptedChat, charSequence722, charSequence6, true, z6);
                    t39Var.v(this.Y.a.N2.contains(Long.valueOf(t39Var.getDialogId())), j == t39Var.getDialogId() ? z7 : z8);
                } else {
                    j = dialogId;
                    if (I instanceof qzc) {
                        qzcVar = (qzc) I;
                        arrayList = qzcVar.usernames;
                        str = fj3.p(this.f0, qzcVar);
                        z = z11;
                        z2 = N;
                        tubVar = null;
                    } else {
                        if (I instanceof tub) {
                            tub tubVar3 = (tub) I;
                            z = z11;
                            tub O02 = gj7.w1(i8).O0(Long.valueOf(tubVar3.id));
                            if (O02 != null) {
                                tubVar3 = O02;
                            }
                            arrayList = tubVar3.usernames;
                            str = fj3.p(this.f0, tubVar3);
                            z2 = N;
                            encryptedChat = null;
                            r7 = tubVar3;
                            qzcVar = null;
                        } else {
                            z = z11;
                            if (I instanceof TLRPC.EncryptedChat) {
                                TLRPC.EncryptedChat c1 = gj7.w1(i8).c1(Integer.valueOf(((TLRPC.EncryptedChat) I).id));
                                z2 = N;
                                r7 = 0;
                                str = null;
                                encryptedChat = c1;
                                qzcVar = gj7.w1(i8).b2(Long.valueOf(c1.user_id));
                                arrayList = null;
                            } else {
                                z2 = N;
                                arrayList = null;
                                qzcVar = null;
                                tubVar = null;
                                str = null;
                            }
                        }
                        if (arrayList6.isEmpty()) {
                        }
                        if (O()) {
                        }
                        if (arrayList7.isEmpty()) {
                        }
                        ArrayList arrayList102 = qo3Var.e;
                        int i92 = i6;
                        ArrayList arrayList112 = qo3Var.j;
                        int size32 = this.s.size();
                        int size42 = qo3Var.d.size();
                        if (size32 + size42 > 0) {
                        }
                        size = arrayList112.size();
                        if (size > 3) {
                            size = 3;
                        }
                        if (size > 0) {
                        }
                        size2 = arrayList102.size();
                        int i112 = i10;
                        if (size2 > 3) {
                            size2 = 3;
                        }
                        if (arrayList102.isEmpty()) {
                        }
                        if (!z4) {
                        }
                        if (i2 >= 0) {
                        }
                        charSequence = null;
                        charSequence2 = null;
                        if (charSequence == null) {
                        }
                        charSequence3 = charSequence;
                        obj = I;
                        t39Var.v(false, false);
                        if (qzcVar == null) {
                        }
                        dpcVar = null;
                        charSequence4 = charSequence3;
                        z6 = false;
                        charSequence5 = charSequence2;
                        CharSequence charSequence7222 = charSequence5;
                        if (r7 != 0) {
                        }
                        if (qzcVar != null) {
                        }
                        b = 2;
                        z7 = true;
                        z8 = false;
                        charSequence6 = charSequence4;
                        en3 en3Var222 = new en3(this, b);
                        t39Var.F0 = z4;
                        t39Var.G0 = en3Var222;
                        t39Var.setOnSponsoredOptionsClick(new fa2(this, (byte) 21));
                        t39Var.setAd(z5 ? (dpc) obj : dpcVar);
                        t39Var.w(qzcVar != null ? qzcVar : r7, encryptedChat, charSequence7222, charSequence6, true, z6);
                        t39Var.v(this.Y.a.N2.contains(Long.valueOf(t39Var.getDialogId())), j == t39Var.getDialogId() ? z7 : z8);
                    }
                }
                encryptedChat = null;
                r7 = tubVar;
                if (arrayList6.isEmpty()) {
                }
                if (O()) {
                }
                if (arrayList7.isEmpty()) {
                }
                ArrayList arrayList1022 = qo3Var.e;
                int i922 = i6;
                ArrayList arrayList1122 = qo3Var.j;
                int size322 = this.s.size();
                int size422 = qo3Var.d.size();
                if (size322 + size422 > 0) {
                }
                size = arrayList1122.size();
                if (size > 3) {
                }
                if (size > 0) {
                }
                size2 = arrayList1022.size();
                int i1122 = i10;
                if (size2 > 3) {
                }
                if (arrayList1022.isEmpty()) {
                }
                if (!z4) {
                }
                if (i2 >= 0) {
                }
                charSequence = null;
                charSequence2 = null;
                if (charSequence == null) {
                }
                charSequence3 = charSequence;
                obj = I;
                t39Var.v(false, false);
                if (qzcVar == null) {
                }
                dpcVar = null;
                charSequence4 = charSequence3;
                z6 = false;
                charSequence5 = charSequence2;
                CharSequence charSequence72222 = charSequence5;
                if (r7 != 0) {
                }
                if (qzcVar != null) {
                }
                b = 2;
                z7 = true;
                z8 = false;
                charSequence6 = charSequence4;
                en3 en3Var2222 = new en3(this, b);
                t39Var.F0 = z4;
                t39Var.G0 = en3Var2222;
                t39Var.setOnSponsoredOptionsClick(new fa2(this, (byte) 21));
                t39Var.setAd(z5 ? (dpc) obj : dpcVar);
                t39Var.w(qzcVar != null ? qzcVar : r7, encryptedChat, charSequence72222, charSequence6, true, z6);
                t39Var.v(this.Y.a.N2.contains(Long.valueOf(t39Var.getDialogId())), j == t39Var.getDialogId() ? z7 : z8);
                break;
            case 1:
                final id5 id5Var2 = (id5) view;
                if (!arrayList4.isEmpty()) {
                    String M0 = ki6.M0(2131748983, null);
                    String M02 = ki6.M0(2131752022, null);
                    final byte b4 = r6 ? (byte) 1 : (byte) 0;
                    id5Var2.b(M0, M02, new View.OnClickListener(this) { // from class: ko3
                        public final /* synthetic */ xo3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b5 = b4;
                            xo3 xo3Var = this.b;
                            switch (b5) {
                                case 0:
                                    dl3 dl3Var = xo3Var.Y;
                                    if (dl3Var != null) {
                                        dl3Var.b();
                                        break;
                                    }
                                    break;
                                case 1:
                                    hm3 hm3Var = ((i5a) xo3Var).O0;
                                    g5a g5aVar = hm3Var.B0;
                                    i5a i5aVar = hm3Var.h0;
                                    String str9 = i5aVar.H;
                                    ArrayList arrayList13 = i5aVar.y;
                                    int i14 = i5aVar.x;
                                    int i15 = i5aVar.w;
                                    ArrayList arrayList14 = g5aVar.U;
                                    if (!TextUtils.equals(str9, g5aVar.e0)) {
                                        g5aVar.W();
                                        arrayList14.clear();
                                        arrayList14.addAll(arrayList13);
                                        g5aVar.c0 = i15;
                                        g5aVar.b0 = i15 > arrayList13.size();
                                        g5aVar.f0 = i14;
                                        g5aVar.e0 = str9;
                                        g5aVar.O(true);
                                    }
                                    hm3Var.w0 = true;
                                    hm3Var.z0.g1(0, 0);
                                    hm3Var.S();
                                    jff jffVar = hm3Var.Q;
                                    if (jffVar != null && jffVar.getCurrentTabId() != 1) {
                                        hm3Var.Q.f(1, 1);
                                    }
                                    g5aVar.Z(hm3Var.Q0);
                                    break;
                                case 2:
                                    dl3 dl3Var2 = xo3Var.Y;
                                    if (dl3Var2 != null) {
                                        dl3Var2.b();
                                        break;
                                    }
                                    break;
                                default:
                                    dl3 dl3Var3 = xo3Var.Y;
                                    if (dl3Var3 != null) {
                                        dl3Var3.b();
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    break;
                } else {
                    if (arrayList6.isEmpty()) {
                        i4 = i6;
                    } else if (i6 == 0) {
                        id5Var2.b(ki6.M0(2131746148, null), nm.J2(ki6.M0(2131746150, null), false, nm.M(-2.0f), nm.M(1.0f)), new View.OnClickListener(this) { // from class: ko3
                            public final /* synthetic */ xo3 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b5 = b3;
                                xo3 xo3Var = this.b;
                                switch (b5) {
                                    case 0:
                                        dl3 dl3Var = xo3Var.Y;
                                        if (dl3Var != null) {
                                            dl3Var.b();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        hm3 hm3Var = ((i5a) xo3Var).O0;
                                        g5a g5aVar = hm3Var.B0;
                                        i5a i5aVar = hm3Var.h0;
                                        String str9 = i5aVar.H;
                                        ArrayList arrayList13 = i5aVar.y;
                                        int i14 = i5aVar.x;
                                        int i15 = i5aVar.w;
                                        ArrayList arrayList14 = g5aVar.U;
                                        if (!TextUtils.equals(str9, g5aVar.e0)) {
                                            g5aVar.W();
                                            arrayList14.clear();
                                            arrayList14.addAll(arrayList13);
                                            g5aVar.c0 = i15;
                                            g5aVar.b0 = i15 > arrayList13.size();
                                            g5aVar.f0 = i14;
                                            g5aVar.e0 = str9;
                                            g5aVar.O(true);
                                        }
                                        hm3Var.w0 = true;
                                        hm3Var.z0.g1(0, 0);
                                        hm3Var.S();
                                        jff jffVar = hm3Var.Q;
                                        if (jffVar != null && jffVar.getCurrentTabId() != 1) {
                                            hm3Var.Q.f(1, 1);
                                        }
                                        g5aVar.Z(hm3Var.Q0);
                                        break;
                                    case 2:
                                        dl3 dl3Var2 = xo3Var.Y;
                                        if (dl3Var2 != null) {
                                            dl3Var2.b();
                                            break;
                                        }
                                        break;
                                    default:
                                        dl3 dl3Var3 = xo3Var.Y;
                                        if (dl3Var3 != null) {
                                            dl3Var3.b();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        i4 = du2.l(1, i6, arrayList6);
                    }
                    ArrayList arrayList13 = qo3Var.e;
                    ArrayList arrayList14 = qo3Var.j;
                    boolean O = O();
                    ArrayList arrayList15 = this.I;
                    if (O || !arrayList7.isEmpty() || !arrayList15.isEmpty() || !arrayList6.isEmpty()) {
                        ?? L = L();
                        if (i4 >= L) {
                            if (i4 != L || !O()) {
                                if (i4 == J() + (arrayList7.isEmpty() ? 0 : arrayList7.size() + 1) + (arrayList15.isEmpty() ? 0 : arrayList15.size() + 1) && !this.s.isEmpty()) {
                                    id5Var2.setText(ki6.M0(2131745385, null));
                                    break;
                                } else {
                                    i4 -= J();
                                }
                            } else if (!this.R) {
                                final byte b5 = 2;
                                id5Var2.b(ki6.M0(2131745934, null), ki6.M0(2131752022, null), new View.OnClickListener(this) { // from class: ko3
                                    public final /* synthetic */ xo3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b52 = b5;
                                        xo3 xo3Var = this.b;
                                        switch (b52) {
                                            case 0:
                                                dl3 dl3Var = xo3Var.Y;
                                                if (dl3Var != null) {
                                                    dl3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                hm3 hm3Var = ((i5a) xo3Var).O0;
                                                g5a g5aVar = hm3Var.B0;
                                                i5a i5aVar = hm3Var.h0;
                                                String str9 = i5aVar.H;
                                                ArrayList arrayList132 = i5aVar.y;
                                                int i14 = i5aVar.x;
                                                int i15 = i5aVar.w;
                                                ArrayList arrayList142 = g5aVar.U;
                                                if (!TextUtils.equals(str9, g5aVar.e0)) {
                                                    g5aVar.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    g5aVar.c0 = i15;
                                                    g5aVar.b0 = i15 > arrayList132.size();
                                                    g5aVar.f0 = i14;
                                                    g5aVar.e0 = str9;
                                                    g5aVar.O(true);
                                                }
                                                hm3Var.w0 = true;
                                                hm3Var.z0.g1(0, 0);
                                                hm3Var.S();
                                                jff jffVar = hm3Var.Q;
                                                if (jffVar != null && jffVar.getCurrentTabId() != 1) {
                                                    hm3Var.Q.f(1, 1);
                                                }
                                                g5aVar.Z(hm3Var.Q0);
                                                break;
                                            case 2:
                                                dl3 dl3Var2 = xo3Var.Y;
                                                if (dl3Var2 != null) {
                                                    dl3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                dl3 dl3Var3 = xo3Var.Y;
                                                if (dl3Var3 != null) {
                                                    dl3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            } else {
                                final byte b6 = 3;
                                id5Var2.b(ki6.M0(2131745934, null), ki6.M0(2131752024, null), new View.OnClickListener(this) { // from class: ko3
                                    public final /* synthetic */ xo3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        byte b52 = b6;
                                        xo3 xo3Var = this.b;
                                        switch (b52) {
                                            case 0:
                                                dl3 dl3Var = xo3Var.Y;
                                                if (dl3Var != null) {
                                                    dl3Var.b();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                hm3 hm3Var = ((i5a) xo3Var).O0;
                                                g5a g5aVar = hm3Var.B0;
                                                i5a i5aVar = hm3Var.h0;
                                                String str9 = i5aVar.H;
                                                ArrayList arrayList132 = i5aVar.y;
                                                int i14 = i5aVar.x;
                                                int i15 = i5aVar.w;
                                                ArrayList arrayList142 = g5aVar.U;
                                                if (!TextUtils.equals(str9, g5aVar.e0)) {
                                                    g5aVar.W();
                                                    arrayList142.clear();
                                                    arrayList142.addAll(arrayList132);
                                                    g5aVar.c0 = i15;
                                                    g5aVar.b0 = i15 > arrayList132.size();
                                                    g5aVar.f0 = i14;
                                                    g5aVar.e0 = str9;
                                                    g5aVar.O(true);
                                                }
                                                hm3Var.w0 = true;
                                                hm3Var.z0.g1(0, 0);
                                                hm3Var.S();
                                                jff jffVar = hm3Var.Q;
                                                if (jffVar != null && jffVar.getCurrentTabId() != 1) {
                                                    hm3Var.Q.f(1, 1);
                                                }
                                                g5aVar.Z(hm3Var.Q0);
                                                break;
                                            case 2:
                                                dl3 dl3Var2 = xo3Var.Y;
                                                if (dl3Var2 != null) {
                                                    dl3Var2.b();
                                                    break;
                                                }
                                                break;
                                            default:
                                                dl3 dl3Var3 = xo3Var.Y;
                                                if (dl3Var3 != null) {
                                                    dl3Var3.b();
                                                    break;
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            }
                        } else {
                            id5Var2.setText(ki6.M0(2131752161, null));
                            break;
                        }
                    }
                    int size8 = this.s.size();
                    int size9 = qo3Var.d.size();
                    int size10 = arrayList14.size();
                    if (size10 > 3 && this.L0) {
                        size10 = 3;
                    }
                    int size11 = arrayList13.size();
                    if (size11 > 3 && this.K0) {
                        size11 = 3;
                    }
                    int size12 = (arrayList13.isEmpty() && arrayList5.isEmpty()) ? 0 : arrayList5.size() + size11 + 1;
                    int size13 = arrayList3.isEmpty() ? 0 : arrayList3.size() + 1;
                    ArrayList arrayList16 = this.M;
                    if (!arrayList16.isEmpty()) {
                        arrayList16.size();
                    }
                    int i14 = size13;
                    if (this.c != uo3.d || this.d) {
                        arrayList16.isEmpty();
                    }
                    if (arrayList7.isEmpty()) {
                        i5 = 1;
                        str3 = null;
                        str4 = null;
                    } else {
                        if (i4 == 0) {
                            str3 = null;
                            str6 = ki6.M0(2131743445, null);
                        } else {
                            str3 = null;
                            str6 = null;
                        }
                        i5 = 1;
                        i4 = du2.l(1, i4, arrayList7);
                        str4 = str6;
                    }
                    if (!arrayList15.isEmpty()) {
                        if (i4 == 0) {
                            str4 = ki6.M0(2131748749, str3);
                        }
                        i4 = du2.l(i5, i4, arrayList15);
                    }
                    if (str4 == null) {
                        int i15 = i4 - (size8 + size9);
                        if (i15 < 0 || i15 >= size10) {
                            int i16 = i15 - size10;
                            if (i16 < 0 || i16 >= size12) {
                                id5Var = id5Var2;
                                r72 = null;
                                if (this.Y == null || i14 <= 0 || i16 - size12 > 1) {
                                    this.J0 = i16;
                                    SpannableStringBuilder H4 = H(this.c);
                                    b2 = 1;
                                    Runnable runnable3 = new Runnable(this) { // from class: lo3
                                        public final /* synthetic */ xo3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            switch (b2) {
                                                case 0:
                                                    xo3 xo3Var = this.b;
                                                    boolean z12 = xo3Var.L0;
                                                    xo3Var.L0 = !z12;
                                                    id5Var.setRightText(ki6.M0(!z12 ? 2131744895 : 2131744896, null));
                                                    xo3Var.f();
                                                    break;
                                                default:
                                                    xo3 xo3Var2 = this.b;
                                                    zm3 zm3Var = xo3Var2.v0;
                                                    id5 id5Var3 = id5Var;
                                                    g16 K = g16.K(zm3Var, id5Var3);
                                                    for (uo3 uo3Var : uo3.values()) {
                                                        boolean z13 = uo3Var.a == xo3Var2.c.a;
                                                        K.h(new di((Object) xo3Var2, z13, (Object) id5Var3, (Object) uo3Var, (byte) 15), ki6.M0(uo3Var.b, null), z13);
                                                    }
                                                    K.Y(5);
                                                    K.q0 = true;
                                                    K.t = false;
                                                    K.s = (short) 0;
                                                    K.c0();
                                                    break;
                                            }
                                        }
                                    };
                                    str4 = ki6.M0(2131745318, null);
                                    spannableStringBuilder = H4;
                                    runnable = runnable3;
                                } else {
                                    tub O03 = gj7.w1(i8).O0(Long.valueOf(-this.Y.a()));
                                    if (O03 == null) {
                                        str5 = "null";
                                        c = 0;
                                    } else if (O03.monoforum) {
                                        c = 0;
                                        str5 = kt4.i(i8, O03, false);
                                    } else {
                                        c = 0;
                                        str5 = O03.title;
                                    }
                                    Object[] objArr = new Object[1];
                                    objArr[c] = str5;
                                    str4 = ki6.a0(null, null, 2131745306, objArr);
                                }
                            } else {
                                r72 = null;
                                str4 = ki6.M0(2131749194, null);
                                if (qo3Var.e.size() > 3) {
                                    id5Var = id5Var2;
                                    z10 = this.K0;
                                    spannableStringBuilder = null;
                                    obj2 = new qv6((Object) this, (Object) arrayList13, i, (Object) id5Var, (byte) 20);
                                    b2 = 1;
                                    r0 = obj2;
                                } else {
                                    id5Var = id5Var2;
                                }
                            }
                            SpannableStringBuilder spannableStringBuilder4 = r72;
                            spannableStringBuilder = spannableStringBuilder4;
                            z10 = false;
                            obj2 = spannableStringBuilder4;
                            b2 = 1;
                            r0 = obj2;
                        } else {
                            str4 = ki6.M0(2131746848, null);
                            if (arrayList14.size() > 3) {
                                z10 = this.L0;
                                final byte b7 = 0;
                                Runnable runnable4 = new Runnable(this) { // from class: lo3
                                    public final /* synthetic */ xo3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        switch (b7) {
                                            case 0:
                                                xo3 xo3Var = this.b;
                                                boolean z12 = xo3Var.L0;
                                                xo3Var.L0 = !z12;
                                                id5Var2.setRightText(ki6.M0(!z12 ? 2131744895 : 2131744896, null));
                                                xo3Var.f();
                                                break;
                                            default:
                                                xo3 xo3Var2 = this.b;
                                                zm3 zm3Var = xo3Var2.v0;
                                                id5 id5Var3 = id5Var2;
                                                g16 K = g16.K(zm3Var, id5Var3);
                                                for (uo3 uo3Var : uo3.values()) {
                                                    boolean z13 = uo3Var.a == xo3Var2.c.a;
                                                    K.h(new di((Object) xo3Var2, z13, (Object) id5Var3, (Object) uo3Var, (byte) 15), ki6.M0(uo3Var.b, null), z13);
                                                }
                                                K.Y(5);
                                                K.q0 = true;
                                                K.t = false;
                                                K.s = (short) 0;
                                                K.c0();
                                                break;
                                        }
                                    }
                                };
                                id5Var = id5Var2;
                                runnable2 = runnable4;
                                spannableStringBuilder = null;
                            } else {
                                id5Var = id5Var2;
                                runnable2 = null;
                                spannableStringBuilder = null;
                                z10 = false;
                            }
                            b2 = 1;
                            r72 = null;
                            r0 = runnable2;
                        }
                        if (r0 == 0) {
                            if (spannableStringBuilder == null) {
                                id5Var.b(str4, ki6.M0(z10 ? 2131744895 : 2131744896, r72), new jo3(r0, (byte) 0));
                                id5Var.setRightTextMargin(16);
                                break;
                            } else {
                                id5Var.b(str4, spannableStringBuilder, new jo3(r0, b2));
                                id5Var.setRightTextMargin(6);
                                break;
                            }
                        } else {
                            id5Var.setText(str4);
                            break;
                        }
                    } else {
                        id5Var = id5Var2;
                        b2 = 1;
                        r72 = null;
                        runnable = null;
                        spannableStringBuilder = null;
                    }
                    z10 = false;
                    r0 = runnable;
                    if (r0 == 0) {
                    }
                }
                break;
            case 2:
            case 9:
                xi3 xi3Var = (xi3) view;
                cke.h(aje.X5, null, xi3Var);
                xi3Var.w2 = i6 != b() - 1;
                xa7 xa7Var = (xa7) I(i6);
                xi3Var.R = arrayList3.contains(xa7Var);
                if (xa7Var != null) {
                    xi3Var.d0(xa7.E0(xa7Var.k), xa7Var, xa7Var.k.date, false, false);
                    break;
                } else {
                    xi3Var.d0(0L, null, 0, false, false);
                    break;
                }
            case 3:
                ((cte) view).setTopic((TLRPC.TL_forumTopic) I(i6));
                break;
            case 5:
                ll5 ll5Var = (ll5) view;
                cke.h(aje.X5, null, ll5Var);
                ll5Var.setText((CharSequence) arrayList4.get(i6 - 1));
                ll5Var.setNeedDivider(i6 != arrayList4.size());
                break;
            case 6:
                ((so3) ((kf9) view).getAdapter()).f();
                break;
            case 7:
                String str9 = (String) I(i6);
                tfe tfeVar = (tfe) view;
                tfeVar.g(-1, aje.i6);
                tfeVar.k(ki6.a0("AddContactByPhone", null, 2131754445, sf8.g().f("+" + str9)), false);
                break;
            case 8:
                t39 t39Var2 = (t39) view;
                ex2 ex2Var = (ex2) I(i6);
                t39Var2.w(ex2Var, null, hx2.m(0, ex2Var.i, ex2Var.j), emb.l(new StringBuilder("+"), (String) ex2Var.g.get(0), sf8.g()), false, false);
                break;
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        byte b = 5;
        int i2 = this.l0;
        boolean z = true;
        wie wieVar = null;
        Activity activity = this.e;
        switch (i) {
            case 0:
                t39 t39Var = new t39(activity, null);
                t39Var.p0 = i2 == 3;
                view = t39Var;
                break;
            case 1:
                view = new id5(activity, null);
                break;
            case 2:
            case 9:
                view = new ro3(false ? 1 : 0, activity, z);
                break;
            case 3:
                view = new cte(activity);
                break;
            case 4:
                kp4 kp4Var = new kp4(activity, null);
                kp4Var.setViewType(1);
                kp4Var.setIsSingleCell(true);
                view = kp4Var;
                break;
            case 5:
                ll5 ll5Var = new ll5(activity);
                ll5Var.setGravity(16);
                ll5Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                ll5Var.setTextSize(1, 17.0f);
                cke.X(ll5Var, aje.A6, null);
                view = ll5Var;
                break;
            case 6:
                qje qjeVar = new qje(activity, wieVar, (byte) 6);
                cke.l(qjeVar, 20, aje.c6, null);
                qjeVar.setTag(9);
                qjeVar.setItemAnimator(null);
                qjeVar.setLayoutAnimation(null);
                lt ltVar = new lt(b);
                ltVar.i1(0);
                qjeVar.setLayoutManager(ltVar);
                qjeVar.setAdapter(new so3(this.w0, null, this.e, false, i2 == 3));
                qjeVar.setOnItemClickListener(new t(this, (byte) 22));
                qjeVar.setOnItemLongClickListener(new po3(this));
                this.o0 = qjeVar;
                view = qjeVar;
                break;
            case 7:
            default:
                view = new tfe(16, activity, false);
                break;
            case 8:
                view = new t39(activity, null);
                break;
            case 10:
                ed3 ed3Var = new ed3(this, (byte) 18);
                oje ojeVar = new oje(activity, (byte) 5);
                ojeVar.setOrientation(1);
                cg0 cg0Var = new cg0(activity);
                cg0Var.setImageDrawable(new pa9(R.raw.utyan_empty, nm.M(120.0f), nm.M(120.0f)));
                ojeVar.addView(cg0Var, nqh.t(yv7.E1, yv7.E1, 1, 0, 27, 0, 0));
                TextView textView = new TextView(activity);
                textView.setTextSize(1, 17.0f);
                int i3 = aje.A6;
                cke.X(textView, i3, null);
                textView.setTypeface(nm.o());
                textView.setText(ki6.M0(2131745311, null));
                textView.setGravity(17);
                ojeVar.addView(textView, nqh.t(-1, -2, 1, 0, 8, 0, 9));
                TextView textView2 = new TextView(activity);
                ojeVar.b = textView2;
                textView2.setTextSize(1, 14.0f);
                cke.X(textView2, i3, null);
                textView2.setText(ki6.a0(null, null, 2131745312, ""));
                textView2.setGravity(17);
                ojeVar.addView(textView2, nqh.t(-1, -2, 1, 0, 0, 0, 14));
                TextView textView3 = new TextView(activity);
                textView3.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
                du2.q(14.0f, 1, 2131745313, textView3, null);
                int i4 = aje.xi;
                cke.X(textView3, i4, null);
                int q1 = aje.q1(0.15f, aje.v0(null, i4, false));
                wu9 h0 = aje.h0(6, 6, 6, 6, 0, q1, q1);
                yje K = cke.K(0.15f, i4);
                textView3.setBackground(h0);
                cke.j(textView3, h0, null, K, null);
                textView3.setOnClickListener(new th3(ed3Var, b));
                ojeVar.addView(textView3, nqh.t(-2, -2, 1, 0, 0, 0, 38));
                this.I0 = ojeVar;
                textView2.setText(ki6.a0(null, null, 2131745312, this.d0));
                view = ojeVar;
                break;
        }
        if (i == 5) {
            view.setLayoutParams(new wf9(-1, nm.M(86.0f)));
        } else {
            view.setLayoutParams(new wf9(-1, -2));
        }
        return new ue9(view);
    }
}
