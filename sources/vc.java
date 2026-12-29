// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vc extends bh9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void H(ci9 ci9Var, int i) {
        k6a k6aVar;
        View view = ci9Var.a;
        m6a m6aVar = (m6a) this.d;
        ArrayList arrayList = m6aVar.r;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        j6a j6aVar = (j6a) arrayList.get(i);
        l6a l6aVar = (l6a) view;
        af9 af9Var = l6aVar.d;
        boolean z = af9Var == null || !af9Var.equals(j6aVar.a);
        if (z) {
            TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
            tL_reactionCount.reaction = j6aVar.a.g();
            tL_reactionCount.count = j6aVar.b;
            m6a m6aVar2 = l6aVar.s;
            k6a k6aVar2 = new k6a(l6aVar, m6aVar2.a, l6aVar, tL_reactionCount, m6aVar2.c);
            l6aVar.a = k6aVar2;
            k6aVar2.E.d(nm.M(29.0f), nm.M(100.0f));
            k6aVar = l6aVar.a;
            k6aVar.p = true;
            k6aVar.R = true;
        } else {
            k6aVar = l6aVar.a;
            k6aVar.v = j6aVar.b;
        }
        l6aVar.d = j6aVar.a;
        if (!z) {
            k6aVar.e = k6aVar.z;
        }
        k6aVar.z = nm.M(44.33f);
        l6aVar.a.t = !TextUtils.isEmpty(j6aVar.c);
        k6a k6aVar3 = l6aVar.a;
        boolean z2 = k6aVar3.t;
        uo uoVar = k6aVar3.F;
        if (z2) {
            uoVar.t(oz3.m(j6aVar.c, uoVar.a.getFontMetricsInt(), false, null, 0), !z, true);
        } else if (uoVar != null) {
            uoVar.t("", !z, true);
        }
        l6aVar.a.getClass();
        l6aVar.a.E.c(j6aVar.b, !z);
        k6a k6aVar4 = l6aVar.a;
        if (k6aVar4.E != null && (k6aVar4.v > 0 || k6aVar4.t)) {
            float f = k6aVar4.z;
            float M = nm.M(l6aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r2.l));
            k6a k6aVar5 = l6aVar.a;
            k6aVar4.z = (int) (M + k6aVar5.F.d + f);
            k6aVar4 = k6aVar5;
        }
        if (z) {
            k6aVar4.e = k6aVar4.z;
        }
        k6aVar4.A = nm.M(28.0f);
        k6a k6aVar6 = l6aVar.a;
        k6aVar6.o = l6aVar.e;
        if (l6aVar.r) {
            k6aVar6.a();
        }
        if (!z) {
            l6aVar.requestLayout();
        }
        ((l6a) view).a(j6aVar.a.h == m6aVar.h, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void I(ci9 ci9Var, int i) {
        boolean z;
        ejb ejbVar = (ejb) this.d;
        int i2 = ejbVar.k1;
        if (ci9Var.f == 2) {
            wjb wjbVar = (wjb) ci9Var.a;
            wjbVar.d(true, true);
            g8c g8cVar = (g8c) ejbVar.l1.get(i - 2);
            boolean z2 = g8cVar instanceof p8c;
            if (z2) {
                wjbVar.setUser(t9f.h(i2).f());
            } else if (g8cVar instanceof q8c) {
                wjbVar.setUser(mk7.w1(i2).b2(Long.valueOf(g8cVar.user_id)));
            } else if (g8cVar instanceof m8c) {
                wjbVar.a(0, mk7.w1(i2).O0(Long.valueOf(g8cVar.chat_id)));
            } else if (g8cVar instanceof i8c) {
                wjbVar.a(0, mk7.w1(i2).O0(Long.valueOf(g8cVar.channel_id)));
            }
            wjbVar.f.setVisibility(8);
            wjbVar.h.setVisibility(0);
            g8c g8cVar2 = ejbVar.m1;
            if (g8cVar2 != null || i != 2) {
                if ((g8cVar2 instanceof p8c ? t9f.h(ejbVar.k1).e() : gj3.m(g8cVar2)) != (z2 ? t9f.h(ejbVar.k1).e() : gj3.m(g8cVar))) {
                    z = false;
                    wjbVar.c(z, false);
                    wjbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            wjbVar.c(z, false);
            wjbVar.setDivider(i != b() - 1);
        }
    }

    private final void J(ci9 ci9Var, int i) {
        pye pyeVar = (pye) ci9Var.a;
        oye oyeVar = (oye) ((rye) this.d).a0.get(i);
        rye ryeVar = pyeVar.s;
        cg0 cg0Var = pyeVar.a;
        oye oyeVar2 = pyeVar.e;
        boolean z = oyeVar2 != null && oyeVar2.a == oyeVar.a && Objects.equals(oyeVar2.b, oyeVar.b);
        if (ryeVar.d0 >= 1.0f && ryeVar.n0 == null) {
            pyeVar.setScaleX(1.0f);
            pyeVar.setScaleY(1.0f);
            pyeVar.setAlpha(1.0f);
        }
        pyeVar.e = oyeVar;
        if (!z) {
            cg0Var.setAnimatedEmojiDrawable(null);
            pyeVar.h = null;
            pyeVar.n = 0;
            if (oyeVar.a != 0) {
                pyeVar.f = null;
                cg0Var.setVisibility(0);
                cn cnVar = new cn(3, ryeVar.a, oyeVar.a);
                pyeVar.h = cnVar;
                cg0Var.setAnimatedEmojiDrawable(cnVar);
            } else {
                pyeVar.f = fj6.M0(oyeVar.b.booleanValue() ? 2131743406 : 2131743405, null);
                cg0Var.setVisibility(8);
            }
            pyeVar.setContentDescription(pyeVar.f);
        }
        pyeVar.a(z);
        pyeVar.requestLayout();
        pyeVar.invalidate();
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (ci9Var.f == 0) {
                    break;
                }
                break;
            case 2:
                if (ci9Var.f == 4) {
                    break;
                }
                break;
            case 3:
                if (ci9Var.f == 1) {
                    break;
                }
                break;
            case 4:
                if (ci9Var.f == 3) {
                    break;
                }
                break;
            case 8:
                js4 js4Var = (js4) obj;
                if (ci9Var.f == 2 && ci9Var.b() >= js4Var.l2 && ci9Var.b() <= js4Var.m2) {
                    break;
                }
                break;
            case 9:
                int i = ci9Var.f;
                if (i != 1) {
                    if (i == 0) {
                        c25 c25Var = (c25) obj;
                        if (c25Var.k1 != 0 && c25Var.o1 != Integer.MAX_VALUE) {
                        }
                    }
                }
                break;
            case 10:
                kb6 kb6Var = (kb6) obj;
                int i2 = kb6Var.b2;
                if ((i2 != 11 && i2 != 34) || kb6Var.S1) {
                    int i3 = ci9Var.f;
                    if (i3 == 1 || i3 == 4) {
                        break;
                    }
                }
                break;
            case 11:
                if (ci9Var.f == 0) {
                    break;
                }
                break;
            case 13:
                int i4 = ci9Var.f;
                if (i4 == 0 || i4 == 2) {
                    break;
                }
            case 14:
                if (ci9Var.f == 1) {
                    break;
                }
                break;
            case 15:
                if (ci9Var.f == 3) {
                    break;
                }
                break;
            case 16:
                int i5 = ci9Var.f;
                if (i5 == 1 || i5 == 2) {
                    break;
                }
            case 19:
                if (ci9Var.f == 2) {
                    break;
                }
                break;
        }
        return true;
    }

    public final dc7 E(int i) {
        z5a z5aVar = (z5a) this.d;
        int i2 = z5aVar.w;
        if (i >= i2 && i < z5aVar.x) {
            return (dc7) z5aVar.e.get(i - i2);
        }
        int i3 = z5aVar.H;
        if (i < i3 || i >= z5aVar.I) {
            return null;
        }
        return (dc7) z5aVar.f.get(i - i3);
    }

    public final void K(int i, int i2) {
        int[] iArr = ((v4b) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    public final void L(List list) {
        q87 q87Var = (q87) this.d;
        ArrayList arrayList = q87Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((myb) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((myb) list.get(i2)).user_id == j) {
                    list.remove(i);
                    i--;
                    break;
                }
                i2++;
            }
            i++;
        }
        arrayList.clear();
        arrayList.addAll(list);
        if (isEmpty) {
            p(!q87Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // gh9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((bd) obj).V.size();
            case 1:
                return 1;
            case 2:
                ng1 ng1Var = (ng1) obj;
                ch9 ch9Var = ng1Var.b;
                ArrayList arrayList = ng1Var.w;
                if (ch9Var != null) {
                    ArrayList arrayList2 = ch9Var.O2;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    } else {
                        ch9Var.O2 = new ArrayList();
                    }
                    if (arrayList.size() > 0) {
                        ng1Var.b.O2.add(Long.valueOf(nm.y2(3, arrayList.size() + 3)));
                    }
                }
                return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
            case 3:
                return ((nb2) obj).l3.R.size() + 2;
            case 4:
                d33 d33Var = (d33) obj;
                return d33Var.T1 ? d33Var.S1.size() + 3 : !d33Var.U1 ? 1 : 2;
            case 5:
                return ((oi3) obj).a2.h() ? 1 : 3;
            case 6:
                return ((cd4) obj).d.size();
            case 7:
                return ((nm4) obj).i3.size();
            case 8:
                return ((js4) obj).i2;
            case 9:
                ArrayList arrayList3 = ((c25) obj).m1;
                return (arrayList3.isEmpty() ? 0 : arrayList3.size() + 1) + 1;
            case 10:
                return ((kb6) obj).e2;
            case 11:
                q87 q87Var = (q87) obj;
                int size = q87Var.c.size() + (!q87Var.B ? 1 : 0);
                if (!q87Var.c.isEmpty() && q87Var.x) {
                    r1 = 1;
                }
                return r1 + size;
            case 12:
                return ((kd7) obj).c.size();
            case 13:
                return ((vz7) obj).h;
            case 14:
                return ((pv8) obj).Z1;
            case 15:
                return ((kf9) obj).S1.size() + 3;
            case 16:
                return ((z5a) obj).r;
            case 17:
                return ((m6a) obj).r.size();
            case 18:
                return ((v4b) obj).R2.length;
            case 19:
                return ((ejb) obj).l1.size() + 2;
            case 20:
                return ((rye) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override // gh9
    public final long c(int i) {
        tz7 tz7Var;
        switch (this.c) {
            case 13:
                vz7 vz7Var = (vz7) this.d;
                int i2 = vz7Var.H;
                if (i < i2 || i >= vz7Var.I) {
                    int i3 = vz7Var.n;
                    tz7Var = (i < i3 || i >= vz7Var.r) ? null : (tz7) vz7Var.a.get(i - i3);
                } else {
                    tz7Var = (tz7) vz7Var.b.get(i - i2);
                }
                if (tz7Var != null) {
                    return tz7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == vz7Var.y) {
                    return 2L;
                }
                if (i == vz7Var.s) {
                    return 3L;
                }
                if (i == vz7Var.w) {
                    return 4L;
                }
                if (i == vz7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // gh9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((yc) ((bd) obj).V.get(i)).a;
            case 1:
                return i;
            case 2:
                if (i != 0) {
                    if (i == 1) {
                        return 3;
                    }
                    if (i == 2) {
                        return 1;
                    }
                    if (i != 3) {
                        return i == b() - 1 ? 2 : 4;
                    }
                }
                return 0;
            case 3:
                if (i == 0) {
                    return 0;
                }
                return i <= ((nb2) obj).l3.R.size() ? 1 : 2;
            case 4:
                if (i == 0) {
                    return 0;
                }
                if (i != 1) {
                    return i == 2 ? 2 : 3;
                }
                return 1;
            case 5:
                return i;
            case 6:
                return ((ad4) ((cd4) obj).d.get(i)).a;
            case 7:
            case 12:
            case 17:
            case 18:
            default:
                return super.d(i);
            case 8:
                js4 js4Var = (js4) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == js4Var.j2 || i == js4Var.n2 || i == js4Var.r2) {
                    return 1;
                }
                return (i == js4Var.k2 || i == js4Var.o2) ? 3 : 2;
            case 9:
                if (i != b() - 1) {
                    return i == 0 ? 0 : 1;
                }
                return 2;
            case 10:
                kb6 kb6Var = (kb6) obj;
                if (kb6Var.f2 == i) {
                    return 0;
                }
                if (kb6Var.g2 == i) {
                    return 2;
                }
                if (kb6Var.h2 == i) {
                    return 3;
                }
                if (kb6Var.k2 == i) {
                    return 5;
                }
                if (kb6Var.l2 == i) {
                    return 6;
                }
                if (kb6Var.T1 == i) {
                    return 7;
                }
                if (kb6Var.m2 == i) {
                    return 8;
                }
                ArrayList arrayList = kb6Var.o2;
                if (arrayList != null && i >= (i2 = kb6Var.n2) && i <= arrayList.size() + i2) {
                    return 9;
                }
                int i3 = kb6Var.b2;
                return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
            case 11:
                q87 q87Var = (q87) obj;
                if (i != 0 || q87Var.B) {
                    return (i == b() - 1 && !q87Var.c.isEmpty() && q87Var.x) ? 4 : 0;
                }
                return 2;
            case 13:
                vz7 vz7Var = (vz7) obj;
                if (i < vz7Var.H || i >= vz7Var.I) {
                    if (i == 0 || i == vz7Var.y) {
                        return 1;
                    }
                    if (i == vz7Var.s) {
                        return 2;
                    }
                    if (i == vz7Var.w || i == vz7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 14:
                pv8 pv8Var = (pv8) obj;
                if (i != pv8Var.a2) {
                    if (i >= pv8Var.b2 && i < pv8Var.c2) {
                        return pv8Var.W0();
                    }
                    if (i >= pv8Var.d2 && i < pv8Var.e2) {
                        return 1;
                    }
                    if (i == pv8Var.f2) {
                        return 2;
                    }
                    if (i == pv8Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == pv8Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 15:
                if (i == 0) {
                    return 0;
                }
                if (i != 1) {
                    return i == 2 ? 2 : 3;
                }
                return 1;
            case 16:
                z5a z5aVar = (z5a) obj;
                if (i == z5aVar.s || i == z5aVar.y) {
                    return 0;
                }
                dc7 E = E(i);
                return (E == null || !E.W3()) ? 1 : 2;
            case 19:
                if (i == 0) {
                    return 0;
                }
                return i == 1 ? 1 : 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:386:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x090e  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0916  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        r7d r7dVar;
        TLObject O0;
        String str;
        ArrayList arrayList;
        ukc ukcVar;
        bxb bxbVar;
        String str2;
        String str3;
        long j;
        CheckBoxBase checkBoxBase;
        float f;
        String M0;
        bxb bxbVar2;
        String l;
        boolean z;
        byte b = this.c;
        String str4 = null;
        r11 = null;
        tz7 tz7Var = null;
        Object obj = this.d;
        switch (b) {
            case 0:
                bd bdVar = (bd) obj;
                yc ycVar = (yc) bdVar.V.get(i);
                View view = ci9Var.a;
                if ((view instanceof ad) && (r7dVar = ycVar.b) != null) {
                    ad adVar = (ad) view;
                    String str5 = bdVar.P;
                    if (str5 != null) {
                        str4 = str5;
                    } else {
                        y7d y7dVar = bdVar.y.d;
                        if (y7dVar != null) {
                            str4 = y7dVar.model;
                        }
                    }
                    adVar.a(r7dVar, TextUtils.equals(r7dVar.id, str4));
                    break;
                } else if (ycVar.a == 3 && (view instanceof TextView)) {
                    ((TextView) view).setText(ycVar.c);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                ng1 ng1Var = (ng1) obj;
                long j2 = ng1Var.y;
                int i2 = ci9Var.f;
                View view2 = ci9Var.a;
                if (i2 == 0) {
                    ((bm5) view2).setText(fj6.M0(i == 0 ? j2 != 0 ? 2131752928 : 2131745021 : 2131743057, null));
                    break;
                } else if (i2 == 2) {
                    ((fje) view2).setText(fj6.M0(j2 != 0 ? 2131752880 : 2131743056, null));
                    break;
                } else if (i2 == 3) {
                    ng1Var.n = true;
                    hg1 hg1Var = (hg1) view2;
                    ng1Var.H = hg1Var;
                    hg1Var.a.setText(ng1Var.r);
                    ng1Var.n = false;
                    break;
                } else if (i2 == 4) {
                    a4d a4dVar = (a4d) ng1Var.w.get(i - 4);
                    jg1 jg1Var = (jg1) view2;
                    if (a4dVar.editable) {
                        ng1Var.I = jg1Var;
                    } else if (ng1Var.I == jg1Var) {
                        ng1Var.I = null;
                    }
                    jg1Var.a(a4dVar, i < b() - 2, false, ng1Var.y);
                    break;
                }
                break;
            case 3:
                nb2 nb2Var = (nb2) obj;
                ob2 ob2Var = nb2Var.l3;
                int i3 = ci9Var.f;
                View view3 = ci9Var.a;
                if (i3 == 0) {
                    bm5 bm5Var = (bm5) view3;
                    ane.h(yle.X5, nb2Var.r2, bm5Var);
                    bm5Var.setText(fj6.M0(ob2Var.u0 ? 2131752371 : 2131743059, null));
                    break;
                } else if (i3 == 1) {
                    a4d a4dVar2 = (a4d) ob2Var.R.get(i - 1);
                    jg1 jg1Var2 = (jg1) view3;
                    if (jg1Var2.M) {
                        ob2Var.S = null;
                    }
                    jg1Var2.I = !ob2Var.u0;
                    jg1Var2.a(a4dVar2, i < ob2Var.R.size(), false, 0L);
                    if (a4dVar2 != null && a4dVar2.editable) {
                        ob2Var.S = jg1Var2;
                        break;
                    }
                } else if (i3 == 2) {
                    ((fje) view3).setText(fj6.M0(ob2Var.u0 ? 2131752370 : 2131743058, null));
                    break;
                }
                break;
            case 4:
                d33 d33Var = (d33) obj;
                int i4 = ci9Var.f;
                View view4 = ci9Var.a;
                if (i4 != 3) {
                    if (i4 != 2) {
                        if (i4 == 1) {
                            ((fje) view4).setText(nm.J2(nm.S2(fj6.M0(2131742840, null), yle.F6, 0, new wa2(this, (byte) 23), null), true, nm.M(1.0f), nm.M(1.0f)));
                            break;
                        }
                    } else {
                        bm5 bm5Var2 = (bm5) view4;
                        bm5Var2.setTextSize(15.0f);
                        bm5Var2.setPadding(0, 0, 0, nm.M(2.0f));
                        bm5Var2.setText(fj6.M0(2131742853, null).replace(":", ""));
                        break;
                    }
                } else {
                    ukc ukcVar2 = (ukc) d33Var.S1.get(i - 3);
                    long G1 = dc7.G1(ukcVar2);
                    int i5 = d33Var.a;
                    if (G1 > 0) {
                        O0 = mk7.w1(i5).b2(Long.valueOf(G1));
                        str = fj6.M0(2131742759, null);
                    } else {
                        O0 = mk7.w1(i5).O0(Long.valueOf(-G1));
                        str = null;
                    }
                    sj5 sj5Var = (sj5) view4;
                    sj5Var.e(O0, null, str, i != b() + (-1));
                    sj5Var.c(ukcVar2 == d33Var.X1, false);
                    break;
                }
                break;
            case 5:
                break;
            case 6:
                cd4 cd4Var = (cd4) obj;
                ArrayList arrayList2 = cd4Var.d;
                if (((ad4) arrayList2.get(i)).a == 1) {
                    bd4 bd4Var = (bd4) ci9Var.a;
                    bd4Var.c.setColorFilter(new PorterDuffColorFilter(cd4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    bd4Var.c.setImageDrawable(cd4Var.getContext().getDrawable(((ad4) arrayList2.get(i)).b));
                    bd4Var.a.setText(((ad4) arrayList2.get(i)).c);
                    bd4Var.b.setText(((ad4) arrayList2.get(i)).d);
                    break;
                }
                break;
            case 7:
                ((mm4) ci9Var).v.setData((lm4) ((nm4) obj).i3.get(i));
                break;
            case 8:
                js4 js4Var = (js4) obj;
                ArrayList arrayList3 = js4Var.a2;
                e eVar = js4Var.q1;
                int i6 = ci9Var.f;
                View view5 = ci9Var.a;
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 1) {
                            if (i6 == 0) {
                                js4Var.h2 = (is4) view5;
                                js4Var.Y0(false);
                                break;
                            }
                        } else {
                            fje fjeVar = (fje) view5;
                            fjeVar.setForeground(yle.Y0(js4Var.getContext(), R.drawable.greydivider, yle.V6));
                            if (i != js4Var.r2 && i != js4Var.j2 && arrayList3 != null && !arrayList3.isEmpty()) {
                                fjeVar.setFixedSize(0);
                                if (!js4Var.V1) {
                                    fjeVar.setText(fj6.M0(2131750573, null));
                                    break;
                                } else {
                                    fjeVar.setText(fj6.M0(2131750572, null));
                                    break;
                                }
                            } else {
                                fjeVar.setFixedSize(12);
                                fjeVar.setText("");
                                break;
                            }
                        }
                    } else {
                        gs4 gs4Var = (gs4) view5;
                        if (i != js4Var.o2) {
                            js4Var.s2 = gs4Var;
                            js4Var.Z0();
                            break;
                        } else {
                            gs4Var.b(fj6.M0(2131750580, null), false);
                            gs4Var.a("", null);
                            break;
                        }
                    }
                } else {
                    sj5 sj5Var2 = (sj5) view5;
                    int i7 = js4Var.l2;
                    if (i < i7 || i > js4Var.m2) {
                        int i8 = js4Var.p2;
                        if (i >= i8 && i <= js4Var.q2 && (arrayList = js4Var.d2) != null) {
                            ukcVar = (ukc) arrayList.get(i - i8);
                        }
                        ukcVar = null;
                    } else {
                        if (arrayList3 != null) {
                            ukcVar = (ukc) arrayList3.get(i - i7);
                        }
                        ukcVar = null;
                    }
                    if (ukcVar != null) {
                        if (ukcVar instanceof llc) {
                            j = ukcVar.user_id;
                            k2d b2 = eVar.getMessagesController().b2(Long.valueOf(ukcVar.user_id));
                            str2 = faf.r(b2);
                            if (b2 == null || !b2.bot) {
                                str3 = fj6.M0(2131750662, null);
                                bxbVar = b2;
                            } else {
                                str3 = fj6.M0(2131750694, null);
                                bxbVar = b2;
                            }
                        } else {
                            if (ukcVar instanceof jlc) {
                                j = -ukcVar.chat_id;
                                bxbVar2 = eVar.getMessagesController().O0(Long.valueOf(ukcVar.chat_id));
                            } else if (ukcVar instanceof hlc) {
                                j = -ukcVar.channel_id;
                                bxbVar2 = eVar.getMessagesController().O0(Long.valueOf(ukcVar.channel_id));
                            }
                            str2 = null;
                            str3 = null;
                            bxbVar = bxbVar2;
                        }
                        if (bxbVar instanceof bxb) {
                            bxb bxbVar3 = bxbVar;
                            String str6 = bxbVar3.title;
                            if (bxbVar3.participants_count != 0) {
                                boolean V = qe2.V(bxbVar3);
                                int i9 = bxbVar3.participants_count;
                                M0 = V ? fj6.H(',', "Subscribers", i9) : fj6.H(',', "Members", i9);
                            } else {
                                M0 = qe2.V(bxbVar3) ? fj6.M0(2131752247, null) : fj6.M0(2131748244, null);
                            }
                            str3 = M0;
                            str2 = str6;
                        }
                        sj5Var2.setTag(Long.valueOf(j));
                        checkBoxBase = sj5Var2.getCheckBox().getCheckBoxBase();
                        f = js4Var.b2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
                        if (checkBoxBase.h != f) {
                            checkBoxBase.h = f;
                            checkBoxBase.b();
                        }
                        sj5Var2.c(js4Var.c2.contains(Long.valueOf(j)), false);
                        sj5Var2.d(bxbVar, str2, str3);
                        break;
                    }
                    bxbVar = null;
                    str2 = null;
                    str3 = null;
                    j = 0;
                    if (bxbVar instanceof bxb) {
                    }
                    sj5Var2.setTag(Long.valueOf(j));
                    checkBoxBase = sj5Var2.getCheckBox().getCheckBoxBase();
                    if (js4Var.b2.contains(Long.valueOf(j))) {
                    }
                    if (checkBoxBase.h != f) {
                    }
                    sj5Var2.c(js4Var.c2.contains(Long.valueOf(j)), false);
                    sj5Var2.d(bxbVar, str2, str3);
                }
                break;
            case 9:
                int i10 = ci9Var.f;
                View view6 = ci9Var.a;
                if (i10 != 2) {
                    if (i != 0) {
                        z15 z15Var = (z15) ((c25) obj).m1.get(i - 1);
                        a25 a25Var = (a25) view6;
                        cg0 cg0Var = a25Var.b;
                        TextView textView = a25Var.f;
                        TextView textView2 = a25Var.e;
                        v15 v15Var = a25Var.a;
                        c25 c25Var = a25Var.h;
                        byte b3 = c25Var.k1;
                        int i11 = c25.U1;
                        HashSet hashSet = c25Var.n1;
                        v15Var.setChecked(hashSet.contains(Long.valueOf(z15Var.a)) || (b3 == 0 && hashSet.isEmpty() && !c25Var.T1));
                        jsc jscVar = z15Var.f;
                        zc zcVar = a25Var.c;
                        if (jscVar != null) {
                            zcVar.setVisibility(0);
                            cg0Var.setVisibility(8);
                            zcVar.d = z15Var.f;
                            ((Paint) zcVar.c).setShader(null);
                            zcVar.invalidate();
                        } else {
                            zcVar.setVisibility(8);
                            cg0Var.setVisibility(0);
                            TLRPC.Document document = z15Var.e;
                            if (document != null) {
                                cg0Var.k(au5.b(document), "56_56_firstframe", au5.c(pg4.y(document.thumbs, nm.M(56.0f), false, null, false), document), "56_56", bt3.f(document, yle.U6, 0.3f, null), document);
                            } else {
                                cg0Var.c();
                            }
                        }
                        String str7 = z15Var.b;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str7 == null ? "" : str7);
                        if (z15Var.c >= 0 && b3 != 0 && b3 != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(z15Var.c));
                            spannableStringBuilder.setSpan(new s6f(nm.o()), length, spannableStringBuilder.length(), 33);
                        }
                        a25Var.d.setText(spannableStringBuilder);
                        if (b3 == 0 && z15Var.k) {
                            textView2.setVisibility(0);
                            textView2.setText(fj6.M0(2131749972, null).toUpperCase());
                            textView2.setTypeface(nm.o());
                            textView2.setTextColor(yle.u0(yle.Bi, c25Var.K0));
                            textView2.setBackground(yle.Z(nm.M(4.4f), yle.u0(yle.xi, c25Var.K0)));
                            textView2.setTranslationY(nm.M(1.0f));
                        } else if (b3 != 1 || TextUtils.isEmpty(z15Var.g)) {
                            textView2.setVisibility(8);
                        } else {
                            textView2.setTypeface(null);
                            textView2.setTranslationY(0.0f);
                            textView2.setVisibility(0);
                            textView2.setText(z15Var.g);
                            Integer num = z15Var.h;
                            int intValue = num != null ? num.intValue() : yle.u0(yle.C6, c25Var.K0);
                            textView2.setTextColor(intValue);
                            textView2.setBackground(yle.Z(nm.M(7.0f), yle.q1(z15Var.h != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (b3 != 0) {
                            textView.setVisibility(8);
                            break;
                        } else {
                            textView.setVisibility(0);
                            double d = z15Var.i;
                            if (d < 0.0d) {
                                textView.setText("—");
                                textView.setAlpha(0.5f);
                                break;
                            } else {
                                if (d >= 100.0d) {
                                    l = fj6.E(Math.round(d), ',');
                                } else {
                                    double round = Math.round(d * 10.0d) / 10.0d;
                                    l = round == Math.floor(round) ? Long.toString((long) round) : Double.toString(round);
                                }
                                textView.setText(l);
                                textView.setAlpha(1.0f);
                                break;
                            }
                        }
                    } else {
                        b25 b25Var = (b25) view6;
                        v15 v15Var2 = b25Var.a;
                        c25 c25Var2 = b25Var.c;
                        int i12 = c25.U1;
                        v15Var2.setChecked(c25Var2.z0());
                        break;
                    }
                } else {
                    view6.requestLayout();
                    break;
                }
                break;
            case 10:
                kb6 kb6Var = (kb6) obj;
                int i13 = kb6Var.b2;
                HashSet hashSet2 = kb6Var.s2;
                int i14 = ci9Var.f;
                View view7 = ci9Var.a;
                if (i14 == 1) {
                    bxb bxbVar4 = (bxb) kb6Var.c2.get(i - kb6Var.i2);
                    lb lbVar = (lb) view7;
                    bxb currentChannel = lbVar.getCurrentChannel();
                    lbVar.a(bxbVar4, false);
                    lbVar.r.a(hashSet2.contains(bxbVar4), currentChannel == bxbVar4);
                    break;
                } else if (i14 == 9) {
                    int i15 = i - kb6Var.n2;
                    ArrayList arrayList4 = kb6Var.o2;
                    if (arrayList4 != null && i15 >= 0 && i15 < arrayList4.size()) {
                        fb6 fb6Var = (fb6) view7;
                        eb6 eb6Var = (eb6) kb6Var.o2.get(i15);
                        fq0 fq0Var = fb6Var.c;
                        ImageView imageView = fb6Var.a;
                        bwa bwaVar = fb6Var.b;
                        if (!(eb6Var instanceof db6)) {
                            if (eb6Var != null) {
                                fb6Var.f = null;
                                fb6Var.e = eb6Var;
                                imageView.setVisibility(0);
                                imageView.setImageResource(fb6Var.e.a);
                                bwaVar.setVisibility(0);
                                eb6 eb6Var2 = fb6Var.e;
                                if (eb6Var2.d != null) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(fb6Var.e.d);
                                    sb.append("_");
                                    int i16 = fb6Var.e.e;
                                    fj6.D0();
                                    sb.append(fj6.f1(fj6.D0().A.a(i16)));
                                    String N0 = fj6.N0(sb.toString());
                                    if (N0.startsWith("LOC_ERR")) {
                                        N0 = fj6.N0(fb6Var.e.d + "_other");
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(N0);
                                    int indexOf = N0.indexOf("%d");
                                    SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                    if (indexOf >= 0) {
                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(N0);
                                        SpannableString spannableString = new SpannableString(mob.k(new StringBuilder(), fb6Var.e.e, ""));
                                        spannableString.setSpan(new s6f(nm.o()), 0, spannableString.length(), 33);
                                        spannableStringBuilder4.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                                        spannableStringBuilder3 = spannableStringBuilder4;
                                    }
                                    bwaVar.l(spannableStringBuilder3, false);
                                } else {
                                    String M02 = fj6.M0(eb6Var2.b, null);
                                    if (fb6Var.e.c != null) {
                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(M02);
                                        int indexOf2 = M02.indexOf("%s");
                                        SpannableStringBuilder spannableStringBuilder6 = spannableStringBuilder5;
                                        if (indexOf2 >= 0) {
                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(M02);
                                            SpannableString spannableString2 = new SpannableString(fb6Var.e.c);
                                            spannableString2.setSpan(new s6f(nm.o()), 0, spannableString2.length(), 33);
                                            spannableStringBuilder7.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                                            spannableStringBuilder6 = spannableStringBuilder7;
                                        }
                                        bwaVar.l(spannableStringBuilder6, false);
                                    } else {
                                        bwaVar.l(M02, false);
                                    }
                                }
                                fq0Var.setVisibility(8);
                                break;
                            }
                        } else {
                            fb6Var.f = (db6) eb6Var;
                            fb6Var.e = null;
                            imageView.setVisibility(8);
                            bwaVar.setVisibility(8);
                            fq0Var.setVisibility(0);
                            bwa bwaVar2 = fb6Var.d;
                            db6 db6Var = fb6Var.f;
                            bwaVar2.l(fj6.G(db6Var.g, db6Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
                            break;
                        }
                    }
                } else if (i14 == 3) {
                    bm5 bm5Var3 = (bm5) view7;
                    if (i13 != 11 && i13 != 34) {
                        if (i13 != 2) {
                            bm5Var3.setText(fj6.M0(2131748669, null));
                            break;
                        } else {
                            bm5Var3.setText(fj6.M0(2131742102, null));
                            break;
                        }
                    } else if (!kb6Var.S1) {
                        if (kb6Var.v2.size() != 1) {
                            bm5Var3.setText(fj6.M0(2131752329, null));
                            break;
                        } else {
                            bm5Var3.setText(fj6.M0(2131752330, null));
                            break;
                        }
                    } else {
                        bm5Var3.setText(fj6.M0(2131752333, null));
                        break;
                    }
                } else if (i14 == 4) {
                    sj5 sj5Var3 = (sj5) view7;
                    if (i13 != 5) {
                        if (i13 == 11 || i13 == 34) {
                            k2d k2dVar = (k2d) kb6Var.v2.get(i - kb6Var.i2);
                            ArrayList arrayList5 = kb6Var.w2;
                            boolean z2 = arrayList5 != null && arrayList5.contains(Long.valueOf(k2dVar.id));
                            noc nocVar = z2 ? new noc() : null;
                            sj5Var3.V = true;
                            sj5Var3.U = nocVar;
                            sj5Var3.g();
                            sj5Var3.e(k2dVar, jx2.m(0, k2dVar.first_name, k2dVar.last_name), z2 ? fj6.M0(2131748768, null) : fj6.d0(kb6Var.a, k2dVar, null, null), ((float) i) != ((float) kb6Var.j2) - 1.0f);
                            sj5Var3.c(hashSet2.contains(k2dVar), false);
                            break;
                        }
                    } else {
                        bxb bxbVar5 = (bxb) kb6Var.t2.get(i - kb6Var.i2);
                        sj5Var3.e(bxbVar5, bxbVar5.title, (String) kb6Var.u2.get(i - kb6Var.i2), ((float) i) != ((float) kb6Var.j2) - 1.0f);
                        sj5Var3.c(hashSet2.contains(bxbVar5), false);
                        break;
                    }
                }
                break;
            case 11:
                q87 q87Var = (q87) obj;
                ArrayList arrayList6 = q87Var.c;
                int i17 = ci9Var.f;
                View view8 = ci9Var.a;
                if (i17 != 0) {
                    if (i17 == 2) {
                        view8.requestLayout();
                        break;
                    }
                } else {
                    f87 f87Var = (f87) view8;
                    int i18 = i - (!q87Var.B ? 1 : 0);
                    LongSparseArray longSparseArray = q87Var.d;
                    myb mybVar = (myb) arrayList6.get(i18);
                    boolean z3 = i18 != arrayList6.size() - 1 || q87Var.x;
                    bwa bwaVar3 = f87Var.d;
                    f87Var.e = mybVar;
                    f87Var.f = z3;
                    f87Var.setWillNotDraw(!z3);
                    k2d k2dVar2 = (k2d) longSparseArray.get(mybVar.user_id);
                    sd0 sd0Var = f87Var.a;
                    sd0Var.p(k2dVar2);
                    f87Var.b.g(k2dVar2, sd0Var);
                    f87Var.c.l(faf.r(k2dVar2), false);
                    String s = fj6.s(mybVar.date, false);
                    if (!mybVar.via_chatlist) {
                        long j3 = mybVar.approved_by;
                        if (j3 != 0) {
                            k2d k2dVar3 = (k2d) longSparseArray.get(j3);
                            if (k2dVar3 == null) {
                                bwaVar3.l("", false);
                                break;
                            } else {
                                bwaVar3.l(fj6.a0("AddedBy", null, 2131754354, faf.k(k2dVar3, true), s), false);
                                break;
                            }
                        } else {
                            bwaVar3.l(fj6.a0("RequestedToJoinAt", null, 2131745689, s), false);
                            break;
                        }
                    } else {
                        bwaVar3.l(fj6.M0(2131748711, null), false);
                        break;
                    }
                }
                break;
            case 12:
                kd7 kd7Var = (kd7) obj;
                ((jd7) ci9Var.a).a((TLObject) kd7Var.c.get(i), ((Integer) kd7Var.b.get(i)).intValue(), false);
                break;
            case 13:
                vz7 vz7Var = (vz7) obj;
                ule uleVar = vz7Var.f;
                int i19 = ci9Var.f;
                View view9 = ci9Var.a;
                if (i19 == 0) {
                    uz7 uz7Var = (uz7) view9;
                    int i20 = vz7Var.H;
                    if (i >= i20 && i < vz7Var.I) {
                        tz7Var = (tz7) vz7Var.b.get(i - i20);
                    }
                    int i21 = vz7Var.n;
                    if (i >= i21 && i < vz7Var.r) {
                        tz7Var = (tz7) vz7Var.a.get(i - i21);
                    }
                    if (tz7Var != null) {
                        boolean z4 = uz7Var.e == tz7Var;
                        boolean z5 = tz7Var == vz7Var.K;
                        boolean z6 = vz7Var.M.get(tz7Var.c) != null;
                        uz7Var.e = tz7Var;
                        uz7Var.a.setText(tz7Var.f);
                        uz7Var.d = i != vz7Var.I - 1;
                        uz7Var.b.a(z5, z4);
                        uz7Var.c.a(z6, z4);
                        break;
                    }
                } else if (i19 == 1) {
                    bm5 bm5Var4 = (bm5) view9;
                    if (i != 0) {
                        if (i == vz7Var.y) {
                            bm5Var4.setText(fj6.M0(2131743704, null));
                            break;
                        }
                    } else {
                        bm5Var4.setText(fj6.M0(2131743626, null));
                        break;
                    }
                } else if (i19 == 2) {
                    b43 b43Var = (b43) view9;
                    Drawable drawable = b43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = b43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i22 = yle.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    ane.x(b43Var, drawable, i22, uleVar, mode);
                    ane.x(b43Var, drawable2, yle.e7, uleVar, mode);
                    wo2 wo2Var = new wo2(drawable, drawable2);
                    b43Var.a.l(fj6.M0(2131743218, null), false);
                    b43Var.b.setImageDrawable(wo2Var);
                    b43Var.c = false;
                    break;
                }
                break;
            case 14:
                View view10 = ci9Var.a;
                pv8 pv8Var = (pv8) obj;
                int i23 = pv8Var.d2;
                if (i >= i23 && i < pv8Var.e2) {
                    ((ev8) view10).a((zv8) pv8Var.R1.get(i - i23), i != pv8Var.e2 - 1);
                    break;
                } else if (i >= pv8Var.b2 && i < pv8Var.c2) {
                    pv8Var.X0(view10);
                    break;
                }
                break;
            case 15:
                kf9 kf9Var = (kf9) obj;
                int i24 = ci9Var.f;
                View view11 = ci9Var.a;
                if (i24 == 3) {
                    fjc fjcVar = (fjc) kf9Var.S1.get(i - 3);
                    bda bdaVar = (bda) view11;
                    bdaVar.setBoost(fjcVar);
                    bdaVar.c(kf9Var.R1.contains(fjcVar), false);
                    break;
                } else if (i24 == 2) {
                    bm5 bm5Var5 = (bm5) view11;
                    bm5Var5.setTextSize(15.0f);
                    bm5Var5.setPadding(0, 0, 0, nm.M(2.0f));
                    bm5Var5.setText(fj6.M0(2131753250, null));
                    break;
                } else if (i24 == 0) {
                    jf9 jf9Var = (jf9) view11;
                    kf9Var.V1 = jf9Var;
                    bxb bxbVar6 = kf9Var.T1;
                    od6 od6Var = jf9Var.e;
                    try {
                        SpannableStringBuilder X2 = nm.X2(fj6.G(mp0.b(), "BoostingReassignBoostTextPluralWithLink", bxbVar6 != null ? bxbVar6.title : "", "%3$s"));
                        SpannableStringBuilder S2 = nm.S2(fj6.M0(2131753275, "BoostingReassignBoostTextLink"), yle.Rc, 2, new qy0(kf9Var, (byte) 4), null);
                        int indexOf3 = TextUtils.indexOf(X2, "%3$s");
                        X2.replace(indexOf3, indexOf3 + 4, (CharSequence) S2);
                        od6Var.setText(X2, TextView.BufferType.EDITABLE);
                        od6Var.post(new yl7((Object) jf9Var, indexOf3, (byte) 17));
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                break;
            case 16:
                z5a z5aVar = (z5a) obj;
                ol4 ol4Var = z5aVar.N;
                int i25 = ci9Var.f;
                View view12 = ci9Var.a;
                if (i25 != 0) {
                    dc7 E = E(i);
                    if (E != null) {
                        boolean z7 = z5aVar.M.q() && i >= z5aVar.w && i < z5aVar.x;
                        if (i25 != 1) {
                            if (i25 == 2) {
                                yoa yoaVar = (yoa) view12;
                                int j1 = yoaVar.getMessage() == null ? 0 : yoaVar.getMessage().j1();
                                yoaVar.f(E, true);
                                int j12 = yoaVar.getMessage().j1();
                                ol4Var.a = dc7.E0(yoaVar.getMessage().k);
                                ol4Var.b = j12;
                                yoaVar.e(z5aVar.M.b(ol4Var), j1 == E.j1());
                                z = j1 == E.j1();
                                if (yoaVar.h0 != z7) {
                                    yoaVar.h0 = z7;
                                    if (!z) {
                                        yoaVar.i0 = z7 ? 1.0f : 0.0f;
                                    }
                                    yoaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            w5a w5aVar = (w5a) view12;
                            ane.h(yle.X5, null, w5aVar);
                            cpa cpaVar = w5aVar.a;
                            int j13 = cpaVar.getMessage() == null ? 0 : cpaVar.getMessage().j1();
                            cpaVar.c(E, true);
                            int j14 = cpaVar.getMessage().j1();
                            ol4Var.a = dc7.E0(cpaVar.getMessage().k);
                            ol4Var.b = j14;
                            cpaVar.b(z5aVar.M.b(ol4Var), j13 == E.j1());
                            z = j13 == E.j1();
                            if (cpaVar.S != z7) {
                                cpaVar.S = z7;
                                if (!z) {
                                    cpaVar.T = z7 ? 1.0f : 0.0f;
                                }
                                cpaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    kd5 kd5Var = (kd5) view12;
                    if (i != z5aVar.s) {
                        if (i == z5aVar.y) {
                            kd5Var.b(fj6.M0(2131745893, null), fj6.M0(2131745018, null), new xs8(this, (byte) 21));
                            break;
                        }
                    } else {
                        String M03 = fj6.M0(2131751267, null);
                        boolean equals = kd5Var.getText().equals(M03);
                        boolean z8 = z5aVar.L;
                        if (!equals) {
                            kd5Var.b(M03, z8 ? fj6.M0(2131746965, null) : fj6.M0(2131745581, null), new y5a(this));
                            break;
                        } else {
                            String M04 = z8 ? fj6.M0(2131746965, null) : fj6.M0(2131745581, null);
                            boolean z9 = z5aVar.L;
                            ck ckVar = kd5Var.b;
                            ckVar.c(M04, true, z9);
                            ckVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 17:
                H(ci9Var, i);
                break;
            case 18:
                int[] iArr = ((v4b) obj).R2;
                int length2 = (iArr.length - 1) - i;
                ez0 ez0Var = (ez0) ci9Var.a;
                int i26 = iArr[length2];
                if (ez0Var.a != i26) {
                    ez0Var.a = i26;
                    ez0Var.requestLayout();
                    break;
                }
                break;
            case 19:
                I(ci9Var, i);
                break;
            case 20:
                J(ci9Var, i);
                break;
            default:
                ((lxf) ci9Var.a).a = WallpapersListActivity.m0[i];
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:159:0x051e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [android.view.ViewGroup, android.widget.FrameLayout, w5a] */
    /* JADX WARN: Type inference failed for: r1v20, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    /* JADX WARN: Type inference failed for: r1v53, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v60, types: [android.view.View, lp4, mn2] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        FrameLayout frameLayout;
        ule uleVar;
        String a0;
        View view2;
        View view3;
        View view4;
        View gs4Var;
        View lbVar;
        int i2;
        int i3;
        FrameLayout frameLayout2;
        View view5;
        View view6;
        View view7;
        h82 h82Var;
        View view8;
        View view9;
        View view10;
        FrameLayout frameLayout3;
        View view11;
        byte b = this.c;
        byte b2 = 3;
        final byte b3 = 2;
        final byte b4 = 0;
        final byte b5 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                bd bdVar = (bd) obj;
                int q1 = yle.q1(0.5f, yle.u0(yle.y8, bdVar.d));
                int i4 = 55;
                if (i == 0) {
                    view = new ad(bdVar, context);
                } else if (i == 1) {
                    view = new zc(bdVar, context);
                } else if (i == 3) {
                    TextView k = y69.k(context, 1, 13.0f);
                    k.setTypeface(nm.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    k.setGravity((fj6.a0 ? (byte) 5 : (byte) 3) | 80);
                    k.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(3.0f));
                    i4 = 26;
                    view = k;
                } else {
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    textView.setTextColor(q1);
                    textView.setGravity((fj6.a0 ? (byte) 5 : (byte) 3) | 16);
                    textView.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                    textView.setText(fj6.M0(2131754270, null));
                    i4 = 48;
                    view = textView;
                }
                view.setLayoutParams(new oh9(-1, i == 0 ? -2 : nm.M(i4)));
                return new mg9(view);
            case 1:
                return new mg9(((fz0) obj).R1);
            case 2:
                ng1 ng1Var = (ng1) obj;
                if (i == 0) {
                    return new mg9(new bm5(ng1Var.getParentActivity()));
                }
                if (i == 1) {
                    mg1 mg1Var = new mg1(ng1Var, ng1Var.getParentActivity());
                    mg1Var.setTag(-33024);
                    return new mg9(mg1Var);
                }
                if (i == 2) {
                    return new mg9(new fje(ng1Var.getParentActivity()));
                }
                if (i == 3) {
                    return new mg9(new hg1(ng1Var, ng1Var.getParentActivity()));
                }
                if (i != 4) {
                    return null;
                }
                return new mg9(new gg1(this, ng1Var.getParentActivity(), ng1Var.getResourceProvider()));
            case 3:
                nb2 nb2Var = (nb2) obj;
                ule uleVar2 = nb2Var.r2;
                if (i == 0) {
                    return new mg9(new bm5(nb2Var.getContext(), uleVar2));
                }
                if (i == 1) {
                    return new mg9(new gg1(this, nb2Var.getContext(), uleVar2));
                }
                if (i != 2) {
                    return null;
                }
                return new mg9(new fje(12, uleVar2, nb2Var.getContext()));
            case 4:
                d33 d33Var = (d33) obj;
                Context context2 = viewGroup.getContext();
                if (i == 1) {
                    fje fjeVar = new fje(context2);
                    ane.h(yle.U6, d33Var.K0, fjeVar);
                    fjeVar.setTopPadding(17);
                    fjeVar.setBottomPadding(17);
                    frameLayout = fjeVar;
                } else if (i == 2) {
                    frameLayout = new bm5(context2, 22);
                } else if (i != 3) {
                    boolean z = d33Var.V1;
                    ?? t1Var = new t1((byte) 7, context2, false ? 1 : 0);
                    t1Var.setOrientation(1);
                    lc9 lc9Var = new lc9(context2);
                    lc9Var.setAutoRepeat(true);
                    lc9Var.f(R.raw.utyan_schedule, ex7.w1, ex7.w1, null);
                    lc9Var.d();
                    t1Var.addView(lc9Var, euh.t(ex7.w1, ex7.w1, 49, 0, 24, 0, 0));
                    TextView textView2 = new TextView(context2);
                    textView2.setTypeface(nm.o());
                    if (z) {
                        uleVar = null;
                        a0 = fj6.a0(null, null, 2131744323, new Object[0]);
                    } else {
                        uleVar = null;
                        a0 = fj6.a0(null, null, 2131744320, new Object[0]);
                    }
                    textView2.setText(a0);
                    textView2.setTextSize(1, 20.0f);
                    ane.X(textView2, yle.A6, uleVar);
                    t1Var.addView(textView2, euh.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setGravity(1);
                    ane.X(textView3, yle.d5, null);
                    textView3.setText(z ? fj6.a0(null, null, 2131742868, new Object[0]) : fj6.a0(null, null, 2131742743, new Object[0]));
                    textView3.setLineSpacing(textView3.getLineSpacingExtra(), textView3.getLineSpacingMultiplier() * 1.1f);
                    t1Var.addView(textView3, euh.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = t1Var;
                } else {
                    frameLayout = new sj5(context2, 1, 0, false);
                }
                frameLayout.setLayoutParams(new oh9(-1, -2));
                return new mg9(frameLayout);
            case 5:
                oi3 oi3Var = (oi3) obj;
                if (i == 0) {
                    view2 = oi3Var.X1;
                } else if (i == 2) {
                    View view12 = oi3Var.Y1;
                    oh9 oh9Var = new oh9(-1, -2);
                    int i5 = oi3Var.v0;
                    ((ViewGroup.MarginLayoutParams) oh9Var).leftMargin = i5;
                    ((ViewGroup.MarginLayoutParams) oh9Var).rightMargin = i5;
                    view12.setLayoutParams(oh9Var);
                    view2 = view12;
                } else {
                    fje fjeVar2 = new fje(viewGroup.getContext());
                    fjeVar2.setFixedSize(12);
                    int i6 = yle.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(yle.v0(null, i6, false));
                    ane.x(fjeVar2, colorDrawable, i6, null, PorterDuff.Mode.SRC_IN);
                    wo2 wo2Var = new wo2(colorDrawable, yle.Y0(viewGroup.getContext(), R.drawable.greydivider_bottom, yle.V6));
                    wo2Var.x = true;
                    fjeVar2.setBackgroundDrawable(wo2Var);
                    view2 = fjeVar2;
                }
                return new mg9(view2);
            case 6:
                cd4 cd4Var = (cd4) obj;
                ule uleVar3 = cd4Var.a;
                if (i == 0) {
                    view3 = new u51(cd4Var, cd4Var.getContext());
                } else if (i == 2) {
                    view3 = new to4(cd4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context3 = cd4Var.getContext();
                    bd4 bd4Var = new bd4(context3);
                    ImageView imageView = new ImageView(context3);
                    bd4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    bd4Var.addView(imageView, euh.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView4 = new TextView(context3);
                    bd4Var.a = textView4;
                    textView4.setTypeface(nm.o());
                    ane.X(textView4, yle.A6, uleVar3);
                    textView4.setTextSize(1, 14.0f);
                    bd4Var.addView(textView4, euh.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView5 = new TextView(context3);
                    bd4Var.b = textView5;
                    ane.X(textView5, yle.s6, uleVar3);
                    textView5.setTextSize(1, 14.0f);
                    bd4Var.addView(textView5, euh.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view3 = bd4Var;
                }
                return zt6.i(view3, view3, -1, -2);
            case 7:
                km4 km4Var = new km4(viewGroup.getContext(), ((nm4) obj).r2);
                mm4 mm4Var = new mm4(km4Var);
                mm4Var.v = km4Var;
                km4Var.setLayoutParams(new oh9(-2, nm.M(30.0f)));
                return mm4Var;
            case 8:
                js4 js4Var = (js4) obj;
                if (i == 0) {
                    is4 is4Var = new is4(js4Var, js4Var.getContext(), (js4Var.T1 instanceof p9d) || js4Var.U1 != null, js4Var.Z1, js4Var.X1, js4Var.Y1);
                    js4Var.h2 = is4Var;
                    view4 = is4Var;
                } else {
                    if (i == 1) {
                        gs4Var = new fje(js4Var.getContext());
                        ane.h(yle.U6, null, gs4Var);
                    } else if (i == 2) {
                        gs4Var = new sj5(js4Var.getContext(), 1, 0, false);
                        ane.h(yle.X5, null, gs4Var);
                    } else if (i == 3) {
                        gs4Var = new gs4(js4Var.getContext());
                        ane.h(yle.X5, null, gs4Var);
                    } else {
                        view4 = null;
                    }
                    view4 = gs4Var;
                }
                return new mg9(view4);
            case 9:
                c25 c25Var = (c25) obj;
                if (i == 2) {
                    y15 y15Var = new y15(c25Var, viewGroup.getContext());
                    y15Var.setLayoutParams(new oh9(-1, -2));
                    return new mg9(y15Var);
                }
                View b25Var = i == 0 ? new b25(c25Var, viewGroup.getContext()) : new a25(c25Var, viewGroup.getContext());
                b25Var.setLayoutParams(new oh9(-1, nm.M(44.0f)));
                return new mg9(b25Var);
            case 10:
                kb6 kb6Var = (kb6) obj;
                Context context4 = viewGroup.getContext();
                switch (i) {
                    case 1:
                        lbVar = new lb(context4, new g6(this, (byte) 8), true, 9);
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 2:
                        int i7 = yle.U6;
                        View tmaVar = new tma(context4, yle.u0(i7, kb6Var.K0), 0);
                        ane.h(i7, kb6Var.K0, tmaVar);
                        lbVar = tmaVar;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 3:
                        View bm5Var = new bm5(context4);
                        bm5Var.setPadding(0, 0, 0, nm.M(8.0f));
                        lbVar = bm5Var;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 4:
                        View sj5Var = new sj5(1, 0, kb6Var.K0, context4, false, false);
                        int i8 = kb6Var.v0;
                        sj5Var.setPadding(i8, 0, i8, 0);
                        lbVar = sj5Var;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 5:
                        lp4 lp4Var = new lp4(context4, null);
                        lp4Var.setViewType(kb6Var.b2 == 2 ? (byte) 22 : (byte) 21);
                        lp4Var.setIsSingleCell(true);
                        lp4Var.setIgnoreHeightCheck(true);
                        lp4Var.setItemsCount(10);
                        lbVar = lp4Var;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 6:
                        lbVar = new h82(kb6Var.getContext(), (byte) 12);
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 7:
                        FrameLayout frameLayout4 = new FrameLayout(kb6Var.getContext());
                        frameLayout4.setPadding(nm.M(6.0f) + kb6Var.v0, 0, nm.M(6.0f) + kb6Var.v0, 0);
                        TextView textView6 = new TextView(context4);
                        if (kb6Var.K2 == null && qe2.N(kb6Var.a1())) {
                            kb6Var.K2 = new yy5(this, (byte) 10);
                        }
                        textView6.setPadding(nm.M(18.0f), nm.M(13.0f), nm.M(kb6Var.K2 == null ? 18.0f : 50.0f), nm.M(13.0f));
                        textView6.setTextSize(1, 16.0f);
                        textView6.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                        textView6.setSingleLine(true);
                        frameLayout4.addView(textView6, euh.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                        int M = nm.M(8.0f);
                        int i9 = yle.Y6;
                        int u0 = yle.u0(i9, kb6Var.K0);
                        int i10 = yle.c6;
                        int p = so2.p(yle.u0(i10, kb6Var.K0), 76);
                        qw9 h0 = yle.h0(M, M, M, M, u0, p, p);
                        wme M2 = ane.M(i9);
                        wme g = ane.g(i10, 76);
                        ule uleVar4 = kb6Var.K0;
                        textView6.setBackground(h0);
                        ane.j(textView6, h0, M2, g, uleVar4);
                        ane.X(textView6, yle.A6, kb6Var.K0);
                        textView6.setOnClickListener(new View.OnClickListener(this) { // from class: cb6
                            public final /* synthetic */ vc b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view13) {
                                byte b6 = b3;
                                vc vcVar = this.b;
                                switch (b6) {
                                    case 0:
                                        kb6 kb6Var2 = (kb6) vcVar.d;
                                        bp0.z0(kb6Var2.q1, kb6Var2.K0, kb6Var2.U1, null);
                                        break;
                                    case 1:
                                        kb6 kb6Var3 = (kb6) vcVar.d;
                                        nm.g(kb6Var3.X0());
                                        kb6Var3.dismiss();
                                        break;
                                    case 2:
                                        nm.g(((kb6) vcVar.d).X0());
                                        break;
                                    default:
                                        kb6 kb6Var4 = (kb6) vcVar.d;
                                        kb6Var4.K2.run();
                                        kb6Var4.dismiss();
                                        break;
                                }
                            }
                        });
                        if (kb6Var.K2 != null) {
                            ImageView imageView2 = new ImageView(kb6Var.getContext());
                            imageView2.setImageResource(R.drawable.msg_stats);
                            ane.s(imageView2, yle.d5, kb6Var.K0, PorterDuff.Mode.SRC_ATOP);
                            imageView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                            int M3 = nm.M(20.0f);
                            int p2 = so2.p(yle.u0(i10, kb6Var.K0), 76);
                            qw9 h02 = yle.h0(M3, M3, M3, M3, 0, p2, p2);
                            wme g2 = ane.g(i10, 76);
                            ule uleVar5 = kb6Var.K0;
                            imageView2.setBackground(h02);
                            ane.j(imageView2, h02, null, g2, uleVar5);
                            frameLayout4.addView(imageView2, euh.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                            final byte b6 = 3;
                            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: cb6
                                public final /* synthetic */ vc b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view13) {
                                    byte b62 = b6;
                                    vc vcVar = this.b;
                                    switch (b62) {
                                        case 0:
                                            kb6 kb6Var2 = (kb6) vcVar.d;
                                            bp0.z0(kb6Var2.q1, kb6Var2.K0, kb6Var2.U1, null);
                                            break;
                                        case 1:
                                            kb6 kb6Var3 = (kb6) vcVar.d;
                                            nm.g(kb6Var3.X0());
                                            kb6Var3.dismiss();
                                            break;
                                        case 2:
                                            nm.g(((kb6) vcVar.d).X0());
                                            break;
                                        default:
                                            kb6 kb6Var4 = (kb6) vcVar.d;
                                            kb6Var4.K2.run();
                                            kb6Var4.dismiss();
                                            break;
                                    }
                                }
                            });
                        }
                        textView6.setText(kb6Var.X0());
                        textView6.setGravity(17);
                        frameLayout2 = frameLayout4;
                        lbVar = frameLayout2;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 8:
                        ?? linearLayout = new LinearLayout(context4);
                        linearLayout.setPadding(nm.M(6.0f) + kb6Var.v0, 0, nm.M(6.0f) + kb6Var.v0, 0);
                        linearLayout.setOrientation(1);
                        lp6 lp6Var = new lp6(context4);
                        od6 od6Var = new od6(context4, null);
                        SpannableStringBuilder X2 = nm.X2(fj6.M0(kb6Var.e1() ? 2131753144 : 2131753145, null));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131753143, null));
                        spannableStringBuilder.setSpan(new s41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = kb6Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                        int i11 = yle.Rc;
                        mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.SRC_IN));
                        to2 to2Var = new to2(0, mutate);
                        to2Var.a(i11);
                        to2Var.c(nm.M(18.0f));
                        to2Var.I = nm.M(11.0f);
                        to2Var.r = -nm.M(5.0f);
                        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
                        od6Var.setText(TextUtils.concat(X2, " ", nm.L2(spannableStringBuilder, spannableString, ">")));
                        od6Var.setTextSize(1, 14.0f);
                        od6Var.setLineSpacing(nm.M(3.0f), 1.0f);
                        ule uleVar6 = kb6Var.K0;
                        if (uleVar6 instanceof y73) {
                            ane.X(od6Var, yle.s6, uleVar6);
                        } else {
                            ane.X(od6Var, yle.A6, uleVar6);
                        }
                        final byte b7 = 1;
                        od6Var.setGravity(1);
                        final boolean z2 = false ? 1 : 0;
                        od6Var.setOnClickListener(new View.OnClickListener(this) { // from class: cb6
                            public final /* synthetic */ vc b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view13) {
                                byte b62 = z2;
                                vc vcVar = this.b;
                                switch (b62) {
                                    case 0:
                                        kb6 kb6Var2 = (kb6) vcVar.d;
                                        bp0.z0(kb6Var2.q1, kb6Var2.K0, kb6Var2.U1, null);
                                        break;
                                    case 1:
                                        kb6 kb6Var3 = (kb6) vcVar.d;
                                        nm.g(kb6Var3.X0());
                                        kb6Var3.dismiss();
                                        break;
                                    case 2:
                                        nm.g(((kb6) vcVar.d).X0());
                                        break;
                                    default:
                                        kb6 kb6Var4 = (kb6) vcVar.d;
                                        kb6Var4.K2.run();
                                        kb6Var4.dismiss();
                                        break;
                                }
                            }
                        });
                        lp6Var.setOnClickListener(new t35(od6Var, (byte) 23));
                        if (kb6Var.f1()) {
                            w61 w61Var = new w61(kb6Var.K0, context4, true);
                            w61Var.i(fj6.M0(2131751690, null), false, true);
                            w61Var.setOnClickListener(new View.OnClickListener(this) { // from class: cb6
                                public final /* synthetic */ vc b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view13) {
                                    byte b62 = b7;
                                    vc vcVar = this.b;
                                    switch (b62) {
                                        case 0:
                                            kb6 kb6Var2 = (kb6) vcVar.d;
                                            bp0.z0(kb6Var2.q1, kb6Var2.K0, kb6Var2.U1, null);
                                            break;
                                        case 1:
                                            kb6 kb6Var3 = (kb6) vcVar.d;
                                            nm.g(kb6Var3.X0());
                                            kb6Var3.dismiss();
                                            break;
                                        case 2:
                                            nm.g(((kb6) vcVar.d).X0());
                                            break;
                                        default:
                                            kb6 kb6Var4 = (kb6) vcVar.d;
                                            kb6Var4.K2.run();
                                            kb6Var4.dismiss();
                                            break;
                                    }
                                }
                            });
                            LinearLayout linearLayout2 = new LinearLayout(context4);
                            linearLayout2.addView(kb6Var.A2, euh.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                            linearLayout2.addView(w61Var, euh.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                            linearLayout.addView(linearLayout2, euh.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                        } else {
                            linearLayout.addView(kb6Var.z2, euh.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                        }
                        linearLayout.addView(lp6Var, euh.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                        linearLayout.addView(od6Var, euh.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                        frameLayout2 = linearLayout;
                        lbVar = frameLayout2;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 9:
                        view6 = new fb6(kb6Var, context4, kb6Var.K0);
                        i3 = -1;
                        i2 = -2;
                        view5 = view6;
                        break;
                    default:
                        ib6 ib6Var = new ib6(kb6Var, context4);
                        kb6Var.X1 = ib6Var;
                        view6 = ib6Var;
                        i3 = -1;
                        i2 = -2;
                        view5 = view6;
                        break;
                }
                return zt6.i(view5, view5, i3, i2);
            case 11:
                q87 q87Var = (q87) obj;
                boolean z3 = q87Var.a;
                if (i != 1) {
                    if (i == 2) {
                        h82 h82Var2 = new h82(viewGroup.getContext(), (byte) 13);
                        h82Var2.setTag(-33024);
                        h82Var = h82Var2;
                    } else if (i == 3) {
                        view7 = new View(viewGroup.getContext());
                    } else if (i != 4) {
                        view7 = new f87(viewGroup.getContext(), q87Var, z3);
                    } else {
                        e eVar = q87Var.g;
                        ?? mn2Var = new mn2(eVar.getParentActivity(), eVar.getResourceProvider(), b3);
                        if (q87Var.B) {
                            ane.h(yle.X5, eVar.getResourceProvider(), mn2Var);
                        }
                        mn2Var.e(yle.X5, yle.U6, -1);
                        mn2Var.setViewType(15);
                        mn2Var.setMemberRequestButton(z3);
                        mn2Var.setIsSingleCell(true);
                        mn2Var.setItemsCount(1);
                        mn2Var.setTag(-33024);
                        h82Var = mn2Var;
                    }
                    view7 = h82Var;
                } else {
                    view7 = new View(viewGroup.getContext());
                }
                return new mg9(view7);
            case 12:
                jd7 jd7Var = new jd7(viewGroup.getContext());
                jd7Var.setLayoutParams(new oh9(-1, nm.M(50.0f)));
                return new mg9(jd7Var);
            case 13:
                ule uleVar7 = ((vz7) obj).f;
                Context context5 = viewGroup.getContext();
                if (i == 0) {
                    uz7 uz7Var = new uz7(context5);
                    RadioButton radioButton = new RadioButton(context5);
                    uz7Var.b = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    ane.O(radioButton, yle.a7, yle.b7, uleVar7);
                    boolean z4 = fj6.a0;
                    uz7Var.addView(radioButton, euh.d(22, 22.0f, (z4 ? 5 : 3) | 16, z4 ? 0 : 20, 0.0f, z4 ? 20 : 0, 0.0f));
                    ki2 ki2Var = new ki2(24, uleVar7, context5);
                    uz7Var.c = ki2Var;
                    int i12 = yle.X5;
                    ki2Var.b(-1, i12, yle.e7);
                    ki2Var.setDrawUnchecked(false);
                    ki2Var.setDrawBackgroundAsArc(3);
                    boolean z5 = fj6.a0;
                    uz7Var.addView(ki2Var, euh.d(26, 26.0f, (z5 ? 5 : 3) | 16, z5 ? 0 : 18, 0.0f, z5 ? 18 : 0, 0.0f));
                    ki2Var.a(true, false);
                    TextView textView7 = new TextView(context5);
                    uz7Var.a = textView7;
                    ane.X(textView7, yle.A6, uleVar7);
                    nu8.x(textView7, 1, 16.0f, 1, 1);
                    textView7.setSingleLine(true);
                    textView7.setEllipsize(TextUtils.TruncateAt.END);
                    textView7.setGravity((fj6.a0 ? 5 : 3) | 16);
                    boolean z6 = fj6.a0;
                    uz7Var.addView(textView7, euh.d(-2, -2.0f, (z6 ? (byte) 5 : (byte) 3) | 16, z6 ? 23 : 61, 0.0f, z6 ? 61 : 23, 0.0f));
                    ane.h(i12, uleVar7, uz7Var);
                    view8 = uz7Var;
                } else if (i == 2) {
                    b43 b43Var = new b43(70, uleVar7, context5);
                    b43Var.d = (byte) 61;
                    ane.h(yle.X5, uleVar7, b43Var);
                    view8 = b43Var;
                } else if (i != 3) {
                    bm5 bm5Var2 = new bm5(context5, uleVar7);
                    ane.h(yle.X5, uleVar7, bm5Var2);
                    view8 = bm5Var2;
                } else {
                    view8 = new tma(context5, (y69) null);
                }
                return zt6.i(view8, view8, -1, -2);
            case 14:
                Context context6 = viewGroup.getContext();
                pv8 pv8Var = (pv8) obj;
                View Y0 = pv8Var.Y0(context6, i);
                if (Y0 != null) {
                    return zt6.i(Y0, Y0, -1, -2);
                }
                if (i == 0) {
                    mme mmeVar = new mme((byte) 11, context6, this);
                    pv8Var.m2 = mmeVar;
                    mmeVar.setOrientation(1);
                    View view13 = pv8Var.v2;
                    if (view13 == null) {
                        pv8Var.l2 = new zc4(context6, b5, false ? 1 : 0, b2);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i13 = yle.vk;
                        canvas.drawColor(so2.f(0.5f, yle.u0(i13, pv8Var.K0), yle.u0(yle.b5, pv8Var.K0)));
                        pv8Var.l2.setBackgroundBitmap(createBitmap);
                        by4 by4Var = pv8Var.l2.b;
                        by4Var.z = i13;
                        by4Var.A = yle.uk;
                        by4Var.b();
                        mmeVar.addView(pv8Var.l2, euh.r(ex7.p2, ex7.p2, 1));
                    } else {
                        if (view13.getParent() != null) {
                            ((ViewGroup) pv8Var.v2.getParent()).removeView(pv8Var.v2);
                        }
                        pv8Var.V0(mmeVar);
                    }
                    if (pv8Var.H2 == null) {
                        FrameLayout frameLayout5 = new FrameLayout(context6);
                        pv8Var.H2 = frameLayout5;
                        frameLayout5.setClipChildren(false);
                        Integer num = pv8Var.o2;
                        new PorterDuffColorFilter(num == null ? yle.u0(yle.p6, pv8Var.K0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        pv8Var.I2 = new od6[2];
                        int i14 = 0;
                        while (i14 < 2) {
                            pv8Var.I2[i14] = new ik(context6, pv8Var.K0, (byte) 7);
                            pv8Var.I2[i14].setVisibility(i14 == 0 ? 0 : 8);
                            pv8Var.I2[i14].setTextSize(1, 16.0f);
                            pv8Var.I2[i14].setTypeface(nm.o());
                            pv8Var.I2[i14].setGravity(1);
                            ane.X(pv8Var.I2[i14], yle.A6, pv8Var.K0);
                            ane.G(pv8Var.I2[i14], yle.D6, pv8Var.K0);
                            pv8Var.H2.addView(pv8Var.I2[i14], euh.c(-2.0f, -1));
                            i14++;
                        }
                    }
                    if (pv8Var.H2.getParent() != null) {
                        ((ViewGroup) pv8Var.H2.getParent()).removeView(pv8Var.H2);
                    }
                    mmeVar.addView(pv8Var.H2, euh.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (pv8Var.J2 == null) {
                        od6 od6Var2 = new od6(pv8Var.getContext(), pv8Var.K0);
                        pv8Var.J2 = od6Var2;
                        od6Var2.setTextSize(1, 14.0f);
                        pv8Var.J2.setGravity(1);
                        ane.X(pv8Var.J2, yle.A6, pv8Var.K0);
                        ane.G(pv8Var.J2, yle.D6, pv8Var.K0);
                    }
                    if (pv8Var.J2.getParent() != null) {
                        ((ViewGroup) pv8Var.J2.getParent()).removeView(pv8Var.J2);
                    }
                    mmeVar.addView(pv8Var.J2, euh.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    pv8Var.a1(false);
                    pv8Var.k2 = new wb(context6, r14);
                    tx5 tx5Var = new tx5((byte) 17, context6, this);
                    tx5Var.setClipChildren(false);
                    tx5Var.addView(pv8Var.k2);
                    tx5Var.addView(mmeVar);
                    zc4 zc4Var = pv8Var.l2;
                    view9 = tx5Var;
                    if (zc4Var != null) {
                        zc4Var.setStarParticlesView(pv8Var.k2);
                        view9 = tx5Var;
                    }
                } else if (i == 2) {
                    int i15 = yle.U6;
                    tma tmaVar2 = new tma(context6, yle.u0(i15, pv8Var.K0), 0);
                    ane.h(i15, pv8Var.K0, tmaVar2);
                    view9 = tmaVar2;
                } else if (i == 3) {
                    view9 = new h82(context6, r6);
                } else if (i == 4) {
                    view9 = new t1(context6, (byte) 0);
                } else if (i != 5) {
                    view9 = new ov8(this, context6, pv8Var.K0);
                } else {
                    eje ejeVar = new eje(context6, pv8Var.K0);
                    ejeVar.setBackground(true);
                    String M0 = fj6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                    int i16 = yle.Rc;
                    ejeVar.setText(nm.L2(nm.S2(M0, i16, 0, new Runnable(this) { // from class: nv8
                        public final /* synthetic */ vc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b8 = b4;
                            vc vcVar = this.b;
                            switch (b8) {
                                case 0:
                                    f21.u(((pv8) vcVar.d).n2.getParentActivity(), fj6.M0(2131743611, null));
                                    break;
                                default:
                                    f21.u(((pv8) vcVar.d).n2.getParentActivity(), fj6.M0(2131746314, null));
                                    break;
                            }
                        }
                    }, null), nm.S2(fj6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i16, 0, new Runnable(this) { // from class: nv8
                        public final /* synthetic */ vc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b8 = b5;
                            vc vcVar = this.b;
                            switch (b8) {
                                case 0:
                                    f21.u(((pv8) vcVar.d).n2.getParentActivity(), fj6.M0(2131743611, null));
                                    break;
                                default:
                                    f21.u(((pv8) vcVar.d).n2.getParentActivity(), fj6.M0(2131746314, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view9 = ejeVar;
                }
                view9.setLayoutParams(new oh9(-1, -2));
                pv8Var.U0(i, view9);
                return new mg9(view9);
            case 15:
                kf9 kf9Var = (kf9) obj;
                Context context7 = viewGroup.getContext();
                if (i == 0) {
                    jf9 jf9Var = new jf9(context7);
                    jf9Var.a(kf9Var.T1, kf9Var.R1);
                    view10 = jf9Var;
                } else if (i != 1) {
                    view10 = i != 2 ? i != 3 ? new View(context7) : new bda(context7, true, false, kf9Var.K0, true) : new bm5(context7, 22);
                } else {
                    int i17 = yle.U6;
                    View tmaVar3 = new tma(context7, yle.v0(null, i17, false), 0);
                    ane.h(i17, null, tmaVar3);
                    view10 = tmaVar3;
                }
                return zt6.i(view10, view10, -1, -2);
            case 16:
                if (i == 0) {
                    frameLayout3 = new kd5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context8 = viewGroup.getContext();
                    ?? w5aVar = new w5a(context8);
                    cpa cpaVar = new cpa(2, null, context8);
                    w5aVar.a = cpaVar;
                    cpaVar.r.setVisibility(8);
                    w5aVar.addView(cpaVar);
                    frameLayout3 = w5aVar;
                } else {
                    frameLayout3 = new x5a(0, null, viewGroup.getContext());
                }
                frameLayout3.setLayoutParams(new oh9(-1, -2));
                return new mg9(frameLayout3);
            case 17:
                m6a m6aVar = (m6a) obj;
                return new mg9(new l6a(m6aVar, m6aVar.getContext()));
            case 18:
                ez0 ez0Var = new ez0(((v4b) obj).getContext());
                ez0Var.a = 0;
                return new mg9(ez0Var);
            case 19:
                ejb ejbVar = (ejb) obj;
                if (i == 0 || i == 1) {
                    view11 = new View(ejbVar.getContext());
                    view11.setLayoutParams(new oh9(-1, i == 0 ? (nm.q.y + nm.m) - nm.M(306.0f) : nm.M(54.0f)));
                } else {
                    view11 = new wjb(ejbVar.getContext(), ejbVar.K0);
                }
                return new mg9(view11);
            case 20:
                pye pyeVar = new pye((rye) obj, viewGroup.getContext());
                pyeVar.setLayoutParams(new oh9(-2, -1));
                return new mg9(pyeVar);
            default:
                pxf pxfVar = (pxf) obj;
                return new mg9(new lxf(pxfVar.I, pxfVar.c));
        }
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        switch (this.c) {
            case 17:
                m6a m6aVar = (m6a) this.d;
                ArrayList arrayList = m6aVar.r;
                int b = ci9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((l6a) ci9Var.a).a(((j6a) arrayList.get(b)).a.h == m6aVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(ci9 ci9Var, int i) {
    }

    private final void G(ci9 ci9Var, int i) {
    }
}
