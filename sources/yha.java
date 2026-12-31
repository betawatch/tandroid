// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yha extends qb9 {
    public int K;
    public xha L;
    public int N;
    public final /* synthetic */ bia O;
    public final Context c;
    public final wha e;
    public vha f;
    public vha h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int H = -1;
    public int I = -1;
    public int J = -1;
    public boolean M = false;

    public yha(bia biaVar, Context context) {
        this.O = biaVar;
        this.c = context;
        wha whaVar = new wha(false);
        this.e = whaVar;
        whaVar.a = new m59(this, (byte) 12);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            vha vhaVar = this.h;
            if (vhaVar != null) {
                pm.r(vhaVar);
                this.h = null;
            }
            this.d.clear();
            this.e.f(null, null);
            this.e.g(null, true, true, true, true, 0L, false, 0, 0);
            f();
            this.O.y0(true);
            byte b = 0;
            if (TextUtils.isEmpty(str)) {
                this.O.C0();
                this.r = -1;
                this.M = false;
            } else {
                this.M = true;
                int i = this.r + 1;
                this.r = i;
                this.O.K1.e(true, true);
                tq3 tq3Var = Utilities.g;
                vha vhaVar2 = new vha(this, str, i, b);
                this.f = vhaVar2;
                tq3Var.c(vhaVar2, 300L);
            }
            this.O.y0(false);
        }
    }

    @Override // vb9
    public final int b() {
        this.K = 0;
        this.x = -1;
        this.y = -1;
        this.I = -1;
        this.J = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.K;
        if (!isEmpty) {
            int i2 = i + 1;
            this.K = i2;
            this.H = i;
            int size = this.e.d.size() + this.d.size() + i2;
            this.K = size;
            if (size == 1) {
                this.H = -1;
                this.K = 0;
                this.N = 0;
                return 0;
            }
            int i3 = size + 1;
            this.K = i3;
            this.J = size;
            this.N = i3;
            return i3;
        }
        this.H = i;
        this.K = i + 2;
        this.x = i + 1;
        bia biaVar = this.O;
        if (biaVar.y2.size() > 0) {
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.y = i4;
            this.I = i5;
            this.K = biaVar.y2.size() + i5;
        }
        int i6 = this.K;
        int i7 = i6 + 1;
        this.K = i7;
        this.J = i6;
        this.N = i7;
        return i7;
    }

    @Override // vb9
    public final int d(int i) {
        if (i == this.J) {
            return 4;
        }
        if (i == this.H) {
            return 1;
        }
        if (i == this.x) {
            return 2;
        }
        if (i == this.y) {
            return 3;
        }
        return TextUtils.isEmpty(this.n) ? 0 : 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.text.SpannableStringBuilder] */
    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int C1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int C12;
        bia biaVar = this.O;
        bm6 bm6Var = biaVar.O1;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((rb9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        wha whaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                rha rhaVar = (rha) arrayList.get(i3);
                j2 = rhaVar.a.id;
                str2 = rhaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) whaVar.d.get(i3);
                if (tLObject2 instanceof s8d) {
                    s8d s8dVar = (s8d) tLObject2;
                    j = s8dVar.id;
                    str = uv2.m(0, s8dVar.first_name, s8dVar.last_name);
                } else {
                    iqb iqbVar = (iqb) tLObject2;
                    j = -iqbVar.id;
                    str = iqbVar.title;
                }
                String str3 = whaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (C1 = pm.C1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new nq4(ave.k6, biaVar.K0), C1, str3.length() + C1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof f09) {
                f09 f09Var = (f09) view;
                f09Var.v(tLObject3, null, str2, null, false, false);
                f09Var.P = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof eia) {
                    ((eia) view).c(j2, bm6Var.h(j2) >= 0, str4);
                    return;
                }
                return;
            }
        }
        int i4 = this.I;
        if (i4 < 0 || i < i4) {
            tLObject = null;
            charSequence = null;
            tL_encryptedChat = null;
            j3 = 0;
        } else {
            TLObject tLObject4 = ((hn3) biaVar.y2.get(i - i4)).a;
            if (tLObject4 instanceof s8d) {
                s8d s8dVar2 = (s8d) tLObject4;
                j3 = s8dVar2.id;
                m = uv2.m(0, s8dVar2.first_name, s8dVar2.last_name);
            } else if (tLObject4 instanceof iqb) {
                iqb iqbVar2 = (iqb) tLObject4;
                j3 = -iqbVar2.id;
                m = iqbVar2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    s8d b2 = gg7.w1(biaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                    if (b2 != null) {
                        j3 = b2.id;
                        m = uv2.m(0, b2.first_name, b2.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = whaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (C12 = pm.C1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new nq4(ave.k6, biaVar.K0), C12, str5.length() + C12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof f09) {
            f09 f09Var2 = (f09) view;
            f09Var2.v(tLObject, tL_encryptedChat, charSequence, null, false, false);
            f09Var2.P = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof eia) {
                ((eia) view).c(j3, bm6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        bia biaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            byte b = 10;
            if (i == 2) {
                pve pveVar = new pve(context, biaVar.K0, (byte) 11);
                pveVar.setItemAnimator(null);
                pveVar.setLayoutAnimation(null);
                nt ntVar = new nt((byte) 17);
                ntVar.i1(0);
                pveVar.setLayoutManager(ntVar);
                xha xhaVar = new xha(this, context, biaVar.a, biaVar.K0);
                this.L = xhaVar;
                pveVar.setAdapter(xhaVar);
                pveVar.setOnItemClickListener(new t39(this, b));
                view2 = pveVar;
            } else if (i == 3) {
                qa5 qa5Var = new qa5(context, biaVar.K0);
                qa5Var.setTextColor(ave.Z6);
                bwe.h(ave.Y6, biaVar.K0, qa5Var);
                qa5Var.setText(rf6.M0(2131745901, null));
                view = qa5Var;
            } else if (i == 4) {
                view2 = new ti8((byte) 10, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new dc9(-1, pm.M((!biaVar.b2 || biaVar.i2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View eiaVar = new eia(0, biaVar.K0, context);
                eiaVar.setLayoutParams(new dc9(-1, pm.M(100.0f)));
                view = eiaVar;
            }
            view = view2;
        } else {
            f09 f09Var = new f09(context, biaVar.K0);
            f09Var.I0 = true;
            f09Var.p0 = true;
            view = f09Var;
        }
        return new bb9(view);
    }
}
