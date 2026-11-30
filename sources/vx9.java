// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Timer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class vx9 extends k99 {
    public boolean E;
    public int F;
    public int G;
    public ArrayList H;
    public ArrayList I;
    public String J;
    public int K;
    public Context c;
    public ArrayList d;
    public ArrayList e;
    public cy9 f;
    public ej6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        cy9 cy9Var = this.f;
        int size3 = cy9Var.e.size();
        ArrayList arrayList = cy9Var.j;
        int size4 = arrayList.size();
        if (i >= 0 && i < size) {
            return this.d.get(i);
        }
        int i2 = i - size;
        if (size2 > 0) {
            if (i2 == 0) {
                return null;
            }
            if (i2 > 0 && i2 <= size2) {
                return this.I.get(i2 - 1);
            }
            i2 -= size2 + 1;
        }
        if (i2 >= 0 && i2 < size4) {
            return arrayList.get(i2);
        }
        int i3 = i2 - size4;
        if (i3 <= 0 || i3 > size3) {
            return null;
        }
        return cy9Var.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        this.d.clear();
        this.I.clear();
        this.e.clear();
        if (this.r) {
            this.f.g(null, true, false, this.s, this.w, this.y, this.x, 0, 0);
        }
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Timer timer2 = new Timer();
        this.n = timer2;
        timer2.schedule(new ry2(this, str, (byte) 3), 200L, 300L);
    }

    @Override // r99
    public final int b() {
        cy9 cy9Var = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = cy9Var.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = cy9Var.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // r99
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof rv2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int z1;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                m65 m65Var = (m65) view;
                if (i == this.K) {
                    m65Var.setText(sc6.M0(2131748853, null));
                    return;
                } else if (E(i) == null) {
                    m65Var.setText(sc6.M0(2131749298, null));
                    return;
                } else {
                    m65Var.setText(sc6.M0(2131747002, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    rv2 rv2Var = (rv2) E(i);
                    ((hx8) view).C(rv2Var, null, uv2.m(0, rv2Var.i, rv2Var.j), mqb.k(new StringBuilder("+"), (String) rv2Var.g.get(0), d98.f()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            hnb hnbVar = (hnb) view;
            hnbVar.g(-1, pqb.o6);
            hnbVar.k(sc6.a0(null, null, 2131754445, d98.f().e("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = cec.p(user);
                if (str != null && this.J != null && !str.toLowerCase().contains(this.J.toLowerCase()) && user.usernames != null) {
                    for (int i3 = 0; i3 < user.usernames.size(); i3++) {
                        TLRPC.TL_username tL_username = user.usernames.get(i3);
                        if (tL_username != null && tL_username.active && tL_username.username.toLowerCase().contains(this.J.toLowerCase())) {
                            str = tL_username.username;
                        }
                    }
                }
                j = user.id;
                z = user.self;
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                str = fd2.K(chat, false);
                j = chat.id;
                z = false;
            } else {
                j = 0;
                z = false;
                str = null;
            }
            if (i >= this.d.size()) {
                if (i <= this.d.size() || str == null) {
                    charSequence = null;
                    charSequence2 = null;
                } else {
                    String str3 = this.f.c;
                    if (str3 != null && str3.startsWith("@")) {
                        str3 = str3.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        spannableStringBuilder.append("@");
                        spannableStringBuilder.append((CharSequence) str);
                        if (str3 != null && (z1 = gl.z1(str, str3)) != -1) {
                            int length = str3.length();
                            if (z1 == 0) {
                                length++;
                            } else {
                                z1++;
                            }
                            spannableStringBuilder.setSpan(new fp4(pqb.q6, null), z1, length + z1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                hx8 hx8Var = (hx8) view;
                if (z) {
                }
                hx8Var.C(tLObject, null, charSequence, charSequence2, false, z);
                hx8Var.A(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                hx8 hx8Var2 = (hx8) view;
                if (z) {
                    charSequence = sc6.M0(2131745621, null);
                }
                hx8Var2.C(tLObject, null, charSequence, charSequence2, false, z);
                hx8Var2.A(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            hx8 hx8Var22 = (hx8) view;
            if (z) {
            }
            hx8Var22.C(tLObject, null, charSequence, charSequence2, false, z);
            hx8Var22.A(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        hx8 hx8Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            hx8 hx8Var2 = new hx8(context, null);
            hx8Var2.O0 = true;
            hx8Var2.G0 = true;
            hx8Var = hx8Var2;
        } else if (i == 1) {
            m65 m65Var = new m65(26, null, context);
            m65Var.setNoBackground(true);
            hx8Var = m65Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new z62(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new hnb(16, context, false);
                } else {
                    pl4 pl4Var = new pl4(context, null);
                    pl4Var.setIsSingleCell(true);
                    pl4Var.setViewType(29);
                    nrb.h(pqb.d6, null, pl4Var);
                    hx8Var = pl4Var;
                }
                return new v89(view);
            }
            hx8 hx8Var3 = new hx8(context, null);
            hx8Var3.O0 = true;
            hx8Var3.G0 = true;
            hx8Var = hx8Var3;
        }
        view = hx8Var;
        return new v89(view);
    }
}
