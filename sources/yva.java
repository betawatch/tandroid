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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yva extends on9 {
    public int K;
    public xva L;
    public int N;
    public final /* synthetic */ bwa O;
    public final Context c;
    public final wva e;
    public vva f;
    public vva h;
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

    public yva(bwa bwaVar, Context context) {
        this.O = bwaVar;
        this.c = context;
        wva wvaVar = new wva(false);
        this.e = wvaVar;
        wvaVar.a = new h8a(this, (byte) 4);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            vva vvaVar = this.h;
            if (vvaVar != null) {
                an.r(vvaVar);
                this.h = null;
            }
            this.d.clear();
            this.e.f(null, null);
            this.e.g(null, true, true, true, true, 0L, false, 0, 0);
            f();
            this.O.z0(true);
            byte b = 0;
            if (TextUtils.isEmpty(str)) {
                this.O.D0();
                this.r = -1;
                this.M = false;
            } else {
                this.M = true;
                int i = this.r + 1;
                this.r = i;
                this.O.K1.e(true, true);
                iv3 iv3Var = Utilities.g;
                vva vvaVar2 = new vva(this, str, i, b);
                this.f = vvaVar2;
                iv3Var.c(vvaVar2, 300L);
            }
            this.O.z0(false);
        }
    }

    @Override // un9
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
        bwa bwaVar = this.O;
        if (bwaVar.y2.size() > 0) {
            int i4 = this.K;
            int i5 = i4 + 1;
            this.K = i5;
            this.y = i4;
            this.I = i5;
            this.K = bwaVar.y2.size() + i5;
        }
        int i6 = this.K;
        int i7 = i6 + 1;
        this.K = i7;
        this.J = i6;
        this.N = i7;
        return i7;
    }

    @Override // un9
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
    @Override // un9
    public final void t(qo9 qo9Var, int i) {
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
        bwa bwaVar = this.O;
        dv6 dv6Var = bwaVar.O1;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((pn9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        wva wvaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                qva qvaVar = (qva) arrayList.get(i3);
                j2 = qvaVar.a.id;
                str2 = qvaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) wvaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = a03.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = wvaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (C1 = an.C1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new yw4(fqd.k6, bwaVar.K0), C1, str3.length() + C1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof qb9) {
                qb9 qb9Var = (qb9) view;
                qb9Var.t(tLObject3, null, str2, null, false, false);
                qb9Var.P = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof ewa) {
                    ((ewa) view).c(j2, dv6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((wr3) bwaVar.y2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = a03.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User b2 = wp7.w1(bwaVar.a).b2(Long.valueOf(tL_encryptedChat2.user_id));
                    if (b2 != null) {
                        j3 = b2.id;
                        m = a03.m(0, b2.first_name, b2.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = wvaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (C12 = an.C1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new yw4(fqd.k6, bwaVar.K0), C12, str5.length() + C12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof qb9) {
            qb9 qb9Var2 = (qb9) view;
            qb9Var2.t(tLObject, tL_encryptedChat, charSequence, null, false, false);
            qb9Var2.P = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof ewa) {
                ((ewa) view).c(j3, dv6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        bwa bwaVar = this.O;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                vqd vqdVar = new vqd(context, bwaVar.K0, (byte) 11);
                vqdVar.setItemAnimator(null);
                vqdVar.setLayoutAnimation(null);
                yt ytVar = new yt((byte) 17);
                ytVar.i1(0);
                vqdVar.setLayoutManager(ytVar);
                xva xvaVar = new xva(this, context, bwaVar.a, bwaVar.K0);
                this.L = xvaVar;
                vqdVar.setAdapter(xvaVar);
                vqdVar.setOnItemClickListener(new if9(this, (byte) 10));
                view2 = vqdVar;
            } else if (i == 3) {
                kh5 kh5Var = new kh5(context, bwaVar.K0);
                kh5Var.setTextColor(fqd.Z6);
                hrd.h(fqd.Y6, bwaVar.K0, kh5Var);
                kh5Var.setText(oo6.M0(2131745934, null));
                view = kh5Var;
            } else if (i == 4) {
                view2 = new v69((byte) 7, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new co9(-1, an.M((!bwaVar.b2 || bwaVar.i2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View ewaVar = new ewa(0, bwaVar.K0, context);
                ewaVar.setLayoutParams(new co9(-1, an.M(100.0f)));
                view = ewaVar;
            }
            view = view2;
        } else {
            qb9 qb9Var = new qb9(context, bwaVar.K0);
            qb9Var.I0 = true;
            qb9Var.p0 = true;
            view = qb9Var;
        }
        return new zm9(view);
    }
}
