// default package

import android.animation.ValueAnimator;
import android.app.Activity;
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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xc extends qb9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void H(rc9 rc9Var, int i) {
        z99 z99Var = (z99) this.d;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 3) {
            djc djcVar = (djc) z99Var.S1.get(i - 3);
            b7a b7aVar = (b7a) view;
            b7aVar.setBoost(djcVar);
            b7aVar.c(z99Var.R1.contains(djcVar), false);
            return;
        }
        if (i2 == 2) {
            xi5 xi5Var = (xi5) view;
            xi5Var.setTextSize(15.0f);
            xi5Var.setPadding(0, 0, 0, pm.M(2.0f));
            xi5Var.setText(rf6.M0(2131753250, null));
            return;
        }
        if (i2 == 0) {
            y99 y99Var = (y99) view;
            z99Var.V1 = y99Var;
            iqb iqbVar = z99Var.T1;
            aa6 aa6Var = y99Var.e;
            try {
                SpannableStringBuilder X2 = pm.X2(rf6.G(fp0.b(), "BoostingReassignBoostTextPluralWithLink", iqbVar == null ? "" : iqbVar.title, "%3$s"));
                SpannableStringBuilder S2 = pm.S2(rf6.M0(2131753275, "BoostingReassignBoostTextLink"), ave.Rc, 2, new fy0(z99Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(X2, "%3$s");
                X2.replace(indexOf, indexOf + 4, (CharSequence) S2);
                aa6Var.setText(X2, TextView.BufferType.EDITABLE);
                aa6Var.post(new uh7((Object) y99Var, indexOf, (byte) 17));
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    private final void I(rc9 rc9Var, int i) {
        boolean z;
        b0a b0aVar = (b0a) this.d;
        bj4 bj4Var = b0aVar.N;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            qa5 qa5Var = (qa5) view;
            if (i != b0aVar.s) {
                if (i == b0aVar.y) {
                    qa5Var.b(rf6.M0(2131745893, null), rf6.M0(2131745018, null), new bo8(this, (byte) 21));
                    return;
                }
                return;
            }
            String M0 = rf6.M0(2131751267, null);
            boolean equals = qa5Var.getText().equals(M0);
            boolean z2 = b0aVar.L;
            if (!equals) {
                qa5Var.b(M0, z2 ? rf6.M0(2131746965, null) : rf6.M0(2131745581, null), new a0a(this));
                return;
            }
            String M02 = z2 ? rf6.M0(2131746965, null) : rf6.M0(2131745581, null);
            boolean z3 = b0aVar.L;
            ek ekVar = qa5Var.b;
            ekVar.c(M02, true, z3);
            ekVar.setVisibility(0);
            return;
        }
        z77 E = E(i);
        if (E != null) {
            boolean z4 = b0aVar.M.R() && i >= b0aVar.w && i < b0aVar.x;
            if (i2 == 1) {
                yz9 yz9Var = (yz9) view;
                bwe.h(ave.X5, null, yz9Var);
                qia qiaVar = yz9Var.a;
                int j1 = qiaVar.getMessage() == null ? 0 : qiaVar.getMessage().j1();
                qiaVar.c(E, true);
                int j12 = qiaVar.getMessage().j1();
                bj4Var.a = z77.E0(qiaVar.getMessage().k);
                bj4Var.b = j12;
                qiaVar.b(b0aVar.M.g(bj4Var), j1 == E.j1());
                z = j1 == E.j1();
                if (qiaVar.S != z4) {
                    qiaVar.S = z4;
                    if (!z) {
                        qiaVar.T = z4 ? 1.0f : 0.0f;
                    }
                    qiaVar.invalidate();
                    return;
                }
                return;
            }
            if (i2 == 2) {
                mia miaVar = (mia) view;
                int j13 = miaVar.getMessage() == null ? 0 : miaVar.getMessage().j1();
                miaVar.f(E, true);
                int j14 = miaVar.getMessage().j1();
                bj4Var.a = z77.E0(miaVar.getMessage().k);
                bj4Var.b = j14;
                miaVar.e(b0aVar.M.g(bj4Var), j13 == E.j1());
                z = j13 == E.j1();
                if (miaVar.h0 != z4) {
                    miaVar.h0 = z4;
                    if (!z) {
                        miaVar.i0 = z4 ? 1.0f : 0.0f;
                    }
                    miaVar.invalidate();
                }
            }
        }
    }

    private final void J(rc9 rc9Var, int i) {
        l0a l0aVar;
        View view = rc9Var.a;
        n0a n0aVar = (n0a) this.d;
        ArrayList arrayList = n0aVar.r;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        k0a k0aVar = (k0a) arrayList.get(i);
        m0a m0aVar = (m0a) view;
        p99 p99Var = m0aVar.d;
        boolean z = p99Var == null || !p99Var.equals(k0aVar.a);
        if (z) {
            sqc sqcVar = new sqc();
            sqcVar.reaction = k0aVar.a.g();
            sqcVar.count = k0aVar.b;
            n0a n0aVar2 = m0aVar.s;
            l0a l0aVar2 = new l0a(m0aVar, n0aVar2.a, m0aVar, sqcVar, n0aVar2.c);
            m0aVar.a = l0aVar2;
            l0aVar2.E.d(pm.M(29.0f), pm.M(100.0f));
            l0aVar = m0aVar.a;
            l0aVar.p = true;
            l0aVar.R = true;
        } else {
            l0aVar = m0aVar.a;
            l0aVar.v = k0aVar.b;
        }
        m0aVar.d = k0aVar.a;
        if (!z) {
            l0aVar.e = l0aVar.z;
        }
        l0aVar.z = pm.M(44.33f);
        m0aVar.a.t = !TextUtils.isEmpty(k0aVar.c);
        l0a l0aVar3 = m0aVar.a;
        boolean z2 = l0aVar3.t;
        wo woVar = l0aVar3.F;
        if (z2) {
            woVar.t(wx3.m(k0aVar.c, woVar.a.getFontMetricsInt(), false, null, 0), !z, true);
        } else if (woVar != null) {
            woVar.t("", !z, true);
        }
        m0aVar.a.getClass();
        m0aVar.a.E.c(k0aVar.b, !z);
        l0a l0aVar4 = m0aVar.a;
        if (l0aVar4.E != null && (l0aVar4.v > 0 || l0aVar4.t)) {
            float f = l0aVar4.z;
            float M = pm.M(m0aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r2.l));
            l0a l0aVar5 = m0aVar.a;
            l0aVar4.z = (int) (M + l0aVar5.F.d + f);
            l0aVar4 = l0aVar5;
        }
        if (z) {
            l0aVar4.e = l0aVar4.z;
        }
        l0aVar4.A = pm.M(28.0f);
        l0a l0aVar6 = m0aVar.a;
        l0aVar6.o = m0aVar.e;
        if (m0aVar.r) {
            l0aVar6.a();
        }
        if (!z) {
            m0aVar.requestLayout();
        }
        ((m0a) view).a(k0aVar.a.h == n0aVar.h, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void K(rc9 rc9Var, int i) {
        boolean z;
        zbb zbbVar = (zbb) this.d;
        int i2 = zbbVar.k1;
        if (rc9Var.f == 2) {
            scb scbVar = (scb) rc9Var.a;
            scbVar.d(true, true);
            h4c h4cVar = (h4c) zbbVar.l1.get(i - 2);
            boolean z2 = h4cVar instanceof q4c;
            if (z2) {
                scbVar.setUser(zhf.h(i2).f());
            } else if (h4cVar instanceof r4c) {
                scbVar.setUser(gg7.w1(i2).b2(Long.valueOf(h4cVar.user_id)));
            } else if (h4cVar instanceof n4c) {
                scbVar.a(0, gg7.w1(i2).O0(Long.valueOf(h4cVar.chat_id)));
            } else if (h4cVar instanceof j4c) {
                scbVar.a(0, gg7.w1(i2).O0(Long.valueOf(h4cVar.channel_id)));
            }
            scbVar.f.setVisibility(8);
            scbVar.h.setVisibility(0);
            h4c h4cVar2 = zbbVar.m1;
            if (h4cVar2 != null || i != 2) {
                if ((h4cVar2 instanceof q4c ? zhf.h(zbbVar.k1).e() : nth.m(h4cVar2)) != (z2 ? zhf.h(zbbVar.k1).e() : nth.m(h4cVar))) {
                    z = false;
                    scbVar.c(z, false);
                    scbVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            scbVar.c(z, false);
            scbVar.setDivider(i != b() - 1);
        }
    }

    private final void L(rc9 rc9Var, int i) {
        int i2;
        View view = rc9Var.a;
        i6f i6fVar = (i6f) this.d;
        l6f l6fVar = i6fVar.z0;
        if (d(i) == 1) {
            qa5 qa5Var = (qa5) view;
            if (i == i6fVar.k0) {
                qa5Var.setText(rf6.M0(2131743409, null));
            }
            if (i == i6fVar.n0) {
                qa5Var.setText(rf6.M0(2131745285, null));
            }
        }
        if (d(i) == 2) {
            b5f b5fVar = (b5f) view;
            b5fVar.setTopic((fyb) i6fVar.i0.get(i - i6fVar.l0));
            b5fVar.d = i != i6fVar.m0 - 1;
        }
        if (d(i) == 3) {
            z77 z77Var = (z77) i6fVar.j0.get(i - i6fVar.o0);
            j6f j6fVar = (j6f) view;
            j6fVar.e5 = i != i6fVar.p0 - 1;
            i2 = ((e) l6fVar).currentAccount;
            long j2 = z77.j2(i2, z77Var.k, true, false);
            if (j2 == 0) {
                j2 = 1;
            }
            fyb g = l6fVar.s.g(l6fVar.a, j2);
            if (g != null) {
                j6fVar.d0(g, z77.E0(z77Var.k), z77Var, false, false);
                j6fVar.setTopicIcon(g);
            } else {
                qe4.b("cant find topic " + j2);
            }
        }
    }

    private final void M(rc9 rc9Var, int i) {
        z6f z6fVar = (z6f) rc9Var.a;
        y6f y6fVar = (y6f) ((b7f) this.d).a0.get(i);
        b7f b7fVar = z6fVar.s;
        wf0 wf0Var = z6fVar.a;
        y6f y6fVar2 = z6fVar.e;
        boolean z = y6fVar2 != null && y6fVar2.a == y6fVar.a && Objects.equals(y6fVar2.b, y6fVar.b);
        if (b7fVar.d0 >= 1.0f && b7fVar.n0 == null) {
            z6fVar.setScaleX(1.0f);
            z6fVar.setScaleY(1.0f);
            z6fVar.setAlpha(1.0f);
        }
        z6fVar.e = y6fVar;
        if (!z) {
            wf0Var.setAnimatedEmojiDrawable(null);
            z6fVar.h = null;
            z6fVar.n = 0;
            if (y6fVar.a != 0) {
                z6fVar.f = null;
                wf0Var.setVisibility(0);
                en enVar = new en(3, b7fVar.a, y6fVar.a);
                z6fVar.h = enVar;
                wf0Var.setAnimatedEmojiDrawable(enVar);
            } else {
                z6fVar.f = rf6.M0(y6fVar.b.booleanValue() ? 2131743404 : 2131743403, null);
                wf0Var.setVisibility(8);
            }
            z6fVar.setContentDescription(z6fVar.f);
        }
        z6fVar.a(z);
        z6fVar.requestLayout();
        z6fVar.invalidate();
    }

    private final rc9 N(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        if (i == 0) {
            frameLayout = new qa5(viewGroup.getContext(), null);
        } else if (i == 1) {
            Context context = viewGroup.getContext();
            yz9 yz9Var = new yz9(context);
            qia qiaVar = new qia(2, null, context);
            yz9Var.a = qiaVar;
            qiaVar.r.setVisibility(8);
            yz9Var.addView(qiaVar);
            frameLayout = yz9Var;
        } else {
            frameLayout = new zz9(0, null, viewGroup.getContext());
        }
        frameLayout.setLayoutParams(new dc9(-1, -2));
        return new bb9(frameLayout);
    }

    private final rc9 O(ViewGroup viewGroup, int i) {
        View view;
        zbb zbbVar = (zbb) this.d;
        if (i == 0 || i == 1) {
            view = new View(zbbVar.getContext());
            view.setLayoutParams(new dc9(-1, i == 0 ? (pm.q.y + pm.m) - pm.M(306.0f) : pm.M(54.0f)));
        } else {
            view = new scb(zbbVar.getContext(), zbbVar.K0);
        }
        return new bb9(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [hh3, j6f] */
    private final rc9 P(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        l6f l6fVar = ((i6f) this.d).z0;
        if (i == 1) {
            frameLayout = new qa5(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new b5f(viewGroup.getContext());
        } else {
            if (i != 3) {
                tk4.h("unsupported view type");
                return null;
            }
            ?? j6fVar = new j6f(l6fVar, viewGroup.getContext(), true);
            z = ((e) l6fVar).inPreviewMode;
            j6fVar.n0 = z;
            frameLayout = j6fVar;
        }
        frameLayout.setLayoutParams(new dc9(-1, -2));
        return new bb9(frameLayout);
    }

    private final rc9 Q(ViewGroup viewGroup, int i) {
        z6f z6fVar = new z6f((b7f) this.d, viewGroup.getContext());
        z6fVar.setLayoutParams(new dc9(-2, -1));
        return new bb9(z6fVar);
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            case 2:
                if (rc9Var.f == 4) {
                    break;
                }
                break;
            case 3:
                if (rc9Var.f == 1) {
                    break;
                }
                break;
            case 4:
                if (rc9Var.f == 3) {
                    break;
                }
                break;
            case 7:
                if (rc9Var.f == 4) {
                    break;
                }
                break;
            case 10:
                vp4 vp4Var = (vp4) obj;
                if (rc9Var.f == 2 && rc9Var.b() >= vp4Var.l2 && rc9Var.b() <= vp4Var.m2) {
                    break;
                }
                break;
            case 11:
                int i = rc9Var.f;
                if (i != 1) {
                    if (i == 0) {
                        nz4 nz4Var = (nz4) obj;
                        if (nz4Var.k1 != 0 && nz4Var.o1 != Integer.MAX_VALUE) {
                        }
                    }
                }
                break;
            case 12:
                z76 z76Var = (z76) obj;
                int i2 = z76Var.b2;
                if ((i2 != 11 && i2 != 34) || z76Var.S1) {
                    int i3 = rc9Var.f;
                    if (i3 == 1 || i3 == 4) {
                        break;
                    }
                }
                break;
            case 13:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            case 15:
                int i4 = rc9Var.f;
                if (i4 == 0 || i4 == 2) {
                    break;
                }
            case 16:
                if (rc9Var.f == 1) {
                    break;
                }
                break;
            case 17:
                if (rc9Var.f == 3) {
                    break;
                }
                break;
            case 18:
                int i5 = rc9Var.f;
                if (i5 == 1 || i5 == 2) {
                    break;
                }
            case 21:
                if (rc9Var.f == 2) {
                    break;
                }
                break;
            case 22:
                int i6 = rc9Var.f;
                if (i6 == 3 || i6 == 2) {
                    break;
                }
        }
        return true;
    }

    public final z77 E(int i) {
        b0a b0aVar = (b0a) this.d;
        int i2 = b0aVar.w;
        if (i >= i2 && i < b0aVar.x) {
            return (z77) b0aVar.e.get(i - i2);
        }
        int i3 = b0aVar.H;
        if (i < i3 || i >= b0aVar.I) {
            return null;
        }
        return (z77) b0aVar.f.get(i - i3);
    }

    public final void R(int i, int i2) {
        int[] iArr = ((zxa) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    public final void S(List list) {
        i47 i47Var = (i47) this.d;
        ArrayList arrayList = i47Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((csb) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((csb) list.get(i2)).user_id == j) {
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
            p(!i47Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    @Override // vb9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((dd) obj).V.size();
            case 1:
                return 1;
            case 2:
                yf1 yf1Var = (yf1) obj;
                rb9 rb9Var = yf1Var.b;
                ArrayList arrayList = yf1Var.w;
                if (rb9Var != null) {
                    ArrayList arrayList2 = rb9Var.O2;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    } else {
                        rb9Var.O2 = new ArrayList();
                    }
                    if (arrayList.size() > 0) {
                        yf1Var.b.O2.add(Long.valueOf(pm.y2(3, arrayList.size() + 3)));
                    }
                }
                return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
            case 3:
                return ((fa2) obj).l3.R.size() + 2;
            case 4:
                p13 p13Var = (p13) obj;
                return p13Var.T1 ? p13Var.S1.size() + 3 : !p13Var.U1 ? 1 : 2;
            case 5:
                return ((xg3) obj).a2.h() ? 1 : 3;
            case 6:
                return ((bb4) obj).d.size();
            case 7:
                return ((zg4) obj).K;
            case 8:
                hj4 hj4Var = (hj4) obj;
                ArrayList arrayList3 = hj4Var.f;
                if (arrayList3.isEmpty()) {
                    return 0;
                }
                return arrayList3.size() + (!hj4Var.R ? 1 : 0);
            case 9:
                return ((ak4) obj).i3.size();
            case 10:
                return ((vp4) obj).i2;
            case 11:
                ArrayList arrayList4 = ((nz4) obj).m1;
                return (arrayList4.isEmpty() ? 0 : arrayList4.size() + 1) + 1;
            case 12:
                return ((z76) obj).e2;
            case 13:
                i47 i47Var = (i47) obj;
                int size = i47Var.c.size() + (!i47Var.B ? 1 : 0);
                if (!i47Var.c.isEmpty() && i47Var.x) {
                    r3 = 1;
                }
                return r3 + size;
            case 14:
                return ((g97) obj).c.size();
            case 15:
                return ((ov7) obj).h;
            case 16:
                return ((sq8) obj).Z1;
            case 17:
                return ((z99) obj).S1.size() + 3;
            case 18:
                return ((b0a) obj).r;
            case 19:
                return ((n0a) obj).r.size();
            case 20:
                return ((zxa) obj).R2.length;
            case 21:
                return ((zbb) obj).l1.size() + 2;
            case 22:
                i6f i6fVar = (i6f) obj;
                if (i6fVar.r0) {
                    return 0;
                }
                return i6fVar.q0;
            case 23:
                return ((b7f) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override // vb9
    public final long c(int i) {
        mv7 mv7Var;
        switch (this.c) {
            case 15:
                ov7 ov7Var = (ov7) this.d;
                int i2 = ov7Var.H;
                if (i < i2 || i >= ov7Var.I) {
                    int i3 = ov7Var.n;
                    mv7Var = (i < i3 || i >= ov7Var.r) ? null : (mv7) ov7Var.a.get(i - i3);
                } else {
                    mv7Var = (mv7) ov7Var.b.get(i - i2);
                }
                if (mv7Var != null) {
                    return mv7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == ov7Var.y) {
                    return 2L;
                }
                if (i == ov7Var.s) {
                    return 3L;
                }
                if (i == ov7Var.w) {
                    return 4L;
                }
                if (i == ov7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // vb9
    public final int d(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ad) ((dd) obj).V.get(i)).a;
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
                return i > ((fa2) obj).l3.R.size() ? 2 : 1;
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
                return ((za4) ((bb4) obj).d.get(i)).a;
            case 7:
                if (i != 0) {
                    zg4 zg4Var = (zg4) obj;
                    if (i == zg4Var.R || i == zg4Var.N) {
                        return 2;
                    }
                    if (i == zg4Var.L) {
                        return 3;
                    }
                    if (i >= zg4Var.P && i < zg4Var.Q) {
                        return 4;
                    }
                    if (i == zg4Var.O || i == zg4Var.M) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                return i < ((hj4) obj).f.size() ? 0 : 3;
            case 9:
            case 14:
            case 19:
            case 20:
            default:
                return super.d(i);
            case 10:
                vp4 vp4Var = (vp4) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == vp4Var.j2 || i == vp4Var.n2 || i == vp4Var.r2) {
                    return 1;
                }
                return (i == vp4Var.k2 || i == vp4Var.o2) ? 3 : 2;
            case 11:
                if (i == b() - 1) {
                    return 2;
                }
                return i == 0 ? 0 : 1;
            case 12:
                z76 z76Var = (z76) obj;
                if (z76Var.f2 == i) {
                    return 0;
                }
                if (z76Var.g2 == i) {
                    return 2;
                }
                if (z76Var.h2 == i) {
                    return 3;
                }
                if (z76Var.k2 == i) {
                    return 5;
                }
                if (z76Var.l2 == i) {
                    return 6;
                }
                if (z76Var.T1 == i) {
                    return 7;
                }
                if (z76Var.m2 == i) {
                    return 8;
                }
                ArrayList arrayList = z76Var.o2;
                if (arrayList != null && i >= (i2 = z76Var.n2) && i <= arrayList.size() + i2) {
                    return 9;
                }
                int i3 = z76Var.b2;
                return (i3 == 5 || i3 == 11 || i3 == 34) ? 4 : 1;
            case 13:
                i47 i47Var = (i47) obj;
                if (i != 0 || i47Var.B) {
                    return (i == b() - 1 && !i47Var.c.isEmpty() && i47Var.x) ? 4 : 0;
                }
                return 2;
            case 15:
                ov7 ov7Var = (ov7) obj;
                if (i < ov7Var.H || i >= ov7Var.I) {
                    if (i == 0 || i == ov7Var.y) {
                        return 1;
                    }
                    if (i == ov7Var.s) {
                        return 2;
                    }
                    if (i == ov7Var.w || i == ov7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 16:
                sq8 sq8Var = (sq8) obj;
                if (i != sq8Var.a2) {
                    if (i >= sq8Var.b2 && i < sq8Var.c2) {
                        return sq8Var.W0();
                    }
                    if (i >= sq8Var.d2 && i < sq8Var.e2) {
                        return 1;
                    }
                    if (i == sq8Var.f2) {
                        return 2;
                    }
                    if (i == sq8Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == sq8Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 17:
                if (i == 0) {
                    return 0;
                }
                if (i != 1) {
                    return i == 2 ? 2 : 3;
                }
                return 1;
            case 18:
                b0a b0aVar = (b0a) obj;
                if (i == b0aVar.s || i == b0aVar.y) {
                    return 0;
                }
                z77 E = E(i);
                return (E == null || !E.W3()) ? 1 : 2;
            case 21:
                if (i == 0) {
                    return 0;
                }
                return i != 1 ? 2 : 1;
            case 22:
                i6f i6fVar = (i6f) obj;
                if (i == i6fVar.n0 || i == i6fVar.k0) {
                    return 1;
                }
                if (i < i6fVar.l0 || i >= i6fVar.m0) {
                    return (i < i6fVar.o0 || i >= i6fVar.p0) ? 0 : 3;
                }
                return 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:294:0x06ea  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0743  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        tfd tfdVar;
        TLObject O0;
        String str;
        String str2;
        String str3;
        String N0;
        iqb iqbVar;
        ArrayList arrayList;
        bnc bncVar;
        iqb iqbVar2;
        String str4;
        String str5;
        CheckBoxBase checkBoxBase;
        float f;
        long j;
        iqb iqbVar3;
        iqb iqbVar4;
        String l;
        byte b = this.c;
        long j2 = 0;
        String str6 = null;
        r4 = null;
        mv7 mv7Var = null;
        Object obj = this.d;
        switch (b) {
            case 0:
                dd ddVar = (dd) obj;
                ad adVar = (ad) ddVar.V.get(i);
                View view = rc9Var.a;
                if ((view instanceof cd) && (tfdVar = adVar.b) != null) {
                    cd cdVar = (cd) view;
                    String str7 = ddVar.P;
                    if (str7 != null) {
                        str6 = str7;
                    } else {
                        agd agdVar = (agd) ddVar.y.h;
                        if (agdVar != null) {
                            str6 = agdVar.model;
                        }
                    }
                    cdVar.a(tfdVar, TextUtils.equals(tfdVar.id, str6));
                    break;
                } else if (adVar.a == 3 && (view instanceof TextView)) {
                    ((TextView) view).setText(adVar.c);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                yf1 yf1Var = (yf1) obj;
                long j3 = yf1Var.y;
                int i2 = rc9Var.f;
                View view2 = rc9Var.a;
                if (i2 == 0) {
                    ((xi5) view2).setText(rf6.M0(i == 0 ? j3 != 0 ? 2131752928 : 2131745021 : 2131743055, null));
                    break;
                } else if (i2 == 2) {
                    ((hse) view2).setText(rf6.M0(j3 != 0 ? 2131752880 : 2131743054, null));
                    break;
                } else if (i2 == 3) {
                    yf1Var.n = true;
                    sf1 sf1Var = (sf1) view2;
                    yf1Var.H = sf1Var;
                    sf1Var.a.setText(yf1Var.r);
                    yf1Var.n = false;
                    break;
                } else if (i2 == 4) {
                    sad sadVar = (sad) yf1Var.w.get(i - 4);
                    uf1 uf1Var = (uf1) view2;
                    if (sadVar.editable) {
                        yf1Var.I = uf1Var;
                    } else if (yf1Var.I == uf1Var) {
                        yf1Var.I = null;
                    }
                    uf1Var.a(sadVar, i < b() + (-2), false, yf1Var.y);
                    break;
                }
                break;
            case 3:
                fa2 fa2Var = (fa2) obj;
                ga2 ga2Var = fa2Var.l3;
                int i3 = rc9Var.f;
                View view3 = rc9Var.a;
                if (i3 == 0) {
                    xi5 xi5Var = (xi5) view3;
                    bwe.h(ave.X5, fa2Var.r2, xi5Var);
                    xi5Var.setText(rf6.M0(ga2Var.u0 ? 2131752371 : 2131743057, null));
                    break;
                } else if (i3 == 1) {
                    sad sadVar2 = (sad) ga2Var.R.get(i - 1);
                    uf1 uf1Var2 = (uf1) view3;
                    if (uf1Var2.M) {
                        ga2Var.S = null;
                    }
                    uf1Var2.I = !ga2Var.u0;
                    uf1Var2.a(sadVar2, i < ga2Var.R.size(), false, 0L);
                    if (sadVar2 != null && sadVar2.editable) {
                        ga2Var.S = uf1Var2;
                        break;
                    }
                } else if (i3 == 2) {
                    ((hse) view3).setText(rf6.M0(ga2Var.u0 ? 2131752370 : 2131743056, null));
                    break;
                }
                break;
            case 4:
                p13 p13Var = (p13) obj;
                int i4 = rc9Var.f;
                View view4 = rc9Var.a;
                if (i4 != 3) {
                    if (i4 != 2) {
                        if (i4 == 1) {
                            ((hse) view4).setText(pm.J2(pm.S2(rf6.M0(2131742838, null), ave.F6, 0, new p92(this, (byte) 23), null), true, pm.M(1.0f), pm.M(1.0f)));
                            break;
                        }
                    } else {
                        xi5 xi5Var2 = (xi5) view4;
                        xi5Var2.setTextSize(15.0f);
                        xi5Var2.setPadding(0, 0, 0, pm.M(2.0f));
                        xi5Var2.setText(rf6.M0(2131742851, null).replace(":", ""));
                        break;
                    }
                } else {
                    bnc bncVar2 = (bnc) p13Var.S1.get(i - 3);
                    long G1 = z77.G1(bncVar2);
                    int i5 = p13Var.a;
                    if (G1 > 0) {
                        O0 = gg7.w1(i5).b2(Long.valueOf(G1));
                        str = rf6.M0(2131742757, null);
                    } else {
                        O0 = gg7.w1(i5).O0(Long.valueOf(-G1));
                        str = null;
                    }
                    tg5 tg5Var = (tg5) view4;
                    tg5Var.e(O0, null, str, i != b() + (-1));
                    tg5Var.c(bncVar2 == p13Var.X1, false);
                    break;
                }
                break;
            case 5:
                break;
            case 6:
                bb4 bb4Var = (bb4) obj;
                ArrayList arrayList2 = bb4Var.d;
                if (((za4) arrayList2.get(i)).a == 1) {
                    ab4 ab4Var = (ab4) rc9Var.a;
                    ab4Var.c.setColorFilter(new PorterDuffColorFilter(bb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    ab4Var.c.setImageDrawable(bb4Var.getContext().getDrawable(((za4) arrayList2.get(i)).b));
                    ab4Var.a.setText(((za4) arrayList2.get(i)).c);
                    ab4Var.b.setText(((za4) arrayList2.get(i)).d);
                    break;
                }
                break;
            case 7:
                zg4 zg4Var = (zg4) obj;
                ArrayList arrayList3 = zg4Var.f;
                oxb oxbVar = zg4Var.d;
                int i6 = rc9Var.f;
                View view5 = rc9Var.a;
                if (i6 != 0) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 != 4) {
                                if (i6 == 5) {
                                    sp4 sp4Var = (sp4) view5;
                                    if (sp4Var == zg4Var.S) {
                                        zg4Var.S = null;
                                    }
                                    if (i != zg4Var.M) {
                                        zg4Var.S = sp4Var;
                                        if (oxbVar != null && !arrayList3.isEmpty()) {
                                            zg4Var.r0(false);
                                            break;
                                        } else {
                                            sp4Var.b(rf6.M0(2131750676, null), false);
                                            sp4Var.a("", null);
                                            break;
                                        }
                                    } else {
                                        sp4Var.b(rf6.M0(2131748791, null), false);
                                        sp4Var.a("", null);
                                        break;
                                    }
                                }
                            } else {
                                tg5 tg5Var2 = (tg5) view5;
                                Long l2 = (Long) zg4Var.h.get(i - zg4Var.P);
                                long longValue = l2.longValue();
                                if (longValue >= 0) {
                                    s8d b2 = zg4Var.getMessagesController().b2(l2);
                                    str2 = b2 != null ? iif.r(b2) : null;
                                    str3 = null;
                                    iqbVar = b2;
                                } else {
                                    iqb O02 = zg4Var.getMessagesController().O0(Long.valueOf(-longValue));
                                    if (O02 != null) {
                                        String str8 = O02.title;
                                        if (O02.participants_count != 0) {
                                            boolean V = gd2.V(O02);
                                            int i7 = O02.participants_count;
                                            N0 = V ? rf6.H(',', "Subscribers", i7) : rf6.H(',', "Members", i7);
                                        } else {
                                            N0 = gd2.V(O02) ? rf6.N0("ChannelPublic") : rf6.N0("MegaPublic");
                                        }
                                        str3 = N0;
                                        str2 = str8;
                                        iqbVar = O02;
                                    } else {
                                        str2 = null;
                                        str3 = null;
                                        iqbVar = O02;
                                    }
                                }
                                if (arrayList3.contains(l2)) {
                                    tg5Var2.setForbiddenCheck(false);
                                    tg5Var2.c(zg4Var.e.contains(l2), false);
                                } else {
                                    tg5Var2.setForbiddenCheck(true);
                                    tg5Var2.c(false, false);
                                    if (iqbVar instanceof s8d) {
                                        str3 = ((s8d) iqbVar).bot ? rf6.M0(2131750694, null) : rf6.M0(2131750662, null);
                                    } else if (iqbVar instanceof iqb) {
                                        str3 = gd2.V(iqbVar) ? rf6.M0(2131750692, null) : rf6.M0(2131750681, null);
                                    }
                                }
                                tg5Var2.setTag(l2);
                                tg5Var2.d(iqbVar, str2, str3);
                                break;
                            }
                        } else {
                            yg4 yg4Var = (yg4) view5;
                            String str9 = oxbVar == null ? null : oxbVar.url;
                            TextView textView = yg4Var.n;
                            kpa kpaVar = yg4Var.c;
                            ImageView imageView = yg4Var.d;
                            ac acVar = yg4Var.f;
                            ac acVar2 = yg4Var.h;
                            yg4Var.s = str9;
                            if (str9 != null) {
                                if (str9.startsWith("http://")) {
                                    str9 = str9.substring(7);
                                }
                                if (str9.startsWith("https://")) {
                                    str9 = str9.substring(8);
                                }
                            }
                            kpaVar.l(str9, false);
                            if (yg4Var.w != (str9 != null ? 1 : 0)) {
                                ValueAnimator valueAnimator = yg4Var.x;
                                if (valueAnimator != null) {
                                    valueAnimator.cancel();
                                    yg4Var.x = null;
                                }
                                float f2 = str9 != null ? 1.0f : 0.0f;
                                yg4Var.w = f2;
                                sg4 sg4Var = yg4Var.e;
                                sg4Var.d = f2;
                                sg4Var.invalidate();
                                acVar.setAlpha(yg4Var.w);
                                acVar2.setAlpha(yg4Var.w);
                                imageView.setAlpha(yg4Var.w);
                                yg4Var.n.setAlpha(1.0f - yg4Var.w);
                                kpaVar.setAlpha(yg4Var.w);
                                yg4Var.b.setAlpha(1.0f - yg4Var.w);
                                if (str9 != null) {
                                    textView.setVisibility(8);
                                    imageView.setVisibility(0);
                                    acVar.setVisibility(0);
                                    acVar2.setVisibility(0);
                                    break;
                                } else {
                                    textView.setVisibility(0);
                                    imageView.setVisibility(8);
                                    acVar.setVisibility(8);
                                    acVar2.setVisibility(8);
                                    break;
                                }
                            }
                        }
                    } else {
                        hse hseVar = (hse) view5;
                        if (i != zg4Var.R) {
                            hseVar.setFixedSize(12);
                            break;
                        } else {
                            hseVar.setFixedSize(0);
                            if (oxbVar != null && !arrayList3.isEmpty()) {
                                hseVar.setText(rf6.M0(2131750670, null));
                                break;
                            } else {
                                hseVar.setText(rf6.M0(2131750669, null));
                                break;
                            }
                        }
                    }
                } else {
                    zg4Var.T = (og4) view5;
                    zg4Var.s0();
                    break;
                }
                break;
            case 8:
                hj4 hj4Var = (hj4) obj;
                if (rc9Var.f == 0) {
                    hh3 hh3Var = (hh3) rc9Var.a;
                    z77 z77Var = (z77) hj4Var.f.get(i);
                    hh3Var.R = hj4Var.t0;
                    hh3Var.b0(z77.E0(z77Var.k), z77Var, z77Var.k.date, false, false);
                    hh3Var.w2 = i != b() + (-1);
                    hh3Var.getViewTreeObserver().addOnPreDrawListener(new w32(this, hh3Var, z77Var, hh3Var.getMessage() != null && hh3Var.getMessage().j1() == z77Var.j1(), (byte) 1));
                    break;
                }
                break;
            case 9:
                ((zj4) rc9Var).v.setData((yj4) ((ak4) obj).i3.get(i));
                break;
            case 10:
                vp4 vp4Var = (vp4) obj;
                ArrayList arrayList4 = vp4Var.a2;
                e eVar = vp4Var.q1;
                int i8 = rc9Var.f;
                View view6 = rc9Var.a;
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 != 1) {
                            if (i8 == 0) {
                                vp4Var.h2 = (up4) view6;
                                vp4Var.Y0(false);
                                break;
                            }
                        } else {
                            hse hseVar2 = (hse) view6;
                            hseVar2.setForeground(ave.Y0(vp4Var.getContext(), R.drawable.greydivider, ave.V6));
                            if (i != vp4Var.r2 && i != vp4Var.j2 && arrayList4 != null && !arrayList4.isEmpty()) {
                                hseVar2.setFixedSize(0);
                                if (!vp4Var.V1) {
                                    hseVar2.setText(rf6.M0(2131750573, null));
                                    break;
                                } else {
                                    hseVar2.setText(rf6.M0(2131750572, null));
                                    break;
                                }
                            } else {
                                hseVar2.setFixedSize(12);
                                hseVar2.setText("");
                                break;
                            }
                        }
                    } else {
                        sp4 sp4Var2 = (sp4) view6;
                        if (i != vp4Var.o2) {
                            vp4Var.s2 = sp4Var2;
                            vp4Var.Z0();
                            break;
                        } else {
                            sp4Var2.b(rf6.M0(2131750580, null), false);
                            sp4Var2.a("", null);
                            break;
                        }
                    }
                } else {
                    tg5 tg5Var3 = (tg5) view6;
                    int i9 = vp4Var.l2;
                    if (i < i9 || i > vp4Var.m2) {
                        int i10 = vp4Var.p2;
                        if (i >= i10 && i <= vp4Var.q2 && (arrayList = vp4Var.d2) != null) {
                            bncVar = (bnc) arrayList.get(i - i10);
                        }
                        bncVar = null;
                    } else {
                        if (arrayList4 != null) {
                            bncVar = (bnc) arrayList4.get(i - i9);
                        }
                        bncVar = null;
                    }
                    if (bncVar != null) {
                        if (bncVar instanceof wnc) {
                            j = bncVar.user_id;
                            s8d b22 = eVar.getMessagesController().b2(Long.valueOf(bncVar.user_id));
                            str4 = iif.r(b22);
                            if (b22 == null || !b22.bot) {
                                str5 = rf6.M0(2131750662, null);
                                iqbVar4 = b22;
                            } else {
                                str5 = rf6.M0(2131750694, null);
                                iqbVar4 = b22;
                            }
                        } else {
                            if (bncVar instanceof unc) {
                                j = -bncVar.chat_id;
                                iqbVar3 = eVar.getMessagesController().O0(Long.valueOf(bncVar.chat_id));
                            } else if (bncVar instanceof snc) {
                                j = -bncVar.channel_id;
                                iqbVar3 = eVar.getMessagesController().O0(Long.valueOf(bncVar.channel_id));
                            }
                            str4 = null;
                            str5 = null;
                            iqbVar4 = iqbVar3;
                        }
                        j2 = j;
                        iqbVar2 = iqbVar4;
                        if (iqbVar2 instanceof iqb) {
                            iqb iqbVar5 = iqbVar2;
                            String str10 = iqbVar5.title;
                            if (iqbVar5.participants_count != 0) {
                                boolean V2 = gd2.V(iqbVar5);
                                int i11 = iqbVar5.participants_count;
                                str5 = V2 ? rf6.H(',', "Subscribers", i11) : rf6.H(',', "Members", i11);
                            } else {
                                str5 = gd2.V(iqbVar5) ? rf6.M0(2131752247, null) : rf6.M0(2131748244, null);
                            }
                            str4 = str10;
                        }
                        tg5Var3.setTag(Long.valueOf(j2));
                        checkBoxBase = tg5Var3.getCheckBox().getCheckBoxBase();
                        f = vp4Var.b2.contains(Long.valueOf(j2)) ? 0.5f : 1.0f;
                        if (checkBoxBase.h != f) {
                            checkBoxBase.h = f;
                            checkBoxBase.b();
                        }
                        tg5Var3.c(vp4Var.c2.contains(Long.valueOf(j2)), false);
                        tg5Var3.d(iqbVar2, str4, str5);
                        break;
                    }
                    iqbVar2 = null;
                    str4 = null;
                    str5 = null;
                    if (iqbVar2 instanceof iqb) {
                    }
                    tg5Var3.setTag(Long.valueOf(j2));
                    checkBoxBase = tg5Var3.getCheckBox().getCheckBoxBase();
                    if (vp4Var.b2.contains(Long.valueOf(j2))) {
                    }
                    if (checkBoxBase.h != f) {
                    }
                    tg5Var3.c(vp4Var.c2.contains(Long.valueOf(j2)), false);
                    tg5Var3.d(iqbVar2, str4, str5);
                }
                break;
            case 11:
                int i12 = rc9Var.f;
                View view7 = rc9Var.a;
                if (i12 != 2) {
                    if (i != 0) {
                        kz4 kz4Var = (kz4) ((nz4) obj).m1.get(i - 1);
                        lz4 lz4Var = (lz4) view7;
                        wf0 wf0Var = lz4Var.b;
                        TextView textView2 = lz4Var.f;
                        TextView textView3 = lz4Var.e;
                        gz4 gz4Var = lz4Var.a;
                        nz4 nz4Var = lz4Var.h;
                        byte b3 = nz4Var.k1;
                        int i13 = nz4.U1;
                        HashSet hashSet = nz4Var.n1;
                        gz4Var.setChecked(hashSet.contains(Long.valueOf(kz4Var.a)) || (b3 == 0 && hashSet.isEmpty() && !nz4Var.T1));
                        twc twcVar = kz4Var.f;
                        bd bdVar = lz4Var.c;
                        if (twcVar != null) {
                            bdVar.setVisibility(0);
                            wf0Var.setVisibility(8);
                            bdVar.d = kz4Var.f;
                            ((Paint) bdVar.b).setShader(null);
                            bdVar.invalidate();
                        } else {
                            bdVar.setVisibility(8);
                            wf0Var.setVisibility(0);
                            TLRPC.Document document = kz4Var.e;
                            if (document != null) {
                                wf0Var.k(tq5.c(document), "56_56_firstframe", tq5.d(le4.y(document.thumbs, pm.M(56.0f), false, null, false), document), "56_56", lr3.f(document, ave.U6, 0.3f, null), document);
                            } else {
                                wf0Var.c();
                            }
                        }
                        String str11 = kz4Var.b;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str11 != null ? str11 : "");
                        if (kz4Var.c >= 0 && b3 != 0 && b3 != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(kz4Var.c));
                            spannableStringBuilder.setSpan(new xef(pm.o()), length, spannableStringBuilder.length(), 33);
                        }
                        lz4Var.d.setText(spannableStringBuilder);
                        if (b3 == 0 && kz4Var.k) {
                            textView3.setVisibility(0);
                            textView3.setText(rf6.M0(2131749972, null).toUpperCase());
                            textView3.setTypeface(pm.o());
                            textView3.setTextColor(ave.u0(ave.Bi, nz4Var.K0));
                            textView3.setBackground(ave.Z(pm.M(4.4f), ave.u0(ave.xi, nz4Var.K0)));
                            textView3.setTranslationY(pm.M(1.0f));
                        } else if (b3 != 1 || TextUtils.isEmpty(kz4Var.g)) {
                            textView3.setVisibility(8);
                        } else {
                            textView3.setTypeface(null);
                            textView3.setTranslationY(0.0f);
                            textView3.setVisibility(0);
                            textView3.setText(kz4Var.g);
                            Integer num = kz4Var.h;
                            int intValue = num != null ? num.intValue() : ave.u0(ave.C6, nz4Var.K0);
                            textView3.setTextColor(intValue);
                            textView3.setBackground(ave.Z(pm.M(7.0f), ave.q1(kz4Var.h != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (b3 != 0) {
                            textView2.setVisibility(8);
                            break;
                        } else {
                            textView2.setVisibility(0);
                            double d = kz4Var.i;
                            if (d < 0.0d) {
                                textView2.setText("—");
                                textView2.setAlpha(0.5f);
                                break;
                            } else {
                                if (d >= 100.0d) {
                                    l = rf6.E(Math.round(d), ',');
                                } else {
                                    double round = Math.round(d * 10.0d) / 10.0d;
                                    l = round == Math.floor(round) ? Long.toString((long) round) : Double.toString(round);
                                }
                                textView2.setText(l);
                                textView2.setAlpha(1.0f);
                                break;
                            }
                        }
                    } else {
                        mz4 mz4Var = (mz4) view7;
                        gz4 gz4Var2 = mz4Var.a;
                        nz4 nz4Var2 = mz4Var.c;
                        int i14 = nz4.U1;
                        gz4Var2.setChecked(nz4Var2.y0());
                        break;
                    }
                } else {
                    view7.requestLayout();
                    break;
                }
                break;
            case 12:
                z76 z76Var = (z76) obj;
                int i15 = z76Var.b2;
                HashSet hashSet2 = z76Var.s2;
                int i16 = rc9Var.f;
                View view8 = rc9Var.a;
                if (i16 == 1) {
                    iqb iqbVar6 = (iqb) z76Var.c2.get(i - z76Var.i2);
                    nb nbVar = (nb) view8;
                    iqb currentChannel = nbVar.getCurrentChannel();
                    nbVar.a(false, iqbVar6);
                    nbVar.r.a(hashSet2.contains(iqbVar6), currentChannel == iqbVar6);
                    break;
                } else if (i16 == 9) {
                    int i17 = i - z76Var.n2;
                    ArrayList arrayList5 = z76Var.o2;
                    if (arrayList5 != null && i17 >= 0 && i17 < arrayList5.size()) {
                        u76 u76Var = (u76) view8;
                        t76 t76Var = (t76) z76Var.o2.get(i17);
                        xp0 xp0Var = u76Var.c;
                        ImageView imageView2 = u76Var.a;
                        kpa kpaVar2 = u76Var.b;
                        if (!(t76Var instanceof s76)) {
                            if (t76Var != null) {
                                u76Var.f = null;
                                u76Var.e = t76Var;
                                imageView2.setVisibility(0);
                                imageView2.setImageResource(u76Var.e.a);
                                kpaVar2.setVisibility(0);
                                t76 t76Var2 = u76Var.e;
                                if (t76Var2.d != null) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(u76Var.e.d);
                                    sb.append("_");
                                    int i18 = u76Var.e.e;
                                    rf6.D0();
                                    sb.append(rf6.f1(rf6.D0().A.a(i18)));
                                    String N02 = rf6.N0(sb.toString());
                                    if (N02.startsWith("LOC_ERR")) {
                                        N02 = rf6.N0(u76Var.e.d + "_other");
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(N02);
                                    int indexOf = N02.indexOf("%d");
                                    SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                    if (indexOf >= 0) {
                                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(N02);
                                        SpannableString spannableString = new SpannableString(loa.l(new StringBuilder(), u76Var.e.e, ""));
                                        spannableString.setSpan(new xef(pm.o()), 0, spannableString.length(), 33);
                                        spannableStringBuilder4.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                                        spannableStringBuilder3 = spannableStringBuilder4;
                                    }
                                    kpaVar2.l(spannableStringBuilder3, false);
                                } else {
                                    String M0 = rf6.M0(t76Var2.b, null);
                                    if (u76Var.e.c != null) {
                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(M0);
                                        int indexOf2 = M0.indexOf("%s");
                                        SpannableStringBuilder spannableStringBuilder6 = spannableStringBuilder5;
                                        if (indexOf2 >= 0) {
                                            SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder(M0);
                                            SpannableString spannableString2 = new SpannableString(u76Var.e.c);
                                            spannableString2.setSpan(new xef(pm.o()), 0, spannableString2.length(), 33);
                                            spannableStringBuilder7.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                                            spannableStringBuilder6 = spannableStringBuilder7;
                                        }
                                        kpaVar2.l(spannableStringBuilder6, false);
                                    } else {
                                        kpaVar2.l(M0, false);
                                    }
                                }
                                xp0Var.setVisibility(8);
                                break;
                            }
                        } else {
                            u76Var.f = (s76) t76Var;
                            u76Var.e = null;
                            imageView2.setVisibility(8);
                            kpaVar2.setVisibility(8);
                            xp0Var.setVisibility(0);
                            kpa kpaVar3 = u76Var.d;
                            s76 s76Var = u76Var.f;
                            kpaVar3.l(rf6.G(s76Var.g, s76Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
                            break;
                        }
                    }
                } else if (i16 == 3) {
                    xi5 xi5Var3 = (xi5) view8;
                    if (i15 != 11 && i15 != 34) {
                        if (i15 != 2) {
                            xi5Var3.setText(rf6.M0(2131748669, null));
                            break;
                        } else {
                            xi5Var3.setText(rf6.M0(2131742100, null));
                            break;
                        }
                    } else if (!z76Var.S1) {
                        if (z76Var.v2.size() != 1) {
                            xi5Var3.setText(rf6.M0(2131752329, null));
                            break;
                        } else {
                            xi5Var3.setText(rf6.M0(2131752330, null));
                            break;
                        }
                    } else {
                        xi5Var3.setText(rf6.M0(2131752333, null));
                        break;
                    }
                } else if (i16 == 4) {
                    tg5 tg5Var4 = (tg5) view8;
                    if (i15 != 5) {
                        if (i15 == 11 || i15 == 34) {
                            s8d s8dVar = (s8d) z76Var.v2.get(i - z76Var.i2);
                            ArrayList arrayList6 = z76Var.w2;
                            boolean z = arrayList6 != null && arrayList6.contains(Long.valueOf(s8dVar.id));
                            qrc qrcVar = z ? new qrc() : null;
                            tg5Var4.V = true;
                            tg5Var4.U = qrcVar;
                            tg5Var4.g();
                            tg5Var4.e(s8dVar, uv2.m(0, s8dVar.first_name, s8dVar.last_name), z ? rf6.M0(2131748768, null) : rf6.d0(z76Var.a, s8dVar, null, null), ((float) i) != ((float) z76Var.j2) - 1.0f);
                            tg5Var4.c(hashSet2.contains(s8dVar), false);
                            break;
                        }
                    } else {
                        iqb iqbVar7 = (iqb) z76Var.t2.get(i - z76Var.i2);
                        tg5Var4.e(iqbVar7, iqbVar7.title, (String) z76Var.u2.get(i - z76Var.i2), ((float) i) != ((float) z76Var.j2) - 1.0f);
                        tg5Var4.c(hashSet2.contains(iqbVar7), false);
                        break;
                    }
                }
                break;
            case 13:
                i47 i47Var = (i47) obj;
                ArrayList arrayList7 = i47Var.c;
                int i19 = rc9Var.f;
                View view9 = rc9Var.a;
                if (i19 != 0) {
                    if (i19 == 2) {
                        view9.requestLayout();
                        break;
                    }
                } else {
                    h47 h47Var = (h47) view9;
                    int i20 = i - (!i47Var.B ? 1 : 0);
                    LongSparseArray longSparseArray = i47Var.d;
                    csb csbVar = (csb) arrayList7.get(i20);
                    boolean z2 = i20 != arrayList7.size() - 1 || i47Var.x;
                    kpa kpaVar4 = h47Var.d;
                    h47Var.e = csbVar;
                    h47Var.f = z2;
                    h47Var.setWillNotDraw(!z2);
                    s8d s8dVar2 = (s8d) longSparseArray.get(csbVar.user_id);
                    nd0 nd0Var = h47Var.a;
                    nd0Var.p(s8dVar2);
                    h47Var.b.g(s8dVar2, nd0Var);
                    h47Var.c.l(iif.r(s8dVar2), false);
                    String s = rf6.s(csbVar.date, false);
                    if (!csbVar.via_chatlist) {
                        long j4 = csbVar.approved_by;
                        if (j4 != 0) {
                            s8d s8dVar3 = (s8d) longSparseArray.get(j4);
                            if (s8dVar3 == null) {
                                kpaVar4.l("", false);
                                break;
                            } else {
                                kpaVar4.l(rf6.a0("AddedBy", null, 2131754354, iif.k(s8dVar3, true), s), false);
                                break;
                            }
                        } else {
                            kpaVar4.l(rf6.a0("RequestedToJoinAt", null, 2131745689, s), false);
                            break;
                        }
                    } else {
                        kpaVar4.l(rf6.M0(2131748711, null), false);
                        break;
                    }
                }
                break;
            case 14:
                g97 g97Var = (g97) obj;
                ((f97) rc9Var.a).a((TLObject) g97Var.c.get(i), ((Integer) g97Var.b.get(i)).intValue(), false);
                break;
            case 15:
                ov7 ov7Var = (ov7) obj;
                wue wueVar = ov7Var.f;
                int i21 = rc9Var.f;
                View view10 = rc9Var.a;
                if (i21 == 0) {
                    nv7 nv7Var = (nv7) view10;
                    int i22 = ov7Var.H;
                    if (i >= i22 && i < ov7Var.I) {
                        mv7Var = (mv7) ov7Var.b.get(i - i22);
                    }
                    int i23 = ov7Var.n;
                    if (i >= i23 && i < ov7Var.r) {
                        mv7Var = (mv7) ov7Var.a.get(i - i23);
                    }
                    if (mv7Var != null) {
                        boolean z3 = nv7Var.e == mv7Var;
                        boolean z4 = mv7Var == ov7Var.K;
                        boolean z5 = ov7Var.M.get(mv7Var.c) != null;
                        nv7Var.e = mv7Var;
                        nv7Var.a.setText(mv7Var.f);
                        nv7Var.d = i != ov7Var.I - 1;
                        nv7Var.b.a(z4, z3);
                        nv7Var.c.a(z5, z3);
                        break;
                    }
                } else if (i21 == 1) {
                    xi5 xi5Var4 = (xi5) view10;
                    if (i != 0) {
                        if (i == ov7Var.y) {
                            xi5Var4.setText(rf6.M0(2131743702, null));
                            break;
                        }
                    } else {
                        xi5Var4.setText(rf6.M0(2131743624, null));
                        break;
                    }
                } else if (i21 == 2) {
                    n23 n23Var = (n23) view10;
                    Drawable drawable = n23Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = n23Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i24 = ave.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    bwe.x(n23Var, drawable, i24, wueVar, mode);
                    bwe.x(n23Var, drawable2, ave.e7, wueVar, mode);
                    in2 in2Var = new in2(drawable, drawable2);
                    n23Var.a.l(rf6.M0(2131743216, null), false);
                    n23Var.b.setImageDrawable(in2Var);
                    n23Var.c = false;
                    break;
                }
                break;
            case 16:
                View view11 = rc9Var.a;
                sq8 sq8Var = (sq8) obj;
                int i25 = sq8Var.d2;
                if (i >= i25 && i < sq8Var.e2) {
                    ((hq8) view11).a((ar8) sq8Var.R1.get(i - i25), i != sq8Var.e2 - 1);
                    break;
                } else if (i >= sq8Var.b2 && i < sq8Var.c2) {
                    sq8Var.X0(view11);
                    break;
                }
                break;
            case 17:
                H(rc9Var, i);
                break;
            case 18:
                I(rc9Var, i);
                break;
            case 19:
                J(rc9Var, i);
                break;
            case 20:
                int[] iArr = ((zxa) obj).R2;
                int length2 = (iArr.length - 1) - i;
                ty0 ty0Var = (ty0) rc9Var.a;
                int i26 = iArr[length2];
                if (ty0Var.a != i26) {
                    ty0Var.a = i26;
                    ty0Var.requestLayout();
                    break;
                }
                break;
            case 21:
                K(rc9Var, i);
                break;
            case 22:
                L(rc9Var, i);
                break;
            case 23:
                M(rc9Var, i);
                break;
            default:
                ((f5g) rc9Var.a).a = WallpapersListActivity.m0[i];
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:148:0x0490. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v51, types: [zm4] */
    /* JADX WARN: Type inference failed for: r0v52, types: [qa5] */
    /* JADX WARN: Type inference failed for: r1v18, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    /* JADX WARN: Type inference failed for: r1v64, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v71, types: [android.view.View, yl2, zm4] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        FrameLayout frameLayout;
        wue wueVar;
        String a0;
        View view2;
        View view3;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        cn3 cn3Var;
        View view4;
        View sp4Var;
        View nbVar;
        int i2;
        FrameLayout frameLayout4;
        View view5;
        View view6;
        View view7;
        b72 b72Var;
        View view8;
        View view9;
        View view10;
        byte b = this.c;
        int i3 = -1;
        byte b2 = 3;
        final byte b3 = 2;
        final byte b4 = 0;
        final byte b5 = 1;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                dd ddVar = (dd) obj;
                int q1 = ave.q1(0.5f, ave.u0(ave.y8, ddVar.d));
                int i4 = 55;
                if (i == 0) {
                    view = new cd(ddVar, context);
                } else if (i == 1) {
                    view = new bd(ddVar, context);
                } else if (i == 3) {
                    TextView k = dd8.k(context, 1, 13.0f);
                    k.setTypeface(pm.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    k.setGravity((rf6.a0 ? 5 : 3) | 80);
                    k.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(3.0f));
                    i4 = 26;
                    view = k;
                } else {
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    textView.setTextColor(q1);
                    textView.setGravity((rf6.a0 ? 5 : 3) | 16);
                    textView.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                    textView.setText(rf6.M0(2131754270, null));
                    i4 = 48;
                    view = textView;
                }
                view.setLayoutParams(new dc9(-1, i == 0 ? -2 : pm.M(i4)));
                return new bb9(view);
            case 1:
                return new bb9(((uy0) obj).R1);
            case 2:
                yf1 yf1Var = (yf1) obj;
                if (i == 0) {
                    return new bb9(new xi5(yf1Var.getParentActivity()));
                }
                if (i == 1) {
                    xf1 xf1Var = new xf1(yf1Var, yf1Var.getParentActivity());
                    xf1Var.setTag(-33024);
                    return new bb9(xf1Var);
                }
                if (i == 2) {
                    return new bb9(new hse(yf1Var.getParentActivity()));
                }
                if (i == 3) {
                    return new bb9(new sf1(yf1Var, yf1Var.getParentActivity()));
                }
                if (i != 4) {
                    return null;
                }
                return new bb9(new rf1(this, yf1Var.getParentActivity(), yf1Var.getResourceProvider()));
            case 3:
                fa2 fa2Var = (fa2) obj;
                wue wueVar2 = fa2Var.r2;
                if (i == 0) {
                    return new bb9(new xi5(fa2Var.getContext(), wueVar2));
                }
                if (i == 1) {
                    return new bb9(new rf1(this, fa2Var.getContext(), wueVar2));
                }
                if (i != 2) {
                    return null;
                }
                return new bb9(new hse(12, wueVar2, fa2Var.getContext()));
            case 4:
                p13 p13Var = (p13) obj;
                Context context2 = viewGroup.getContext();
                if (i == 1) {
                    hse hseVar = new hse(context2);
                    bwe.h(ave.U6, p13Var.K0, hseVar);
                    hseVar.setTopPadding(17);
                    hseVar.setBottomPadding(17);
                    frameLayout = hseVar;
                } else if (i == 2) {
                    frameLayout = new xi5(context2, 22);
                } else if (i != 3) {
                    boolean z = p13Var.V1;
                    ?? t1Var = new t1((byte) 7, context2, false ? 1 : 0);
                    t1Var.setOrientation(1);
                    d79 d79Var = new d79(context2);
                    d79Var.setAutoRepeat(true);
                    d79Var.f(R.raw.utyan_schedule, ws7.w1, ws7.w1, null);
                    d79Var.d();
                    t1Var.addView(d79Var, g2i.t(ws7.w1, ws7.w1, 49, 0, 24, 0, 0));
                    TextView textView2 = new TextView(context2);
                    textView2.setTypeface(pm.o());
                    if (z) {
                        wueVar = null;
                        a0 = rf6.a0(null, null, 2131744321, new Object[0]);
                    } else {
                        wueVar = null;
                        a0 = rf6.a0(null, null, 2131744318, new Object[0]);
                    }
                    textView2.setText(a0);
                    textView2.setTextSize(1, 20.0f);
                    bwe.X(textView2, ave.A6, wueVar);
                    t1Var.addView(textView2, g2i.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setGravity(1);
                    bwe.X(textView3, ave.d5, null);
                    textView3.setText(z ? rf6.a0(null, null, 2131742866, new Object[0]) : rf6.a0(null, null, 2131742741, new Object[0]));
                    textView3.setLineSpacing(textView3.getLineSpacingExtra(), textView3.getLineSpacingMultiplier() * 1.1f);
                    t1Var.addView(textView3, g2i.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout = t1Var;
                } else {
                    frameLayout = new tg5(context2, 1, 0, false);
                }
                frameLayout.setLayoutParams(new dc9(-1, -2));
                return new bb9(frameLayout);
            case 5:
                xg3 xg3Var = (xg3) obj;
                if (i == 0) {
                    view2 = xg3Var.X1;
                } else if (i == 2) {
                    View view11 = xg3Var.Y1;
                    dc9 dc9Var = new dc9(-1, -2);
                    int i5 = xg3Var.v0;
                    ((ViewGroup.MarginLayoutParams) dc9Var).leftMargin = i5;
                    ((ViewGroup.MarginLayoutParams) dc9Var).rightMargin = i5;
                    view11.setLayoutParams(dc9Var);
                    view2 = view11;
                } else {
                    hse hseVar2 = new hse(viewGroup.getContext());
                    hseVar2.setFixedSize(12);
                    int i6 = ave.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(ave.v0(null, i6, false));
                    bwe.x(hseVar2, colorDrawable, i6, null, PorterDuff.Mode.SRC_IN);
                    in2 in2Var = new in2(colorDrawable, ave.Y0(viewGroup.getContext(), R.drawable.greydivider_bottom, ave.V6));
                    in2Var.x = true;
                    hseVar2.setBackgroundDrawable(in2Var);
                    view2 = hseVar2;
                }
                return new bb9(view2);
            case 6:
                bb4 bb4Var = (bb4) obj;
                wue wueVar3 = bb4Var.a;
                if (i == 0) {
                    view3 = new i51(bb4Var, bb4Var.getContext());
                } else if (i == 2) {
                    view3 = new gm4(bb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context3 = bb4Var.getContext();
                    ab4 ab4Var = new ab4(context3);
                    ImageView imageView = new ImageView(context3);
                    ab4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ab4Var.addView(imageView, g2i.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView4 = new TextView(context3);
                    ab4Var.a = textView4;
                    textView4.setTypeface(pm.o());
                    bwe.X(textView4, ave.A6, wueVar3);
                    textView4.setTextSize(1, 14.0f);
                    ab4Var.addView(textView4, g2i.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView5 = new TextView(context3);
                    ab4Var.b = textView5;
                    bwe.X(textView5, ave.s6, wueVar3);
                    textView5.setTextSize(1, 14.0f);
                    ab4Var.addView(textView5, g2i.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view3 = ab4Var;
                }
                return zo6.j(view3, view3, -1, -2);
            case 7:
                zg4 zg4Var = (zg4) obj;
                if (i != 0) {
                    if (i == 2) {
                        frameLayout2 = new hse(zg4Var.getParentActivity());
                    } else if (i == 3) {
                        yg4 yg4Var = new yg4(this, zg4Var.getParentActivity(), zg4Var);
                        yg4Var.setLayoutParams(new dc9(-1, -2));
                        bwe.h(ave.X5, null, yg4Var);
                        frameLayout2 = yg4Var;
                    } else if (i == 4) {
                        tg5 tg5Var = new tg5(zg4Var.getParentActivity(), 1, 0, false);
                        bwe.h(ave.X5, null, tg5Var);
                        frameLayout3 = tg5Var;
                    } else if (i == 5) {
                        sp4 sp4Var2 = new sp4(zg4Var.getParentActivity());
                        bwe.h(ave.X5, null, sp4Var2);
                        frameLayout3 = sp4Var2;
                    } else {
                        frameLayout2 = null;
                    }
                    return new bb9(frameLayout2);
                }
                Activity parentActivity = zg4Var.getParentActivity();
                og4 og4Var = new og4(parentActivity);
                d79 d79Var2 = new d79(parentActivity);
                d79Var2.f(R.raw.folder_share, 90, 90, null);
                d79Var2.setScaleType(ImageView.ScaleType.CENTER);
                d79Var2.d();
                d79Var2.setImportantForAccessibility(2);
                og4Var.addView(d79Var2, g2i.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                ysa ysaVar = new ysa(parentActivity);
                og4Var.a = ysaVar;
                bwe.X(ysaVar, ave.v6, null);
                ysaVar.setTextSize(1, 14.0f);
                ysaVar.setGravity(17);
                ysaVar.setLines(2);
                og4Var.addView(ysaVar, g2i.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                frameLayout3 = og4Var;
                frameLayout2 = frameLayout3;
                return new bb9(frameLayout2);
            case 8:
                if (i == 0) {
                    cn3Var = new cn3((byte) 1, viewGroup.getContext(), true ? 1 : 0);
                } else if (i != 3) {
                    ?? qa5Var = new qa5(viewGroup.getContext(), null);
                    qa5Var.setText(rf6.M0(2131745285, null));
                    cn3Var = qa5Var;
                } else {
                    ?? zm4Var = new zm4(viewGroup.getContext(), null);
                    zm4Var.setIsSingleCell(true);
                    zm4Var.setViewType(1);
                    cn3Var = zm4Var;
                }
                return zo6.j(cn3Var, cn3Var, -1, -2);
            case 9:
                xj4 xj4Var = new xj4(viewGroup.getContext(), ((ak4) obj).r2);
                zj4 zj4Var = new zj4(xj4Var);
                zj4Var.v = xj4Var;
                xj4Var.setLayoutParams(new dc9(-2, pm.M(30.0f)));
                return zj4Var;
            case 10:
                vp4 vp4Var = (vp4) obj;
                if (i == 0) {
                    up4 up4Var = new up4(vp4Var, vp4Var.getContext(), (vp4Var.T1 instanceof rhd) || vp4Var.U1 != null, vp4Var.Z1, vp4Var.X1, vp4Var.Y1);
                    vp4Var.h2 = up4Var;
                    view4 = up4Var;
                } else {
                    if (i == 1) {
                        sp4Var = new hse(vp4Var.getContext());
                        bwe.h(ave.U6, null, sp4Var);
                    } else if (i == 2) {
                        sp4Var = new tg5(vp4Var.getContext(), 1, 0, false);
                        bwe.h(ave.X5, null, sp4Var);
                    } else if (i == 3) {
                        sp4Var = new sp4(vp4Var.getContext());
                        bwe.h(ave.X5, null, sp4Var);
                    } else {
                        view4 = null;
                    }
                    view4 = sp4Var;
                }
                return new bb9(view4);
            case 11:
                nz4 nz4Var = (nz4) obj;
                if (i == 2) {
                    jz4 jz4Var = new jz4(nz4Var, viewGroup.getContext());
                    jz4Var.setLayoutParams(new dc9(-1, -2));
                    return new bb9(jz4Var);
                }
                View mz4Var = i == 0 ? new mz4(nz4Var, viewGroup.getContext()) : new lz4(nz4Var, viewGroup.getContext());
                mz4Var.setLayoutParams(new dc9(-1, pm.M(44.0f)));
                return new bb9(mz4Var);
            case 12:
                z76 z76Var = (z76) obj;
                Context context4 = viewGroup.getContext();
                switch (i) {
                    case 1:
                        nbVar = new nb(context4, new i6(this, (byte) 8), true, 9);
                        i2 = -2;
                        i3 = -1;
                        view5 = nbVar;
                        break;
                    case 2:
                        int i7 = ave.U6;
                        View igaVar = new iga(context4, ave.u0(i7, z76Var.K0), 0);
                        bwe.h(i7, z76Var.K0, igaVar);
                        nbVar = igaVar;
                        i2 = -2;
                        i3 = -1;
                        view5 = nbVar;
                        break;
                    case 3:
                        View xi5Var = new xi5(context4);
                        xi5Var.setPadding(0, 0, 0, pm.M(8.0f));
                        nbVar = xi5Var;
                        i2 = -2;
                        i3 = -1;
                        view5 = nbVar;
                        break;
                    case 4:
                        View tg5Var2 = new tg5(1, 0, z76Var.K0, context4, false, false);
                        int i8 = z76Var.v0;
                        tg5Var2.setPadding(i8, 0, i8, 0);
                        nbVar = tg5Var2;
                        i2 = -2;
                        i3 = -1;
                        view5 = nbVar;
                        break;
                    case 5:
                        zm4 zm4Var2 = new zm4(context4, null);
                        zm4Var2.setViewType(z76Var.b2 == 2 ? (byte) 22 : (byte) 21);
                        zm4Var2.setIsSingleCell(true);
                        zm4Var2.setIgnoreHeightCheck(true);
                        zm4Var2.setItemsCount(10);
                        nbVar = zm4Var2;
                        i2 = -2;
                        i3 = -1;
                        view5 = nbVar;
                        break;
                    case 6:
                        nbVar = new b72(z76Var.getContext(), (byte) 12);
                        i2 = -2;
                        i3 = -1;
                        view5 = nbVar;
                        break;
                    case 7:
                        FrameLayout frameLayout5 = new FrameLayout(z76Var.getContext());
                        frameLayout5.setPadding(pm.M(6.0f) + z76Var.v0, 0, pm.M(6.0f) + z76Var.v0, 0);
                        TextView textView6 = new TextView(context4);
                        if (z76Var.K2 == null && gd2.N(z76Var.a1())) {
                            z76Var.K2 = new zv5(this, (byte) 7);
                        }
                        textView6.setPadding(pm.M(18.0f), pm.M(13.0f), pm.M(z76Var.K2 == null ? 18.0f : 50.0f), pm.M(13.0f));
                        textView6.setTextSize(1, 16.0f);
                        textView6.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                        textView6.setSingleLine(true);
                        frameLayout5.addView(textView6, g2i.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                        int M = pm.M(8.0f);
                        int i9 = ave.Y6;
                        int u0 = ave.u0(i9, z76Var.K0);
                        int i10 = ave.c6;
                        int p = en2.p(ave.u0(i10, z76Var.K0), 76);
                        rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
                        xve M2 = bwe.M(i9);
                        xve g = bwe.g(i10, 76);
                        wue wueVar4 = z76Var.K0;
                        textView6.setBackground(h0);
                        bwe.j(textView6, h0, M2, g, wueVar4);
                        bwe.X(textView6, ave.A6, z76Var.K0);
                        textView6.setOnClickListener(new View.OnClickListener(this) { // from class: r76
                            public final /* synthetic */ xc b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view12) {
                                byte b6 = b3;
                                xc xcVar = this.b;
                                switch (b6) {
                                    case 0:
                                        z76 z76Var2 = (z76) xcVar.d;
                                        uo0.y0(z76Var2.q1, z76Var2.K0, z76Var2.U1, null);
                                        break;
                                    case 1:
                                        z76 z76Var3 = (z76) xcVar.d;
                                        pm.g(z76Var3.X0());
                                        z76Var3.dismiss();
                                        break;
                                    case 2:
                                        pm.g(((z76) xcVar.d).X0());
                                        break;
                                    default:
                                        z76 z76Var4 = (z76) xcVar.d;
                                        z76Var4.K2.run();
                                        z76Var4.dismiss();
                                        break;
                                }
                            }
                        });
                        if (z76Var.K2 != null) {
                            ImageView imageView2 = new ImageView(z76Var.getContext());
                            imageView2.setImageResource(R.drawable.msg_stats);
                            bwe.s(imageView2, ave.d5, z76Var.K0, PorterDuff.Mode.SRC_ATOP);
                            imageView2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                            int M3 = pm.M(20.0f);
                            int p2 = en2.p(ave.u0(i10, z76Var.K0), 76);
                            rq9 h02 = ave.h0(M3, M3, M3, M3, 0, p2, p2);
                            xve g2 = bwe.g(i10, 76);
                            wue wueVar5 = z76Var.K0;
                            imageView2.setBackground(h02);
                            bwe.j(imageView2, h02, null, g2, wueVar5);
                            frameLayout5.addView(imageView2, g2i.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                            final byte b6 = 3;
                            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: r76
                                public final /* synthetic */ xc b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view12) {
                                    byte b62 = b6;
                                    xc xcVar = this.b;
                                    switch (b62) {
                                        case 0:
                                            z76 z76Var2 = (z76) xcVar.d;
                                            uo0.y0(z76Var2.q1, z76Var2.K0, z76Var2.U1, null);
                                            break;
                                        case 1:
                                            z76 z76Var3 = (z76) xcVar.d;
                                            pm.g(z76Var3.X0());
                                            z76Var3.dismiss();
                                            break;
                                        case 2:
                                            pm.g(((z76) xcVar.d).X0());
                                            break;
                                        default:
                                            z76 z76Var4 = (z76) xcVar.d;
                                            z76Var4.K2.run();
                                            z76Var4.dismiss();
                                            break;
                                    }
                                }
                            });
                        }
                        textView6.setText(z76Var.X0());
                        textView6.setGravity(17);
                        frameLayout4 = frameLayout5;
                        nbVar = frameLayout4;
                        i2 = -2;
                        i3 = -1;
                        view5 = nbVar;
                        break;
                    case 8:
                        ?? linearLayout = new LinearLayout(context4);
                        linearLayout.setPadding(pm.M(6.0f) + z76Var.v0, 0, pm.M(6.0f) + z76Var.v0, 0);
                        linearLayout.setOrientation(1);
                        ul6 ul6Var = new ul6(context4);
                        aa6 aa6Var = new aa6(context4, null);
                        SpannableStringBuilder X2 = pm.X2(rf6.M0(z76Var.e1() ? 2131753144 : 2131753145, null));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131753143, null));
                        spannableStringBuilder.setSpan(new g41(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = z76Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                        int i11 = ave.Rc;
                        mutate.setColorFilter(new PorterDuffColorFilter(i11, PorterDuff.Mode.SRC_IN));
                        fn2 fn2Var = new fn2(0, mutate);
                        fn2Var.a(i11);
                        fn2Var.c(pm.M(18.0f));
                        fn2Var.I = pm.M(11.0f);
                        fn2Var.r = -pm.M(5.0f);
                        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                        aa6Var.setText(TextUtils.concat(X2, " ", pm.L2(spannableStringBuilder, spannableString, ">")));
                        aa6Var.setTextSize(1, 14.0f);
                        aa6Var.setLineSpacing(pm.M(3.0f), 1.0f);
                        wue wueVar6 = z76Var.K0;
                        if (wueVar6 instanceof j63) {
                            bwe.X(aa6Var, ave.s6, wueVar6);
                        } else {
                            bwe.X(aa6Var, ave.A6, wueVar6);
                        }
                        final byte b7 = 1;
                        aa6Var.setGravity(1);
                        final boolean z2 = false ? 1 : 0;
                        aa6Var.setOnClickListener(new View.OnClickListener(this) { // from class: r76
                            public final /* synthetic */ xc b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view12) {
                                byte b62 = z2;
                                xc xcVar = this.b;
                                switch (b62) {
                                    case 0:
                                        z76 z76Var2 = (z76) xcVar.d;
                                        uo0.y0(z76Var2.q1, z76Var2.K0, z76Var2.U1, null);
                                        break;
                                    case 1:
                                        z76 z76Var3 = (z76) xcVar.d;
                                        pm.g(z76Var3.X0());
                                        z76Var3.dismiss();
                                        break;
                                    case 2:
                                        pm.g(((z76) xcVar.d).X0());
                                        break;
                                    default:
                                        z76 z76Var4 = (z76) xcVar.d;
                                        z76Var4.K2.run();
                                        z76Var4.dismiss();
                                        break;
                                }
                            }
                        });
                        ul6Var.setOnClickListener(new c15(aa6Var, (byte) 23));
                        if (z76Var.f1()) {
                            k61 k61Var = new k61(z76Var.K0, context4, true);
                            k61Var.i(rf6.M0(2131751690, null), false, true);
                            k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: r76
                                public final /* synthetic */ xc b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view12) {
                                    byte b62 = b7;
                                    xc xcVar = this.b;
                                    switch (b62) {
                                        case 0:
                                            z76 z76Var2 = (z76) xcVar.d;
                                            uo0.y0(z76Var2.q1, z76Var2.K0, z76Var2.U1, null);
                                            break;
                                        case 1:
                                            z76 z76Var3 = (z76) xcVar.d;
                                            pm.g(z76Var3.X0());
                                            z76Var3.dismiss();
                                            break;
                                        case 2:
                                            pm.g(((z76) xcVar.d).X0());
                                            break;
                                        default:
                                            z76 z76Var4 = (z76) xcVar.d;
                                            z76Var4.K2.run();
                                            z76Var4.dismiss();
                                            break;
                                    }
                                }
                            });
                            LinearLayout linearLayout2 = new LinearLayout(context4);
                            linearLayout2.addView(z76Var.A2, g2i.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                            linearLayout2.addView(k61Var, g2i.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                            linearLayout.addView(linearLayout2, g2i.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                        } else {
                            linearLayout.addView(z76Var.z2, g2i.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                        }
                        linearLayout.addView(ul6Var, g2i.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                        linearLayout.addView(aa6Var, g2i.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                        frameLayout4 = linearLayout;
                        nbVar = frameLayout4;
                        i2 = -2;
                        i3 = -1;
                        view5 = nbVar;
                        break;
                    case 9:
                        view6 = new u76(z76Var, context4, z76Var.K0);
                        i2 = -2;
                        view5 = view6;
                        break;
                    default:
                        x76 x76Var = new x76(z76Var, context4);
                        z76Var.X1 = x76Var;
                        view6 = x76Var;
                        i2 = -2;
                        view5 = view6;
                        break;
                }
                return zo6.j(view5, view5, i3, i2);
            case 13:
                i47 i47Var = (i47) obj;
                boolean z3 = i47Var.a;
                if (i != 1) {
                    if (i == 2) {
                        b72 b72Var2 = new b72(viewGroup.getContext(), (byte) 13);
                        b72Var2.setTag(-33024);
                        b72Var = b72Var2;
                    } else if (i == 3) {
                        view7 = new View(viewGroup.getContext());
                    } else if (i != 4) {
                        view7 = new h47(viewGroup.getContext(), i47Var, z3);
                    } else {
                        e eVar = i47Var.g;
                        ?? yl2Var = new yl2(eVar.getParentActivity(), eVar.getResourceProvider(), b3);
                        if (i47Var.B) {
                            bwe.h(ave.X5, eVar.getResourceProvider(), yl2Var);
                        }
                        yl2Var.e(ave.X5, ave.U6, -1);
                        yl2Var.setViewType(15);
                        yl2Var.setMemberRequestButton(z3);
                        yl2Var.setIsSingleCell(true);
                        yl2Var.setItemsCount(1);
                        yl2Var.setTag(-33024);
                        b72Var = yl2Var;
                    }
                    view7 = b72Var;
                } else {
                    view7 = new View(viewGroup.getContext());
                }
                return new bb9(view7);
            case 14:
                f97 f97Var = new f97(viewGroup.getContext());
                f97Var.setLayoutParams(new dc9(-1, pm.M(50.0f)));
                return new bb9(f97Var);
            case 15:
                wue wueVar7 = ((ov7) obj).f;
                Context context5 = viewGroup.getContext();
                if (i == 0) {
                    nv7 nv7Var = new nv7(context5);
                    RadioButton radioButton = new RadioButton(context5);
                    nv7Var.b = radioButton;
                    radioButton.setSize(pm.M(20.0f));
                    bwe.O(radioButton, ave.a7, ave.b7, wueVar7);
                    boolean z4 = rf6.a0;
                    nv7Var.addView(radioButton, g2i.d(22, 22.0f, (z4 ? 5 : 3) | 16, z4 ? 0 : 20, 0.0f, z4 ? 20 : 0, 0.0f));
                    xg2 xg2Var = new xg2(24, wueVar7, context5);
                    nv7Var.c = xg2Var;
                    int i12 = ave.X5;
                    xg2Var.b(-1, i12, ave.e7);
                    xg2Var.setDrawUnchecked(false);
                    xg2Var.setDrawBackgroundAsArc(3);
                    boolean z5 = rf6.a0;
                    nv7Var.addView(xg2Var, g2i.d(26, 26.0f, (z5 ? 5 : 3) | 16, z5 ? 0 : 18, 0.0f, z5 ? 18 : 0, 0.0f));
                    xg2Var.a(true, false);
                    TextView textView7 = new TextView(context5);
                    nv7Var.a = textView7;
                    bwe.X(textView7, ave.A6, wueVar7);
                    qp8.x(textView7, 1, 16.0f, 1, 1);
                    textView7.setSingleLine(true);
                    textView7.setEllipsize(TextUtils.TruncateAt.END);
                    textView7.setGravity((rf6.a0 ? 5 : 3) | 16);
                    boolean z6 = rf6.a0;
                    nv7Var.addView(textView7, g2i.d(-2, -2.0f, (z6 ? 5 : 3) | 16, z6 ? 23 : 61, 0.0f, z6 ? 61 : 23, 0.0f));
                    bwe.h(i12, wueVar7, nv7Var);
                    view8 = nv7Var;
                } else if (i == 2) {
                    n23 n23Var = new n23(70, wueVar7, context5);
                    n23Var.d = (byte) 61;
                    bwe.h(ave.X5, wueVar7, n23Var);
                    view8 = n23Var;
                } else if (i != 3) {
                    xi5 xi5Var2 = new xi5(context5, wueVar7);
                    bwe.h(ave.X5, wueVar7, xi5Var2);
                    view8 = xi5Var2;
                } else {
                    view8 = new iga(context5, (dd8) null);
                }
                return zo6.j(view8, view8, -1, -2);
            case 16:
                Context context6 = viewGroup.getContext();
                sq8 sq8Var = (sq8) obj;
                View Y0 = sq8Var.Y0(context6, i);
                if (Y0 != null) {
                    return zo6.j(Y0, Y0, -1, -2);
                }
                if (i == 0) {
                    nve nveVar = new nve((byte) 11, context6, this);
                    sq8Var.m2 = nveVar;
                    nveVar.setOrientation(1);
                    View view12 = sq8Var.v2;
                    if (view12 == null) {
                        sq8Var.l2 = new ya4(context6, b5, false ? 1 : 0, b2);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i13 = ave.vk;
                        canvas.drawColor(en2.f(0.5f, ave.u0(i13, sq8Var.K0), ave.u0(ave.b5, sq8Var.K0)));
                        sq8Var.l2.setBackgroundBitmap(createBitmap);
                        lv4 lv4Var = sq8Var.l2.b;
                        lv4Var.z = i13;
                        lv4Var.A = ave.uk;
                        lv4Var.b();
                        nveVar.addView(sq8Var.l2, g2i.r(ws7.p2, ws7.p2, 1));
                    } else {
                        if (view12.getParent() != null) {
                            ((ViewGroup) sq8Var.v2.getParent()).removeView(sq8Var.v2);
                        }
                        sq8Var.V0(nveVar);
                    }
                    if (sq8Var.H2 == null) {
                        FrameLayout frameLayout6 = new FrameLayout(context6);
                        sq8Var.H2 = frameLayout6;
                        frameLayout6.setClipChildren(false);
                        Integer num = sq8Var.o2;
                        new PorterDuffColorFilter(num == null ? ave.u0(ave.p6, sq8Var.K0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        sq8Var.I2 = new aa6[2];
                        int i14 = 0;
                        while (i14 < 2) {
                            sq8Var.I2[i14] = new kk(context6, sq8Var.K0, (byte) 7);
                            sq8Var.I2[i14].setVisibility(i14 == 0 ? 0 : 8);
                            sq8Var.I2[i14].setTextSize(1, 16.0f);
                            sq8Var.I2[i14].setTypeface(pm.o());
                            sq8Var.I2[i14].setGravity(1);
                            bwe.X(sq8Var.I2[i14], ave.A6, sq8Var.K0);
                            bwe.G(sq8Var.I2[i14], ave.D6, sq8Var.K0);
                            sq8Var.H2.addView(sq8Var.I2[i14], g2i.c(-2.0f, -1));
                            i14++;
                        }
                    }
                    if (sq8Var.H2.getParent() != null) {
                        ((ViewGroup) sq8Var.H2.getParent()).removeView(sq8Var.H2);
                    }
                    nveVar.addView(sq8Var.H2, g2i.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (sq8Var.J2 == null) {
                        aa6 aa6Var2 = new aa6(sq8Var.getContext(), sq8Var.K0);
                        sq8Var.J2 = aa6Var2;
                        aa6Var2.setTextSize(1, 14.0f);
                        sq8Var.J2.setGravity(1);
                        bwe.X(sq8Var.J2, ave.A6, sq8Var.K0);
                        bwe.G(sq8Var.J2, ave.D6, sq8Var.K0);
                    }
                    if (sq8Var.J2.getParent() != null) {
                        ((ViewGroup) sq8Var.J2.getParent()).removeView(sq8Var.J2);
                    }
                    nveVar.addView(sq8Var.J2, g2i.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    sq8Var.a1(false);
                    sq8Var.k2 = new yb(context6, (byte) 5);
                    ju5 ju5Var = new ju5((byte) 17, context6, this);
                    ju5Var.setClipChildren(false);
                    ju5Var.addView(sq8Var.k2);
                    ju5Var.addView(nveVar);
                    ya4 ya4Var = sq8Var.l2;
                    view9 = ju5Var;
                    if (ya4Var != null) {
                        ya4Var.setStarParticlesView(sq8Var.k2);
                        view9 = ju5Var;
                    }
                } else if (i == 2) {
                    int i15 = ave.U6;
                    iga igaVar2 = new iga(context6, ave.u0(i15, sq8Var.K0), 0);
                    bwe.h(i15, sq8Var.K0, igaVar2);
                    view9 = igaVar2;
                } else if (i == 3) {
                    view9 = new b72(context6, r5);
                } else if (i == 4) {
                    view9 = new t1(context6, (byte) 0);
                } else if (i != 5) {
                    view9 = new rq8(this, context6, sq8Var.K0);
                } else {
                    gse gseVar = new gse(context6, sq8Var.K0);
                    gseVar.setBackground(true);
                    String M0 = rf6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                    int i16 = ave.Rc;
                    gseVar.setText(pm.L2(pm.S2(M0, i16, 0, new Runnable(this) { // from class: qq8
                        public final /* synthetic */ xc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b8 = b4;
                            xc xcVar = this.b;
                            switch (b8) {
                                case 0:
                                    j4h.u(((sq8) xcVar.d).n2.getParentActivity(), rf6.M0(2131743609, null));
                                    break;
                                default:
                                    j4h.u(((sq8) xcVar.d).n2.getParentActivity(), rf6.M0(2131746314, null));
                                    break;
                            }
                        }
                    }, null), pm.S2(rf6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i16, 0, new Runnable(this) { // from class: qq8
                        public final /* synthetic */ xc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b8 = b5;
                            xc xcVar = this.b;
                            switch (b8) {
                                case 0:
                                    j4h.u(((sq8) xcVar.d).n2.getParentActivity(), rf6.M0(2131743609, null));
                                    break;
                                default:
                                    j4h.u(((sq8) xcVar.d).n2.getParentActivity(), rf6.M0(2131746314, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view9 = gseVar;
                }
                view9.setLayoutParams(new dc9(-1, -2));
                sq8Var.U0(i, view9);
                return new bb9(view9);
            case 17:
                z99 z99Var = (z99) obj;
                Context context7 = viewGroup.getContext();
                if (i == 0) {
                    y99 y99Var = new y99(context7);
                    y99Var.a(z99Var.T1, z99Var.R1);
                    view10 = y99Var;
                } else if (i != 1) {
                    view10 = i != 2 ? i != 3 ? new View(context7) : new b7a(context7, true, false, z99Var.K0, true) : new xi5(context7, 22);
                } else {
                    int i17 = ave.U6;
                    View igaVar3 = new iga(context7, ave.v0(null, i17, false), 0);
                    bwe.h(i17, null, igaVar3);
                    view10 = igaVar3;
                }
                return zo6.j(view10, view10, -1, -2);
            case 18:
                return N(viewGroup, i);
            case 19:
                n0a n0aVar = (n0a) obj;
                return new bb9(new m0a(n0aVar, n0aVar.getContext()));
            case 20:
                ty0 ty0Var = new ty0(((zxa) obj).getContext());
                ty0Var.a = 0;
                return new bb9(ty0Var);
            case 21:
                return O(viewGroup, i);
            case 22:
                return P(viewGroup, i);
            case 23:
                return Q(viewGroup, i);
            default:
                i5g i5gVar = (i5g) obj;
                return new bb9(new f5g(i5gVar.I, i5gVar.c));
        }
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        switch (this.c) {
            case 19:
                n0a n0aVar = (n0a) this.d;
                ArrayList arrayList = n0aVar.r;
                int b = rc9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((m0a) rc9Var.a).a(((k0a) arrayList.get(b)).a.h == n0aVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(rc9 rc9Var, int i) {
    }

    private final void G(rc9 rc9Var, int i) {
    }
}
