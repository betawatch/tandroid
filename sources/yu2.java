// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class yu2 extends ma9 {
    public ArrayList E;
    public final boolean F;
    public byte G;
    public final boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public float N;
    public final Context s;
    public final int w;
    public final boolean x;
    public final ik6 y;
    public final int r = wec.t0;
    public float M = 1.0f;
    public final ArrayList O = new ArrayList();

    public yu2(Context context, int i, boolean z, ik6 ik6Var, int i2) {
        this.s = context;
        this.w = i;
        this.x = z;
        this.y = ik6Var;
        this.F = i2 != 0;
        this.H = i2 == 2;
    }

    @Override // z99
    public final String F(int i) {
        if (this.G == 2 || this.J) {
            return null;
        }
        int i2 = this.w;
        int i3 = this.r;
        ArrayList arrayList = i2 == 2 ? wv2.r(i3).k0 : wv2.r(i3).i0;
        int S = S(i);
        if (S == -1) {
            S = arrayList.size() - 1;
        }
        if (i2 == 0 || this.F) {
            if (S <= 0 || S > arrayList.size()) {
                return null;
            }
            return (String) arrayList.get(S - 1);
        }
        if (S < 0 || S >= arrayList.size()) {
            return null;
        }
        return (String) arrayList.get(S);
    }

    @Override // z99
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        iArr[0] = (int) (b() * f);
        iArr[1] = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // ma9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int M(int i) {
        HashMap hashMap;
        ArrayList arrayList;
        boolean z = this.L;
        int i2 = this.r;
        if (z) {
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return wv2.r(i2).b0.size() + 2;
            }
            return 0;
        }
        int i3 = this.w;
        wv2 r = wv2.r(i2);
        if (i3 == 2) {
            hashMap = r.j0;
            arrayList = wv2.r(i2).k0;
        } else {
            hashMap = r.h0;
            arrayList = wv2.r(i2).i0;
        }
        boolean z2 = this.F;
        boolean z3 = this.x;
        if (i3 != 0 && !z2) {
            if (!this.J) {
                if (i < arrayList.size()) {
                    int size = ((ArrayList) hashMap.get(arrayList.get(i))).size();
                    return (i != arrayList.size() - 1 || z3) ? size + 1 : size;
                }
                if (z3) {
                }
            }
            return 1;
        }
        boolean z4 = this.J;
        if (i == 0) {
            if (z4) {
                return 2;
            }
            return z2 ? 3 : 4;
        }
        if (!z4) {
            if (this.G != 2) {
                int i4 = i - 1;
                if (i4 < arrayList.size()) {
                    int size2 = ((ArrayList) hashMap.get(arrayList.get(i4))).size();
                    arrayList.size();
                    return size2;
                }
            } else if (i == 1) {
                if (this.E.isEmpty()) {
                    return 0;
                }
                return this.E.size();
            }
            if (z3) {
                return 0;
            }
            return wv2.r(i2).b0.size();
        }
        return 1;
    }

    @Override // ma9
    public final int N(int i, int i2) {
        return Objects.hash(Integer.valueOf(i * (-49612)), O(i, i2));
    }

    @Override // ma9
    public final Object O(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        int i3;
        boolean z = this.L;
        int i4 = this.r;
        if (z && i == 1 && i2 > 1 && i2 - 2 < wv2.r(i4).b0.size()) {
            return wv2.r(i4).b0.get(i3);
        }
        if (P(i, i2) == 2) {
            return "Header";
        }
        int i5 = this.w;
        wv2 r = wv2.r(i4);
        if (i5 == 2) {
            hashMap = r.j0;
            arrayList = wv2.r(i4).k0;
        } else {
            hashMap = r.h0;
            arrayList = wv2.r(i4).i0;
        }
        if (i5 != 0 && !this.F) {
            if (i >= arrayList.size()) {
                return null;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get(arrayList.get(i));
            if (i2 < arrayList2.size()) {
                return ef7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
            }
            return null;
        }
        if (i == 0) {
            return null;
        }
        if (this.G != 2) {
            int i6 = i - 1;
            if (i6 < arrayList.size()) {
                ArrayList arrayList3 = (ArrayList) hashMap.get(arrayList.get(i6));
                if (i2 < arrayList3.size()) {
                    return ef7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i2)).user_id));
                }
                return null;
            }
        } else if (i == 1) {
            if (i2 < this.E.size()) {
                return ef7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) this.E.get(i2)).user_id));
            }
            return null;
        }
        if (!this.x || i2 < 0 || i2 >= wv2.r(i4).b0.size()) {
            return null;
        }
        return wv2.r(i4).b0.get(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[RETURN] */
    @Override // ma9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int P(int i, int i2) {
        HashMap hashMap;
        ArrayList arrayList;
        if (this.L) {
            if (i == 0) {
                return 4;
            }
            if (i != 1) {
                return 8;
            }
            if (i2 != 0) {
                return i2 != 1 ? 8 : 7;
            }
            return 5;
        }
        int i3 = this.r;
        int i4 = this.w;
        wv2 r = wv2.r(i3);
        if (i4 == 2) {
            hashMap = r.j0;
            arrayList = wv2.r(i3).k0;
        } else {
            hashMap = r.h0;
            arrayList = wv2.r(i3).i0;
        }
        boolean z = this.F;
        if (i4 == 0 || z) {
            if (i == 0) {
                if (z) {
                    if (i2 == 1) {
                        return 5;
                    }
                    if (i2 == 2) {
                        byte b = this.G;
                        return (b == 1 || b == 2) ? 7 : 2;
                    }
                } else if (this.x) {
                    if (i2 >= 2) {
                        if (i2 == 2) {
                            return 5;
                        }
                        if (i2 == 3) {
                            if (this.J) {
                                return 5;
                            }
                            byte b2 = this.G;
                            if (b2 == 1 || b2 == 2) {
                                return 7;
                            }
                        }
                    }
                } else {
                    if (i2 == 2) {
                        return 5;
                    }
                    if (i2 == 3) {
                        if (this.J) {
                            return 5;
                        }
                        byte b3 = this.G;
                        if (b3 == 1 || b3 == 2) {
                            return 7;
                        }
                    }
                }
            } else {
                if (this.J) {
                    return 4;
                }
                if (this.G != 2) {
                    int i5 = i - 1;
                    if (i5 < arrayList.size()) {
                        if (i2 < ((ArrayList) hashMap.get(arrayList.get(i5))).size()) {
                            return 0;
                        }
                    }
                } else if (i == 1) {
                    if (i2 < this.E.size()) {
                        return 0;
                    }
                }
            }
            return 1;
        }
        if (this.J) {
            return 4;
        }
        if (i2 < ((ArrayList) hashMap.get(arrayList.get(i))).size()) {
            return 0;
        }
        return 3;
    }

    @Override // ma9
    public final View T(int i, View view) {
        int i2 = this.w;
        int i3 = this.r;
        wv2.r(i3);
        wv2 r = wv2.r(i3);
        ArrayList arrayList = i2 == 2 ? r.k0 : r.i0;
        View view2 = view;
        if (view == null) {
            y46 y46Var = new y46(this.s);
            y46Var.setLayoutParams(new ViewGroup.LayoutParams(hl.M(76.0f), hl.M(64.0f)));
            TextView textView = new TextView(y46Var.getContext());
            y46Var.a = textView;
            ls2.s(textView, 1, 22.0f);
            vsb.X(textView, xrb.B6, null);
            textView.setGravity(17);
            y46Var.addView(textView, rwe.d(-1, -1.0f, lq7.D1, 12.0f, 0.0f, 0.0f, 0.0f));
            this.O.add(y46Var);
            view2 = y46Var;
        }
        y46 y46Var2 = (y46) view2;
        float f = this.N;
        if (f > 0.0f) {
            y46Var2.setLetterTextSize(f);
        }
        y46Var2.setLetterProgress(this.M);
        if (this.G == 2 || this.I || this.J) {
            y46Var2.setLetter("");
            return view2;
        }
        if (i2 != 0 && !this.F) {
            if (i < arrayList.size()) {
                y46Var2.setLetter((String) arrayList.get(i));
                return view2;
            }
            y46Var2.setLetter("");
            return view2;
        }
        if (i == 0) {
            y46Var2.setLetter("");
            return view2;
        }
        int i4 = i - 1;
        if (i4 < arrayList.size()) {
            y46Var2.setLetter((String) arrayList.get(i4));
            return view2;
        }
        y46Var2.setLetter("");
        return view2;
    }

    @Override // ma9
    public final boolean V(int i, int i2, ub9 ub9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        if (!this.L) {
            int i3 = this.r;
            int i4 = this.w;
            wv2 r = wv2.r(i3);
            if (i4 == 2) {
                hashMap = r.j0;
                arrayList = wv2.r(i3).k0;
            } else {
                hashMap = r.h0;
                arrayList = wv2.r(i3).i0;
            }
            boolean z = this.F;
            if (i4 == 0 || z) {
                if (i == 0) {
                    if (z) {
                        if (i2 >= 1) {
                            return false;
                        }
                    } else if (this.x) {
                        if (i2 >= 2) {
                            return false;
                        }
                    } else if (i2 >= 3) {
                        return false;
                    }
                } else {
                    if (this.J) {
                        return false;
                    }
                    if (this.G != 2) {
                        int i5 = i - 1;
                        if (i5 < arrayList.size() && i2 >= ((ArrayList) hashMap.get(arrayList.get(i5))).size()) {
                            return false;
                        }
                    } else if (i == 1 && i2 >= this.E.size()) {
                        return false;
                    }
                }
            } else if (this.J || i2 >= ((ArrayList) hashMap.get(arrayList.get(i))).size()) {
                return false;
            }
        } else if (i != 1 || i2 <= 1) {
            return false;
        }
        return true;
    }

    @Override // ma9
    public final void W(int i, int i2, ub9 ub9Var) {
        HashMap hashMap;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        int i4 = 7;
        boolean z = this.F;
        int i5 = this.r;
        if (i3 == 0) {
            tec tecVar = (tec) view;
            tecVar.U.a = false;
            if (this.G != 2 && !this.I) {
                i4 = 58;
            }
            tecVar.b(i4, 1);
            if (this.G == 2) {
                arrayList2 = this.E;
            } else {
                int i6 = this.w;
                wv2 r = wv2.r(i5);
                if (i6 == 2) {
                    hashMap = r.j0;
                    arrayList = wv2.r(i5).k0;
                } else {
                    hashMap = r.h0;
                    arrayList = wv2.r(i5).i0;
                }
                arrayList2 = (ArrayList) hashMap.get(arrayList.get(i - ((i6 == 0 || z) ? 1 : 0)));
            }
            TLRPC.User X1 = ef7.s1(i5).X1(Long.valueOf(((TLRPC.TL_contact) arrayList2.get(i2)).user_id));
            tecVar.d(X1, null, null, false);
            tecVar.c(this.y.h(X1.id) >= 0, false);
            return;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                p75 p75Var = (p75) view;
                byte b = this.G;
                if (b == 0) {
                    p75Var.setText(xd6.M0(2131751737, null));
                    return;
                } else if (b == 1) {
                    p75Var.setText(xd6.M0(2131745004, null));
                    return;
                } else {
                    p75Var.setText(xd6.M0(2131745005, null));
                    return;
                }
            }
            if (i3 == 4) {
                view.setPadding(0, hl.M(!this.K ? 96.0f : 25.0f), 0, hl.M(18.0f));
                return;
            }
            if (i3 != 7) {
                if (i3 == 8) {
                    pv5 pv5Var = (pv5) view;
                    int i7 = i2 - 2;
                    if (i7 < 0 || i7 >= wv2.r(i5).b0.size()) {
                        return;
                    }
                    pv5Var.a((tv2) wv2.r(i5).b0.get(i7), null);
                    return;
                }
                return;
            }
            oh5 oh5Var = (oh5) view;
            if (this.L && i2 == 1 && i == 1) {
                oh5Var.setText(xd6.M0(2131748897, null));
                return;
            } else if (this.G == 1) {
                oh5Var.setText(xd6.M0(2131745004, null));
                return;
            } else {
                oh5Var.setText(xd6.M0(2131745005, null));
                return;
            }
        }
        pob pobVar = (pob) view;
        boolean z2 = this.x;
        if (z2 || !z) {
            int i8 = xrb.G6;
            pobVar.g(i8, i8);
        } else {
            int i9 = xrb.Zl;
            pobVar.g(i9, i9);
        }
        if (i != 0) {
            tv2 tv2Var = (tv2) wv2.r(i5).b0.get(i2);
            String str = tv2Var.i;
            if (str != null) {
                String str2 = tv2Var.j;
                if (str2 != null) {
                    pobVar.k(tv2Var.i + " " + tv2Var.j, false);
                    return;
                }
                if (str2 == null) {
                    pobVar.k(str, false);
                    return;
                }
            }
            pobVar.k(tv2Var.j, false);
            return;
        }
        if (z2) {
            if (i2 == 0) {
                pobVar.r(xd6.M0(2131748897, null), "", false, R.drawable.settings_invite, -14899731, -15431455, false);
                return;
            } else {
                if (i2 == 1) {
                    pobVar.r(xd6.M0(2131746088, null), "", false, R.drawable.settings_calls, -11154873, -14175180, false);
                    return;
                }
                return;
            }
        }
        if (z) {
            if (this.H) {
                pobVar.o(R.drawable.msg_link2, xd6.M0(2131752366, null), false);
                return;
            } else {
                pobVar.o(R.drawable.msg_link2, xd6.M0(2131748856, null), false);
                return;
            }
        }
        if (i2 == 0) {
            pobVar.r(xd6.M0(2131748019, null), "", false, R.drawable.settings_group, -14899731, -15431455, false);
        } else if (i2 == 1) {
            pobVar.r(xd6.M0(2131748032, null), "", false, R.drawable.settings_channel, -11154873, -14175180, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(int i, boolean z) {
        this.G = i;
        if (i != 2) {
            f();
            return;
        }
        if (this.E == null || z) {
            int i2 = this.r;
            this.E = new ArrayList(wv2.r(i2).f0);
            long j = wec.h(i2).n;
            int size = this.E.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                if (((TLRPC.TL_contact) this.E.get(i3)).user_id == j) {
                    this.E.remove(i3);
                    break;
                }
                i3++;
            }
        }
        Z();
    }

    public final void Z() {
        int i = this.r;
        if (this.E == null) {
            return;
        }
        try {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            Collections.sort(this.E, new xu2(ef7.s1(i), currentTime, (byte) 0));
            f();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = this.s;
        if (i == 0) {
            tec tecVar = new tec(context, 58, 1, false);
            tecVar.setCallCellStyle(58);
            view = tecVar;
        } else if (i == 1) {
            view = new pob(context);
        } else if (i == 2) {
            view = new p75(context, null);
        } else if (i == 3) {
            View up3Var = new up3(context, null);
            up3Var.setPadding(hl.M(xd6.a0 ? 28.0f : 72.0f), hl.M(8.0f), hl.M(xd6.a0 ? 72.0f : 28.0f), hl.M(8.0f));
            view = up3Var;
        } else if (i == 4) {
            FrameLayout stVar = new st(this, context, viewGroup, (byte) 9);
            stVar.addView(new xv2(context), rwe.e(-1, -2, 17));
            stVar.setLayoutParams(new gb9(-1, -2));
            stVar.setTag(-33024);
            view = stVar;
        } else if (i == 7) {
            view = new oh5(this.s, xrb.L6, 21, 14, 5, false, false, null);
        } else if (i == 8) {
            view = new pv5(context, false);
        } else if (i != 9) {
            view = new kga(context, (jl9) null);
        } else {
            View a72Var = new a72(context, (byte) 5);
            a72Var.setId(9);
            a72Var.setTag(-33024);
            view = a72Var;
        }
        return new ba9(view);
    }
}
