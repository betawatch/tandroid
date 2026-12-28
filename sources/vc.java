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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vc extends jf9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void H(kg9 kg9Var, int i) {
        p4a p4aVar;
        View view = kg9Var.a;
        r4a r4aVar = (r4a) this.d;
        ArrayList arrayList = r4aVar.r;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        o4a o4aVar = (o4a) arrayList.get(i);
        q4a q4aVar = (q4a) view;
        id9 id9Var = q4aVar.d;
        boolean z = id9Var == null || !id9Var.equals(o4aVar.a);
        if (z) {
            TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
            tL_reactionCount.reaction = o4aVar.a.g();
            tL_reactionCount.count = o4aVar.b;
            r4a r4aVar2 = q4aVar.s;
            p4a p4aVar2 = new p4a(q4aVar, r4aVar2.a, q4aVar, tL_reactionCount, r4aVar2.c);
            q4aVar.a = p4aVar2;
            p4aVar2.E.d(nm.M(29.0f), nm.M(100.0f));
            p4aVar = q4aVar.a;
            p4aVar.p = true;
            p4aVar.R = true;
        } else {
            p4aVar = q4aVar.a;
            p4aVar.v = o4aVar.b;
        }
        q4aVar.d = o4aVar.a;
        if (!z) {
            p4aVar.e = p4aVar.z;
        }
        p4aVar.z = nm.M(44.33f);
        q4aVar.a.t = !TextUtils.isEmpty(o4aVar.c);
        p4a p4aVar3 = q4aVar.a;
        boolean z2 = p4aVar3.t;
        uo uoVar = p4aVar3.F;
        if (z2) {
            uoVar.t(nz3.m(o4aVar.c, uoVar.a.getFontMetricsInt(), false, null, 0), !z, true);
        } else if (uoVar != null) {
            uoVar.t("", !z, true);
        }
        q4aVar.a.getClass();
        q4aVar.a.E.c(o4aVar.b, !z);
        p4a p4aVar4 = q4aVar.a;
        if (p4aVar4.E != null && (p4aVar4.v > 0 || p4aVar4.t)) {
            float f = p4aVar4.z;
            float M = nm.M(q4aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r2.l));
            p4a p4aVar5 = q4aVar.a;
            p4aVar4.z = (int) (M + p4aVar5.F.d + f);
            p4aVar4 = p4aVar5;
        }
        if (z) {
            p4aVar4.e = p4aVar4.z;
        }
        p4aVar4.A = nm.M(28.0f);
        p4a p4aVar6 = q4aVar.a;
        p4aVar6.o = q4aVar.e;
        if (q4aVar.r) {
            p4aVar6.a();
        }
        if (!z) {
            q4aVar.requestLayout();
        }
        ((q4a) view).a(o4aVar.a.h == r4aVar.h, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void I(kg9 kg9Var, int i) {
        boolean z;
        jhb jhbVar = (jhb) this.d;
        int i2 = jhbVar.k1;
        if (kg9Var.f == 2) {
            bib bibVar = (bib) kg9Var.a;
            bibVar.d(true, true);
            p5c p5cVar = (p5c) jhbVar.l1.get(i - 2);
            boolean z2 = p5cVar instanceof y5c;
            if (z2) {
                bibVar.setUser(b6f.h(i2).f());
            } else if (p5cVar instanceof z5c) {
                bibVar.setUser(gj7.w1(i2).b2(Long.valueOf(p5cVar.user_id)));
            } else if (p5cVar instanceof v5c) {
                bibVar.a(0, gj7.w1(i2).O0(Long.valueOf(p5cVar.chat_id)));
            } else if (p5cVar instanceof r5c) {
                bibVar.a(0, gj7.w1(i2).O0(Long.valueOf(p5cVar.channel_id)));
            }
            bibVar.f.setVisibility(8);
            bibVar.h.setVisibility(0);
            p5c p5cVar2 = jhbVar.m1;
            if (p5cVar2 != null || i != 2) {
                if ((p5cVar2 instanceof y5c ? b6f.h(jhbVar.k1).e() : fj3.m(p5cVar2)) != (z2 ? b6f.h(jhbVar.k1).e() : fj3.m(p5cVar))) {
                    z = false;
                    bibVar.c(z, false);
                    bibVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            bibVar.c(z, false);
            bibVar.setDivider(i != b() - 1);
        }
    }

    private final void J(kg9 kg9Var, int i) {
        lve lveVar = (lve) kg9Var.a;
        kve kveVar = (kve) ((nve) this.d).a0.get(i);
        nve nveVar = lveVar.s;
        cg0 cg0Var = lveVar.a;
        kve kveVar2 = lveVar.e;
        boolean z = kveVar2 != null && kveVar2.a == kveVar.a && Objects.equals(kveVar2.b, kveVar.b);
        if (nveVar.d0 >= 1.0f && nveVar.n0 == null) {
            lveVar.setScaleX(1.0f);
            lveVar.setScaleY(1.0f);
            lveVar.setAlpha(1.0f);
        }
        lveVar.e = kveVar;
        if (!z) {
            cg0Var.setAnimatedEmojiDrawable(null);
            lveVar.h = null;
            lveVar.n = 0;
            if (kveVar.a != 0) {
                lveVar.f = null;
                cg0Var.setVisibility(0);
                cn cnVar = new cn(3, nveVar.a, kveVar.a);
                lveVar.h = cnVar;
                cg0Var.setAnimatedEmojiDrawable(cnVar);
            } else {
                lveVar.f = ki6.M0(kveVar.b.booleanValue() ? 2131743440 : 2131743439, null);
                cg0Var.setVisibility(8);
            }
            lveVar.setContentDescription(lveVar.f);
        }
        lveVar.a(z);
        lveVar.requestLayout();
        lveVar.invalidate();
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (kg9Var.f == 0) {
                    break;
                }
                break;
            case 2:
                if (kg9Var.f == 4) {
                    break;
                }
                break;
            case 3:
                if (kg9Var.f == 1) {
                    break;
                }
                break;
            case 4:
                if (kg9Var.f == 3) {
                    break;
                }
                break;
            case 8:
                is4 is4Var = (is4) obj;
                if (kg9Var.f == 2 && kg9Var.b() >= is4Var.l2 && kg9Var.b() <= is4Var.m2) {
                    break;
                }
                break;
            case 9:
                int i = kg9Var.f;
                if (i != 1) {
                    if (i == 0) {
                        b25 b25Var = (b25) obj;
                        if (b25Var.k1 != 0 && b25Var.o1 != Integer.MAX_VALUE) {
                        }
                    }
                }
                break;
            case 10:
                gb6 gb6Var = (gb6) obj;
                int i2 = gb6Var.b2;
                if ((i2 != 11 && i2 != 34) || gb6Var.S1) {
                    int i3 = kg9Var.f;
                    if (i3 == 1 || i3 == 4) {
                        break;
                    }
                }
                break;
            case 11:
                if (kg9Var.f == 0) {
                    break;
                }
                break;
            case 13:
                int i4 = kg9Var.f;
                if (i4 == 0 || i4 == 2) {
                    break;
                }
            case 14:
                if (kg9Var.f == 1) {
                    break;
                }
                break;
            case 15:
                if (kg9Var.f == 3) {
                    break;
                }
                break;
            case 16:
                int i5 = kg9Var.f;
                if (i5 == 1 || i5 == 2) {
                    break;
                }
            case 19:
                if (kg9Var.f == 2) {
                    break;
                }
                break;
        }
        return true;
    }

    public final xa7 E(int i) {
        e4a e4aVar = (e4a) this.d;
        int i2 = e4aVar.w;
        if (i >= i2 && i < e4aVar.x) {
            return (xa7) e4aVar.e.get(i - i2);
        }
        int i3 = e4aVar.H;
        if (i < i3 || i >= e4aVar.I) {
            return null;
        }
        return (xa7) e4aVar.f.get(i - i3);
    }

    public final void K(int i, int i2) {
        int[] iArr = ((c3b) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    public final void L(List list) {
        k77 k77Var = (k77) this.d;
        ArrayList arrayList = k77Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((ewb) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((ewb) list.get(i2)).user_id == j) {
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
            p(!k77Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // of9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((bd) obj).V.size();
            case 1:
                return 1;
            case 2:
                mg1 mg1Var = (mg1) obj;
                kf9 kf9Var = mg1Var.b;
                ArrayList arrayList = mg1Var.w;
                if (kf9Var != null) {
                    ArrayList arrayList2 = kf9Var.O2;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    } else {
                        kf9Var.O2 = new ArrayList();
                    }
                    if (arrayList.size() > 0) {
                        mg1Var.b.O2.add(Long.valueOf(nm.y2(3, arrayList.size() + 3)));
                    }
                }
                return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
            case 3:
                return ((mb2) obj).l3.R.size() + 2;
            case 4:
                c33 c33Var = (c33) obj;
                return c33Var.T1 ? c33Var.S1.size() + 3 : !c33Var.U1 ? 1 : 2;
            case 5:
                return ((ni3) obj).a2.h() ? 1 : 3;
            case 6:
                return ((bd4) obj).d.size();
            case 7:
                return ((mm4) obj).i3.size();
            case 8:
                return ((is4) obj).i2;
            case 9:
                ArrayList arrayList3 = ((b25) obj).m1;
                return (arrayList3.isEmpty() ? 0 : arrayList3.size() + 1) + 1;
            case 10:
                return ((gb6) obj).e2;
            case 11:
                k77 k77Var = (k77) obj;
                int size = k77Var.c.size() + (!k77Var.B ? 1 : 0);
                if (!k77Var.c.isEmpty() && k77Var.x) {
                    r1 = 1;
                }
                return r1 + size;
            case 12:
                return ((ec7) obj).c.size();
            case 13:
                return ((py7) obj).h;
            case 14:
                return ((xt8) obj).Z1;
            case 15:
                return ((sd9) obj).S1.size() + 3;
            case 16:
                return ((e4a) obj).r;
            case 17:
                return ((r4a) obj).r.size();
            case 18:
                return ((c3b) obj).R2.length;
            case 19:
                return ((jhb) obj).l1.size() + 2;
            case 20:
                return ((nve) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override // of9
    public final long c(int i) {
        ny7 ny7Var;
        switch (this.c) {
            case 13:
                py7 py7Var = (py7) this.d;
                int i2 = py7Var.H;
                if (i < i2 || i >= py7Var.I) {
                    int i3 = py7Var.n;
                    ny7Var = (i < i3 || i >= py7Var.r) ? null : (ny7) py7Var.a.get(i - i3);
                } else {
                    ny7Var = (ny7) py7Var.b.get(i - i2);
                }
                if (ny7Var != null) {
                    return ny7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == py7Var.y) {
                    return 2L;
                }
                if (i == py7Var.s) {
                    return 3L;
                }
                if (i == py7Var.w) {
                    return 4L;
                }
                if (i == py7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // of9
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
                return i <= ((mb2) obj).l3.R.size() ? 1 : 2;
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
                return ((zc4) ((bd4) obj).d.get(i)).a;
            case 7:
            case 12:
            case 17:
            case 18:
            default:
                return super.d(i);
            case 8:
                is4 is4Var = (is4) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == is4Var.j2 || i == is4Var.n2 || i == is4Var.r2) {
                    return 1;
                }
                return (i == is4Var.k2 || i == is4Var.o2) ? 3 : 2;
            case 9:
                if (i != b() - 1) {
                    return i == 0 ? 0 : 1;
                }
                return 2;
            case 10:
                gb6 gb6Var = (gb6) obj;
                if (gb6Var.f2 == i) {
                    return 0;
                }
                if (gb6Var.g2 == i) {
                    return 2;
                }
                if (gb6Var.h2 == i) {
                    return 3;
                }
                if (gb6Var.k2 == i) {
                    return 5;
                }
                if (gb6Var.l2 == i) {
                    return 6;
                }
                if (gb6Var.T1 == i) {
                    return 7;
                }
                if (gb6Var.m2 == i) {
                    return 8;
                }
                ArrayList arrayList = gb6Var.o2;
                if (arrayList != null && i >= (i2 = gb6Var.n2) && i <= arrayList.size() + i2) {
                    return 9;
                }
                int i3 = gb6Var.b2;
                return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
            case 11:
                k77 k77Var = (k77) obj;
                if (i != 0 || k77Var.B) {
                    return (i == b() - 1 && !k77Var.c.isEmpty() && k77Var.x) ? 4 : 0;
                }
                return 2;
            case 13:
                py7 py7Var = (py7) obj;
                if (i < py7Var.H || i >= py7Var.I) {
                    if (i == 0 || i == py7Var.y) {
                        return 1;
                    }
                    if (i == py7Var.s) {
                        return 2;
                    }
                    if (i == py7Var.w || i == py7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 14:
                xt8 xt8Var = (xt8) obj;
                if (i != xt8Var.a2) {
                    if (i >= xt8Var.b2 && i < xt8Var.c2) {
                        return xt8Var.W0();
                    }
                    if (i >= xt8Var.d2 && i < xt8Var.e2) {
                        return 1;
                    }
                    if (i == xt8Var.f2) {
                        return 2;
                    }
                    if (i == xt8Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == xt8Var.h2) {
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
                e4a e4aVar = (e4a) obj;
                if (i == e4aVar.s || i == e4aVar.y) {
                    return 0;
                }
                xa7 E = E(i);
                return (E == null || !E.V3()) ? 1 : 2;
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        x4d x4dVar;
        TLObject O0;
        String str;
        ArrayList arrayList;
        cic cicVar;
        tub tubVar;
        String str2;
        String str3;
        long j;
        CheckBoxBase checkBoxBase;
        float f;
        String M0;
        tub tubVar2;
        String l;
        boolean z;
        byte b = this.c;
        String str4 = null;
        r11 = null;
        ny7 ny7Var = null;
        Object obj = this.d;
        switch (b) {
            case 0:
                bd bdVar = (bd) obj;
                yc ycVar = (yc) bdVar.V.get(i);
                View view = kg9Var.a;
                if ((view instanceof ad) && (x4dVar = ycVar.b) != null) {
                    ad adVar = (ad) view;
                    String str5 = bdVar.P;
                    if (str5 != null) {
                        str4 = str5;
                    } else {
                        e5d e5dVar = bdVar.y.d;
                        if (e5dVar != null) {
                            str4 = e5dVar.model;
                        }
                    }
                    adVar.a(x4dVar, TextUtils.equals(x4dVar.id, str4));
                    break;
                } else if (ycVar.a == 3 && (view instanceof TextView)) {
                    ((TextView) view).setText(ycVar.c);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                mg1 mg1Var = (mg1) obj;
                long j2 = mg1Var.y;
                int i2 = kg9Var.f;
                View view2 = kg9Var.a;
                if (i2 == 0) {
                    ((zl5) view2).setText(ki6.M0(i == 0 ? j2 != 0 ? 2131752928 : 2131745054 : 2131743091, null));
                    break;
                } else if (i2 == 2) {
                    ((jge) view2).setText(ki6.M0(j2 != 0 ? 2131752880 : 2131743090, null));
                    break;
                } else if (i2 == 3) {
                    mg1Var.n = true;
                    gg1 gg1Var = (gg1) view2;
                    mg1Var.H = gg1Var;
                    gg1Var.a.setText(mg1Var.r);
                    mg1Var.n = false;
                    break;
                } else if (i2 == 4) {
                    g1d g1dVar = (g1d) mg1Var.w.get(i - 4);
                    ig1 ig1Var = (ig1) view2;
                    if (g1dVar.editable) {
                        mg1Var.I = ig1Var;
                    } else if (mg1Var.I == ig1Var) {
                        mg1Var.I = null;
                    }
                    ig1Var.a(g1dVar, i < b() - 2, false, mg1Var.y);
                    break;
                }
                break;
            case 3:
                mb2 mb2Var = (mb2) obj;
                nb2 nb2Var = mb2Var.l3;
                int i3 = kg9Var.f;
                View view3 = kg9Var.a;
                if (i3 == 0) {
                    zl5 zl5Var = (zl5) view3;
                    cke.h(aje.X5, mb2Var.r2, zl5Var);
                    zl5Var.setText(ki6.M0(nb2Var.u0 ? 2131752371 : 2131743093, null));
                    break;
                } else if (i3 == 1) {
                    g1d g1dVar2 = (g1d) nb2Var.R.get(i - 1);
                    ig1 ig1Var2 = (ig1) view3;
                    if (ig1Var2.M) {
                        nb2Var.S = null;
                    }
                    ig1Var2.I = !nb2Var.u0;
                    ig1Var2.a(g1dVar2, i < nb2Var.R.size(), false, 0L);
                    if (g1dVar2 != null && g1dVar2.editable) {
                        nb2Var.S = ig1Var2;
                        break;
                    }
                } else if (i3 == 2) {
                    ((jge) view3).setText(ki6.M0(nb2Var.u0 ? 2131752370 : 2131743092, null));
                    break;
                }
                break;
            case 4:
                c33 c33Var = (c33) obj;
                int i4 = kg9Var.f;
                View view4 = kg9Var.a;
                if (i4 != 3) {
                    if (i4 != 2) {
                        if (i4 == 1) {
                            ((jge) view4).setText(nm.J2(nm.S2(ki6.M0(2131742875, null), aje.F6, 0, new va2(this, (byte) 23), null), true, nm.M(1.0f), nm.M(1.0f)));
                            break;
                        }
                    } else {
                        zl5 zl5Var2 = (zl5) view4;
                        zl5Var2.setTextSize(15.0f);
                        zl5Var2.setPadding(0, 0, 0, nm.M(2.0f));
                        zl5Var2.setText(ki6.M0(2131742888, null).replace(":", ""));
                        break;
                    }
                } else {
                    cic cicVar2 = (cic) c33Var.S1.get(i - 3);
                    long G1 = xa7.G1(cicVar2);
                    int i5 = c33Var.a;
                    if (G1 > 0) {
                        O0 = gj7.w1(i5).b2(Long.valueOf(G1));
                        str = ki6.M0(2131742794, null);
                    } else {
                        O0 = gj7.w1(i5).O0(Long.valueOf(-G1));
                        str = null;
                    }
                    qj5 qj5Var = (qj5) view4;
                    qj5Var.e(O0, null, str, i != b() + (-1));
                    qj5Var.c(cicVar2 == c33Var.X1, false);
                    break;
                }
                break;
            case 5:
                break;
            case 6:
                bd4 bd4Var = (bd4) obj;
                ArrayList arrayList2 = bd4Var.d;
                if (((zc4) arrayList2.get(i)).a == 1) {
                    ad4 ad4Var = (ad4) kg9Var.a;
                    ad4Var.c.setColorFilter(new PorterDuffColorFilter(bd4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    ad4Var.c.setImageDrawable(bd4Var.getContext().getDrawable(((zc4) arrayList2.get(i)).b));
                    ad4Var.a.setText(((zc4) arrayList2.get(i)).c);
                    ad4Var.b.setText(((zc4) arrayList2.get(i)).d);
                    break;
                }
                break;
            case 7:
                ((lm4) kg9Var).v.setData((km4) ((mm4) obj).i3.get(i));
                break;
            case 8:
                is4 is4Var = (is4) obj;
                ArrayList arrayList3 = is4Var.a2;
                e eVar = is4Var.q1;
                int i6 = kg9Var.f;
                View view5 = kg9Var.a;
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 1) {
                            if (i6 == 0) {
                                is4Var.h2 = (hs4) view5;
                                is4Var.Y0(false);
                                break;
                            }
                        } else {
                            jge jgeVar = (jge) view5;
                            jgeVar.setForeground(aje.Y0(is4Var.getContext(), R.drawable.greydivider, aje.V6));
                            if (i != is4Var.r2 && i != is4Var.j2 && arrayList3 != null && !arrayList3.isEmpty()) {
                                jgeVar.setFixedSize(0);
                                if (!is4Var.V1) {
                                    jgeVar.setText(ki6.M0(2131750573, null));
                                    break;
                                } else {
                                    jgeVar.setText(ki6.M0(2131750572, null));
                                    break;
                                }
                            } else {
                                jgeVar.setFixedSize(12);
                                jgeVar.setText("");
                                break;
                            }
                        }
                    } else {
                        fs4 fs4Var = (fs4) view5;
                        if (i != is4Var.o2) {
                            is4Var.s2 = fs4Var;
                            is4Var.Z0();
                            break;
                        } else {
                            fs4Var.b(ki6.M0(2131750580, null), false);
                            fs4Var.a("", null);
                            break;
                        }
                    }
                } else {
                    qj5 qj5Var2 = (qj5) view5;
                    int i7 = is4Var.l2;
                    if (i < i7 || i > is4Var.m2) {
                        int i8 = is4Var.p2;
                        if (i >= i8 && i <= is4Var.q2 && (arrayList = is4Var.d2) != null) {
                            cicVar = (cic) arrayList.get(i - i8);
                        }
                        cicVar = null;
                    } else {
                        if (arrayList3 != null) {
                            cicVar = (cic) arrayList3.get(i - i7);
                        }
                        cicVar = null;
                    }
                    if (cicVar != null) {
                        if (cicVar instanceof tic) {
                            j = cicVar.user_id;
                            qzc b2 = eVar.getMessagesController().b2(Long.valueOf(cicVar.user_id));
                            str2 = n6f.r(b2);
                            if (b2 == null || !b2.bot) {
                                str3 = ki6.M0(2131750662, null);
                                tubVar = b2;
                            } else {
                                str3 = ki6.M0(2131750694, null);
                                tubVar = b2;
                            }
                        } else {
                            if (cicVar instanceof ric) {
                                j = -cicVar.chat_id;
                                tubVar2 = eVar.getMessagesController().O0(Long.valueOf(cicVar.chat_id));
                            } else if (cicVar instanceof pic) {
                                j = -cicVar.channel_id;
                                tubVar2 = eVar.getMessagesController().O0(Long.valueOf(cicVar.channel_id));
                            }
                            str2 = null;
                            str3 = null;
                            tubVar = tubVar2;
                        }
                        if (tubVar instanceof tub) {
                            tub tubVar3 = tubVar;
                            String str6 = tubVar3.title;
                            if (tubVar3.participants_count != 0) {
                                boolean V = pe2.V(tubVar3);
                                int i9 = tubVar3.participants_count;
                                M0 = V ? ki6.H(',', "Subscribers", i9) : ki6.H(',', "Members", i9);
                            } else {
                                M0 = pe2.V(tubVar3) ? ki6.M0(2131752247, null) : ki6.M0(2131748277, null);
                            }
                            str3 = M0;
                            str2 = str6;
                        }
                        qj5Var2.setTag(Long.valueOf(j));
                        checkBoxBase = qj5Var2.getCheckBox().getCheckBoxBase();
                        f = is4Var.b2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
                        if (checkBoxBase.h != f) {
                            checkBoxBase.h = f;
                            checkBoxBase.b();
                        }
                        qj5Var2.c(is4Var.c2.contains(Long.valueOf(j)), false);
                        qj5Var2.d(tubVar, str2, str3);
                        break;
                    }
                    tubVar = null;
                    str2 = null;
                    str3 = null;
                    j = 0;
                    if (tubVar instanceof tub) {
                    }
                    qj5Var2.setTag(Long.valueOf(j));
                    checkBoxBase = qj5Var2.getCheckBox().getCheckBoxBase();
                    if (is4Var.b2.contains(Long.valueOf(j))) {
                    }
                    if (checkBoxBase.h != f) {
                    }
                    qj5Var2.c(is4Var.c2.contains(Long.valueOf(j)), false);
                    qj5Var2.d(tubVar, str2, str3);
                }
                break;
            case 9:
                int i10 = kg9Var.f;
                View view6 = kg9Var.a;
                if (i10 != 2) {
                    if (i != 0) {
                        y15 y15Var = (y15) ((b25) obj).m1.get(i - 1);
                        z15 z15Var = (z15) view6;
                        cg0 cg0Var = z15Var.b;
                        TextView textView = z15Var.f;
                        TextView textView2 = z15Var.e;
                        u15 u15Var = z15Var.a;
                        b25 b25Var = z15Var.h;
                        byte b3 = b25Var.k1;
                        int i11 = b25.U1;
                        HashSet hashSet = b25Var.n1;
                        u15Var.setChecked(hashSet.contains(Long.valueOf(y15Var.a)) || (b3 == 0 && hashSet.isEmpty() && !b25Var.T1));
                        rpc rpcVar = y15Var.f;
                        zc zcVar = z15Var.c;
                        if (rpcVar != null) {
                            zcVar.setVisibility(0);
                            cg0Var.setVisibility(8);
                            zcVar.d = y15Var.f;
                            ((Paint) zcVar.c).setShader(null);
                            zcVar.invalidate();
                        } else {
                            zcVar.setVisibility(8);
                            cg0Var.setVisibility(0);
                            TLRPC.Document document = y15Var.e;
                            if (document != null) {
                                cg0Var.k(yt5.b(document), "56_56_firstframe", yt5.c(og4.y(document.thumbs, nm.M(56.0f), false, null, false), document), "56_56", at3.f(document, aje.U6, 0.3f, null), document);
                            } else {
                                cg0Var.c();
                            }
                        }
                        String str7 = y15Var.b;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str7 == null ? "" : str7);
                        if (y15Var.c >= 0 && b3 != 0 && b3 != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(y15Var.c));
                            spannableStringBuilder.setSpan(new a3f(nm.o()), length, spannableStringBuilder.length(), 33);
                        }
                        z15Var.d.setText(spannableStringBuilder);
                        if (b3 == 0 && y15Var.k) {
                            textView2.setVisibility(0);
                            textView2.setText(ki6.M0(2131749972, null).toUpperCase());
                            textView2.setTypeface(nm.o());
                            textView2.setTextColor(aje.u0(aje.Bi, b25Var.K0));
                            textView2.setBackground(aje.Z(nm.M(4.4f), aje.u0(aje.xi, b25Var.K0)));
                            textView2.setTranslationY(nm.M(1.0f));
                        } else if (b3 != 1 || TextUtils.isEmpty(y15Var.g)) {
                            textView2.setVisibility(8);
                        } else {
                            textView2.setTypeface(null);
                            textView2.setTranslationY(0.0f);
                            textView2.setVisibility(0);
                            textView2.setText(y15Var.g);
                            Integer num = y15Var.h;
                            int intValue = num != null ? num.intValue() : aje.u0(aje.C6, b25Var.K0);
                            textView2.setTextColor(intValue);
                            textView2.setBackground(aje.Z(nm.M(7.0f), aje.q1(y15Var.h != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (b3 != 0) {
                            textView.setVisibility(8);
                            break;
                        } else {
                            textView.setVisibility(0);
                            double d = y15Var.i;
                            if (d < 0.0d) {
                                textView.setText("—");
                                textView.setAlpha(0.5f);
                                break;
                            } else {
                                if (d >= 100.0d) {
                                    l = ki6.E(Math.round(d), ',');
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
                        a25 a25Var = (a25) view6;
                        u15 u15Var2 = a25Var.a;
                        b25 b25Var2 = a25Var.c;
                        int i12 = b25.U1;
                        u15Var2.setChecked(b25Var2.z0());
                        break;
                    }
                } else {
                    view6.requestLayout();
                    break;
                }
                break;
            case 10:
                gb6 gb6Var = (gb6) obj;
                int i13 = gb6Var.b2;
                HashSet hashSet2 = gb6Var.s2;
                int i14 = kg9Var.f;
                View view7 = kg9Var.a;
                if (i14 == 1) {
                    tub tubVar4 = (tub) gb6Var.c2.get(i - gb6Var.i2);
                    lb lbVar = (lb) view7;
                    tub currentChannel = lbVar.getCurrentChannel();
                    lbVar.a(tubVar4, false);
                    lbVar.r.a(hashSet2.contains(tubVar4), currentChannel == tubVar4);
                    break;
                } else if (i14 == 9) {
                    int i15 = i - gb6Var.n2;
                    ArrayList arrayList4 = gb6Var.o2;
                    if (arrayList4 != null && i15 >= 0 && i15 < arrayList4.size()) {
                        bb6 bb6Var = (bb6) view7;
                        ab6 ab6Var = (ab6) gb6Var.o2.get(i15);
                        fq0 fq0Var = bb6Var.c;
                        ImageView imageView = bb6Var.a;
                        hua huaVar = bb6Var.b;
                        if (!(ab6Var instanceof za6)) {
                            if (ab6Var != null) {
                                bb6Var.f = null;
                                bb6Var.e = ab6Var;
                                imageView.setVisibility(0);
                                imageView.setImageResource(bb6Var.e.a);
                                huaVar.setVisibility(0);
                                ab6 ab6Var2 = bb6Var.e;
                                if (ab6Var2.d != null) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(bb6Var.e.d);
                                    sb.append("_");
                                    int i16 = bb6Var.e.e;
                                    ki6.D0();
                                    sb.append(ki6.f1(ki6.D0().A.a(i16)));
                                    String N0 = ki6.N0(sb.toString());
                                    if (N0.startsWith("LOC_ERR")) {
                                        N0 = ki6.N0(bb6Var.e.d + "_other");
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(N0);
                                    int indexOf = N0.indexOf("%d");
                                    SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                    if (indexOf >= 0) {
                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(N0);
                                        SpannableString spannableString = new SpannableString(emb.k(new StringBuilder(), bb6Var.e.e, ""));
                                        spannableString.setSpan(new a3f(nm.o()), 0, spannableString.length(), 33);
                                        spannableStringBuilder4.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                                        spannableStringBuilder3 = spannableStringBuilder4;
                                    }
                                    huaVar.l(spannableStringBuilder3, false);
                                } else {
                                    String M02 = ki6.M0(ab6Var2.b, null);
                                    if (bb6Var.e.c != null) {
                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(M02);
                                        int indexOf2 = M02.indexOf("%s");
                                        SpannableStringBuilder spannableStringBuilder6 = spannableStringBuilder5;
                                        if (indexOf2 >= 0) {
                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(M02);
                                            SpannableString spannableString2 = new SpannableString(bb6Var.e.c);
                                            spannableString2.setSpan(new a3f(nm.o()), 0, spannableString2.length(), 33);
                                            spannableStringBuilder7.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                                            spannableStringBuilder6 = spannableStringBuilder7;
                                        }
                                        huaVar.l(spannableStringBuilder6, false);
                                    } else {
                                        huaVar.l(M02, false);
                                    }
                                }
                                fq0Var.setVisibility(8);
                                break;
                            }
                        } else {
                            bb6Var.f = (za6) ab6Var;
                            bb6Var.e = null;
                            imageView.setVisibility(8);
                            huaVar.setVisibility(8);
                            fq0Var.setVisibility(0);
                            hua huaVar2 = bb6Var.d;
                            za6 za6Var = bb6Var.f;
                            huaVar2.l(ki6.G(za6Var.g, za6Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
                            break;
                        }
                    }
                } else if (i14 == 3) {
                    zl5 zl5Var3 = (zl5) view7;
                    if (i13 != 11 && i13 != 34) {
                        if (i13 != 2) {
                            zl5Var3.setText(ki6.M0(2131748672, null));
                            break;
                        } else {
                            zl5Var3.setText(ki6.M0(2131742137, null));
                            break;
                        }
                    } else if (!gb6Var.S1) {
                        if (gb6Var.v2.size() != 1) {
                            zl5Var3.setText(ki6.M0(2131752329, null));
                            break;
                        } else {
                            zl5Var3.setText(ki6.M0(2131752330, null));
                            break;
                        }
                    } else {
                        zl5Var3.setText(ki6.M0(2131752333, null));
                        break;
                    }
                } else if (i14 == 4) {
                    qj5 qj5Var3 = (qj5) view7;
                    if (i13 != 5) {
                        if (i13 == 11 || i13 == 34) {
                            qzc qzcVar = (qzc) gb6Var.v2.get(i - gb6Var.i2);
                            ArrayList arrayList5 = gb6Var.w2;
                            boolean z2 = arrayList5 != null && arrayList5.contains(Long.valueOf(qzcVar.id));
                            vlc vlcVar = z2 ? new vlc() : null;
                            qj5Var3.V = true;
                            qj5Var3.U = vlcVar;
                            qj5Var3.g();
                            qj5Var3.e(qzcVar, hx2.m(0, qzcVar.first_name, qzcVar.last_name), z2 ? ki6.M0(2131748768, null) : ki6.d0(gb6Var.a, qzcVar, null, null), ((float) i) != ((float) gb6Var.j2) - 1.0f);
                            qj5Var3.c(hashSet2.contains(qzcVar), false);
                            break;
                        }
                    } else {
                        tub tubVar5 = (tub) gb6Var.t2.get(i - gb6Var.i2);
                        qj5Var3.e(tubVar5, tubVar5.title, (String) gb6Var.u2.get(i - gb6Var.i2), ((float) i) != ((float) gb6Var.j2) - 1.0f);
                        qj5Var3.c(hashSet2.contains(tubVar5), false);
                        break;
                    }
                }
                break;
            case 11:
                k77 k77Var = (k77) obj;
                ArrayList arrayList6 = k77Var.c;
                int i17 = kg9Var.f;
                View view8 = kg9Var.a;
                if (i17 != 0) {
                    if (i17 == 2) {
                        view8.requestLayout();
                        break;
                    }
                } else {
                    y67 y67Var = (y67) view8;
                    int i18 = i - (!k77Var.B ? 1 : 0);
                    LongSparseArray longSparseArray = k77Var.d;
                    ewb ewbVar = (ewb) arrayList6.get(i18);
                    boolean z3 = i18 != arrayList6.size() - 1 || k77Var.x;
                    hua huaVar3 = y67Var.d;
                    y67Var.e = ewbVar;
                    y67Var.f = z3;
                    y67Var.setWillNotDraw(!z3);
                    qzc qzcVar2 = (qzc) longSparseArray.get(ewbVar.user_id);
                    sd0 sd0Var = y67Var.a;
                    sd0Var.p(qzcVar2);
                    y67Var.b.g(qzcVar2, sd0Var);
                    y67Var.c.l(n6f.r(qzcVar2), false);
                    String s = ki6.s(ewbVar.date, false);
                    if (!ewbVar.via_chatlist) {
                        long j3 = ewbVar.approved_by;
                        if (j3 != 0) {
                            qzc qzcVar3 = (qzc) longSparseArray.get(j3);
                            if (qzcVar3 == null) {
                                huaVar3.l("", false);
                                break;
                            } else {
                                huaVar3.l(ki6.a0("AddedBy", null, 2131754354, n6f.k(qzcVar3, true), s), false);
                                break;
                            }
                        } else {
                            huaVar3.l(ki6.a0("RequestedToJoinAt", null, 2131745722, s), false);
                            break;
                        }
                    } else {
                        huaVar3.l(ki6.M0(2131748711, null), false);
                        break;
                    }
                }
                break;
            case 12:
                ec7 ec7Var = (ec7) obj;
                ((dc7) kg9Var.a).a((TLObject) ec7Var.c.get(i), ((Integer) ec7Var.b.get(i)).intValue(), false);
                break;
            case 13:
                py7 py7Var = (py7) obj;
                wie wieVar = py7Var.f;
                int i19 = kg9Var.f;
                View view9 = kg9Var.a;
                if (i19 == 0) {
                    oy7 oy7Var = (oy7) view9;
                    int i20 = py7Var.H;
                    if (i >= i20 && i < py7Var.I) {
                        ny7Var = (ny7) py7Var.b.get(i - i20);
                    }
                    int i21 = py7Var.n;
                    if (i >= i21 && i < py7Var.r) {
                        ny7Var = (ny7) py7Var.a.get(i - i21);
                    }
                    if (ny7Var != null) {
                        boolean z4 = oy7Var.e == ny7Var;
                        boolean z5 = ny7Var == py7Var.K;
                        boolean z6 = py7Var.M.get(ny7Var.c) != null;
                        oy7Var.e = ny7Var;
                        oy7Var.a.setText(ny7Var.f);
                        oy7Var.d = i != py7Var.I - 1;
                        oy7Var.b.a(z5, z4);
                        oy7Var.c.a(z6, z4);
                        break;
                    }
                } else if (i19 == 1) {
                    zl5 zl5Var4 = (zl5) view9;
                    if (i != 0) {
                        if (i == py7Var.y) {
                            zl5Var4.setText(ki6.M0(2131743738, null));
                            break;
                        }
                    } else {
                        zl5Var4.setText(ki6.M0(2131743660, null));
                        break;
                    }
                } else if (i19 == 2) {
                    a43 a43Var = (a43) view9;
                    Drawable drawable = a43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = a43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i22 = aje.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    cke.x(a43Var, drawable, i22, wieVar, mode);
                    cke.x(a43Var, drawable2, aje.e7, wieVar, mode);
                    vo2 vo2Var = new vo2(drawable, drawable2);
                    a43Var.a.l(ki6.M0(2131743252, null), false);
                    a43Var.b.setImageDrawable(vo2Var);
                    a43Var.c = false;
                    break;
                }
                break;
            case 14:
                View view10 = kg9Var.a;
                xt8 xt8Var = (xt8) obj;
                int i23 = xt8Var.d2;
                if (i >= i23 && i < xt8Var.e2) {
                    ((mt8) view10).a((gu8) xt8Var.R1.get(i - i23), i != xt8Var.e2 - 1);
                    break;
                } else if (i >= xt8Var.b2 && i < xt8Var.c2) {
                    xt8Var.X0(view10);
                    break;
                }
                break;
            case 15:
                sd9 sd9Var = (sd9) obj;
                int i24 = kg9Var.f;
                View view11 = kg9Var.a;
                if (i24 == 3) {
                    ngc ngcVar = (ngc) sd9Var.S1.get(i - 3);
                    hba hbaVar = (hba) view11;
                    hbaVar.setBoost(ngcVar);
                    hbaVar.c(sd9Var.R1.contains(ngcVar), false);
                    break;
                } else if (i24 == 2) {
                    zl5 zl5Var5 = (zl5) view11;
                    zl5Var5.setTextSize(15.0f);
                    zl5Var5.setPadding(0, 0, 0, nm.M(2.0f));
                    zl5Var5.setText(ki6.M0(2131753250, null));
                    break;
                } else if (i24 == 0) {
                    rd9 rd9Var = (rd9) view11;
                    sd9Var.V1 = rd9Var;
                    tub tubVar6 = sd9Var.T1;
                    kd6 kd6Var = rd9Var.e;
                    try {
                        SpannableStringBuilder X2 = nm.X2(ki6.G(mp0.b(), "BoostingReassignBoostTextPluralWithLink", tubVar6 != null ? tubVar6.title : "", "%3$s"));
                        SpannableStringBuilder S2 = nm.S2(ki6.M0(2131753275, "BoostingReassignBoostTextLink"), aje.Rc, 2, new qy0(sd9Var, (byte) 4), null);
                        int indexOf3 = TextUtils.indexOf(X2, "%3$s");
                        X2.replace(indexOf3, indexOf3 + 4, (CharSequence) S2);
                        kd6Var.setText(X2, TextView.BufferType.EDITABLE);
                        kd6Var.post(new sk7((Object) rd9Var, indexOf3, (byte) 17));
                        break;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                break;
            case 16:
                e4a e4aVar = (e4a) obj;
                nl4 nl4Var = e4aVar.N;
                int i25 = kg9Var.f;
                View view12 = kg9Var.a;
                if (i25 != 0) {
                    xa7 E = E(i);
                    if (E != null) {
                        boolean z7 = e4aVar.M.q() && i >= e4aVar.w && i < e4aVar.x;
                        if (i25 != 1) {
                            if (i25 == 2) {
                                dna dnaVar = (dna) view12;
                                int j1 = dnaVar.getMessage() == null ? 0 : dnaVar.getMessage().j1();
                                dnaVar.f(E, true);
                                int j12 = dnaVar.getMessage().j1();
                                nl4Var.a = xa7.E0(dnaVar.getMessage().k);
                                nl4Var.b = j12;
                                dnaVar.e(e4aVar.M.b(nl4Var), j1 == E.j1());
                                z = j1 == E.j1();
                                if (dnaVar.h0 != z7) {
                                    dnaVar.h0 = z7;
                                    if (!z) {
                                        dnaVar.i0 = z7 ? 1.0f : 0.0f;
                                    }
                                    dnaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            b4a b4aVar = (b4a) view12;
                            cke.h(aje.X5, null, b4aVar);
                            hna hnaVar = b4aVar.a;
                            int j13 = hnaVar.getMessage() == null ? 0 : hnaVar.getMessage().j1();
                            hnaVar.c(E, true);
                            int j14 = hnaVar.getMessage().j1();
                            nl4Var.a = xa7.E0(hnaVar.getMessage().k);
                            nl4Var.b = j14;
                            hnaVar.b(e4aVar.M.b(nl4Var), j13 == E.j1());
                            z = j13 == E.j1();
                            if (hnaVar.S != z7) {
                                hnaVar.S = z7;
                                if (!z) {
                                    hnaVar.T = z7 ? 1.0f : 0.0f;
                                }
                                hnaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    id5 id5Var = (id5) view12;
                    if (i != e4aVar.s) {
                        if (i == e4aVar.y) {
                            id5Var.b(ki6.M0(2131745926, null), ki6.M0(2131745051, null), new fr8(this, (byte) 21));
                            break;
                        }
                    } else {
                        String M03 = ki6.M0(2131751267, null);
                        boolean equals = id5Var.getText().equals(M03);
                        boolean z8 = e4aVar.L;
                        if (!equals) {
                            id5Var.b(M03, z8 ? ki6.M0(2131746998, null) : ki6.M0(2131745614, null), new d4a(this));
                            break;
                        } else {
                            String M04 = z8 ? ki6.M0(2131746998, null) : ki6.M0(2131745614, null);
                            boolean z9 = e4aVar.L;
                            ck ckVar = id5Var.b;
                            ckVar.c(M04, true, z9);
                            ckVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 17:
                H(kg9Var, i);
                break;
            case 18:
                int[] iArr = ((c3b) obj).R2;
                int length2 = (iArr.length - 1) - i;
                ez0 ez0Var = (ez0) kg9Var.a;
                int i26 = iArr[length2];
                if (ez0Var.a != i26) {
                    ez0Var.a = i26;
                    ez0Var.requestLayout();
                    break;
                }
                break;
            case 19:
                I(kg9Var, i);
                break;
            case 20:
                J(kg9Var, i);
                break;
            default:
                ((ptf) kg9Var.a).a = WallpapersListActivity.m0[i];
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:159:0x051e. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [android.view.ViewGroup, android.widget.FrameLayout, b4a] */
    /* JADX WARN: Type inference failed for: r1v20, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    /* JADX WARN: Type inference failed for: r1v53, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v60, types: [android.view.View, kp4, ln2] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        FrameLayout frameLayout;
        wie wieVar;
        String a0;
        View view2;
        View view3;
        View view4;
        View fs4Var;
        View lbVar;
        int i2;
        int i3;
        FrameLayout frameLayout2;
        View view5;
        View view6;
        View view7;
        g82 g82Var;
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
                int q1 = aje.q1(0.5f, aje.u0(aje.y8, bdVar.d));
                int i4 = 55;
                if (i == 0) {
                    view = new ad(bdVar, context);
                } else if (i == 1) {
                    view = new zc(bdVar, context);
                } else if (i == 3) {
                    TextView k = g59.k(context, 1, 13.0f);
                    k.setTypeface(nm.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    k.setGravity((ki6.a0 ? (byte) 5 : (byte) 3) | 80);
                    k.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(3.0f));
                    i4 = 26;
                    view = k;
                } else {
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    textView.setTextColor(q1);
                    textView.setGravity((ki6.a0 ? (byte) 5 : (byte) 3) | 16);
                    textView.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                    textView.setText(ki6.M0(2131754270, null));
                    i4 = 48;
                    view = textView;
                }
                view.setLayoutParams(new wf9(-1, i == 0 ? -2 : nm.M(i4)));
                return new ue9(view);
            case 1:
                return new ue9(((fz0) obj).R1);
            case 2:
                mg1 mg1Var = (mg1) obj;
                if (i == 0) {
                    return new ue9(new zl5(mg1Var.getParentActivity()));
                }
                if (i == 1) {
                    lg1 lg1Var = new lg1(mg1Var, mg1Var.getParentActivity());
                    lg1Var.setTag(-33024);
                    return new ue9(lg1Var);
                }
                if (i == 2) {
                    return new ue9(new jge(mg1Var.getParentActivity()));
                }
                if (i == 3) {
                    return new ue9(new gg1(mg1Var, mg1Var.getParentActivity()));
                }
                if (i != 4) {
                    return null;
                }
                return new ue9(new fg1(this, mg1Var.getParentActivity(), mg1Var.getResourceProvider()));
            case 3:
                mb2 mb2Var = (mb2) obj;
                wie wieVar2 = mb2Var.r2;
                if (i == 0) {
                    return new ue9(new zl5(mb2Var.getContext(), wieVar2));
                }
                if (i == 1) {
                    return new ue9(new fg1(this, mb2Var.getContext(), wieVar2));
                }
                if (i != 2) {
                    return null;
                }
                return new ue9(new jge(12, wieVar2, mb2Var.getContext()));
            case 4:
                c33 c33Var = (c33) obj;
                Context context2 = viewGroup.getContext();
                if (i == 1) {
                    jge jgeVar = new jge(context2);
                    cke.h(aje.U6, c33Var.K0, jgeVar);
                    jgeVar.setTopPadding(17);
                    jgeVar.setBottomPadding(17);
                    frameLayout = jgeVar;
                } else if (i == 2) {
                    frameLayout = new zl5(context2, 22);
                } else if (i != 3) {
                    boolean z = c33Var.V1;
                    ?? t1Var = new t1((byte) 7, context2, false ? 1 : 0);
                    t1Var.setOrientation(1);
                    sa9 sa9Var = new sa9(context2);
                    sa9Var.setAutoRepeat(true);
                    sa9Var.f(R.raw.utyan_schedule, yv7.w1, yv7.w1, null);
                    sa9Var.d();
                    t1Var.addView(sa9Var, nqh.t(yv7.w1, yv7.w1, 49, 0, 24, 0, 0));
                    TextView textView2 = new TextView(context2);
                    textView2.setTypeface(nm.o());
                    if (z) {
                        wieVar = null;
                        a0 = ki6.a0(null, null, 2131744356, new Object[0]);
                    } else {
                        wieVar = null;
                        a0 = ki6.a0(null, null, 2131744353, new Object[0]);
                    }
                    textView2.setText(a0);
                    textView2.setTextSize(1, 20.0f);
                    cke.X(textView2, aje.A6, wieVar);
                    t1Var.addView(textView2, nqh.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setGravity(1);
                    cke.X(textView3, aje.d5, null);
                    textView3.setText(z ? ki6.a0(null, null, 2131742903, new Object[0]) : ki6.a0(null, null, 2131742778, new Object[0]));
                    textView3.setLineSpacing(textView3.getLineSpacingExtra(), textView3.getLineSpacingMultiplier() * 1.1f);
                    t1Var.addView(textView3, nqh.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = t1Var;
                } else {
                    frameLayout = new qj5(context2, 1, 0, false);
                }
                frameLayout.setLayoutParams(new wf9(-1, -2));
                return new ue9(frameLayout);
            case 5:
                ni3 ni3Var = (ni3) obj;
                if (i == 0) {
                    view2 = ni3Var.X1;
                } else if (i == 2) {
                    View view12 = ni3Var.Y1;
                    wf9 wf9Var = new wf9(-1, -2);
                    int i5 = ni3Var.v0;
                    ((ViewGroup.MarginLayoutParams) wf9Var).leftMargin = i5;
                    ((ViewGroup.MarginLayoutParams) wf9Var).rightMargin = i5;
                    view12.setLayoutParams(wf9Var);
                    view2 = view12;
                } else {
                    jge jgeVar2 = new jge(viewGroup.getContext());
                    jgeVar2.setFixedSize(12);
                    int i6 = aje.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(aje.v0(null, i6, false));
                    cke.x(jgeVar2, colorDrawable, i6, null, PorterDuff.Mode.SRC_IN);
                    vo2 vo2Var = new vo2(colorDrawable, aje.Y0(viewGroup.getContext(), R.drawable.greydivider_bottom, aje.V6));
                    vo2Var.x = true;
                    jgeVar2.setBackgroundDrawable(vo2Var);
                    view2 = jgeVar2;
                }
                return new ue9(view2);
            case 6:
                bd4 bd4Var = (bd4) obj;
                wie wieVar3 = bd4Var.a;
                if (i == 0) {
                    view3 = new t51(bd4Var, bd4Var.getContext());
                } else if (i == 2) {
                    view3 = new so4(bd4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context3 = bd4Var.getContext();
                    ad4 ad4Var = new ad4(context3);
                    ImageView imageView = new ImageView(context3);
                    ad4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ad4Var.addView(imageView, nqh.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView4 = new TextView(context3);
                    ad4Var.a = textView4;
                    textView4.setTypeface(nm.o());
                    cke.X(textView4, aje.A6, wieVar3);
                    textView4.setTextSize(1, 14.0f);
                    ad4Var.addView(textView4, nqh.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView5 = new TextView(context3);
                    ad4Var.b = textView5;
                    cke.X(textView5, aje.s6, wieVar3);
                    textView5.setTextSize(1, 14.0f);
                    ad4Var.addView(textView5, nqh.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view3 = ad4Var;
                }
                return ss6.i(view3, view3, -1, -2);
            case 7:
                jm4 jm4Var = new jm4(viewGroup.getContext(), ((mm4) obj).r2);
                lm4 lm4Var = new lm4(jm4Var);
                lm4Var.v = jm4Var;
                jm4Var.setLayoutParams(new wf9(-2, nm.M(30.0f)));
                return lm4Var;
            case 8:
                is4 is4Var = (is4) obj;
                if (i == 0) {
                    hs4 hs4Var = new hs4(is4Var, is4Var.getContext(), (is4Var.T1 instanceof v6d) || is4Var.U1 != null, is4Var.Z1, is4Var.X1, is4Var.Y1);
                    is4Var.h2 = hs4Var;
                    view4 = hs4Var;
                } else {
                    if (i == 1) {
                        fs4Var = new jge(is4Var.getContext());
                        cke.h(aje.U6, null, fs4Var);
                    } else if (i == 2) {
                        fs4Var = new qj5(is4Var.getContext(), 1, 0, false);
                        cke.h(aje.X5, null, fs4Var);
                    } else if (i == 3) {
                        fs4Var = new fs4(is4Var.getContext());
                        cke.h(aje.X5, null, fs4Var);
                    } else {
                        view4 = null;
                    }
                    view4 = fs4Var;
                }
                return new ue9(view4);
            case 9:
                b25 b25Var = (b25) obj;
                if (i == 2) {
                    x15 x15Var = new x15(b25Var, viewGroup.getContext());
                    x15Var.setLayoutParams(new wf9(-1, -2));
                    return new ue9(x15Var);
                }
                View a25Var = i == 0 ? new a25(b25Var, viewGroup.getContext()) : new z15(b25Var, viewGroup.getContext());
                a25Var.setLayoutParams(new wf9(-1, nm.M(44.0f)));
                return new ue9(a25Var);
            case 10:
                gb6 gb6Var = (gb6) obj;
                Context context4 = viewGroup.getContext();
                switch (i) {
                    case 1:
                        lbVar = new lb(context4, new g6(this, (byte) 8), true, 9);
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 2:
                        int i7 = aje.U6;
                        View ykaVar = new yka(context4, aje.u0(i7, gb6Var.K0), 0);
                        cke.h(i7, gb6Var.K0, ykaVar);
                        lbVar = ykaVar;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 3:
                        View zl5Var = new zl5(context4);
                        zl5Var.setPadding(0, 0, 0, nm.M(8.0f));
                        lbVar = zl5Var;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 4:
                        View qj5Var = new qj5(1, 0, gb6Var.K0, context4, false, false);
                        int i8 = gb6Var.v0;
                        qj5Var.setPadding(i8, 0, i8, 0);
                        lbVar = qj5Var;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 5:
                        kp4 kp4Var = new kp4(context4, null);
                        kp4Var.setViewType(gb6Var.b2 == 2 ? (byte) 22 : (byte) 21);
                        kp4Var.setIsSingleCell(true);
                        kp4Var.setIgnoreHeightCheck(true);
                        kp4Var.setItemsCount(10);
                        lbVar = kp4Var;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 6:
                        lbVar = new g82(gb6Var.getContext(), (byte) 12);
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 7:
                        FrameLayout frameLayout4 = new FrameLayout(gb6Var.getContext());
                        frameLayout4.setPadding(nm.M(6.0f) + gb6Var.v0, 0, nm.M(6.0f) + gb6Var.v0, 0);
                        TextView textView6 = new TextView(context4);
                        if (gb6Var.K2 == null && pe2.N(gb6Var.a1())) {
                            gb6Var.K2 = new xy5(this, (byte) 10);
                        }
                        textView6.setPadding(nm.M(18.0f), nm.M(13.0f), nm.M(gb6Var.K2 == null ? 18.0f : 50.0f), nm.M(13.0f));
                        textView6.setTextSize(1, 16.0f);
                        textView6.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                        textView6.setSingleLine(true);
                        frameLayout4.addView(textView6, nqh.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                        int M = nm.M(8.0f);
                        int i9 = aje.Y6;
                        int u0 = aje.u0(i9, gb6Var.K0);
                        int i10 = aje.c6;
                        int p = ro2.p(aje.u0(i10, gb6Var.K0), 76);
                        wu9 h0 = aje.h0(M, M, M, M, u0, p, p);
                        yje M2 = cke.M(i9);
                        yje g = cke.g(i10, 76);
                        wie wieVar4 = gb6Var.K0;
                        textView6.setBackground(h0);
                        cke.j(textView6, h0, M2, g, wieVar4);
                        cke.X(textView6, aje.A6, gb6Var.K0);
                        textView6.setOnClickListener(new View.OnClickListener(this) { // from class: ya6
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
                                        gb6 gb6Var2 = (gb6) vcVar.d;
                                        bp0.z0(gb6Var2.q1, gb6Var2.K0, gb6Var2.U1, null);
                                        break;
                                    case 1:
                                        gb6 gb6Var3 = (gb6) vcVar.d;
                                        nm.g(gb6Var3.X0());
                                        gb6Var3.dismiss();
                                        break;
                                    case 2:
                                        nm.g(((gb6) vcVar.d).X0());
                                        break;
                                    default:
                                        gb6 gb6Var4 = (gb6) vcVar.d;
                                        gb6Var4.K2.run();
                                        gb6Var4.dismiss();
                                        break;
                                }
                            }
                        });
                        if (gb6Var.K2 != null) {
                            ImageView imageView2 = new ImageView(gb6Var.getContext());
                            imageView2.setImageResource(R.drawable.msg_stats);
                            cke.s(imageView2, aje.d5, gb6Var.K0, PorterDuff.Mode.SRC_ATOP);
                            imageView2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                            int M3 = nm.M(20.0f);
                            int p2 = ro2.p(aje.u0(i10, gb6Var.K0), 76);
                            wu9 h02 = aje.h0(M3, M3, M3, M3, 0, p2, p2);
                            yje g2 = cke.g(i10, 76);
                            wie wieVar5 = gb6Var.K0;
                            imageView2.setBackground(h02);
                            cke.j(imageView2, h02, null, g2, wieVar5);
                            frameLayout4.addView(imageView2, nqh.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                            final byte b6 = 3;
                            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: ya6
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
                                            gb6 gb6Var2 = (gb6) vcVar.d;
                                            bp0.z0(gb6Var2.q1, gb6Var2.K0, gb6Var2.U1, null);
                                            break;
                                        case 1:
                                            gb6 gb6Var3 = (gb6) vcVar.d;
                                            nm.g(gb6Var3.X0());
                                            gb6Var3.dismiss();
                                            break;
                                        case 2:
                                            nm.g(((gb6) vcVar.d).X0());
                                            break;
                                        default:
                                            gb6 gb6Var4 = (gb6) vcVar.d;
                                            gb6Var4.K2.run();
                                            gb6Var4.dismiss();
                                            break;
                                    }
                                }
                            });
                        }
                        textView6.setText(gb6Var.X0());
                        textView6.setGravity(17);
                        frameLayout2 = frameLayout4;
                        lbVar = frameLayout2;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 8:
                        ?? linearLayout = new LinearLayout(context4);
                        linearLayout.setPadding(nm.M(6.0f) + gb6Var.v0, 0, nm.M(6.0f) + gb6Var.v0, 0);
                        linearLayout.setOrientation(1);
                        qo6 qo6Var = new qo6(context4);
                        kd6 kd6Var = new kd6(context4, null);
                        SpannableStringBuilder X2 = nm.X2(ki6.M0(gb6Var.e1() ? 2131753144 : 2131753145, null));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131753143, null));
                        spannableStringBuilder.setSpan(new r41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = gb6Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                        int i11 = aje.Rc;
                        mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.SRC_IN));
                        so2 so2Var = new so2(0, mutate);
                        so2Var.a(i11);
                        so2Var.c(nm.M(18.0f));
                        so2Var.I = nm.M(11.0f);
                        so2Var.r = -nm.M(5.0f);
                        spannableString.setSpan(so2Var, 0, spannableString.length(), 33);
                        kd6Var.setText(TextUtils.concat(X2, " ", nm.L2(spannableStringBuilder, spannableString, ">")));
                        kd6Var.setTextSize(1, 14.0f);
                        kd6Var.setLineSpacing(nm.M(3.0f), 1.0f);
                        wie wieVar6 = gb6Var.K0;
                        if (wieVar6 instanceof x73) {
                            cke.X(kd6Var, aje.s6, wieVar6);
                        } else {
                            cke.X(kd6Var, aje.A6, wieVar6);
                        }
                        final byte b7 = 1;
                        kd6Var.setGravity(1);
                        final boolean z2 = false ? 1 : 0;
                        kd6Var.setOnClickListener(new View.OnClickListener(this) { // from class: ya6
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
                                        gb6 gb6Var2 = (gb6) vcVar.d;
                                        bp0.z0(gb6Var2.q1, gb6Var2.K0, gb6Var2.U1, null);
                                        break;
                                    case 1:
                                        gb6 gb6Var3 = (gb6) vcVar.d;
                                        nm.g(gb6Var3.X0());
                                        gb6Var3.dismiss();
                                        break;
                                    case 2:
                                        nm.g(((gb6) vcVar.d).X0());
                                        break;
                                    default:
                                        gb6 gb6Var4 = (gb6) vcVar.d;
                                        gb6Var4.K2.run();
                                        gb6Var4.dismiss();
                                        break;
                                }
                            }
                        });
                        qo6Var.setOnClickListener(new s35(kd6Var, (byte) 23));
                        if (gb6Var.f1()) {
                            v61 v61Var = new v61(gb6Var.K0, context4, true);
                            v61Var.i(ki6.M0(2131751690, null), false, true);
                            v61Var.setOnClickListener(new View.OnClickListener(this) { // from class: ya6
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
                                            gb6 gb6Var2 = (gb6) vcVar.d;
                                            bp0.z0(gb6Var2.q1, gb6Var2.K0, gb6Var2.U1, null);
                                            break;
                                        case 1:
                                            gb6 gb6Var3 = (gb6) vcVar.d;
                                            nm.g(gb6Var3.X0());
                                            gb6Var3.dismiss();
                                            break;
                                        case 2:
                                            nm.g(((gb6) vcVar.d).X0());
                                            break;
                                        default:
                                            gb6 gb6Var4 = (gb6) vcVar.d;
                                            gb6Var4.K2.run();
                                            gb6Var4.dismiss();
                                            break;
                                    }
                                }
                            });
                            LinearLayout linearLayout2 = new LinearLayout(context4);
                            linearLayout2.addView(gb6Var.A2, nqh.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                            linearLayout2.addView(v61Var, nqh.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                            linearLayout.addView(linearLayout2, nqh.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                        } else {
                            linearLayout.addView(gb6Var.z2, nqh.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                        }
                        linearLayout.addView(qo6Var, nqh.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                        linearLayout.addView(kd6Var, nqh.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                        frameLayout2 = linearLayout;
                        lbVar = frameLayout2;
                        i2 = -2;
                        i3 = -1;
                        view5 = lbVar;
                        break;
                    case 9:
                        view6 = new bb6(gb6Var, context4, gb6Var.K0);
                        i3 = -1;
                        i2 = -2;
                        view5 = view6;
                        break;
                    default:
                        eb6 eb6Var = new eb6(gb6Var, context4);
                        gb6Var.X1 = eb6Var;
                        view6 = eb6Var;
                        i3 = -1;
                        i2 = -2;
                        view5 = view6;
                        break;
                }
                return ss6.i(view5, view5, i3, i2);
            case 11:
                k77 k77Var = (k77) obj;
                boolean z3 = k77Var.a;
                if (i != 1) {
                    if (i == 2) {
                        g82 g82Var2 = new g82(viewGroup.getContext(), (byte) 13);
                        g82Var2.setTag(-33024);
                        g82Var = g82Var2;
                    } else if (i == 3) {
                        view7 = new View(viewGroup.getContext());
                    } else if (i != 4) {
                        view7 = new y67(viewGroup.getContext(), k77Var, z3);
                    } else {
                        e eVar = k77Var.g;
                        ?? ln2Var = new ln2(eVar.getParentActivity(), eVar.getResourceProvider(), b3);
                        if (k77Var.B) {
                            cke.h(aje.X5, eVar.getResourceProvider(), ln2Var);
                        }
                        ln2Var.e(aje.X5, aje.U6, -1);
                        ln2Var.setViewType(15);
                        ln2Var.setMemberRequestButton(z3);
                        ln2Var.setIsSingleCell(true);
                        ln2Var.setItemsCount(1);
                        ln2Var.setTag(-33024);
                        g82Var = ln2Var;
                    }
                    view7 = g82Var;
                } else {
                    view7 = new View(viewGroup.getContext());
                }
                return new ue9(view7);
            case 12:
                dc7 dc7Var = new dc7(viewGroup.getContext());
                dc7Var.setLayoutParams(new wf9(-1, nm.M(50.0f)));
                return new ue9(dc7Var);
            case 13:
                wie wieVar7 = ((py7) obj).f;
                Context context5 = viewGroup.getContext();
                if (i == 0) {
                    oy7 oy7Var = new oy7(context5);
                    RadioButton radioButton = new RadioButton(context5);
                    oy7Var.b = radioButton;
                    radioButton.setSize(nm.M(20.0f));
                    cke.O(radioButton, aje.a7, aje.b7, wieVar7);
                    boolean z4 = ki6.a0;
                    oy7Var.addView(radioButton, nqh.d(22, 22.0f, (z4 ? 5 : 3) | 16, z4 ? 0 : 20, 0.0f, z4 ? 20 : 0, 0.0f));
                    ji2 ji2Var = new ji2(24, wieVar7, context5);
                    oy7Var.c = ji2Var;
                    int i12 = aje.X5;
                    ji2Var.b(-1, i12, aje.e7);
                    ji2Var.setDrawUnchecked(false);
                    ji2Var.setDrawBackgroundAsArc(3);
                    boolean z5 = ki6.a0;
                    oy7Var.addView(ji2Var, nqh.d(26, 26.0f, (z5 ? 5 : 3) | 16, z5 ? 0 : 18, 0.0f, z5 ? 18 : 0, 0.0f));
                    ji2Var.a(true, false);
                    TextView textView7 = new TextView(context5);
                    oy7Var.a = textView7;
                    cke.X(textView7, aje.A6, wieVar7);
                    vs8.x(textView7, 1, 16.0f, 1, 1);
                    textView7.setSingleLine(true);
                    textView7.setEllipsize(TextUtils.TruncateAt.END);
                    textView7.setGravity((ki6.a0 ? 5 : 3) | 16);
                    boolean z6 = ki6.a0;
                    oy7Var.addView(textView7, nqh.d(-2, -2.0f, (z6 ? (byte) 5 : (byte) 3) | 16, z6 ? 23 : 61, 0.0f, z6 ? 61 : 23, 0.0f));
                    cke.h(i12, wieVar7, oy7Var);
                    view8 = oy7Var;
                } else if (i == 2) {
                    a43 a43Var = new a43(70, wieVar7, context5);
                    a43Var.d = (byte) 61;
                    cke.h(aje.X5, wieVar7, a43Var);
                    view8 = a43Var;
                } else if (i != 3) {
                    zl5 zl5Var2 = new zl5(context5, wieVar7);
                    cke.h(aje.X5, wieVar7, zl5Var2);
                    view8 = zl5Var2;
                } else {
                    view8 = new yka(context5, (g59) null);
                }
                return ss6.i(view8, view8, -1, -2);
            case 14:
                Context context6 = viewGroup.getContext();
                xt8 xt8Var = (xt8) obj;
                View Y0 = xt8Var.Y0(context6, i);
                if (Y0 != null) {
                    return ss6.i(Y0, Y0, -1, -2);
                }
                if (i == 0) {
                    oje ojeVar = new oje((byte) 11, context6, this);
                    xt8Var.m2 = ojeVar;
                    ojeVar.setOrientation(1);
                    View view13 = xt8Var.v2;
                    if (view13 == null) {
                        xt8Var.l2 = new yc4(context6, b5, false ? 1 : 0, b2);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i13 = aje.vk;
                        canvas.drawColor(ro2.f(0.5f, aje.u0(i13, xt8Var.K0), aje.u0(aje.b5, xt8Var.K0)));
                        xt8Var.l2.setBackgroundBitmap(createBitmap);
                        ay4 ay4Var = xt8Var.l2.b;
                        ay4Var.z = i13;
                        ay4Var.A = aje.uk;
                        ay4Var.b();
                        ojeVar.addView(xt8Var.l2, nqh.r(yv7.p2, yv7.p2, 1));
                    } else {
                        if (view13.getParent() != null) {
                            ((ViewGroup) xt8Var.v2.getParent()).removeView(xt8Var.v2);
                        }
                        xt8Var.V0(ojeVar);
                    }
                    if (xt8Var.H2 == null) {
                        FrameLayout frameLayout5 = new FrameLayout(context6);
                        xt8Var.H2 = frameLayout5;
                        frameLayout5.setClipChildren(false);
                        Integer num = xt8Var.o2;
                        new PorterDuffColorFilter(num == null ? aje.u0(aje.p6, xt8Var.K0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        xt8Var.I2 = new kd6[2];
                        int i14 = 0;
                        while (i14 < 2) {
                            xt8Var.I2[i14] = new ik(context6, xt8Var.K0, (byte) 7);
                            xt8Var.I2[i14].setVisibility(i14 == 0 ? 0 : 8);
                            xt8Var.I2[i14].setTextSize(1, 16.0f);
                            xt8Var.I2[i14].setTypeface(nm.o());
                            xt8Var.I2[i14].setGravity(1);
                            cke.X(xt8Var.I2[i14], aje.A6, xt8Var.K0);
                            cke.G(xt8Var.I2[i14], aje.D6, xt8Var.K0);
                            xt8Var.H2.addView(xt8Var.I2[i14], nqh.c(-2.0f, -1));
                            i14++;
                        }
                    }
                    if (xt8Var.H2.getParent() != null) {
                        ((ViewGroup) xt8Var.H2.getParent()).removeView(xt8Var.H2);
                    }
                    ojeVar.addView(xt8Var.H2, nqh.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (xt8Var.J2 == null) {
                        kd6 kd6Var2 = new kd6(xt8Var.getContext(), xt8Var.K0);
                        xt8Var.J2 = kd6Var2;
                        kd6Var2.setTextSize(1, 14.0f);
                        xt8Var.J2.setGravity(1);
                        cke.X(xt8Var.J2, aje.A6, xt8Var.K0);
                        cke.G(xt8Var.J2, aje.D6, xt8Var.K0);
                    }
                    if (xt8Var.J2.getParent() != null) {
                        ((ViewGroup) xt8Var.J2.getParent()).removeView(xt8Var.J2);
                    }
                    ojeVar.addView(xt8Var.J2, nqh.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    xt8Var.a1(false);
                    xt8Var.k2 = new wb(context6, r14);
                    sx5 sx5Var = new sx5((byte) 17, context6, this);
                    sx5Var.setClipChildren(false);
                    sx5Var.addView(xt8Var.k2);
                    sx5Var.addView(ojeVar);
                    yc4 yc4Var = xt8Var.l2;
                    view9 = sx5Var;
                    if (yc4Var != null) {
                        yc4Var.setStarParticlesView(xt8Var.k2);
                        view9 = sx5Var;
                    }
                } else if (i == 2) {
                    int i15 = aje.U6;
                    yka ykaVar2 = new yka(context6, aje.u0(i15, xt8Var.K0), 0);
                    cke.h(i15, xt8Var.K0, ykaVar2);
                    view9 = ykaVar2;
                } else if (i == 3) {
                    view9 = new g82(context6, r6);
                } else if (i == 4) {
                    view9 = new t1(context6, (byte) 0);
                } else if (i != 5) {
                    view9 = new wt8(this, context6, xt8Var.K0);
                } else {
                    ige igeVar = new ige(context6, xt8Var.K0);
                    igeVar.setBackground(true);
                    String M0 = ki6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                    int i16 = aje.Rc;
                    igeVar.setText(nm.L2(nm.S2(M0, i16, 0, new Runnable(this) { // from class: vt8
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
                                    e21.u(((xt8) vcVar.d).n2.getParentActivity(), ki6.M0(2131743645, null));
                                    break;
                                default:
                                    e21.u(((xt8) vcVar.d).n2.getParentActivity(), ki6.M0(2131746347, null));
                                    break;
                            }
                        }
                    }, null), nm.S2(ki6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i16, 0, new Runnable(this) { // from class: vt8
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
                                    e21.u(((xt8) vcVar.d).n2.getParentActivity(), ki6.M0(2131743645, null));
                                    break;
                                default:
                                    e21.u(((xt8) vcVar.d).n2.getParentActivity(), ki6.M0(2131746347, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view9 = igeVar;
                }
                view9.setLayoutParams(new wf9(-1, -2));
                xt8Var.U0(i, view9);
                return new ue9(view9);
            case 15:
                sd9 sd9Var = (sd9) obj;
                Context context7 = viewGroup.getContext();
                if (i == 0) {
                    rd9 rd9Var = new rd9(context7);
                    rd9Var.a(sd9Var.T1, sd9Var.R1);
                    view10 = rd9Var;
                } else if (i != 1) {
                    view10 = i != 2 ? i != 3 ? new View(context7) : new hba(context7, true, false, sd9Var.K0, true) : new zl5(context7, 22);
                } else {
                    int i17 = aje.U6;
                    View ykaVar3 = new yka(context7, aje.v0(null, i17, false), 0);
                    cke.h(i17, null, ykaVar3);
                    view10 = ykaVar3;
                }
                return ss6.i(view10, view10, -1, -2);
            case 16:
                if (i == 0) {
                    frameLayout3 = new id5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context8 = viewGroup.getContext();
                    ?? b4aVar = new b4a(context8);
                    hna hnaVar = new hna(2, null, context8);
                    b4aVar.a = hnaVar;
                    hnaVar.r.setVisibility(8);
                    b4aVar.addView(hnaVar);
                    frameLayout3 = b4aVar;
                } else {
                    frameLayout3 = new c4a(0, null, viewGroup.getContext());
                }
                frameLayout3.setLayoutParams(new wf9(-1, -2));
                return new ue9(frameLayout3);
            case 17:
                r4a r4aVar = (r4a) obj;
                return new ue9(new q4a(r4aVar, r4aVar.getContext()));
            case 18:
                ez0 ez0Var = new ez0(((c3b) obj).getContext());
                ez0Var.a = 0;
                return new ue9(ez0Var);
            case 19:
                jhb jhbVar = (jhb) obj;
                if (i == 0 || i == 1) {
                    view11 = new View(jhbVar.getContext());
                    view11.setLayoutParams(new wf9(-1, i == 0 ? (nm.q.y + nm.m) - nm.M(306.0f) : nm.M(54.0f)));
                } else {
                    view11 = new bib(jhbVar.getContext(), jhbVar.K0);
                }
                return new ue9(view11);
            case 20:
                lve lveVar = new lve((nve) obj, viewGroup.getContext());
                lveVar.setLayoutParams(new wf9(-2, -1));
                return new ue9(lveVar);
            default:
                ttf ttfVar = (ttf) obj;
                return new ue9(new ptf(ttfVar.I, ttfVar.c));
        }
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        switch (this.c) {
            case 17:
                r4a r4aVar = (r4a) this.d;
                ArrayList arrayList = r4aVar.r;
                int b = kg9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((q4a) kg9Var.a).a(((o4a) arrayList.get(b)).a.h == r4aVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(kg9 kg9Var, int i) {
    }

    private final void G(kg9 kg9Var, int i) {
    }
}
