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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wa1 extends e implements ov7, yp6 {
    public boolean E;
    public boolean F;
    public ArrayList G;
    public final ArrayList H;
    public rm3 I;
    public FrameLayout J;
    public ma1 K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public Long N;
    public q9d O;
    public int P;
    public int Q;
    public float R;
    public int S;
    public sp0 a;
    public ob6 b;
    public yjc c;
    public View d;
    public l27 e;
    public wt4 f;
    public ro4 h;
    public ka1 n;
    public boolean r;
    public boolean s;
    public jva w;
    public final ArrayList x;
    public boolean y;

    public wa1(Bundle bundle) {
        super(bundle);
        this.r = true;
        this.x = new ArrayList();
        this.H = new ArrayList();
    }

    public static void l0(e eVar) {
        eVar.presentFragment(new qa1(zu2.j("isCall", true), eVar.getCurrentAccount(), eVar));
    }

    public static void n0(final Context context, int i, TLRPC.InputGroupCall inputGroupCall, String str, final ayb aybVar, boolean z, final boolean z2) {
        int i2;
        final byte b;
        int i3 = eyb.b5;
        int u0 = eyb.u0(i3, aybVar);
        final vy0 vy0Var = new vy0(1, aybVar, context, false);
        vy0Var.o0(u0);
        vy0Var.H(u0);
        vy0Var.p0(i3);
        vy0Var.I(i3);
        final String[] strArr = {str};
        LinearLayout i4 = qs9.i(context, 1);
        i4.setPadding(0, 0, 0, bm.M(8.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        i4.addView(frameLayout, j3f.t(-1, 92, 17, 0, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(R.drawable.story_link);
        imageView.setScaleX(2.0f);
        imageView.setScaleY(2.0f);
        frameLayout2.addView(imageView, j3f.e(-1, -1, 17));
        int M = bm.M(80.0f);
        int i5 = eyb.xi;
        ShapeDrawable H = eyb.H(M, eyb.u0(i5, aybVar));
        czb M2 = gzb.M(i5);
        frameLayout2.setBackground(H);
        gzb.j(frameLayout2, H, M2, null, aybVar);
        frameLayout.addView(frameLayout2, j3f.d(80, 80.0f, 1, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.ic_ab_other);
        int i6 = eyb.s6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        gzb.s(imageView2, i6, aybVar, mode);
        int i7 = eyb.c6;
        xv9 c0 = eyb.c0(eyb.u0(i7, aybVar), 1, -1);
        czb M3 = gzb.M(i7);
        imageView2.setBackground(c0);
        gzb.j(imageView2, c0, null, M3, aybVar);
        if (z2) {
            frameLayout.addView(imageView2, j3f.d(56, 56.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        }
        int i8 = eyb.A6;
        gd6 a = mbf.a(context, 20.0f, i8, true, aybVar);
        a.setText(ii6.M0(2131749193, null));
        a.setGravity(17);
        i4.addView(a, j3f.t(-1, -2, 17, 32, 16, 32, 8));
        gd6 a2 = mbf.a(context, 14.0f, i8, false, aybVar);
        a2.setText(ii6.M0(2131749194, null));
        a2.setGravity(17);
        a2.setMaxWidth(vm5.a(a2.getText(), a2.getPaint()));
        i4.addView(a2, j3f.t(-1, -2, 17, 32, 0, 32, 18));
        String substring = str.startsWith("https://") ? str.substring(8) : str;
        final FrameLayout frameLayout3 = new FrameLayout(context);
        t9f.b(frameLayout3, 0.01f, 1.2f);
        int i9 = eyb.U6;
        xv9 W = eyb.W(eyb.u0(i9, aybVar), eyb.s(eyb.u0(i9, aybVar), eyb.u0(i7, aybVar)), 12, 12);
        czb M4 = gzb.M(i9);
        czb p = gzb.p(i9, i7);
        frameLayout3.setBackground(W);
        gzb.j(frameLayout3, W, M4, p, aybVar);
        i4.addView(frameLayout3, j3f.t(-1, -2, 7, 16, 0, 16, 0));
        gd6 a3 = mbf.a(context, 13.0f, i8, false, aybVar);
        a3.setPadding(bm.M(16.0f), bm.M(14.0f), 0, bm.M(14.0f));
        a3.setText(substring);
        frameLayout3.addView(a3, j3f.d(-1, -1.0f, sv7.D1, 0.0f, 0.0f, 30.0f, 0.0f));
        ImageView imageView3 = new ImageView(context);
        imageView3.setImageDrawable(context.getDrawable(R.drawable.ic_ab_other));
        imageView3.setContentDescription(ii6.M0(2131754834, null));
        imageView3.setScaleType(scaleType);
        gzb.s(imageView3, eyb.l5, aybVar, mode);
        frameLayout3.addView(imageView3, j3f.e(40, 48, 21));
        LinearLayout i10 = qs9.i(context, 0);
        i4.addView(i10, j3f.k(16.0f, 12.0f, 16.0f, 0.0f, -1, -2));
        o61 o61Var = new o61(aybVar, context, true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("c ");
        spannableStringBuilder.append((CharSequence) ii6.M0(2131749201, null));
        spannableStringBuilder.setSpan(new ip2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
        o61Var.i(spannableStringBuilder, false, true);
        i10.addView(o61Var, j3f.q(-1, 48, 1.0f, 51, 0, 0, 6, 0));
        o61 o61Var2 = new o61(aybVar, context, true);
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("c ");
        spannableStringBuilder2.append((CharSequence) ii6.M0(2131749195, null));
        spannableStringBuilder2.setSpan(new ip2(R.drawable.msg_share_filled, 0), 0, 1, 33);
        o61Var2.i(spannableStringBuilder2, false, true);
        i10.addView(o61Var2, j3f.q(-1, 48, 1.0f, 51, 6, 0, 0, 0));
        vy0[] vy0VarArr = new vy0[1];
        if (z) {
            na1 na1Var = new na1(context, aybVar);
            na1Var.setGravity(17);
            gzb.X(na1Var, eyb.t6, aybVar);
            na1Var.setText(" " + ii6.M0(2131749200, null) + " ");
            na1Var.setTextSize(14.0f);
            i4.addView(na1Var, j3f.t(sv7.T2, -2, 1, 28, 12, 28, 8));
            i2 = i;
            ql7 ql7Var = new ql7((Object) str, i2, (Object) vy0VarArr, (byte) 9);
            gd6 a4 = mbf.a(context, 14.0f, i8, false, aybVar);
            a4.setText(bm.G2(bm.Q2(ii6.M0(2131749199, null), -1, 0, ql7Var, null), true));
            a4.setGravity(17);
            a4.setMaxWidth(vm5.a(a4.getText(), a4.getPaint()));
            i4.addView(a4, j3f.t(-1, -2, 17, 32, 8, 32, 12));
            t9f.b(a4, 0.05f, 1.2f);
            b = 1;
            a4.setOnClickListener(new x81(ql7Var, b));
        } else {
            i2 = i;
            b = 1;
        }
        vy0Var.N = i4;
        vy0Var.show();
        final byte b2 = 0;
        vy0VarArr[0] = vy0Var;
        frameLayout3.setOnClickListener(new View.OnClickListener() { // from class: ga1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ayb aybVar2 = aybVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b3) {
                    case 0:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, aybVar2).i(ii6.M0(2131748639, null)).j();
                        break;
                    default:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, aybVar2).i(ii6.M0(2131748639, null)).j();
                        break;
                }
            }
        });
        o61Var.setOnClickListener(new View.OnClickListener() { // from class: ga1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ayb aybVar2 = aybVar;
                vy0 vy0Var2 = vy0Var;
                String[] strArr2 = strArr;
                switch (b3) {
                    case 0:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, aybVar2).i(ii6.M0(2131748639, null)).j();
                        break;
                    default:
                        bm.g(strArr2[0]);
                        new m41(vy0Var2.E, aybVar2).i(ii6.M0(2131748639, null)).j();
                        break;
                }
            }
        });
        final pu puVar = new pu((Object) inputGroupCall, i2, (Object) strArr, (Object) frameLayout3, (Object) a3, (Object) vy0Var, (Object) aybVar, (byte) 3);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: ha1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vy0 vy0Var2 = vy0.this;
                my0 my0Var = vy0Var2.c;
                ayb aybVar2 = aybVar;
                t06 I = t06.I(my0Var, aybVar2, frameLayout3);
                String M0 = ii6.M0(2131751726, null);
                String[] strArr2 = strArr;
                I.b(R.drawable.msg_copy, M0, new xw0(strArr2, vy0Var2, aybVar2, (byte) 13), false);
                I.b(R.drawable.msg_qrcode, ii6.M0(2131750423, null), new i41(context, strArr2, (byte) 6), false);
                I.m(R.drawable.msg_delete, puVar, ii6.M0(2131745662, null), z2, true);
                I.c0();
            }
        });
        o61Var2.setOnClickListener(new hi(context, str, strArr, aybVar, vy0Var, (byte) 3));
        if (z2) {
            imageView2.setOnClickListener(new wg((Object) vy0Var, (Object) aybVar, (Object) imageView2, (Object) puVar, (byte) 7));
        }
    }

    @Override // yp6
    public final n55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override // org.telegram.ui.ActionBar.e, yp6
    public final boolean X(MotionEvent motionEvent, boolean z) {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.l7));
        hashSet.add(Integer.valueOf(eyb.u6));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.T8));
        hashSet.add(Integer.valueOf(eyb.R8));
        hashSet.add(Integer.valueOf(eyb.j6));
        hashSet.add(Integer.valueOf(eyb.t9));
        hashSet.add(Integer.valueOf(eyb.u9));
        hashSet.add(Integer.valueOf(eyb.Rl));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.W6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    public final void b0(ArrayList arrayList, sa1 sa1Var) {
        if (arrayList.isEmpty()) {
            return;
        }
        boolean g0 = g0(arrayList);
        ArrayList arrayList2 = this.H;
        if (g0) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList2.remove(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id));
            }
            yi2 yi2Var = sa1Var.e;
            if (yi2Var != null) {
                yi2Var.a(false, true);
            }
            p0();
            return;
        }
        int size2 = arrayList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Integer valueOf = Integer.valueOf(((TLRPC.Message) arrayList.get(i2)).id);
            if (!arrayList2.contains(valueOf)) {
                arrayList2.add(valueOf);
            }
        }
        yi2 yi2Var2 = sa1Var.e;
        if (yi2Var2 != null) {
            yi2Var2.a(true, true);
        }
        p0();
    }

    public final void c0() {
        this.f.setTranslationY(((-this.S) - this.Q) - this.R);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        byte b2 = 0;
        if (!this.s) {
            this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        }
        this.simpleActionBar.setTitle(ii6.M0(2131752571, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 17));
        jva a = this.simpleActionBar.D().a(10, R.drawable.ic_ab_other);
        this.w = a;
        a.setContentDescription(ii6.M0(2131754834, null));
        byte b3 = 4;
        this.w.e(4, R.drawable.msg_archive_hide, ii6.M0(2131749043, null));
        this.w.Q(4, getMessagesController().w());
        c8 e = this.w.e(3, R.drawable.msg_delete, ii6.M0(2131751548, null));
        int i = eyb.j7;
        e.d(getThemedColor(i), getThemedColor(i));
        yjc yjcVar = new yjc(this, new c(this, (byte) 21), new ja1(this), new ja1(this));
        this.c = yjcVar;
        yjcVar.setCaptureSectionsDecoratorAllowed(true);
        this.c.y1();
        this.c.setSectionsDrawBackground(true);
        this.c.h3.r = false;
        ka1 ka1Var = new ka1(b2, context, this);
        this.n = ka1Var;
        this.fragmentView = ka1Var;
        ro4 ro4Var = new ro4(context, null);
        this.h = ro4Var;
        ro4Var.setViewType(8);
        gzb.h(eyb.U6, null, this.h);
        this.h.x = false;
        this.a = new sp0(this, context, this.h);
        this.c.setClipToPadding(false);
        this.c.setEmptyView(this.a);
        yjc yjcVar2 = this.c;
        ob6 ob6Var = new ob6(1, false);
        this.b = ob6Var;
        yjcVar2.setLayoutManager(ob6Var);
        this.c.setVerticalScrollbarPosition(ii6.a0 ? 1 : 2);
        l27 l27Var = new l27(this.c, this.b);
        this.e = l27Var;
        m45 m45Var = this.glassEngine;
        Objects.requireNonNull(m45Var);
        l27Var.h = new mh0(m45Var, (byte) 26);
        this.n.addView(this.c, j3f.e(-1, -1, 3));
        this.n.addView(this.a, j3f.c(-1.0f, -1));
        View view = new View(context);
        this.d = view;
        view.setBackground(getBaseSimpleGlass().b(this.d));
        this.n.addView(this.d, j3f.e(-1, 0, 48));
        this.c.setOnScrollListener(new la1(this));
        boolean z = this.y;
        sp0 sp0Var = this.a;
        if (z) {
            sp0Var.c();
        } else {
            sp0Var.d();
        }
        wt4 wt4Var = new wt4(this.resourceProvider, context, false);
        this.f = wt4Var;
        wt4Var.c.setImageResource(R.drawable.filled_calls_plus);
        this.f.setContentDescription(ii6.M0(2131752609, null));
        this.f.setOnClickListener(new z91(this, b));
        this.n.addView(this.f, wt4.b());
        rm3 rm3Var = new rm3(context);
        this.I = rm3Var;
        rm3Var.setPadding(bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f), bm.M(11.0f), bm.M(7.0f) + bm.M(14.0f));
        this.I.setOnAnimatedHeightChangedListener(new aa1(this, (byte) 1));
        rm3 rm3Var2 = this.I;
        rm0 c = getBaseSimpleGlass().c.c(this.I, null, false);
        c.q(s4e.n(this.resourceProvider));
        c.s(bm.M(24.0f));
        c.r(bm.M(7.0f));
        rm3Var2.setBlurredBackground(c);
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        this.I.addView(frameLayout);
        this.I.j(this.J, true, false);
        ma1 ma1Var = new ma1(this, context, this, this.n, this.resourceProvider);
        this.K = ma1Var;
        this.J.addView(ma1Var);
        this.I.setCallFragmentContextView(this.K);
        this.n.addView(this.I, j3f.d(-1, -2.0f, 48, -5.0f, -14.0f, -5.0f, 0.0f));
        this.n.addView(this.simpleActionBar);
        setBulletinDelegate(new dz(this, b3));
        if (this.s) {
            View view2 = this.fragmentView;
            ja1 ja1Var = new ja1(this);
            WeakHashMap weakHashMap = trc.a;
            lrc.i(view2, ja1Var);
        }
        return this.fragmentView;
    }

    public final void d0() {
        yjc yjcVar = this.c;
        vw5 vw5Var = this.mSystemInsets;
        oh0.i(yjcVar, vw5Var.b, vw5Var.d, a.getCurrentActionBarHeight() + ((int) this.I.c(bm.M(7.0f))), this.P);
        this.d.getLayoutParams().height = this.simpleActionBar.getExtraHeight() + a.getCurrentActionBarHeight() + this.mSystemInsets.b + ((int) this.I.c(bm.M(7.0f)));
        ((ViewGroup.MarginLayoutParams) this.I.getLayoutParams()).topMargin = (oh0.h(this.mSystemInsets.b) - bm.M(14.0f)) - bm.M(7.0f);
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        this.a.setPadding(0, 0, 0, this.S + this.P);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00cd  */
    @Override // ov7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Long l;
        yjc yjcVar;
        int i3;
        TLRPC.User X1;
        byte b;
        ArrayList arrayList;
        ta1 ta1Var;
        byte b2 = 2;
        ArrayList arrayList2 = this.x;
        byte b3 = 1;
        if (i != 1) {
            if (i == sv7.v) {
                if (!this.E || ((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ta1 ta1Var2 = (ta1) it.next();
                    Iterator it2 = ta1Var2.c.iterator();
                    while (it2.hasNext()) {
                        if (arrayList3.contains(Integer.valueOf(((TLRPC.Message) it2.next()).id))) {
                            it2.remove();
                            r3 = 1;
                        }
                    }
                    if (ta1Var2.c.isEmpty()) {
                        it.remove();
                    }
                }
                if (r3 == 0 || (yjcVar = this.c) == null) {
                    return;
                }
                yjcVar.h3.O(true);
                return;
            }
            if (i == sv7.B2) {
                mj7 messagesController = getMessagesController();
                messagesController.getClass();
                this.G = new ArrayList(messagesController.h.keySet());
                yjc yjcVar2 = this.c;
                if (yjcVar2 != null) {
                    yjcVar2.h3.O(true);
                    return;
                }
                return;
            }
            if (i != sv7.V) {
                if (i == sv7.x2 && (l = this.N) != null && l.equals((Long) objArr[0])) {
                    jvc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
                    this.N = null;
                    return;
                }
                return;
            }
            Long l2 = this.N;
            if (l2 == null || ((TLRPC.ChatFull) objArr[0]).id != l2.longValue() || getMessagesController().g1(this.N.longValue(), true, null) == null) {
                return;
            }
            jvc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            this.N = null;
            return;
        }
        if (!this.E || ((Boolean) objArr[2]).booleanValue()) {
            return;
        }
        ArrayList arrayList4 = (ArrayList) objArr[1];
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            int i5 = i4 + 1;
            bb7 bb7Var = (bb7) obj;
            TLRPC.MessageAction messageAction = bb7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionPhoneCall) {
                long a1 = bb7Var.a1();
                long j = a1 == getUserConfig().e() ? bb7Var.k.peer_id.user_id : a1;
                byte b4 = a1 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = bb7Var.k.action.reason;
                if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    b4 = b2;
                }
                if (b4 != 0 || (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) && !(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                    r12 = b4;
                }
                if (!arrayList2.isEmpty()) {
                    ta1 ta1Var3 = (ta1) arrayList2.get(0);
                    ArrayList arrayList5 = ta1Var3.b;
                    if (arrayList5.size() == 1) {
                        i3 = i5;
                        if (((TLRPC.User) arrayList5.get(0)).id == j && ta1Var3.d == r12) {
                            ta1Var3.c.add(0, bb7Var.k);
                            i4 = i3;
                        }
                        ta1 ta1Var4 = new ta1();
                        ArrayList arrayList6 = ta1Var4.c;
                        arrayList6.clear();
                        arrayList6.add(bb7Var.k);
                        ArrayList arrayList7 = ta1Var4.b;
                        arrayList7.clear();
                        X1 = getMessagesController().X1(Long.valueOf(j));
                        if (X1 != null) {
                            arrayList7.add(X1);
                        }
                        ta1Var4.d = r12;
                        ta1Var4.e = bb7Var.L4();
                        arrayList2.add(0, ta1Var4);
                        this.c.h3.O(true);
                        b = b2;
                    }
                }
                i3 = i5;
                ta1 ta1Var42 = new ta1();
                ArrayList arrayList62 = ta1Var42.c;
                arrayList62.clear();
                arrayList62.add(bb7Var.k);
                ArrayList arrayList72 = ta1Var42.b;
                arrayList72.clear();
                X1 = getMessagesController().X1(Long.valueOf(j));
                if (X1 != null) {
                }
                ta1Var42.d = r12;
                ta1Var42.e = bb7Var.L4();
                arrayList2.add(0, ta1Var42);
                this.c.h3.O(true);
                b = b2;
            } else {
                i3 = i5;
                if (messageAction instanceof TLRPC.TL_messageActionConferenceCall) {
                    TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction;
                    long a12 = bb7Var.a1();
                    Set<Long> set = (Set) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new h10(b3)).collect(Collectors.toSet());
                    set.add(Long.valueOf(a12 == getUserConfig().e() ? bb7Var.k.peer_id.user_id : a12));
                    byte b5 = a12 == getUserConfig().e() ? (byte) 0 : (byte) 1;
                    if (b5 == 1 && tL_messageActionConferenceCall.missed) {
                        b5 = b2;
                    }
                    r12 = (b5 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b5;
                    if (arrayList2.isEmpty()) {
                        b = b2;
                        arrayList = arrayList2;
                    } else {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= arrayList2.size()) {
                                b = b2;
                                arrayList = arrayList2;
                                ta1Var = null;
                                break;
                            }
                            ta1Var = (ta1) arrayList2.get(i6);
                            b = b2;
                            arrayList = arrayList2;
                            if (ta1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            }
                            i6++;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                        if (ta1Var != null) {
                            ArrayList arrayList8 = ta1Var.b;
                            ta1Var.c.add(0, bb7Var.k);
                            for (Long l3 : set) {
                                long longValue = l3.longValue();
                                int size2 = arrayList8.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 < size2) {
                                        Object obj2 = arrayList8.get(i7);
                                        i7++;
                                        if (longValue == ((TLRPC.User) obj2).id) {
                                            break;
                                        }
                                    } else {
                                        TLRPC.User X12 = getMessagesController().X1(l3);
                                        if (X12 != null) {
                                            arrayList8.add(X12);
                                        }
                                    }
                                }
                            }
                            this.c.h3.O(true);
                            i4 = i3;
                            b2 = b;
                            arrayList2 = arrayList;
                        }
                    }
                    ta1 ta1Var5 = new ta1();
                    ta1Var5.a = tL_messageActionConferenceCall.call_id;
                    ArrayList arrayList9 = ta1Var5.c;
                    arrayList9.clear();
                    arrayList9.add(bb7Var.k);
                    ArrayList arrayList10 = ta1Var5.b;
                    arrayList10.clear();
                    for (Long l4 : set) {
                        l4.getClass();
                        TLRPC.User X13 = getMessagesController().X1(l4);
                        if (X13 != null) {
                            arrayList10.add(X13);
                        }
                    }
                    ta1Var5.d = r12;
                    ta1Var5.e = bb7Var.L4();
                    arrayList2 = arrayList;
                    arrayList2.add(0, ta1Var5);
                    this.c.h3.O(true);
                } else {
                    b = b2;
                }
            }
            i4 = i3;
            b2 = b;
        }
        jva jvaVar = this.w;
        if (jvaVar != null) {
            jvaVar.setVisibility(arrayList2.isEmpty() ? 8 : 0);
        }
    }

    public final void e0(int i, int i2) {
        if (this.y) {
            return;
        }
        this.y = true;
        sp0 sp0Var = this.a;
        if (sp0Var != null && !this.E) {
            sp0Var.c();
        }
        yjc yjcVar = this.c;
        if (yjcVar != null) {
            yjcVar.h3.O(true);
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        tL_messages_search.limit = i2;
        tL_messages_search.peer = new TLRPC.TL_inputPeerEmpty();
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterPhoneCalls();
        tL_messages_search.q = "";
        tL_messages_search.offset_id = i;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_search, new tf(this, (byte) 10), 2), this.classGuid);
    }

    public final void f0(boolean z) {
        yi2 yi2Var;
        this.simpleActionBar.L();
        this.H.clear();
        int childCount = this.c.getChildCount();
        int i = 0;
        while (true) {
            yjc yjcVar = this.c;
            if (i >= childCount) {
                yjcVar.h3.O(true);
                return;
            }
            View childAt = yjcVar.getChildAt(i);
            if ((childAt instanceof sa1) && (yi2Var = ((sa1) childAt).e) != null) {
                yi2Var.a(false, z);
            }
            i++;
        }
    }

    public final boolean g0(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (this.H.contains(Integer.valueOf(((TLRPC.Message) arrayList.get(i)).id))) {
                return true;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.c, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, eyb.b6));
        wt4 wt4Var = this.f;
        if (wt4Var != null) {
            arrayList.add(new izb(wt4Var.c, 8, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.I9));
            arrayList.add(new izb(this.f.c, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.J9));
            arrayList.add(new izb(this.f.c, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.K9));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x01db, code lost:
    
        if (r5.d != r15) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        TLRPC.messages_Messages messages_messages;
        TLRPC.User X1;
        byte b;
        ta1 ta1Var;
        TLRPC.User X12;
        ArrayList arrayList = this.x;
        byte b2 = 0;
        byte b3 = 1;
        if (tL_error == null) {
            TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
            mj7.s1(this.currentAccount).k4(messages_messages2.users, false);
            mj7.s1(this.currentAccount).d4(messages_messages2.chats, false);
            this.F = messages_messages2.messages.isEmpty();
            ta1 ta1Var2 = !arrayList.isEmpty() ? (ta1) o40.h(1, arrayList) : null;
            int i = 0;
            while (i < messages_messages2.messages.size()) {
                TLRPC.Message message = messages_messages2.messages.get(i);
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction == null || (messageAction instanceof TLRPC.TL_messageActionHistoryClear)) {
                    messages_messages = messages_messages2;
                } else {
                    long C1 = bb7.C1(message.from_id);
                    if (C1 == getUserConfig().e()) {
                        C1 = message.peer_id.user_id;
                    }
                    HashSet hashSet = new HashSet();
                    byte b4 = bb7.C1(message.from_id) == getUserConfig().e() ? b2 : b3;
                    TLRPC.MessageAction messageAction2 = message.action;
                    byte b5 = 2;
                    if (messageAction2 instanceof TLRPC.TL_messageActionConferenceCall) {
                        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) messageAction2;
                        hashSet.add(Long.valueOf(C1));
                        hashSet.addAll((java.util.Collection) Collection.-EL.stream(tL_messageActionConferenceCall.other_participants).map(new h10(b3)).collect(Collectors.toSet()));
                        if (b4 == b3 && tL_messageActionConferenceCall.missed) {
                            b4 = 2;
                        }
                        byte b6 = (b4 == 0 && tL_messageActionConferenceCall.missed) ? (byte) 3 : b4;
                        messages_messages = messages_messages2;
                        if (ta1Var2 != null) {
                            b = b6;
                            if (ta1Var2.a == tL_messageActionConferenceCall.call_id) {
                                ta1Var = ta1Var2;
                                if (ta1Var == null) {
                                    ArrayList arrayList2 = ta1Var.b;
                                    ta1Var.c.add(0, message);
                                    Iterator it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        Long l = (Long) it.next();
                                        long longValue = l.longValue();
                                        int size = arrayList2.size();
                                        int i2 = 0;
                                        while (true) {
                                            if (i2 >= size) {
                                                TLRPC.User X13 = getMessagesController().X1(l);
                                                if (X13 != null) {
                                                    arrayList2.add(X13);
                                                }
                                            } else {
                                                Object obj = arrayList2.get(i2);
                                                i2++;
                                                if (longValue == ((TLRPC.User) obj).id) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    if (ta1Var2 != null && !arrayList.contains(ta1Var2)) {
                                        arrayList.add(ta1Var2);
                                    }
                                    ta1Var2 = new ta1();
                                    ta1Var2.a = tL_messageActionConferenceCall.call_id;
                                    ArrayList arrayList3 = ta1Var2.c;
                                    arrayList3.clear();
                                    arrayList3.add(message);
                                    Iterator it2 = hashSet.iterator();
                                    while (it2.hasNext()) {
                                        Long l2 = (Long) it2.next();
                                        l2.getClass();
                                        ArrayList arrayList4 = ta1Var2.b;
                                        if (Collection.-EL.stream(arrayList4).noneMatch(new bi((byte) 1, C1)) && (X12 = getMessagesController().X1(l2)) != null) {
                                            arrayList4.add(X12);
                                        }
                                    }
                                    ta1Var2.d = b;
                                    TLRPC.MessageAction messageAction3 = message.action;
                                    ta1Var2.e = messageAction3 != null && messageAction3.video;
                                }
                            }
                        } else {
                            b = b6;
                        }
                        int i3 = b2;
                        while (true) {
                            if (i3 >= arrayList.size()) {
                                ta1Var = null;
                                break;
                            }
                            ta1Var = (ta1) arrayList.get(i3);
                            int i4 = i3;
                            if (ta1Var.a == tL_messageActionConferenceCall.call_id) {
                                break;
                            } else {
                                i3 = i4 + 1;
                            }
                        }
                        if (ta1Var == null) {
                        }
                    } else {
                        messages_messages = messages_messages2;
                        hashSet.add(Long.valueOf(C1));
                        TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = message.action.reason;
                        if (b4 == 1 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) {
                            b4 = 2;
                        }
                        byte b7 = (b4 == 0 && ((phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMissed) || (phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy))) ? (byte) 3 : b4;
                        if (ta1Var2 != null) {
                            ArrayList arrayList5 = ta1Var2.b;
                            if (hashSet.size() == arrayList5.size()) {
                                int size2 = arrayList5.size();
                                int i5 = 0;
                                while (true) {
                                    if (i5 < size2) {
                                        Object obj2 = arrayList5.get(i5);
                                        i5++;
                                        if (!hashSet.contains(Long.valueOf(((TLRPC.User) obj2).id))) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        if (ta1Var2 != null && !arrayList.contains(ta1Var2)) {
                            arrayList.add(ta1Var2);
                        }
                        ta1Var2 = new ta1();
                        ta1Var2.c.clear();
                        Iterator it3 = hashSet.iterator();
                        while (it3.hasNext()) {
                            Long l3 = (Long) it3.next();
                            l3.getClass();
                            ArrayList arrayList6 = ta1Var2.b;
                            if (Collection.-EL.stream(arrayList6).noneMatch(new bi(b5, C1)) && (X1 = getMessagesController().X1(l3)) != null) {
                                arrayList6.add(X1);
                            }
                        }
                        ta1Var2.d = b7;
                        TLRPC.MessageAction messageAction4 = message.action;
                        ta1Var2.e = messageAction4 != null && messageAction4.video;
                        ta1Var2.c.add(message);
                    }
                }
                i++;
                messages_messages2 = messages_messages;
                b2 = 0;
                b3 = 1;
            }
            if (ta1Var2 != null && !ta1Var2.c.isEmpty() && !arrayList.contains(ta1Var2)) {
                arrayList.add(ta1Var2);
            }
            z = true;
        } else {
            z = true;
            this.F = true;
        }
        this.y = false;
        if (!this.E) {
            resumeDelayedFragmentAnimation();
        }
        this.E = z;
        this.w.setVisibility(arrayList.isEmpty() ? 8 : 0);
        sp0 sp0Var = this.a;
        if (sp0Var != null) {
            sp0Var.d();
        }
        yjc yjcVar = this.c;
        if (yjcVar != null) {
            yjcVar.h3.O(true);
        }
    }

    public final void i0(de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new c43(getParentActivity(), hashSet));
                    return;
                } else {
                    m41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new c43(getParentActivity(), hashSet));
        } else {
            jvc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // yp6
    public final n55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, boolean z, TLRPC.TL_error tL_error) {
        deVar.dismiss();
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                    showDialog(new c43(getParentActivity(), hashSet));
                    return;
                } else {
                    m41.b0(this).g0(tL_error, false);
                    return;
                }
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        getMessagesController().k4(groupcall.users, false);
        getMessagesController().d4(groupcall.chats, false);
        if (groupcall.participants.isEmpty()) {
            showDialog(new c43(getParentActivity(), hashSet));
        } else {
            jvc.g(getParentActivity(), this.currentAccount, tL_inputGroupCallInviteMessage, z, groupcall.call, null);
        }
    }

    public final void k0(iic iicVar, View view) {
        int i = iicVar.d;
        byte b = 0;
        if (i == 2) {
            m0(true);
            e41 J = m41.b0(this).J(R.raw.contact_check, bm.V2(ii6.M0(2131749179, null)), ii6.M0(2131743443, null), 5000, true, new aa1(this, (byte) 0));
            J.j = 5000;
            J.j();
            return;
        }
        if (i == 1) {
            l0(this);
            return;
        }
        Object obj = iicVar.H;
        boolean z = obj instanceof ta1;
        int i2 = sv7.s;
        if (!z) {
            if (view instanceof va1) {
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", ((va1) view).c.id);
                getNotificationCenter().k(i2, new Object[0]);
                presentFragment(new gw1(bundle), this.r);
                return;
            }
            return;
        }
        ta1 ta1Var = (ta1) obj;
        ArrayList arrayList = ta1Var.c;
        if (this.simpleActionBar.M()) {
            b0(arrayList, (sa1) view);
            return;
        }
        if (ta1Var.a == 0 || arrayList.isEmpty()) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("user_id", bb7.B0((TLRPC.Message) arrayList.get(0)));
            bundle2.putInt("message_id", ((TLRPC.Message) arrayList.get(0)).id);
            getNotificationCenter().k(i2, new Object[0]);
            presentFragment(new gw1(bundle2), this.r);
            return;
        }
        boolean z2 = ta1Var.e;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = ta1Var.b;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            hashSet.add(Long.valueOf(((TLRPC.User) obj2).id));
        }
        TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = new TLRPC.TL_inputGroupCallInviteMessage();
        tL_inputGroupCallInviteMessage.msg_id = ((TLRPC.Message) arrayList.get(0)).id;
        de deVar = new de(3, null, getParentActivity());
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallInviteMessage;
        getgroupcall.limit = getMessagesController().n4.F3.f();
        deVar.setOnCancelListener(new ca1(this, getConnectionsManager().sendRequest(getgroupcall, new ba1(this, deVar, hashSet, tL_inputGroupCallInviteMessage, z2, (byte) 0)), b));
        deVar.r(600L);
    }

    public final void m0(boolean z) {
        if (z == getUserConfig().X) {
            return;
        }
        glc userConfig = getUserConfig();
        if (userConfig.X != z) {
            userConfig.X = z;
            userConfig.u(false);
        }
        this.c.h3.O(true);
        jva jvaVar = this.w;
        if (jvaVar != null) {
            jvaVar.Q(4, getMessagesController().w());
        }
        sv7.f(this.currentAccount).k(sv7.T5, new Object[0]);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    public final void o0(boolean z) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = ii6.M0(2131751548, null);
            deVar.U = ii6.M0(2131751547, null);
        } else {
            deVar.S = ii6.M0(2131751518, null);
            deVar.U = ii6.M0(2131751458, null);
        }
        boolean[] zArr = {false};
        FrameLayout frameLayout = new FrameLayout(getParentActivity());
        dj2 dj2Var = new dj2(getParentActivity(), 1);
        dj2Var.setBackground(eyb.K0(false));
        dj2Var.e(ii6.M0(2131751517, null), "", false, false, false);
        dj2Var.setPadding(ii6.a0 ? bm.M(8.0f) : 0, 0, ii6.a0 ? 0 : bm.M(8.0f), 0);
        frameLayout.addView(dj2Var, j3f.d(-1, 48.0f, 51, 8.0f, 0.0f, 8.0f, 0.0f));
        dj2Var.setOnClickListener(new xe(zArr, (byte) 6));
        alertDialog$Builder.n(frameLayout);
        alertDialog$Builder.j(ii6.M0(2131751557, null), new vh((Object) this, z, (Object) zArr, (byte) 2));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            gzb.X(textView, eyb.k7, null);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.simpleActionBar.M()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        f0(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        e0(0, 50);
        mj7 messagesController = getMessagesController();
        messagesController.getClass();
        this.G = new ArrayList(messagesController.h.keySet());
        q9d q9dVar = this.O;
        if (q9dVar != null) {
            q9dVar.a();
            this.O = null;
        }
        sv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        q9d q9dVar2 = new q9d(notificationCenter, this);
        q9dVar2.b(1);
        q9dVar2.b(sv7.v);
        q9dVar2.b(sv7.B2);
        q9dVar2.b(sv7.V);
        q9dVar2.b(sv7.x2);
        this.O = q9dVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.r = bundle.getBoolean("needFinishFragment", true);
            this.s = this.arguments.getBoolean("hasMainTabs", false);
        }
        this.P = this.s ? bm.M(72.0f) : 0;
        this.Q = this.s ? bm.M(64.0f) : 0;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        q9d q9dVar = this.O;
        if (q9dVar != null) {
            q9dVar.a();
            this.O = null;
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.S = i4;
        d0();
        c0();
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
                jvc.h(getParentActivity(), null, i);
            } else if (i == 103) {
                jvc.l(this.M, null, false, null, getParentActivity(), this, getAccountInstance());
            } else {
                TLRPC.UserFull Y1 = this.L != null ? getMessagesController().Y1(this.L.id) : null;
                jvc.m(this.L, i == 102, i == 102 || (Y1 != null && Y1.video_calls_available), getParentActivity(), null, getAccountInstance());
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        yjc yjcVar = this.c;
        if (yjcVar != null) {
            yjcVar.h3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            yjc yjcVar = this.c;
            if (yjcVar != null) {
                int childCount = yjcVar.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.c.getChildAt(i);
                    if (childAt instanceof sa1) {
                        ((sa1) childAt).d.A(0);
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p0() {
        boolean z;
        boolean M = this.simpleActionBar.M();
        ArrayList arrayList = this.H;
        if (M) {
            z = true;
            if (arrayList.isEmpty()) {
                f0(true);
                return;
            }
        } else {
            cva cvaVar = this.simpleActionBar;
            if (cvaVar.e == null) {
                cvaVar.A().c(2, R.drawable.msg_delete, bm.M(54.0f), ii6.M0(2131751557, null));
            }
            this.simpleActionBar.f0();
            z = false;
        }
        this.simpleActionBar.Y(arrayList.size(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // yp6
    public final void w() {
        if (this.b.K0() < 15) {
            this.c.D0(0);
            return;
        }
        l27 l27Var = this.e;
        l27Var.b = 1;
        l27Var.d(0, 0, false, false);
    }

    public wa1() {
        this(null);
    }

    @Override // yp6
    public final void H() {
    }
}
