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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wja extends lc9 {
    public int H;
    public vja I;
    public int K;
    public final /* synthetic */ zja L;
    public final Context c;
    public final uja e;
    public tja f;
    public tja h;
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

    public wja(zja zjaVar, Context context) {
        this.L = zjaVar;
        this.c = context;
        uja ujaVar = new uja(false);
        this.e = ujaVar;
        ujaVar.a = new gw8((Object) this, (byte) 13);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return (i == 1 || i == 4) ? false : true;
    }

    public final void E(String str) {
        if (str == null || !str.equals(this.n)) {
            this.n = str;
            if (this.f != null) {
                Utilities.g.a(this.f);
                this.f = null;
            }
            tja tjaVar = this.h;
            if (tjaVar != null) {
                pl.r(tjaVar);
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
                vq3 vq3Var = Utilities.g;
                tja tjaVar2 = new tja(this, str, i, b);
                this.f = tjaVar2;
                vq3Var.c(tjaVar2, 300L);
            }
            this.L.y0(false);
        }
    }

    @Override // sc9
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
        zja zjaVar = this.L;
        if (zjaVar.v2.size() > 0) {
            int i4 = this.H;
            int i5 = i4 + 1;
            this.H = i5;
            this.y = i4;
            this.F = i5;
            this.H = zjaVar.v2.size() + i5;
        }
        int i6 = this.H;
        int i7 = i6 + 1;
        this.H = i7;
        this.G = i6;
        this.K = i7;
        return i7;
    }

    @Override // sc9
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
    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        long j;
        String str;
        String str2;
        long j2;
        int A1;
        TLObject tLObject;
        CharSequence charSequence;
        TLRPC.TL_encryptedChat tL_encryptedChat;
        long j3;
        int A12;
        zja zjaVar = this.L;
        bm6 bm6Var = zjaVar.L1;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0 && i2 != 5) {
            if (i2 == 2) {
                ((mc9) view).getAdapter().f();
                return;
            }
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(this.n);
        TLObject tLObject2 = null;
        String m = null;
        uja ujaVar = this.e;
        TLRPC.TL_encryptedChat tL_encryptedChat2 = null;
        if (!isEmpty) {
            int i3 = i - 1;
            int size = this.d.size();
            ArrayList arrayList = this.d;
            if (i3 < size) {
                oja ojaVar = (oja) arrayList.get(i3);
                j2 = ojaVar.a.id;
                str2 = ojaVar.d;
            } else {
                i3 -= arrayList.size();
                tLObject2 = (TLObject) ujaVar.d.get(i3);
                if (tLObject2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) tLObject2;
                    j = user.id;
                    str = jx2.m(0, user.first_name, user.last_name);
                } else {
                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                    j = -chat.id;
                    str = chat.title;
                }
                String str3 = ujaVar.c;
                if (TextUtils.isEmpty(str3) || str == null || (A1 = pl.A1(str.toString(), str3)) == -1) {
                    str2 = str;
                } else {
                    ?? spannableStringBuilder = new SpannableStringBuilder(str);
                    spannableStringBuilder.setSpan(new br4(wtb.q6, zjaVar.H0), A1, str3.length() + A1, 33);
                    str2 = spannableStringBuilder;
                }
                j2 = j;
            }
            TLObject tLObject3 = tLObject2;
            if (view instanceof m09) {
                m09 m09Var = (m09) view;
                m09Var.y(tLObject3, null, str2, null, false, false);
                m09Var.N = i3 < b() + (-2);
                return;
            } else {
                String str4 = str2;
                if (view instanceof cka) {
                    ((cka) view).c(j2, bm6Var.h(j2) >= 0, str4);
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
            TLObject tLObject4 = ((qn3) zjaVar.v2.get(i - i4)).a;
            if (tLObject4 instanceof TLRPC.User) {
                TLRPC.User user2 = (TLRPC.User) tLObject4;
                j3 = user2.id;
                m = jx2.m(0, user2.first_name, user2.last_name);
            } else if (tLObject4 instanceof TLRPC.Chat) {
                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject4;
                j3 = -chat2.id;
                m = chat2.title;
            } else {
                if (tLObject4 instanceof TLRPC.TL_encryptedChat) {
                    tL_encryptedChat2 = (TLRPC.TL_encryptedChat) tLObject4;
                    TLRPC.User X1 = ah7.s1(zjaVar.a).X1(Long.valueOf(tL_encryptedChat2.user_id));
                    if (X1 != null) {
                        j3 = X1.id;
                        m = jx2.m(0, X1.first_name, X1.last_name);
                    }
                }
                j3 = 0;
            }
            String str5 = ujaVar.c;
            if (TextUtils.isEmpty(str5) || m == null || (A12 = pl.A1(m.toString(), str5)) == -1) {
                tLObject = tLObject4;
                charSequence = m;
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(m);
                spannableStringBuilder2.setSpan(new br4(wtb.q6, zjaVar.H0), A12, str5.length() + A12, 33);
                tLObject = tLObject4;
                charSequence = spannableStringBuilder2;
            }
            tL_encryptedChat = tL_encryptedChat2;
        }
        if (view instanceof m09) {
            m09 m09Var2 = (m09) view;
            m09Var2.y(tLObject, tL_encryptedChat, charSequence, null, false, false);
            m09Var2.N = i < b() + (-2);
        } else {
            CharSequence charSequence2 = charSequence;
            if (view instanceof cka) {
                ((cka) view).c(j3, bm6Var.h(j3) >= 0, charSequence2);
            }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        zja zjaVar = this.L;
        Context context = this.c;
        if (i != 0) {
            if (i == 2) {
                mub mubVar = new mub(context, zjaVar.H0, (byte) 11);
                mubVar.setItemAnimator(null);
                mubVar.setLayoutAnimation(null);
                ms msVar = new ms((byte) 17);
                msVar.i1(0);
                mubVar.setLayoutManager(msVar);
                vja vjaVar = new vja(this, context, zjaVar.a, zjaVar.H0);
                this.I = vjaVar;
                mubVar.setAdapter(vjaVar);
                mubVar.setOnItemClickListener(new d99(this, (byte) 8));
                view2 = mubVar;
            } else if (i == 3) {
                i95 i95Var = new i95(context, zjaVar.H0);
                i95Var.setTextColor(wtb.f7);
                uub.h(wtb.e7, zjaVar.H0, i95Var);
                i95Var.setText(qf6.M0(2131746084, null));
                view = i95Var;
            } else if (i == 4) {
                view2 = new yv8((byte) 6, context, this);
            } else if (i != 5) {
                View view3 = new View(context);
                view3.setLayoutParams(new bd9(-1, pl.M((!zjaVar.Y1 || zjaVar.f2[1] == null) ? 56.0f : 109.0f)));
                view = view3;
            } else {
                View ckaVar = new cka(0, zjaVar.H0, context);
                ckaVar.setLayoutParams(new bd9(-1, pl.M(100.0f)));
                view = ckaVar;
            }
            view = view2;
        } else {
            m09 m09Var = new m09(context, zjaVar.H0);
            m09Var.G0 = true;
            m09Var.n0 = true;
            view = m09Var;
        }
        return new wb9(view);
    }
}
