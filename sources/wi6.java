// default package

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wi6 extends e {
    public xod H;
    public or5 I;
    public ri6 J;
    public xod K;
    public FrameLayout L;
    public fqd M;
    public lga N;
    public ri6 O;
    public xod P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public vi6 W;
    public df X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public e6b c;
    public e6b d;
    public TLRPC.TL_chatInviteExported e;
    public ti6 f;
    public xod h;
    public lod n;
    public ui6 r;
    public TextView s;
    public xod w;
    public TextView x;
    public or5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public wi6(int i, long j) {
        super(null);
        this.Q = -3;
        this.S = new ArrayList();
        this.T = new int[]{3600, 86400, 604800};
        this.U = new ArrayList();
        this.V = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.zi));
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.v6));
        hashSet.add(Integer.valueOf(ord.F6));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x04ad  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        float f;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        if (!z) {
            this.simpleActionBar.setTitle(qo6.M0(2131747906, null));
        } else if (z) {
            this.simpleActionBar.setTitle(qo6.M0(2131751200, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new t46(this, b2));
        this.simpleActionBar.D(1, qo6.M0(!z ? 2131751676 : 2131745508, null), null, null);
        qi6 qi6Var = new qi6(this, context);
        lga lgaVar = new lga(context, qi6Var, this.resourceProvider, true);
        this.N = lgaVar;
        lgaVar.setDrawBackground(true);
        this.N.setOverScrollMode(0);
        ub1 ub1Var = new ub1((byte) 4, context, this);
        this.fragmentView = ub1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        d93 d93Var = d93.h;
        layoutTransition.setInterpolator(2, d93Var);
        layoutTransition.setInterpolator(0, d93Var);
        layoutTransition.setInterpolator(4, d93Var);
        layoutTransition.setInterpolator(1, d93Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, d93Var);
        qi6Var.setLayoutTransition(layoutTransition);
        qi6Var.setOrientation(1);
        qi6Var.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(91.0f));
        this.N.addView(qi6Var);
        or5 or5Var = new or5(context);
        this.y = or5Var;
        or5Var.setText(qo6.M0(2131748621, null));
        qi6Var.addView(this.y);
        e6b e6bVar = new e6b(context, null);
        this.d = e6bVar;
        qi6Var.addView(e6bVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(qo6.M0(2131743588, null));
        this.x.setOnClickListener(new j46(this, context, (byte) 7));
        this.d.setCallback(new mi6(this, b2));
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.T;
            if (i >= iArr.length) {
                break;
            }
            i = qz6.f(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, qo6.G(1, "Hours", new Object[0]), qo6.G(1, "Days", new Object[0]), qo6.G(1, "Weeks", new Object[0]), qo6.M0(2131747771, null));
        qi6Var.addView(this.x, tzg.o(-1, 50));
        xod xodVar = new xod(12, this.resourceProvider, context);
        this.H = xodVar;
        xodVar.setText(qo6.M0(2131743589, null));
        qi6Var.addView(this.H);
        or5 or5Var2 = new or5(context);
        this.I = or5Var2;
        or5Var2.setText(qo6.M0(2131748619, null));
        qi6Var.addView(this.I);
        e6b e6bVar2 = new e6b(context, null);
        this.c = e6bVar2;
        e6bVar2.setCallback(new mi6(this, b3));
        k0();
        qi6Var.addView(this.c);
        ri6 ri6Var = new ri6(context, (byte) 0);
        this.J = ri6Var;
        ri6Var.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        this.J.setGravity(16);
        this.J.setTextSize(1, 16.0f);
        this.J.setHint(qo6.M0(2131743069, null));
        this.J.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.J.setInputType(2);
        this.J.addTextChangedListener(new si6(this, (byte) 0));
        qi6Var.addView(this.J, tzg.o(-1, 50));
        xod xodVar2 = new xod(12, this.resourceProvider, context);
        this.K = xodVar2;
        xodVar2.setText(qo6.M0(2131743070, null));
        qi6Var.addView(this.K);
        kq7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat O0 = messagesController.O0(Long.valueOf(j));
        boolean z2 = (!yg2.t0(O0) || O0.join_request || O0.join_to_send) ? false : true;
        ti6 ti6Var = new ti6(context);
        this.f = ti6Var;
        int i2 = ord.X5;
        qsd.h(i2, null, ti6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(qo6.M0(2131754160, null), false, false);
        this.f.setOnClickListener(new x6((byte) 4, this, z2));
        qi6Var.addView(this.f, tzg.o(-1, 56));
        xod xodVar3 = new xod(12, this.resourceProvider, context);
        this.h = xodVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(qo6.M0(2131754134, null));
        } else {
            xodVar3.setText(qo6.M0(2131754155, null));
        }
        qi6Var.addView(this.h);
        if (O0 == null || O0.username == null) {
            TLRPC.ChatFull P0 = kq7.w1(this.currentAccount).P0(j);
            if ((this.e == null && yg2.V(kq7.w1(this.currentAccount).O0(Long.valueOf(j))) && P0 != null && P0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                lod lodVar = new lod(context);
                this.n = lodVar;
                qsd.h(i2, null, lodVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(qo6.M0(2131745721, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new j46(this, new Runnable[1], (byte) 8));
                qi6Var.addView(this.n, tzg.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                qsd.X(this.s, ord.u6, null);
                ui6 ui6Var = new ui6(this, context, qo6.M0(getConnectionsManager().isTestBackend() ? 2131745715 : 2131745716, null), this.resourceProvider);
                this.r = ui6Var;
                ui6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                qsd.h(i2, getResourceProvider(), this.r);
                ui6 ui6Var2 = this.r;
                ui6Var2.getClass();
                ui6Var2.d(new xa2(ui6Var2, b));
                this.r.addView(this.s, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                ui6 ui6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                ui6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(ui6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                ui6Var3.addView(imageView, tzg.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                p04 p04Var = ui6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) p04Var.getLayoutParams();
                layoutParams.leftMargin = an.M(24.0f);
                p04Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(an.M(-1.0f));
                imageView.setTranslationX(an.M(1.0f));
                qi6Var.addView(this.r, tzg.o(-1, 48));
                this.r.setVisibility(8);
                xod xodVar4 = new xod(12, this.resourceProvider, context);
                this.w = xodVar4;
                if (this.e != null) {
                    xodVar4.setText(qo6.M0(2131745719, null));
                } else {
                    xodVar4.setText(an.d4(qo6.M0(2131745720, null), new pi6(this, (byte) 0)));
                }
                qi6Var.addView(this.w, tzg.o(-1, -2));
                ri6 ri6Var2 = new ri6(context, (byte) 1);
                this.O = ri6Var2;
                ri6Var2.addTextChangedListener(new si6(this, (byte) 1));
                this.O.setCursorVisible(false);
                this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.O.setGravity(16);
                this.O.setHint(qo6.M0(2131748535, null));
                ri6 ri6Var3 = this.O;
                int i3 = ord.s6;
                qsd.D(ri6Var3, i3, null);
                this.O.setLines(1);
                this.O.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
                this.O.setSingleLine();
                ri6 ri6Var4 = this.O;
                int i4 = ord.A6;
                qsd.X(ri6Var4, i4, null);
                this.O.setTextSize(1, 16.0f);
                qi6Var.addView(this.O, tzg.o(-1, 50));
                xod xodVar5 = new xod(12, this.resourceProvider, context);
                this.P = xodVar5;
                xodVar5.setText(qo6.M0(2131748536, null));
                qi6Var.addView(this.P);
                if (z) {
                    fqd fqdVar = new fqd(context);
                    this.M = fqdVar;
                    qsd.h(i2, null, fqdVar);
                    this.M.b(qo6.M0(2131745584, null), false);
                    qsd.X(this.M.getTextView(), ord.j7, null);
                    this.M.setOnClickListener(new t75(this, (byte) 24));
                    qi6Var.addView(this.M);
                }
                ub1Var.addView(this.N, tzg.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                qsd.h(ord.U6, getResourceProvider(), frameLayout);
                new ka6(ub1Var, false, new wo0((byte) 16));
                ub1Var.addView(this.L, tzg.e(-1, -2, 80));
                qsd.h(i2, null, this.y);
                qsd.h(i2, null, this.d);
                qsd.h(i2, null, this.x);
                qsd.h(i2, null, this.I);
                qsd.h(i2, null, this.c);
                qsd.h(i2, null, this.J);
                qsd.h(i2, null, this.O);
                qsd.X(this.J, i4, null);
                qsd.D(this.J, i3, null);
                qsd.X(this.x, i4, null);
                qsd.D(this.x, i3, null);
                this.J.setCursorVisible(false);
                l0(this.e);
                ub1Var.setClipChildren(false);
                this.N.setClipChildren(false);
                qi6Var.setClipChildren(false);
                return ub1Var;
            }
        }
        f = -1.0f;
        ri6 ri6Var22 = new ri6(context, (byte) 1);
        this.O = ri6Var22;
        ri6Var22.addTextChangedListener(new si6(this, (byte) 1));
        this.O.setCursorVisible(false);
        this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.O.setGravity(16);
        this.O.setHint(qo6.M0(2131748535, null));
        ri6 ri6Var32 = this.O;
        int i32 = ord.s6;
        qsd.D(ri6Var32, i32, null);
        this.O.setLines(1);
        this.O.setPadding(an.M(22.0f), 0, an.M(22.0f), 0);
        this.O.setSingleLine();
        ri6 ri6Var42 = this.O;
        int i42 = ord.A6;
        qsd.X(ri6Var42, i42, null);
        this.O.setTextSize(1, 16.0f);
        qi6Var.addView(this.O, tzg.o(-1, 50));
        xod xodVar52 = new xod(12, this.resourceProvider, context);
        this.P = xodVar52;
        xodVar52.setText(qo6.M0(2131748536, null));
        qi6Var.addView(this.P);
        if (z) {
        }
        ub1Var.addView(this.N, tzg.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        qsd.h(ord.U6, getResourceProvider(), frameLayout2);
        new ka6(ub1Var, false, new wo0((byte) 16));
        ub1Var.addView(this.L, tzg.e(-1, -2, 80));
        qsd.h(i2, null, this.y);
        qsd.h(i2, null, this.d);
        qsd.h(i2, null, this.x);
        qsd.h(i2, null, this.I);
        qsd.h(i2, null, this.c);
        qsd.h(i2, null, this.J);
        qsd.h(i2, null, this.O);
        qsd.X(this.J, i42, null);
        qsd.D(this.J, i32, null);
        qsd.X(this.x, i42, null);
        qsd.D(this.x, i32, null);
        this.J.setCursorVisible(false);
        l0(this.e);
        ub1Var.setClipChildren(false);
        this.N.setClipChildren(false);
        qi6Var.setClipChildren(false);
        return ub1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lga getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void i0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(qo6.s(j, false));
        int currentTime = i - getConnectionsManager().getCurrentTime();
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (true) {
            iArr = this.T;
            if (i2 >= iArr.length) {
                break;
            }
            if (!z && currentTime < iArr[i2]) {
                arrayList.add(Integer.valueOf(currentTime));
                i3 = i2;
                z = true;
            }
            i2 = qz6.f(iArr[i2], i2, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(currentTime));
            i3 = iArr.length;
        }
        int size = arrayList.size();
        int i4 = size + 1;
        String[] strArr = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 == size) {
                strArr[i5] = qo6.M0(2131747771, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = qo6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = qo6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = qo6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = qo6.M0(2131748170, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = qo6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = qo6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i) {
        int[] iArr;
        int i2;
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        while (true) {
            iArr = this.V;
            if (i3 >= iArr.length) {
                break;
            }
            if (!z && i <= (i2 = iArr[i3])) {
                if (i != i2) {
                    arrayList.add(Integer.valueOf(i));
                }
                i4 = i3;
                z = true;
            }
            i3 = qz6.f(iArr[i3], i3, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(i));
            i4 = iArr.length;
        }
        int size = arrayList.size();
        int i5 = size + 1;
        String[] strArr = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 == size) {
                strArr[i6] = qo6.M0(2131747771, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    public final void k0() {
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.V;
            if (i >= iArr.length) {
                this.c.b(3, null, "1", "10", "100", qo6.M0(2131747771, null));
                return;
            }
            i = qz6.f(iArr[i], i, 1, arrayList);
        }
    }

    public final void l0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        this.e = tL_chatInviteExported;
        if (this.fragmentView == null || tL_chatInviteExported == null) {
            return;
        }
        int i = tL_chatInviteExported.expire_date;
        if (i > 0) {
            i0(i);
            this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
        } else {
            this.Z = 0;
        }
        int i2 = tL_chatInviteExported.usage_limit;
        if (i2 > 0) {
            j0(i2);
            this.J.setText(Integer.toString(tL_chatInviteExported.usage_limit));
        }
        ti6 ti6Var = this.f;
        if (ti6Var != null) {
            qsd.h(ord.X5, null, ti6Var);
            this.f.setChecked(tL_chatInviteExported.request_needed);
        }
        m0(!tL_chatInviteExported.request_needed);
        if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
            p24.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
            this.O.setText(spannableStringBuilder);
        }
        lod lodVar = this.n;
        if (lodVar != null) {
            lodVar.setChecked(tL_chatInviteExported.subscription_pricing != null);
        }
        if (tL_chatInviteExported.subscription_pricing != null) {
            ti6 ti6Var2 = this.f;
            if (ti6Var2 != null) {
                ti6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            xod xodVar = this.h;
            if (xodVar != null) {
                xodVar.setText(qo6.M0(2131754154, null));
            }
        }
        ui6 ui6Var = this.r;
        if (ui6Var != null) {
            ui6Var.setVisibility(tL_chatInviteExported.subscription_pricing != null ? 0 : 8);
            this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
            this.r.d.setClickable(false);
            this.r.d.setFocusable(false);
            this.r.d.setFocusableInTouchMode(false);
            this.r.d.setLongClickable(false);
        }
    }

    public final void m0(boolean z) {
        this.I.setVisibility(z ? 0 : 8);
        this.c.setVisibility(z ? 0 : 8);
        this.J.setVisibility(z ? 0 : 8);
        this.K.setVisibility(z ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
