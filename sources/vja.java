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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vja extends kc9 {
    public int H;
    public uja I;
    public int K;
    public final /* synthetic */ yja L;
    public final Context c;
    public final tja e;
    public sja f;
    public sja h;
    public String n;
    public int r;
    public int s;
    public int w;
    public ArrayList d = new ArrayList();
    public int x = -1;
    public int y = -1;
    public int E = -1;
    public int F = -1;
    public int G = -1;
    public boolean J = false;

    public vja(yja yjaVar, Context context) {
        this.L = yjaVar;
        this.c = context;
        tja tjaVar = new tja(false);
        this.e = tjaVar;
        tjaVar.a = new fw8((Object) this, (byte) 13);
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            sja sjaVar = this.h;
            if (sjaVar != null) {
                ol.r(sjaVar);
                this.h = null;
            }
            this.d.clear();
            this.e.f(null, null);
            this.e.g(null, true, true, true, true, 0L, false, 0, 0);
            f();
            this.L.y0(true);
            byte b = 0;
            if (TextUtils.isEmpty(str)) {
                this.L.C0();
                this.r = -1;
                this.J = false;
            } else {
                this.J = true;
                int i = this.r + 1;
                this.r = i;
                this.L.H1.e(true, true);
                uq3 uq3Var = Utilities.g;
                sja sjaVar2 = new sja(this, str, i, b);
                this.f = sjaVar2;
                uq3Var.d(sjaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // rc9
    public final int b() {
        this.H = 0;
        this.x = -1;
        this.y = -1;
        this.F = -1;
        this.G = -1;
        boolean isEmpty = TextUtils.isEmpty(this.n);
        int i = this.H;
        if (!isEmpty) {
            int i2 = i + 1;
            this.H = i2;
            this.E = i;
            int size = this.e.d.size() + this.d.size() + i2;
            this.H = size;
            if (size == 1) {
                this.E = -1;
                this.H = 0;
                this.K = 0;
                return 0;
            }
            int i3 = size + 1;
            this.H = i3;
            this.G = size;
            this.K = i3;
            return i3;
        }
        this.E = i;
        this.H = i + 2;
        this.x = i + 1;
        yja yjaVar = this.L;
        if (yjaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = yjaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // rc9
    public final int d(int i) {
        if (i == this.G) {
            return 4;
        }
        if (i == this.E) {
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
    @Override // rc9
    public final void t(od9 od9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int z1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int z12;
        yja yjaVar = this.L;
        zl6 zl6Var = yjaVar.L1;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((lc9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        tja tjaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                nja njaVar = (nja) arrayList.get(i3);
                j2 = njaVar.a.id;
                str2 = njaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) tjaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = ix2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = tjaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (z1 = ol.z1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new zq4(wtb.q6, yjaVar.H0), z1, str3.length() + z1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof k09) {
                k09 k09Var = (k09) view;
                k09Var.y(tLObject3, null, str2, null, false, false);
                k09Var.N = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof bka) {
                    ((bka) view).c(j2, zl6Var.h(j2) >= 0, str4);
                    return;
                }
                return;
            }
        }
        int i4 = this.F;
        if (i4 < 0 || i < i4) {
            tLObject = null;
            charSequence = null;
            tL_encryptedChat = null;
            j3 = 0;
        } else {
            TLObject tLObject4 = ((pn3) yjaVar.v2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = ix2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = yg7.s1(yjaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = ix2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = tjaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (z12 = ol.z1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new zq4(wtb.q6, yjaVar.H0), z12, str5.length() + z12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof k09) {
            k09 k09Var2 = (k09) view;
            k09Var2.y(tLObject, tL_encryptedChat, charSequence, null, false, false);
            k09Var2.N = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof bka) {
                ((bka) view).c(j3, zl6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        yja yjaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                mub mubVar = new mub(context, yjaVar.H0, (byte) 11);
                mubVar.setItemAnimator(null);
                mubVar.setLayoutAnimation(null);
                ls lsVar = new ls((byte) 17);
                lsVar.i1(0);
                mubVar.setLayoutManager(lsVar);
                uja ujaVar = new uja(this, context, yjaVar.a, yjaVar.H0);
                this.I = ujaVar;
                mubVar.setAdapter(ujaVar);
                mubVar.setOnItemClickListener(new c99(this, (byte) 8));
                view2 = mubVar;
            } else if (i == 3) {
                g95 g95Var = new g95(context, yjaVar.H0);
                g95Var.setTextColor(wtb.f7);
                uub.h(wtb.e7, yjaVar.H0, g95Var);
                g95Var.setText(of6.M0(2131746084, null));
                view = g95Var;
            } else if (i == 4) {
                view2 = new xv8((byte) 6, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new ad9(-1, ol.M((!yjaVar.Y1 || yjaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View bkaVar = new bka(0, yjaVar.H0, context);
                bkaVar.setLayoutParams(new ad9(-1, ol.M(100.0f)));
                view = bkaVar;
            }
            view = view2;
        } else {
            k09 k09Var = new k09(context, yjaVar.H0);
            k09Var.G0 = true;
            k09Var.n0 = true;
            view = k09Var;
        }
        return new vb9(view);
    }
}
