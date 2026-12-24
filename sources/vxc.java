// default package

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vxc extends co9 {
    public final Context c;
    public final wda f;
    public Runnable h;
    public boolean n;
    public final int s;
    public final /* synthetic */ UsersSelectActivity w;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public final ArrayList r = new ArrayList();

    public vxc(UsersSelectActivity usersSelectActivity, Context context) {
        this.w = usersSelectActivity;
        this.c = context;
        if (usersSelectActivity.J) {
            this.s = 0;
        } else {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                this.s = (!usersSelectActivity.M ? 1 : 0) + 5;
            } else if (b != 0) {
                this.s = 0;
            } else if (usersSelectActivity.N) {
                this.s = 7;
            } else {
                this.s = 5;
            }
        }
        byte b2 = usersSelectActivity.y;
        boolean z = b2 != 2 || usersSelectActivity.L;
        boolean z2 = b2 != 2;
        ArrayList arrayList = usersSelectActivity.getMessagesController().y;
        int size = arrayList.size();
        int i = 0;
        boolean z3 = false;
        while (i < size) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (!km3.B(dialog.id)) {
                if (km3.D(dialog.id)) {
                    TLRPC.User a2 = usersSelectActivity.getMessagesController().a2(Long.valueOf(dialog.id));
                    if (a2 != null && ((usersSelectActivity.K || !uwc.D(a2)) && (!a2.bot || z))) {
                        this.r.add(a2);
                        if (uwc.D(a2)) {
                            z3 = true;
                        }
                    }
                } else {
                    TLRPC.Chat N0 = usersSelectActivity.getMessagesController().N0(Long.valueOf(-dialog.id));
                    if (z2 && N0 != null) {
                        this.r.add(N0);
                    }
                }
            }
            i++;
            z3 = z3;
        }
        if (!z3 && usersSelectActivity.K) {
            this.r.add(0, usersSelectActivity.getMessagesController().a2(Long.valueOf(usersSelectActivity.getUserConfig().n)));
        }
        wda wdaVar = new wda(false);
        this.f = wdaVar;
        wdaVar.p = false;
        wdaVar.a = new jzb(this, (byte) 20);
    }

    @Override // zo9
    public final void A(vp9 vp9Var) {
        View view = vp9Var.a;
        if (view instanceof mp5) {
            ((mp5) view).a.getImageReceiver().c();
        }
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return vp9Var.f == 1;
    }

    @Override // co9
    public final String F(int i) {
        return null;
    }

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    public final void L(String str) {
        if (this.h != null) {
            Utilities.g.a(this.h);
            this.h = null;
        }
        UsersSelectActivity usersSelectActivity = this.w;
        byte b = usersSelectActivity.y;
        boolean z = b != 2 || usersSelectActivity.L;
        boolean z2 = b != 2;
        if (str != null) {
            pv3 pv3Var = Utilities.g;
            uxc uxcVar = new uxc(this, str, z2, z, (byte) 0);
            this.h = uxcVar;
            pv3Var.c(uxcVar, 300L);
            return;
        }
        this.d.clear();
        this.e.clear();
        this.f.f(null, null);
        this.f.g(null, true, false, false, false, 0L, false, 0, 0);
        f();
    }

    @Override // zo9
    public final int b() {
        if (this.n) {
            int size = this.d.size();
            wda wdaVar = this.f;
            return wdaVar.e.size() + wdaVar.d.size() + size;
        }
        UsersSelectActivity usersSelectActivity = this.w;
        int i = 0;
        if (!usersSelectActivity.J) {
            byte b = usersSelectActivity.y;
            if (b == 2) {
                i = (!usersSelectActivity.M ? 1 : 0) + 3;
            } else if (b == 0) {
                i = usersSelectActivity.N ? 7 : 5;
            }
        }
        return this.r.size() + i;
    }

    @Override // zo9
    public final int d(int i) {
        byte b;
        if (!this.n) {
            UsersSelectActivity usersSelectActivity = this.w;
            if (!usersSelectActivity.J ? !((b = usersSelectActivity.y) != 2 ? b != 0 || (!usersSelectActivity.N ? !(i == 0 || i == 4) : !(i == 0 || i == 6)) : i != 0 && i != (!usersSelectActivity.M ? 1 : 0) + 4) : i == 0) {
                return 2;
            }
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d6  */
    /* JADX WARN: Type inference failed for: r5v19 */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        Object obj;
        String M0;
        CharSequence charSequence;
        SpannableStringBuilder spannableStringBuilder;
        long j;
        byte b;
        long j2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder2;
        boolean z2;
        SpannableStringBuilder spannableStringBuilder3;
        SpannableStringBuilder spannableStringBuilder4;
        boolean z3;
        wda wdaVar = this.f;
        ArrayList arrayList = wdaVar.d;
        ArrayList arrayList2 = wdaVar.e;
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        UsersSelectActivity usersSelectActivity = this.w;
        int i3 = 2;
        if (i2 != 1) {
            if (i2 == 2) {
                vh5 vh5Var = (vh5) view;
                if (i != 0 || usersSelectActivity.J) {
                    vh5Var.setText(xo6.M0(2131750719, null));
                    return;
                } else {
                    vh5Var.setText(xo6.M0(2131750720, null));
                    return;
                }
            }
            return;
        }
        mp5 mp5Var = (mp5) view;
        if (this.n) {
            int size = this.d.size();
            int size2 = arrayList2.size();
            int size3 = arrayList.size();
            obj = (i < 0 || i >= size) ? (i < size || i >= size3 + size) ? (i <= size + size3 || i >= (size2 + size) + size3) ? null : arrayList2.get((i - size) - size3) : arrayList.get(i - size) : this.d.get(i);
            if (obj != null) {
                String K = obj instanceof TLRPC.User ? ((TLRPC.User) obj).username : hh2.K((TLRPC.Chat) obj, false);
                if (i < size) {
                    charSequence = (CharSequence) this.e.get(i);
                    if (charSequence != null && !TextUtils.isEmpty(K)) {
                        if (charSequence.toString().startsWith("@" + K)) {
                            K = charSequence;
                        }
                    }
                    spannableStringBuilder = null;
                    j = obj instanceof TLRPC.User ? ((TLRPC.User) obj).id : obj instanceof TLRPC.Chat ? -((TLRPC.Chat) obj).id : 0L;
                    b = usersSelectActivity.y;
                    if (b != 2) {
                        if (b != 0) {
                            j2 = 0;
                            int i4 = usersSelectActivity.getMessagesController().W.f(j) != null ? ((TLRPC.Dialog) usersSelectActivity.getMessagesController().W.f(j)).ttl_period : 0;
                            if (i4 > 0) {
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                                spannableStringBuilder5.append((CharSequence) "d");
                                spannableStringBuilder5.setSpan(new pr2(R.drawable.msg_mini_fireon, 0), 0, 1, 0);
                                spannableStringBuilder5.append((CharSequence) xo6.a0(null, null, 2131753830, xo6.c0(i4)).toLowerCase());
                                z3 = true;
                                spannableStringBuilder4 = spannableStringBuilder5;
                            } else {
                                SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                spannableStringBuilder6.append((CharSequence) "d");
                                spannableStringBuilder6.setSpan(new pr2(R.drawable.msg_mini_fireoff, 0), 0, 1, 0);
                                spannableStringBuilder6.append((CharSequence) xo6.M0(2131753815, null));
                                spannableStringBuilder4 = spannableStringBuilder6;
                                z3 = false;
                            }
                            if (obj instanceof TLRPC.Chat) {
                                boolean z4 = z3;
                                z2 = hh2.y(13, (TLRPC.Chat) obj);
                                z = z4;
                                spannableStringBuilder3 = spannableStringBuilder4;
                                if (z2) {
                                    mp5Var.setAlpha(1.0f);
                                } else {
                                    mp5Var.setAlpha(0.5f);
                                }
                                mp5Var.d(obj, charSequence, spannableStringBuilder3);
                                n9c.W(mp5Var.getStatusTextView(), z ? l8c.h6 : l8c.s6, null);
                                if (j != j2) {
                                    mp5Var.c(usersSelectActivity.S.h(j) >= 0, false);
                                    mp5Var.setCheckBoxEnabled(true);
                                    return;
                                }
                                return;
                            }
                            z = z3;
                            spannableStringBuilder2 = spannableStringBuilder4;
                            z2 = true;
                            spannableStringBuilder3 = spannableStringBuilder2;
                            if (z2) {
                            }
                            mp5Var.d(obj, charSequence, spannableStringBuilder3);
                            n9c.W(mp5Var.getStatusTextView(), z ? l8c.h6 : l8c.s6, null);
                            if (j != j2) {
                            }
                        } else if (!this.n) {
                            Paint.FontMetricsInt fontMetricsInt = mp5Var.getStatusTextView().getPaint().getFontMetricsInt();
                            spannableStringBuilder = new SpannableStringBuilder();
                            ArrayList arrayList3 = usersSelectActivity.getMessagesController().L0;
                            int size4 = arrayList3.size();
                            for (int i5 = 0; i5 < size4; i5++) {
                                vp7 vp7Var = (vp7) arrayList3.get(i5);
                                if (vp7Var.a(usersSelectActivity.getAccountInstance(), j)) {
                                    if (spannableStringBuilder.length() > 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    spannableStringBuilder.append((CharSequence) fi7.O5(u24.m(new SpannableStringBuilder(vp7Var.b), fontMetricsInt, false, null, 0), vp7Var.c, fontMetricsInt, false));
                                }
                            }
                        }
                    }
                    j2 = 0;
                    z = false;
                    spannableStringBuilder2 = spannableStringBuilder;
                    z2 = true;
                    spannableStringBuilder3 = spannableStringBuilder2;
                    if (z2) {
                    }
                    mp5Var.d(obj, charSequence, spannableStringBuilder3);
                    n9c.W(mp5Var.getStatusTextView(), z ? l8c.h6 : l8c.s6, null);
                    if (j != j2) {
                    }
                } else if (i > size && !TextUtils.isEmpty(K)) {
                    String str = wdaVar.c;
                    if (str.startsWith("@")) {
                        str = str.substring(1);
                    }
                    try {
                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                        spannableStringBuilder7.append((CharSequence) "@");
                        spannableStringBuilder7.append((CharSequence) K);
                        int C1 = cn.C1(K, str);
                        if (C1 != -1) {
                            int length = str.length();
                            if (C1 == 0) {
                                length++;
                            } else {
                                C1++;
                            }
                            spannableStringBuilder7.setSpan(new fx4(l8c.k6, null), C1, length + C1, 33);
                        }
                        K = spannableStringBuilder7;
                    } catch (Exception unused) {
                    }
                }
                charSequence = null;
                spannableStringBuilder = K;
                if (obj instanceof TLRPC.User) {
                }
                b = usersSelectActivity.y;
                if (b != 2) {
                }
                j2 = 0;
                z = false;
                spannableStringBuilder2 = spannableStringBuilder;
                z2 = true;
                spannableStringBuilder3 = spannableStringBuilder2;
                if (z2) {
                }
                mp5Var.d(obj, charSequence, spannableStringBuilder3);
                n9c.W(mp5Var.getStatusTextView(), z ? l8c.h6 : l8c.s6, null);
                if (j != j2) {
                }
            }
        } else {
            int i6 = this.s;
            if (i < i6) {
                String str2 = "non_contacts";
                if (usersSelectActivity.y == 2) {
                    if (i == 1) {
                        M0 = xo6.M0(2131750699, null);
                        str2 = "existing_chats";
                        i3 = 1;
                    } else if (i == 2 && !usersSelectActivity.M) {
                        M0 = xo6.M0(2131750650, null);
                        str2 = "new_chats";
                    } else if (i == (!usersSelectActivity.M ? 1 : 0) + 2) {
                        M0 = xo6.M0(2131750714, null);
                        str2 = "contacts";
                        i3 = 4;
                    } else {
                        M0 = xo6.M0(2131750641, null);
                        i3 = 8;
                    }
                } else if (usersSelectActivity.N) {
                    if (i == 1) {
                        M0 = xo6.M0(2131750714, null);
                        int i7 = pq7.A5;
                        str2 = "contacts";
                        i3 = 1;
                    } else if (i == 2) {
                        M0 = xo6.M0(2131750641, null);
                        int i8 = pq7.A5;
                    } else if (i == 3) {
                        M0 = xo6.M0(2131750697, null);
                        int i9 = pq7.A5;
                        str2 = "groups";
                        i3 = 4;
                    } else if (i == 4) {
                        M0 = xo6.M0(2131750723, null);
                        int i10 = pq7.A5;
                        str2 = "channels";
                        i3 = 8;
                    } else {
                        M0 = xo6.M0(2131750724, null);
                        int i11 = pq7.A5;
                        str2 = "bots";
                        i3 = 16;
                    }
                } else if (i == 1) {
                    M0 = xo6.M0(2131750659, null);
                    int i12 = pq7.A5;
                    str2 = "muted";
                    i3 = 32;
                } else if (i == 2) {
                    M0 = xo6.M0(2131750640, null);
                    int i13 = pq7.A5;
                    str2 = "read";
                    i3 = 64;
                } else {
                    M0 = xo6.M0(2131750727, null);
                    int i14 = pq7.A5;
                    str2 = "archived";
                    i3 = 128;
                }
                mp5Var.d(str2, M0, null);
                mp5Var.c((usersSelectActivity.O & i3) == i3, false);
                mp5Var.setCheckBoxEnabled(true);
                return;
            }
            obj = this.r.get(i - i6);
        }
        charSequence = null;
        spannableStringBuilder = null;
        if (obj instanceof TLRPC.User) {
        }
        b = usersSelectActivity.y;
        if (b != 2) {
        }
        j2 = 0;
        z = false;
        spannableStringBuilder2 = spannableStringBuilder;
        z2 = true;
        spannableStringBuilder3 = spannableStringBuilder2;
        if (z2) {
        }
        mp5Var.d(obj, charSequence, spannableStringBuilder3);
        n9c.W(mp5Var.getStatusTextView(), z ? l8c.h6 : l8c.s6, null);
        if (j != j2) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        return new eo9(i != 1 ? new vh5(context, null) : new mp5(context, 1, 0, true));
    }
}
