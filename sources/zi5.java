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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zi5 extends lf9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ bj5 J;
    public final Context c;
    public final p4a f;
    public Runnable h;
    public boolean n;
    public int s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public zi5(bj5 bj5Var, Context context) {
        TLRPC.Chat M0;
        TLRPC.User X1;
        this.J = bj5Var;
        this.c = context;
        HashSet hashSet = new HashSet();
        by2 contactsController = bj5Var.getContactsController();
        boolean z = bj5Var.R;
        ArrayList arrayList = contactsController.f0;
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.User X12 = bj5Var.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList.get(i)).user_id));
            if (X12 != null && !X12.self && !X12.deleted) {
                this.r.add(X12);
                hashSet.add(Long.valueOf(X12.id));
            }
        }
        if (bj5Var.Q || bj5Var.P || z) {
            ArrayList arrayList2 = bj5Var.getMessagesController().y;
            if (z) {
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList2.get(i2);
                    if (si3.D(dialog.id) && !hashSet.contains(Long.valueOf(dialog.id)) && (X1 = bj5Var.getMessagesController().X1(Long.valueOf(dialog.id))) != null && !rlc.z(X1) && !rlc.D(X1) && !rlc.v(X1) && !rlc.C(dialog.id) && !lj7.K2(X1)) {
                        this.r.add(X1);
                        hashSet.add(Long.valueOf(X1.id));
                    }
                }
            } else {
                int size2 = arrayList2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList2.get(i3);
                    if (si3.y(dialog2.id) && (M0 = bj5Var.getMessagesController().M0(Long.valueOf(-dialog2.id))) != null && M0.migrated_to == null && (!bf2.T(M0) || M0.megagroup)) {
                        this.r.add(M0);
                    }
                }
            }
            Collections.sort(this.r, new ui5());
            TLObject tLObject = null;
            int i4 = 0;
            while (i4 < this.r.size()) {
                TLObject tLObject2 = (TLObject) this.r.get(i4);
                if (tLObject != null) {
                    String a = ui5.a(tLObject);
                    String substring = TextUtils.isEmpty(a) ? "" : a.substring(0, 1);
                    String a2 = ui5.a(tLObject2);
                    if (substring.equals(TextUtils.isEmpty(a2) ? "" : a2.substring(0, 1))) {
                        i4++;
                        tLObject = tLObject2;
                    }
                }
                ArrayList arrayList3 = this.r;
                String a3 = ui5.a(tLObject2);
                arrayList3.add(i4, new aj5(TextUtils.isEmpty(a3) ? "" : a3.substring(0, 1)));
                i4++;
                tLObject = tLObject2;
            }
        }
        p4a p4aVar = new p4a(false);
        this.f = p4aVar;
        p4aVar.a = new z55((Object) this, (byte) 8);
    }

    @Override // ig9
    public final void A(eh9 eh9Var) {
        View view = eh9Var.a;
        if (view instanceof jj5) {
            ((jj5) view).a.getImageReceiver().c();
        }
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
            return false;
        }
        bj5 bj5Var = this.J;
        if (bj5Var.K == null) {
            return true;
        }
        View view = eh9Var.a;
        if (!(view instanceof jj5)) {
            return true;
        }
        Object object = ((jj5) view).getObject();
        return !(object instanceof TLRPC.User) || bj5Var.K.h(((TLRPC.User) object).id) < 0;
    }

    @Override // lf9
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
        if (tLObject instanceof aj5) {
            return ((aj5) tLObject).a;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            str = user.first_name;
            str2 = user.last_name;
        } else {
            str = ((TLRPC.Chat) tLObject).title;
            str2 = "";
        }
        if (hi6.b0 == 1) {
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

    @Override // lf9
    public final void G(dg9 dg9Var, float f, int[] iArr) {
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
        p4a p4aVar = this.f;
        bj5 bj5Var = this.J;
        byte b = 0;
        p4aVar.g(null, true, bj5Var.P || bj5Var.Q, false, false, 0L, false, 0, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        sr3 sr3Var = Utilities.g;
        xi5 xi5Var = new xi5(this, str, b);
        this.h = xi5Var;
        sr3Var.c(xi5Var, 300L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // ig9
    public final int b() {
        int i;
        boolean z;
        bj5 bj5Var = this.J;
        long j = bj5Var.I;
        long j2 = bj5Var.H;
        this.H = -1;
        this.s = -1;
        this.x = -1;
        this.w = -1;
        this.y = -1;
        this.E = -1;
        if (this.n) {
            int size = this.d.size();
            p4a p4aVar = this.f;
            int size2 = p4aVar.d.size();
            int size3 = p4aVar.e.size();
            int i2 = size + size2;
            if (size3 != 0) {
                i2 += size3 + 1;
            }
            this.I = i2;
            return i2;
        }
        if (bj5Var.R) {
            this.x = 0;
            i = 1;
        } else {
            i = 0;
        }
        if (bj5Var.W) {
            int i3 = i + 1;
            this.w = i;
            this.s = i;
            i += 2;
            this.y = i3;
        } else if (bj5Var.X) {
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
        if (bj5Var.S) {
            if (j2 != 0) {
                boolean y = bf2.y(3, bj5Var.getMessagesController().M0(Long.valueOf(j2)));
                this.G = y ? 1 : 0;
                z = y;
            } else if (j != 0) {
                TLRPC.Chat M0 = bj5Var.getMessagesController().M0(Long.valueOf(j));
                ?? r0 = (!bf2.y(3, M0) || bf2.t0(M0)) ? 0 : 2;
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

    @Override // ig9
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
        return (i2 >= arrayList.size() || !(arrayList.get(i - this.F) instanceof aj5)) ? 1 : 0;
    }

    @Override // ig9
    public final void f() {
        super.f();
        this.J.x0();
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        TLObject tLObject;
        CharSequence charSequence;
        CharSequence charSequence2;
        String K;
        int i2 = eh9Var.f;
        View view = eh9Var.a;
        ArrayList arrayList = this.r;
        bj5 bj5Var = this.J;
        CharSequence charSequence3 = null;
        if (i2 == 0) {
            ub5 ub5Var = (ub5) view;
            if (this.n) {
                ub5Var.setText(hi6.M0(2131749273, null));
            } else if (i == this.s) {
                ub5Var.setText(hi6.M0(2131746412, null));
            } else {
                int i3 = i - this.F;
                if (i3 >= 0 && i3 < arrayList.size()) {
                    TLObject tLObject2 = (TLObject) arrayList.get(i - this.F);
                    if (tLObject2 instanceof aj5) {
                        ub5Var.setText(((aj5) tLObject2).a.toUpperCase());
                    }
                }
            }
            if (i == this.w) {
                ub5Var.a((bj5Var.Y == null && bj5Var.a0.i()) ? "" : hi6.M0(2131751416, null), new qg5(this, (byte) 7));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                wub wubVar = (wub) view;
                if (i == this.x) {
                    wubVar.o(R.drawable.menu_link_create2, hi6.M0(2131749206, null), false);
                    wubVar.g(cyb.p6, cyb.o6);
                    return;
                } else if (this.G == 2) {
                    wubVar.o(R.drawable.msg_link2, hi6.M0(2131752368, null), false);
                    wubVar.g(cyb.g6, cyb.A6);
                    return;
                } else {
                    wubVar.o(R.drawable.msg_link2, hi6.M0(2131748831, null), false);
                    wubVar.g(cyb.g6, cyb.A6);
                    return;
                }
            }
            return;
        }
        jj5 jj5Var = (jj5) view;
        if (this.n) {
            int size = this.d.size();
            p4a p4aVar = this.f;
            ArrayList arrayList2 = p4aVar.e;
            ArrayList arrayList3 = p4aVar.d;
            int size2 = arrayList2.size();
            int size3 = arrayList3.size();
            tLObject = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i > (size2 + size) + size3) ? null : (TLObject) p4aVar.e.get(((i - size) - size3) - 1) : (TLObject) arrayList3.get(i - size) : (TLObject) this.d.get(i);
            if (tLObject != null) {
                if (tLObject instanceof TLRPC.User) {
                    K = ((TLRPC.User) tLObject).username;
                } else if (!(tLObject instanceof TLRPC.Chat)) {
                    return;
                } else {
                    K = bf2.K((TLRPC.Chat) tLObject, false);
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
                    String str = p4aVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append((CharSequence) "@");
                        spannableStringBuilder.append((CharSequence) K);
                        int B1 = bm.B1(K, str);
                        if (B1 != -1) {
                            int length = str.length();
                            if (B1 == 0) {
                                length++;
                            } else {
                                B1++;
                            }
                            spannableStringBuilder.setSpan(new es4(cyb.k6, null), B1, length + B1, 33);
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
                jj5Var.r = true;
                jj5Var.f = "premium";
                jj5Var.a.setImageDrawable(jj5.b(jj5Var.getContext(), false));
                jj5Var.b.l(hi6.M0(2131746424, null), false);
                vva vvaVar = jj5Var.c;
                int i4 = cyb.s6;
                vvaVar.setTag(Integer.valueOf(i4));
                if (jj5Var.L) {
                    i4 = cyb.Xg;
                }
                ezb.W(vvaVar, i4, jj5Var.N);
                vvaVar.setEmojiColor(vvaVar.getTextColor());
                vvaVar.l(hi6.M0(2131746422, null), false);
                jj5Var.c(bj5Var.Y != null, false);
                return;
            }
            if (i == this.E) {
                jj5Var.s = true;
                jj5Var.f = "miniapps";
                mf0 mf0Var = jj5Var.a;
                jj5Var.getContext();
                mf0Var.setImageDrawable(jj5.a(false));
                jj5Var.b.l(hi6.M0(2131746450, null), false);
                vva vvaVar2 = jj5Var.c;
                int i5 = cyb.s6;
                vvaVar2.setTag(Integer.valueOf(i5));
                if (jj5Var.L) {
                    i5 = cyb.Xg;
                }
                ezb.W(vvaVar2, i5, jj5Var.N);
                vvaVar2.setEmojiColor(vvaVar2.getTextColor());
                vvaVar2.l(hi6.M0(2131746449, null), false);
                jj5Var.c(bj5Var.Z != null, false);
                return;
            }
            tLObject = (TLObject) arrayList.get(i - this.F);
            charSequence = null;
        }
        jj5Var.d(tLObject, charSequence3, charSequence);
        long j = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
        if (j != 0) {
            to6 to6Var = bj5Var.K;
            if (to6Var == null || to6Var.h(j) < 0) {
                jj5Var.c(bj5Var.a0.h(j) >= 0, false);
                jj5Var.setCheckBoxEnabled(true);
            } else {
                jj5Var.c(true, false);
                jj5Var.setCheckBoxEnabled(false);
            }
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View ub5Var;
        Context context = this.c;
        if (i == 0) {
            ub5Var = new ub5(context, null);
        } else if (i == 1) {
            ub5Var = new jj5(context, 1, 0, false);
        } else if (i != 3) {
            ub5Var = new wub(context);
        } else {
            yi5 yi5Var = new yi5(context, null, 0, null, (byte) 0);
            yi5Var.setLayoutParams(new qg9(-1, -1));
            yi5Var.e.setVisibility(8);
            yi5Var.d.setText(hi6.M0(2131747869, null));
            yi5Var.setAnimateLayoutChange(true);
            ub5Var = yi5Var;
        }
        return new nf9(ub5Var);
    }
}
