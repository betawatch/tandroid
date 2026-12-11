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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class z2a extends xe9 {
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
    public g3a f;
    public vn6 h;
    public Timer n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public long y;

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 0 || i == 2 || i == 3;
    }

    public final Object E(int i) {
        int size = this.d.size();
        int size2 = this.I.size();
        g3a g3aVar = this.f;
        int size3 = g3aVar.e.size();
        ArrayList arrayList = g3aVar.j;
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
        return g3aVar.e.get(i3 - 1);
    }

    public abstract void F();

    public final void G(String str) {
        try {
            Timer timer = this.n;
            if (timer != null) {
                timer.cancel();
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
        timer2.schedule(new m03(this, str, (byte) 3), 200L, 300L);
    }

    @Override // df9
    public final int b() {
        g3a g3aVar = this.f;
        this.K = -1;
        int size = this.d.size();
        if (!this.I.isEmpty()) {
            this.K = size;
            size += this.I.size() + 1;
        }
        int size2 = g3aVar.e.size();
        if (size2 != 0) {
            size += size2 + 1;
        }
        int size3 = g3aVar.j.size();
        return size3 != 0 ? size + size3 : size;
    }

    @Override // df9
    public final int d(int i) {
        Object E = E(i);
        if (E == null) {
            return 1;
        }
        return E instanceof String ? "section".equals((String) E) ? 1 : 2 : E instanceof mx2 ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b5  */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        long j;
        boolean z;
        String str;
        CharSequence charSequence;
        CharSequence charSequence2;
        int B1;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ab5 ab5Var = (ab5) view;
                if (i == this.K) {
                    ab5Var.setText(jh6.M0(2131748837, null));
                    return;
                } else if (E(i) == null) {
                    ab5Var.setText(jh6.M0(2131749282, null));
                    return;
                } else {
                    ab5Var.setText(jh6.M0(2131746941, null));
                    return;
                }
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    mx2 mx2Var = (mx2) E(i);
                    ((b39) view).x(mx2Var, null, px2.m(0, mx2Var.i, mx2Var.j), gwb.k(new StringBuilder("+"), (String) mx2Var.g.get(0), qe8.g()), false, false);
                    return;
                }
                return;
            }
            String str2 = (String) E(i);
            btb btbVar = (btb) view;
            btbVar.g(-1, jwb.o6);
            btbVar.k(jh6.a0(null, null, 2131754445, qe8.g().f("+" + str2)), false);
            return;
        }
        TLObject tLObject = (TLObject) E(i);
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                str = rjc.p(user);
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
                str = ve2.K(chat, false);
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
                        if (str3 != null && (B1 = am.B1(str, str3)) != -1) {
                            int length = str3.length();
                            if (B1 == 0) {
                                length++;
                            } else {
                                B1++;
                            }
                            spannableStringBuilder.setSpan(new pr4(jwb.q6, null), B1, length + B1, 33);
                        }
                        charSequence2 = spannableStringBuilder;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        charSequence = null;
                        charSequence2 = str;
                    }
                }
                b39 b39Var = (b39) view;
                if (z) {
                }
                b39Var.x(tLObject, null, charSequence, charSequence2, false, z);
                b39Var.w(this.h.h(j) >= 0, false);
            }
            charSequence = (CharSequence) this.e.get(i);
            if (charSequence == null || str == null || str.length() <= 0 || !charSequence.toString().startsWith("@".concat(str))) {
                charSequence2 = null;
                b39 b39Var2 = (b39) view;
                if (z) {
                    charSequence = jh6.M0(2131745557, null);
                }
                b39Var2.x(tLObject, null, charSequence, charSequence2, false, z);
                b39Var2.w(this.h.h(j) >= 0, false);
            }
            charSequence2 = charSequence;
            charSequence = null;
            b39 b39Var22 = (b39) view;
            if (z) {
            }
            b39Var22.x(tLObject, null, charSequence, charSequence2, false, z);
            b39Var22.w(this.h.h(j) >= 0, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        b39 b39Var;
        View view;
        Context context = this.c;
        if (i == 0) {
            b39 b39Var2 = new b39(context, null);
            b39Var2.N0 = true;
            b39Var2.F0 = true;
            b39Var = b39Var2;
        } else if (i == 1) {
            ab5 ab5Var = new ab5(26, null, context);
            ab5Var.setNoBackground(true);
            b39Var = ab5Var;
        } else {
            if (i != 3) {
                if (i == 4) {
                    view = new n82(context, (byte) 23);
                    view.setId(9);
                    view.setTag(-33024);
                } else if (i != 5) {
                    view = new btb(16, context, false);
                } else {
                    ao4 ao4Var = new ao4(context, null);
                    ao4Var.setIsSingleCell(true);
                    ao4Var.setViewType(29);
                    hxb.h(jwb.d6, null, ao4Var);
                    b39Var = ao4Var;
                }
                return new ie9(view);
            }
            b39 b39Var3 = new b39(context, null);
            b39Var3.N0 = true;
            b39Var3.F0 = true;
            b39Var = b39Var3;
        }
        view = b39Var;
        return new ie9(view);
    }
}
