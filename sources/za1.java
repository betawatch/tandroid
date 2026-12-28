// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class za1 extends e implements uv7, cq6 {
    public boolean H;
    public boolean I;
    public ArrayList J;
    public final ArrayList K;
    public cn3 L;
    public FrameLayout M;
    public ra1 N;
    public qzc O;
    public tub P;
    public Long Q;
    public fha R;
    public int S;
    public int T;
    public float U;
    public int V;
    public fq0 a;
    public tb6 b;
    public t4f c;
    public View d;
    public m27 e;
    public qu4 f;
    public kp4 h;
    public pa1 n;
    public boolean r;
    public boolean s;
    public tta w;
    public final ArrayList x;
    public boolean y;

    public za1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.K = new ArrayList();
    }

    public static void s0(e eVar) {
        eVar.presentFragment(new ta1(du2.m("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void u0(final Context context, int i, h4c h4cVar, String str, final wie wieVar, boolean z, final boolean z2) {
        int i2;
        int i3 = aje.b5;
        int u0 = aje.u0(i3, wieVar);
        final dz0 dz0Var = new dz0(1, wieVar, context, false);
        dz0Var.p0(u0);
        dz0Var.E(u0);
        dz0Var.q0(i3);
        dz0Var.F(i3);
        final String[] strArr = {str};
        LinearLayout j = g59.j(context, 1);
        j.setPadding(0, 0, 0, nm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        j.addView(frameLayout, nqh.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, nqh.e(-1, -1, 17));
        int M = nm.M(80.0f);
        int i4 = aje.xi;
        ShapeDrawable I = aje.I(M, aje.u0(i4, wieVar));
        yje M2 = cke.M(i4);
        frameLayout2.setBackground(I);
        cke.j(frameLayout2, I, M2, null, wieVar);
        frameLayout.addView(frameLayout2, nqh.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i5 = aje.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        cke.s(imageView2, i5, wieVar, mode);
        int i6 = aje.c6;
        wu9 d0 = aje.d0(aje.u0(i6, wieVar), 1, -1);
        yje M3 = cke.M(i6);
        imageView2.setBackground(d0);
        cke.j(imageView2, d0, null, M3, wieVar);
        if (z2) {
            frameLayout.addView(imageView2, nqh.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i7 = aje.A6;
        kd6 a = c0i.a(context, 20.0f, i7, true, wieVar);
        a.setText(ki6.M0(2131749114, null));
        a.setGravity(17);
        j.addView(a, nqh.t(-1, -2, 17, 32, 16, 32, 8));
        kd6 a2 = c0i.a(context, 14.0f, i7, false, wieVar);
        a2.setText(ki6.M0(2131749115, null));
        a2.setGravity(17);
        a2.setMaxWidth(ym5.a(a2.getText(), a2.getPaint()));
        j.addView(a2, nqh.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        cxh.b(frameLayout3, 0.01f, 1.2f);
        int i8 = aje.U6;
        wu9 X = aje.X(aje.u0(i8, wieVar), aje.s(aje.u0(i8, wieVar), aje.u0(i6, wieVar)), 12, 12);
        yje M4 = cke.M(i8);
        yje p = cke.p(i8, i6);
        frameLayout3.setBackground(X);
        cke.j(frameLayout3, X, M4, p, wieVar);
        j.addView(frameLayout3, nqh.t(-1, -2, 7, 16, 0, 16, 0));
        kd6 a3 = c0i.a(context, 13.0f, i7, false, wieVar);
        a3.setPadding(nm.M(16.0f), nm.M(14.0f), 0, nm.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, nqh.d(-1, -1.0f, yv7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(ki6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        cke.s(imageView3, aje.l5, wieVar, mode);
        frameLayout3.addView(imageView3, nqh.e(40, 48, 21));
        LinearLayout j2 = g59.j(context, 0);
        j.addView(j2, nqh.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        v61 v61Var = new v61(wieVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) ki6.M0(2131749122, null));
        spannableStringBuilder.setSpan(new so2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        v61Var.i(spannableStringBuilder, false, true);
        j2.addView(v61Var, nqh.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        v61 v61Var2 = new v61(wieVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) ki6.M0(2131749116, null));
        spannableStringBuilder2.setSpan(new so2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        v61Var2.i(spannableStringBuilder2, false, true);
        j2.addView(v61Var2, nqh.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        dz0[] dz0VarArr = new dz0[1];
        if (z) {
            xs0 xs0Var = new xs0(context, wieVar, (byte) 1);
            xs0Var.setGravity(17);
            cke.X(xs0Var, aje.t6, wieVar);
            xs0Var.setText(" " + ki6.M0(2131749121, null) + " ");
            xs0Var.setTextSize(14.0f);
            j.addView(xs0Var, nqh.t(yv7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ll7 ll7Var = new ll7((Object) str, i2, (Object) dz0VarArr, (byte) 9);
            kd6 a4 = c0i.a(context, 14.0f, i7, false, wieVar);
            a4.setText(nm.I2(nm.S2(ki6.M0(2131749120, null), -1, 0, ll7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(ym5.a(a4.getText(), a4.getPaint()));
            j.addView(a4, nqh.t(-1, -2, 17, 32, 8, 32, 12));
            cxh.b(a4, 0.05f, 1.2f);
            a4.setOnClickListener(new o81(ll7Var, (byte) 2));
        } else {
            i2 = i;
        }
        dz0Var.Q = j;
        dz0Var.show();
        final byte b = 0;
        dz0VarArr[0] = dz0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: la1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                wie wieVar2 = wieVar;
                dz0 dz0Var2 = dz0Var;
                String[] strArr2 = strArr;
                switch (b2) {
                    case 0:
                        nm.g(strArr2[0]);
                        new u41(dz0Var2.H, wieVar2).i(ki6.M0(2131748560, null)).j();
                        break;
                    default:
                        nm.g(strArr2[0]);
                        new u41(dz0Var2.H, wieVar2).i(ki6.M0(2131748560, null)).j();
                        break;
                }
            }
        });
        final byte b2 = 1;
        v61Var.setOnClickListener(new View.OnClickListener() { // from class: la1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b2;
                wie wieVar2 = wieVar;
                dz0 dz0Var2 = dz0Var;
                String[] strArr2 = strArr;
                switch (b22) {
                    case 0:
                        nm.g(strArr2[0]);
                        new u41(dz0Var2.H, wieVar2).i(ki6.M0(2131748560, null)).j();
                        break;
                    default:
                        nm.g(strArr2[0]);
                        new u41(dz0Var2.H, wieVar2).i(ki6.M0(2131748560, null)).j();
                        break;
                }
            }
        });
        final bv bvVar = new bv((Object) h4cVar, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) dz0Var, (Object) wieVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: ma1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dz0 dz0Var2 = dz0.this;
                uy0 uy0Var = dz0Var2.c;
                wie wieVar2 = wieVar;
                g16 I2 = g16.I(uy0Var, wieVar2, frameLayout3);
                String M0 = ki6.M0(2131751690, null);
                String[] strArr2 = strArr;
                I2.b(R.drawable.msg_copy, M0, new fx0(strArr2, dz0Var2, wieVar2, (byte) 13), false);
                I2.b(R.drawable.msg_qrcode, ki6.M0(2131750352, null), new z11(context, strArr2, (byte) 8), false);
                I2.m(R.drawable.msg_delete, bvVar, ki6.M0(2131745584, null), z2, true);
                I2.c0();
            }
        });
        v61Var2.setOnClickListener(new yi(context, str, strArr, wieVar, dz0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new th((Object) dz0Var, (Object) wieVar, (Object) imageView2, (Object) bvVar, (byte) 7));
        }
    }

    @Override // cq6
    public final d75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.l7));
        hashSet.add(Integer.valueOf(aje.u6));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.j6));
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.u9));
        hashSet.add(Integer.valueOf(aje.Rl));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.W6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        }
        this.simpleActionBar.setTitle(ki6.M0(2131752539, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 17));
        tta a = this.simpleActionBar.E().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(ki6.M0(2131754834, null));
        this.w.e(4, R.drawable.msg_archive_hide, ki6.M0(2131748964, null));
        this.w.Q(4, getMessagesController().w());
        a8 e = this.w.e(3, R.drawable.msg_delete, ki6.M0(2131751512, null));
        int i = aje.j7;
        e.d(getThemedColor(i), getThemedColor(i));
        t4f t4fVar = new t4f(this, new d(this, (byte) 21), new oa1(this), new oa1(this));
        this.c = t4fVar;
        t4fVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.z1();
        this.c.setSectionsDrawBackground(true);
        this.c.j3.r = false;
        pa1 pa1Var = new pa1(b2, context, this);
        this.n = pa1Var;
        this.fragmentView = pa1Var;
        kp4 kp4Var = new kp4(context, null);
        this.h = kp4Var;
        kp4Var.setViewType(8);
        cke.h(aje.U6, null, this.h);
        this.h.x = false;
        this.a = new fq0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        t4f t4fVar2 = this.c;
        tb6 tb6Var = new tb6(1, false);
        this.b = tb6Var;
        t4fVar2.setLayoutManager(tb6Var);
        this.c.setVerticalScrollbarPosition(ki6.a0 ? 1 : 2);
        m27 m27Var = new m27(this.c, this.b);
        this.e = m27Var;
        c65 c65Var = this.glassEngine;
        Objects.requireNonNull(c65Var);
        m27Var.h = new ag0(c65Var, (byte) 28);
        this.n.addView(this.c, nqh.e(-1, -1, 3));
        this.n.addView(this.a, nqh.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, nqh.e(-1, 0, 48));
        this.c.setOnScrollListener(new qa1(this));
        boolean z = this.y;
        fq0 fq0Var = this.a;
        if (z) {
            fq0Var.c();
        } else {
            fq0Var.d();
        }
        qu4 qu4Var = new qu4(this.resourceProvider, context, false);
        this.f = qu4Var;
        qu4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(ki6.M0(2131752577, null));
        this.f.setOnClickListener(new ea1(this, b));
        this.n.addView(this.f, qu4.b());
        cn3 cn3Var = new cn3(context);
        this.L = cn3Var;
        cn3Var.setPadding(nm.M(11.0f), nm.M(7.0f) + nm.M(14.0f), nm.M(11.0f), nm.M(7.0f) + nm.M(14.0f));
        this.L.setOnAnimatedHeightChangedListener(new fa1(this, (byte) 1));
        cn3 cn3Var2 = this.L;
        in0 c = getBaseSimpleGlass().c.c(this.L, null, false);
        c.q(ksg.o(this.resourceProvider));
        c.s(nm.M(24.0f));
        c.r(nm.M(7.0f));
        cn3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.M = frameLayout;
        this.L.addView(frameLayout);
        this.L.j(this.M, true, false);
        ra1 ra1Var = new ra1(this, context, this, this.n, this.resourceProvider, (byte) 0);
        this.N = ra1Var;
        this.M.addView(ra1Var);
        this.L.setCallFragmentContextView(this.N);
        this.n.addView(this.L, nqh.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new tz(this, (byte) 5));
        if (this.s) {
            View view2 = this.fragmentView;
            oa1 oa1Var = new oa1(this);
            WeakHashMap weakHashMap = fef.a;
            xdf.i(view2, oa1Var);
        }
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // uv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        t4f t4fVar;
        int i3;
        qzc b2;
        byte b;
        ArrayList arrayList;
        wa1 wa1Var;
        byte b3 = 2;
        ArrayList arrayList2 = this.x;
        byte b4 = 1;
        if (i != 1) {
            if (i == yv7.v) {
                if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    wa1 wa1Var2 = (wa1) it.next();
                    Iterator it2 = wa1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (wa1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (t4fVar = this.c) == null) {
                    return;
                }
                t4fVar.j3.O(true);
                return;
            }
            if (i == yv7.B2) {
                gj7 messagesController = getMessagesController();
                messagesController.getClass();
                this.J = new ArrayList(messagesController.h.keySet());
                t4f t4fVar2 = this.c;
                if (t4fVar2 != null) {
                    t4fVar2.j3.O(true);
                    return;
                }
                return;
            }
            if (i != yv7.V) {
                if (i == yv7.x2 && (l = this.Q) != null && l.equals((Long) objArr[0])) {
                    yhf.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.Q = null;
                    return;
                }
                return;
            }
            Long l2 = this.Q;
            if (l2 == null || ((vub) objArr[0]).id != l2.longValue() || getMessagesController().i1(this.Q.longValue(), true, null) == null) {
                return;
            }
            yhf.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            this.Q = null;
            return;
        }
        if (!this.H || ((Boolean) objArr[2]).booleanValue()) {
            return;
        }
        ArrayList arrayList4 = (ArrayList) objArr[1];
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            int i5 = i4 + 1;
            xa7 xa7Var = (xa7) obj;
            ibc ibcVar = xa7Var.k.action;
            if (ibcVar instanceof odc) {
                long d1 = xa7Var.d1();
                long j = d1 == getUserConfig().e() ? xa7Var.k.peer_id.user_id : d1;
                byte b5 = d1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                xic xicVar = xa7Var.k.action.reason;
                if (b5 == 1 && ((xicVar instanceof bjc) || (xicVar instanceof yic))) {
                    b5 = b3;
                }
                if (b5 != 0 || (!(xicVar instanceof bjc) && !(xicVar instanceof yic))) {
                    r12 = b5;
                }
                if (!arrayList2.isEmpty()) {
                    wa1 wa1Var3 = (wa1) arrayList2.get(0);
                    ArrayList arrayList5 = wa1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((qzc) arrayList5.get(0)).id == j && wa1Var3.d == r12) {
                            wa1Var3.c.add(0, xa7Var.k);
                            i4 = i3;
                        }
                        wa1 wa1Var4 = new wa1();
                        ArrayList arrayList6 = wa1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(xa7Var.k);
                        ArrayList arrayList7 = wa1Var4.b;
                        arrayList7.clear();
                        b2 = getMessagesController().b2(Long.valueOf(j));
                        if (b2 != null) {
                            arrayList7.add(b2);
                        }
                        wa1Var4.d = r12;
                        wa1Var4.e = xa7Var.W4();
                        arrayList2.add(0, wa1Var4);
                        this.c.j3.O(true);
                        b = b3;
                    }
                }
                i3 = i5;
                wa1 wa1Var42 = new wa1();
                ArrayList arrayList62 = wa1Var42.c;
                arrayList62.clear();
                arrayList62.add(xa7Var.k);
                ArrayList arrayList72 = wa1Var42.b;
                arrayList72.clear();
                b2 = getMessagesController().b2(Long.valueOf(j));
                if (b2 != null) {
                }
                wa1Var42.d = r12;
                wa1Var42.e = xa7Var.W4();
                arrayList2.add(0, wa1Var42);
                this.c.j3.O(true);
                b = b3;
            } else {
                i3 = i5;
                if (ibcVar instanceof gcc) {
                    gcc gccVar = (gcc) ibcVar;
                    long d12 = xa7Var.d1();
                    Set<Long> set = (Set) Collection.-EL.stream(gccVar.other_participants).map(new v10(b4)).collect(Collectors.toSet());
                    set.add(Long.valueOf(d12 == getUserConfig().e() ? xa7Var.k.peer_id.user_id : d12));
                    byte b6 = d12 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                    if (b6 == 1 && gccVar.missed) {
                        b6 = b3;
                    }
                    r12 = (b6 == 0 && gccVar.missed) ? (byte) 3 : b6;
                    if (arrayList2.isEmpty()) {
                        b = b3;
                        arrayList = arrayList2;
                    } else {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                b = b3;
                                arrayList = arrayList2;
                                wa1Var = null;
                                break;
                            }
                            wa1Var = (wa1) arrayList2.get(i6);
                            b = b3;
                            arrayList = arrayList2;
                            if (wa1Var.a == gccVar.call_id) {
                                break;
                            }
                            i6++;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                        if (wa1Var != null) {
                            ArrayList arrayList8 = wa1Var.b;
                            wa1Var.c.add(0, xa7Var.k);
                            for (Long l3 : set) {
                                long longValue = l3.longValue();
                                int size2 = arrayList8.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 < size2) {
                                        Object obj2 = arrayList8.get(i7);
                                        i7++;
                                        if (longValue == ((qzc) obj2).id) {
                                            break;
                                        }
                                    } else {
                                        qzc b22 = getMessagesController().b2(l3);
                                        if (b22 != null) {
                                            arrayList8.add(b22);
                                        }
                                    }
                                }
                            }
                            this.c.j3.O(true);
                            i4 = i3;
                            b3 = b;
                            arrayList2 = arrayList;
                        }
                    }
                    wa1 wa1Var5 = new wa1();
                    wa1Var5.a = gccVar.call_id;
                    ArrayList arrayList9 = wa1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(xa7Var.k);
                    ArrayList arrayList10 = wa1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        qzc b23 = getMessagesController().b2(l4);
                        if (b23 != null) {
                            arrayList10.add(b23);
                        }
                    }
                    wa1Var5.d = r12;
                    wa1Var5.e = xa7Var.W4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, wa1Var5);
                    this.c.j3.O(true);
                } else {
                    b = b3;
                }
            }
            i4 = i3;
            b3 = b;
        }
        tta ttaVar = this.w;
        if (ttaVar != null) {
            ttaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e, cq6
    public final boolean e0(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.c, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, aje.b6));
        qu4 qu4Var = this.f;
        if (qu4Var != null) {
            arrayList.add(new eke(qu4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.I9));
            arrayList.add(new eke(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.J9));
            arrayList.add(new eke(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.K9));
        }
        return arrayList;
    }

    public final void i0(ArrayList arrayList, va1 va1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean n0 = n0(arrayList);
        ArrayList arrayList2 = this.K;
        if (n0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            ji2 ji2Var = va1Var.e;
            if (ji2Var != null) {
                ji2Var.a(false, true);
            }
            w0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        ji2 ji2Var2 = va1Var.e;
        if (ji2Var2 != null) {
            ji2Var2.a(true, true);
        }
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.f.setTranslationY(((-this.V) - this.T) - this.U);
    }

    @Override // cq6
    public final d75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        t4f t4fVar = this.c;
        dx5 dx5Var = this.mSystemInsets;
        di0.i(t4fVar, dx5Var.b, dx5Var.d, a.getCurrentActionBarHeight() + ((int) this.L.c(nm.M(7.0f))), this.S);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.L.c(nm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.L.getLayoutParams()).topMargin = (di0.h(this.mSystemInsets.b) - nm.M(14.0f)) - nm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.V + this.S);
    }

    public final void l0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        fq0 fq0Var = this.a;
        if (fq0Var != null && !this.H) {
            fq0Var.c();
        }
        t4f t4fVar = this.c;
        if (t4fVar != null) {
            t4fVar.j3.O(true);
        }
        n2e n2eVar = new n2e();
        n2eVar.limit = i2;
        n2eVar.peer = new x5c();
        n2eVar.filter = new fgc();
        n2eVar.q = "";
        n2eVar.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(n2eVar, new fg(this, (byte) 10), 2), this.classGuid);
    }

    public final void m0(boolean z) {
        ji2 ji2Var;
        this.simpleActionBar.M();
        this.K.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            t4f t4fVar = this.c;
            if (i >= childCount) {
                t4fVar.j3.O(true);
                return;
            }
            View childAt = t4fVar.getChildAt(i);
            if ((childAt instanceof va1) && (ji2Var = ((va1) childAt).e) != null) {
                ji2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean n0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.K.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        if (r5.d != r15) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        pcd pcdVar;
        qzc b2;
        byte b;
        wa1 wa1Var;
        qzc b22;
        ArrayList arrayList = this.x;
        byte b3 = 0;
        byte b4 = 1;
        if (tL_error == null) {
            pcd pcdVar2 = (pcd) tLObject;
            gj7.w1(this.currentAccount).q4(pcdVar2.users, false);
            gj7.w1(this.currentAccount).j4(pcdVar2.chats, false);
            this.I = pcdVar2.messages.isEmpty();
            wa1 wa1Var2 = !arrayList.isEmpty() ? (wa1) h50.g(1, arrayList) : null;
            int i = 0;
            while (i < pcdVar2.messages.size()) {
                TLRPC.Message message = pcdVar2.messages.get(i);
                ibc ibcVar = message.action;
                if (ibcVar == null || (ibcVar instanceof ycc)) {
                    pcdVar = pcdVar2;
                } else {
                    long G1 = xa7.G1(message.from_id);
                    if (G1 == getUserConfig().e()) {
                        G1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b5 = xa7.G1(message.from_id) == getUserConfig().e() ? b3 : b4;
                    ibc ibcVar2 = message.action;
                    byte b6 = 2;
                    if (ibcVar2 instanceof gcc) {
                        gcc gccVar = (gcc) ibcVar2;
                        hashSet.add(Long.valueOf(G1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(gccVar.other_participants).map(new v10(b4)).collect(Collectors.toSet()));
                        if (b5 == b4 && gccVar.missed) {
                            b5 = 2;
                        }
                        byte b7 = (b5 == 0 && gccVar.missed) ? (byte) 3 : b5;
                        pcdVar = pcdVar2;
                        if (wa1Var2 != null) {
                            b = b7;
                            if (wa1Var2.a == gccVar.call_id) {
                                wa1Var = wa1Var2;
                                if (wa1Var == null) {
                                    ArrayList arrayList2 = wa1Var.b;
                                    wa1Var.c.add(0, message);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                qzc b23 = getMessagesController().b2(l);
                                                if (b23 != null) {
                                                    arrayList2.add(b23);
                                                }
                                            } else {
                                                Object obj = arrayList2.get(i2);
                                                i2++;
                                                if (longValue == ((qzc) obj).id) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (wa1Var2 != null && !arrayList.contains(wa1Var2)) {
                                        arrayList.add(wa1Var2);
                                    }
                                    wa1Var2 = new wa1();
                                    wa1Var2.a = gccVar.call_id;
                                    ArrayList arrayList3 = wa1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = wa1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new rf((byte) 1, G1)) && (b22 = getMessagesController().b2(l2)) != null) {
                                            arrayList4.add(b22);
                                        }
                                    }
                                    wa1Var2.d = b;
                                    ibc ibcVar3 = message.action;
                                    wa1Var2.e = ibcVar3 != null && ibcVar3.video;
                                }
                            }
                        } else {
                            b = b7;
                        }
                        int i3 = b3;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                wa1Var = null;
                                break;
                            }
                            wa1Var = (wa1) arrayList.get(i3);
                            int i4 = i3;
                            if (wa1Var.a == gccVar.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (wa1Var == null) {
                        }
                    } else {
                        pcdVar = pcdVar2;
                        hashSet.add(Long.valueOf(G1));
                        xic xicVar = message.action.reason;
                        if (b5 == 1 && ((xicVar instanceof bjc) || (xicVar instanceof yic))) {
                            b5 = 2;
                        }
                        byte b8 = (b5 == 0 && ((xicVar instanceof bjc) || (xicVar instanceof yic))) ? (byte) 3 : b5;
                        if (wa1Var2 != null) {
                            ArrayList arrayList5 = wa1Var2.b;
                            if (hashSet.size() == arrayList5.size()) {
                                int size2 = arrayList5.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size2) {
                                        Object obj2 = arrayList5.get(i5);
                                        i5++;
                                        if (!hashSet.contains(Long.valueOf(((qzc) obj2).id))) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (wa1Var2 != null && !arrayList.contains(wa1Var2)) {
                            arrayList.add(wa1Var2);
                        }
                        wa1Var2 = new wa1();
                        wa1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = wa1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new rf(b6, G1)) && (b2 = getMessagesController().b2(l3)) != null) {
                                arrayList6.add(b2);
                            }
                        }
                        wa1Var2.d = b8;
                        ibc ibcVar4 = message.action;
                        wa1Var2.e = ibcVar4 != null && ibcVar4.video;
                        wa1Var2.c.add(message);
                    }
                }
                i++;
                pcdVar2 = pcdVar;
                b3 = 0;
                b4 = 1;
            }
            if (wa1Var2 != null && !wa1Var2.c.isEmpty() && !arrayList.contains(wa1Var2)) {
                arrayList.add(wa1Var2);
            }
            z = true;
        } else {
            z = true;
            this.I = true;
        }
        this.y = false;
        if (!this.H) {
            resumeDelayedFragmentAnimation();
        }
        this.H = z;
        this.w.setVisibility(arrayList.isEmpty() ? 8 : 0);
        fq0 fq0Var = this.a;
        if (fq0Var != null) {
            fq0Var.d();
        }
        t4f t4fVar = this.c;
        if (t4fVar != null) {
            t4fVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.N()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        m0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        l0(0, 50);
        gj7 messagesController = getMessagesController();
        messagesController.getClass();
        this.J = new ArrayList(messagesController.h.keySet());
        fha fhaVar = this.R;
        if (fhaVar != null) {
            fhaVar.a();
            this.R = null;
        }
        yv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        fha fhaVar2 = new fha(notificationCenter, this);
        fhaVar2.b(1);
        fhaVar2.b(yv7.v);
        fhaVar2.b(yv7.B2);
        fhaVar2.b(yv7.V);
        fhaVar2.b(yv7.x2);
        this.R = fhaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.S = this.s ? nm.M(72.0f) : 0;
        this.T = this.s ? nm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        fha fhaVar = this.R;
        if (fhaVar != null) {
            fhaVar.a();
            this.R = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.V = i4;
        k0();
        j0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        boolean z;
        if (i == 101 || i == 102 || i == 103) {
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                } else {
                    if (iArr[i2] != 0) {
                        z = false;
                        break;
                    }
                    i2++;
                }
            }
            if (iArr.length <= 0 || !z) {
                yhf.h(getParentActivity(), null, i);
            } else if (i == 103) {
                yhf.l(this.P, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                rzc c2 = this.O != null ? getMessagesController().c2(this.O.id) : null;
                yhf.m(this.O, i == 102, i == 102 || (c2 != null && c2.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t4f t4fVar = this.c;
        if (t4fVar != null) {
            t4fVar.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            t4f t4fVar = this.c;
            if (t4fVar != null) {
                int childCount = t4fVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof va1) {
                        ((va1) childAt).d.x(0);
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void p0(ze zeVar, TLObject tLObject, HashSet hashSet, j4c j4cVar, boolean z, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (!(tLObject instanceof ogd)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new e33(getParentActivity(), hashSet));
                    return;
                } else {
                    u41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        ogd ogdVar = (ogd) tLObject;
        getMessagesController().q4(ogdVar.users, false);
        getMessagesController().j4(ogdVar.chats, false);
        if (ogdVar.participants.isEmpty()) {
            showDialog(new e33(getParentActivity(), hashSet));
        } else {
            yhf.g(getParentActivity(), this.currentAccount, j4cVar, z, ogdVar.call, null);
        }
    }

    public final void q0(ze zeVar, TLObject tLObject, HashSet hashSet, j4c j4cVar, boolean z, TLRPC.TL_error tL_error) {
        zeVar.dismiss();
        if (!(tLObject instanceof ogd)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new e33(getParentActivity(), hashSet));
                    return;
                } else {
                    u41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        ogd ogdVar = (ogd) tLObject;
        getMessagesController().q4(ogdVar.users, false);
        getMessagesController().j4(ogdVar.chats, false);
        if (ogdVar.participants.isEmpty()) {
            showDialog(new e33(getParentActivity(), hashSet));
        } else {
            yhf.g(getParentActivity(), this.currentAccount, j4cVar, z, ogdVar.call, null);
        }
    }

    public final void r0(d3f d3fVar, View view) {
        int i = d3fVar.d;
        byte b = 0;
        if (i == 2) {
            t0(true);
            n41 J = u41.b0(this).J(R.raw.contact_check, nm.X2(ki6.M0(2131749100, null)), ki6.M0(2131743334, null), 5000, true, new fa1(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            s0(this);
            return;
        }
        Object obj = d3fVar.H;
        boolean z = obj instanceof wa1;
        int i2 = yv7.s;
        if (!z) {
            if (view instanceof ya1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((ya1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new yv1(bundle), this.r);
                return;
            }
            return;
        }
        wa1 wa1Var = (wa1) obj;
        ArrayList arrayList = wa1Var.c;
        if (this.simpleActionBar.N()) {
            i0(arrayList, (va1) view);
            return;
        }
        if (wa1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", xa7.E0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new yv1(bundle2), this.r);
            return;
        }
        boolean z2 = wa1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = wa1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((qzc) obj2).id));
        }
        j4c j4cVar = new j4c();
        j4cVar.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        ze zeVar = new ze(3, null, getParentActivity());
        y7e y7eVar = new y7e();
        y7eVar.call = j4cVar;
        y7eVar.limit = getMessagesController().r4.M3.f();
        zeVar.setOnCancelListener(new ha1(this, getConnectionsManager().sendRequest(y7eVar, new ga1(this, zeVar, hashSet, j4cVar, z2, (byte) 0)), b));
        zeVar.r(600L);
    }

    public final void t0(boolean z) {
        if (z == getUserConfig().a0) {
            return;
        }
        b6f userConfig = getUserConfig();
        if (userConfig.a0 != z) {
            userConfig.a0 = z;
            userConfig.u(false);
        }
        this.c.j3.O(true);
        tta ttaVar = this.w;
        if (ttaVar != null) {
            ttaVar.Q(4, getMessagesController().w());
        }
        yv7.f(this.currentAccount).k(yv7.X5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = ki6.M0(2131751512, null);
            zeVar.X = ki6.M0(2131751511, null);
        } else {
            zeVar.V = ki6.M0(2131751482, null);
            zeVar.X = ki6.M0(2131751422, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        ni2 ni2Var = new ni2(getParentActivity(), 1);
        ni2Var.setBackground(aje.L0(false));
        ni2Var.e(ki6.M0(2131751481, null), "", false, false, false);
        ni2Var.setPadding(ki6.a0 ? nm.M(8.0f) : 0, 0, ki6.a0 ? 0 : nm.M(8.0f), 0);
        frameLayout.addView(ni2Var, nqh.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        ni2Var.setOnClickListener(new kf(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(ki6.M0(2131751521, null), new ii((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        showDialog(zeVar);
        TextView textView = (TextView) zeVar.d(-1);
        if (textView != null) {
            cke.X(textView, aje.k7, null);
        }
    }

    public final void w0() {
        boolean z;
        boolean N = this.simpleActionBar.N();
        ArrayList arrayList = this.K;
        if (N) {
            z = true;
            if (arrayList.isEmpty()) {
                m0(true);
                return;
            }
        } else {
            mta mtaVar = this.simpleActionBar;
            if (mtaVar.e == null) {
                mtaVar.B().c(2, R.drawable.msg_delete, nm.M(54.0f), ki6.M0(2131751521, null));
            }
            this.simpleActionBar.h0();
            z = false;
        }
        this.simpleActionBar.Z(arrayList.size(), z);
    }

    @Override // cq6
    public final void y() {
        if (this.b.K0() < 15) {
            this.c.E0(0);
            return;
        }
        m27 m27Var = this.e;
        m27Var.b = 1;
        m27Var.d(0, 0, false, false);
    }

    public za1() {
        this(null);
    }

    @Override // cq6
    public final void L() {
    }
}
