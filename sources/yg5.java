// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yg5 extends kd9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ ah5 J;
    public final Context c;
    public final u2a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public yg5(ah5 ah5Var, Context context) {
        TLRPC.Chat M0;
        TLRPC.User X1;
        this.J = ah5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        nx2 contactsController = ah5Var.getContactsController();
        boolean z = ah5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = ah5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (ah5Var.Q || ah5Var.P || z) {
            ArrayList arrayList2 = ah5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (ai3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = ah5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !ijc.z(X1) && !ijc.D(X1) && !ijc.v(X1) && !ijc.C(dialog.id) && !qh7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (ai3.y(dialog2.id) && (M0 = ah5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!se2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new tg5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = tg5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = tg5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = tg5.a(tLObject2);
                arrayList3.add(i4, new zg5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        u2a u2aVar = new u2a(false);
        this.f = u2aVar;
        u2aVar.a = new d45((Object) this, (byte) 8);
    }

    @Override // ie9
    public final void A(ef9 ef9Var) {
        View view = ef9Var.a;
        if (view instanceof jh5) {
            ((jh5) view).a.getImageReceiver().c();
        }
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
            return false;
        }
        ah5 ah5Var = this.J;
        if (ah5Var.K == null) {
            return true;
        }
        View view = ef9Var.a;
        if (!(view instanceof jh5)) {
            return true;
        }
        Object object = ((jh5) view).getObject();
        return !(object instanceof TLRPC.User) || ah5Var.K.h(((TLRPC.User) object).id) < 0;
    }

    @Override // kd9
    public final String F(int i) {
        String str;
        String str2;
        if (this.n || i < this.F) {
            return null;
        }
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i2 = this.F;
        if (i >= size + i2) {
            return null;
        }
        TLObject tLObject = (TLObject) arrayList.get(i - i2);
        if (tLObject instanceof zg5) {
            return ((zg5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (fg6.b0 == 1) {
            if (!TextUtils.isEmpty(str)) {
                return str.substring(0, 1).toUpperCase();
            }
            if (!TextUtils.isEmpty(str2)) {
                return str2.substring(0, 1).toUpperCase();
            }
        } else {
            if (!TextUtils.isEmpty(str2)) {
                return str2.substring(0, 1).toUpperCase();
            }
            if (!TextUtils.isEmpty(str)) {
                return str.substring(0, 1).toUpperCase();
            }
        }
        return "";
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    public final void L(String str) {
        if (this.h != null) {
            Utilities.g.a(this.h);
            this.h = null;
        }
        this.d.clear();
        this.e.clear();
        this.f.f(null, null);
        u2a u2aVar = this.f;
        ah5 ah5Var = this.J;
        byte b = 0;
        u2aVar.g(null, true, ah5Var.P || ah5Var.Q, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ar3 ar3Var = Utilities.g;
        wg5 wg5Var = new wg5(this, str, b);
        this.h = wg5Var;
        ar3Var.c(wg5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // ie9
    public final int b() {
        int i;
        boolean z;
        ah5 ah5Var = this.J;
        long j = ah5Var.I;
        long j2 = ah5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            u2a u2aVar = this.f;
            int size2 = u2aVar.d.size();
            int size3 = u2aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (ah5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (ah5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (ah5Var.X) {
            int i4 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.E = i4;
        } else {
            this.w = i;
        }
        this.F = i;
        int size4 = this.r.size() + i;
        if (ah5Var.S) {
            if (j2 != 0) {
                boolean y = se2.y(3, ah5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = ah5Var.getMessagesController().M0(Long.valueOf(j));
                ?? r0 = (!se2.y(3, M0) || se2.t0(M0)) ? 0 : 2;
                this.G = r0 == true ? 1 : 0;
                z = r0;
            } else {
                this.G = 0;
                z = false;
            }
            if (z) {
                this.F++;
                size4++;
            }
        }
        if (size4 == 0) {
            this.H = 0;
            size4++;
        }
        this.I = size4;
        return size4;
    }

    @Override // ie9
    public final int d(int i) {
        if (this.n) {
            return i == this.f.d.size() + this.d.size() ? 0 : 1;
        }
        if (i == this.x) {
            return 2;
        }
        if (i == this.s) {
            return 0;
        }
        if (i == this.y || i == this.E) {
            return 1;
        }
        if (this.G != 0 && i == 0) {
            return 2;
        }
        if (this.H == i) {
            return 3;
        }
        int i2 = i - this.F;
        if (i2 < 0) {
            return 1;
        }
        ArrayList arrayList = this.r;
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.F) instanceof zg5)) ? 1 : 0;
    }

    @Override // ie9
    public final void f() {
        super.f();
        this.J.w0();
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = ef9Var.f;
        View view = ef9Var.a;
        ArrayList arrayList = this.r;
        ah5 ah5Var = this.J;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            w95 w95Var = (w95) view;
            if (this.n) {
                w95Var.setText(fg6.M0(2131749299, null));
            } else if (i == this.s) {
                w95Var.setText(fg6.M0(2131746445, null));
            } else {
                int i3 = i - this.F;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                    if (tLObject2 instanceof zg5) {
                        w95Var.setText(((zg5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                w95Var.a((ah5Var.Y == null && ah5Var.a0.i()) ? "" : fg6.M0(2131751415, null), new bf5(this, (byte) 5));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ksb ksbVar = (ksb) view;
                if (i == this.x) {
                    ksbVar.o(R.drawable.menu_link_create2, fg6.M0(2131749232, null), false);
                    ksbVar.g(svb.v6, svb.u6);
                    return;
                } else if (this.G == 2) {
                    ksbVar.o(R.drawable.msg_link2, fg6.M0(2131752367, null), false);
                    ksbVar.g(svb.m6, svb.G6);
                    return;
                } else {
                    ksbVar.o(R.drawable.msg_link2, fg6.M0(2131748857, null), false);
                    ksbVar.g(svb.m6, svb.G6);
                    return;
                }
            }
            return;
        }
        jh5 jh5Var = (jh5) view;
        if (this.n) {
            int size = this.d.size();
            u2a u2aVar = this.f;
            ArrayList arrayList2 = u2aVar.e;
            ArrayList arrayList3 = u2aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) u2aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof TLRPC.User) {
                    K = ((TLRPC.User) tLObject).username;
                } else if (!(tLObject instanceof TLRPC.Chat)) {
                    return;
                } else {
                    K = se2.K((TLRPC.Chat) tLObject, false);
                }
                if (i < size) {
                    charSequence2 = (CharSequence) this.e.get(i);
                    if (charSequence2 != null && !TextUtils.isEmpty(K)) {
                        if (charSequence2.toString().startsWith("@" + K)) {
                            charSequence3 = charSequence2;
                            charSequence2 = null;
                        }
                    }
                } else if (i > size && !TextUtils.isEmpty(K)) {
                    String str = u2aVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int A1 = ul.A1(K, str);
                        if (A1 != -1) {
                            int length = str.length();
                            if (A1 == 0) {
                                length++;
                            } else {
                                A1++;
                            }
                            spannableStringBuilder.setSpan(new lr4(svb.q6, null), A1, length + A1, 33);
                        }
                        charSequence2 = null;
                        charSequence3 = spannableStringBuilder;
                    } catch (Exception unused) {
                        charSequence2 = null;
                        charSequence3 = K;
                    }
                }
                CharSequence charSequence4 = charSequence3;
                charSequence3 = charSequence2;
                charSequence = charSequence4;
            }
            charSequence2 = null;
            CharSequence charSequence42 = charSequence3;
            charSequence3 = charSequence2;
            charSequence = charSequence42;
        } else {
            if (i == this.y) {
                jh5Var.r = true;
                jh5Var.f = "premium";
                jh5Var.a.setImageDrawable(jh5.b(jh5Var.getContext(), false));
                jh5Var.b.l(fg6.M0(2131746457, null), false);
                tta ttaVar = jh5Var.c;
                int i4 = svb.y6;
                ttaVar.setTag(Integer.valueOf(i4));
                if (jh5Var.L) {
                    i4 = svb.dh;
                }
                qwb.W(ttaVar, i4, jh5Var.N);
                ttaVar.setEmojiColor(ttaVar.getTextColor());
                ttaVar.l(fg6.M0(2131746455, null), false);
                jh5Var.c(ah5Var.Y != null, false);
                return;
            }
            if (i == this.E) {
                jh5Var.s = true;
                jh5Var.f = "miniapps";
                gf0 gf0Var = jh5Var.a;
                jh5Var.getContext();
                gf0Var.setImageDrawable(jh5.a(false));
                jh5Var.b.l(fg6.M0(2131746483, null), false);
                tta ttaVar2 = jh5Var.c;
                int i5 = svb.y6;
                ttaVar2.setTag(Integer.valueOf(i5));
                if (jh5Var.L) {
                    i5 = svb.dh;
                }
                qwb.W(ttaVar2, i5, jh5Var.N);
                ttaVar2.setEmojiColor(ttaVar2.getTextColor());
                ttaVar2.l(fg6.M0(2131746482, null), false);
                jh5Var.c(ah5Var.Z != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.F);
            charSequence = null;
        }
        jh5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            qm6 qm6Var = ah5Var.K;
            if (qm6Var == null || qm6Var.h(j) < 0) {
                jh5Var.c(ah5Var.a0.h(j) >= 0, false);
                jh5Var.setCheckBoxEnabled(true);
            } else {
                jh5Var.c(true, false);
                jh5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View w95Var;
        Context context = this.c;
        if (i == 0) {
            w95Var = new w95(context, null);
        } else if (i == 1) {
            w95Var = new jh5(context, 1, 0, false);
        } else if (i != 3) {
            w95Var = new ksb(context);
        } else {
            xg5 xg5Var = new xg5(context, null, 0, null, (byte) 0);
            xg5Var.setLayoutParams(new qe9(-1, -1));
            xg5Var.e.setVisibility(8);
            xg5Var.d.setText(fg6.M0(2131747902, null));
            xg5Var.setAnimateLayoutChange(true);
            w95Var = xg5Var;
        }
        return new md9(w95Var);
    }
}
