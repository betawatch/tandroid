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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wc6 extends e {
    public fje H;
    public bm5 I;
    public rc6 J;
    public fje K;
    public FrameLayout L;
    public nke M;
    public m8a N;
    public rc6 O;
    public fje P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public vc6 W;
    public ze X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public xwa c;
    public xwa d;
    public o2c e;
    public tc6 f;
    public fje h;
    public tie n;
    public uc6 r;
    public TextView s;
    public fje w;
    public TextView x;
    public bm5 y;

    /* JADX WARN: Multi-variable type inference failed */
    public wc6(int i, long j) {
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
        hashSet.add(Integer.valueOf(yle.zi));
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.F6));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x04ad  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        o2c o2cVar;
        float f;
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        if (!z) {
            this.simpleActionBar.setTitle(fj6.M0(2131747873, null));
        } else if (z) {
            this.simpleActionBar.setTitle(fj6.M0(2131751200, null));
        }
        byte b2 = 2;
        this.simpleActionBar.setActionBarMenuOnItemClick(new gz5(this, b2));
        this.simpleActionBar.D(1, fj6.M0(!z ? 2131751676 : 2131745475, null), null, null);
        qc6 qc6Var = new qc6(this, context);
        m8a m8aVar = new m8a(context, qc6Var, this.resourceProvider, true);
        this.N = m8aVar;
        m8aVar.setDrawBackground(true);
        this.N.setOverScrollMode(0);
        qa1 qa1Var = new qa1((byte) 4, context, this);
        this.fragmentView = qa1Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        i63 i63Var = i63.h;
        layoutTransition.setInterpolator(2, i63Var);
        layoutTransition.setInterpolator(0, i63Var);
        layoutTransition.setInterpolator(4, i63Var);
        layoutTransition.setInterpolator(1, i63Var);
        byte b3 = 3;
        layoutTransition.setInterpolator(3, i63Var);
        qc6Var.setLayoutTransition(layoutTransition);
        qc6Var.setOrientation(1);
        qc6Var.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(91.0f));
        this.N.addView(qc6Var);
        bm5 bm5Var = new bm5(context);
        this.y = bm5Var;
        bm5Var.setText(fj6.M0(2131748618, null));
        qc6Var.addView(this.y);
        xwa xwaVar = new xwa(context, null);
        this.d = xwaVar;
        qc6Var.addView(xwaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(fj6.M0(2131743554, null));
        this.x.setOnClickListener(new wy5(this, context, (byte) 7));
        this.d.setCallback(new mc6(this, b2));
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.T;
            if (i >= iArr.length) {
                break;
            }
            i = zt6.g(iArr[i], i, 1, arrayList);
        }
        this.d.b(3, null, fj6.G(1, "Hours", new Object[0]), fj6.G(1, "Days", new Object[0]), fj6.G(1, "Weeks", new Object[0]), fj6.M0(2131747738, null));
        qc6Var.addView(this.x, euh.o(-1, 50));
        fje fjeVar = new fje(12, this.resourceProvider, context);
        this.H = fjeVar;
        fjeVar.setText(fj6.M0(2131743555, null));
        qc6Var.addView(this.H);
        bm5 bm5Var2 = new bm5(context);
        this.I = bm5Var2;
        bm5Var2.setText(fj6.M0(2131748616, null));
        qc6Var.addView(this.I);
        xwa xwaVar2 = new xwa(context, null);
        this.c = xwaVar2;
        xwaVar2.setCallback(new mc6(this, b3));
        k0();
        qc6Var.addView(this.c);
        rc6 rc6Var = new rc6(context, (byte) 0);
        this.J = rc6Var;
        rc6Var.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        this.J.setGravity(16);
        this.J.setTextSize(1, 16.0f);
        this.J.setHint(fj6.M0(2131743035, null));
        this.J.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.J.setInputType(2);
        this.J.addTextChangedListener(new sc6(this, (byte) 0));
        qc6Var.addView(this.J, euh.o(-1, 50));
        fje fjeVar2 = new fje(12, this.resourceProvider, context);
        this.K = fjeVar2;
        fjeVar2.setText(fj6.M0(2131743036, null));
        qc6Var.addView(this.K);
        mk7 messagesController = getMessagesController();
        long j = this.b;
        bxb O0 = messagesController.O0(Long.valueOf(j));
        boolean z2 = (!qe2.t0(O0) || O0.join_request || O0.join_to_send) ? false : true;
        tc6 tc6Var = new tc6(context);
        this.f = tc6Var;
        int i2 = yle.X5;
        ane.h(i2, null, tc6Var);
        this.f.setTag(Integer.valueOf(i2));
        this.f.f(fj6.M0(2131754160, null), false, false);
        this.f.setOnClickListener(new w6(this, z2, (byte) 4));
        qc6Var.addView(this.f, euh.o(-1, 56));
        fje fjeVar3 = new fje(12, this.resourceProvider, context);
        this.h = fjeVar3;
        if (z2) {
            this.f.setCheckBoxIcon(R.drawable.permission_locked);
            this.h.setText(fj6.M0(2131754134, null));
        } else {
            fjeVar3.setText(fj6.M0(2131754155, null));
        }
        qc6Var.addView(this.h);
        if (O0 == null || O0.username == null) {
            dxb P0 = mk7.w1(this.currentAccount).P0(j);
            if ((this.e == null && qe2.V(mk7.w1(this.currentAccount).O0(Long.valueOf(j))) && P0 != null && P0.paid_media_allowed) || ((o2cVar = this.e) != null && o2cVar.subscription_pricing != null)) {
                tie tieVar = new tie(context);
                this.n = tieVar;
                ane.h(i2, null, tieVar);
                this.n.setDrawCheckRipple(true);
                this.n.f(fj6.M0(2131745688, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(R.drawable.permission_locked);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new wy5(this, new Runnable[1], (byte) 8));
                qc6Var.addView(this.n, euh.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                ane.X(this.s, yle.u6, null);
                uc6 uc6Var = new uc6(this, context, fj6.M0(getConnectionsManager().isTestBackend() ? 2131745682 : 2131745683, null), this.resourceProvider);
                this.r = uc6Var;
                uc6Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                ane.h(i2, getResourceProvider(), this.r);
                uc6 uc6Var2 = this.r;
                uc6Var2.getClass();
                uc6Var2.d(new y82(uc6Var2, b));
                this.r.addView(this.s, euh.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                uc6 uc6Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate();
                uc6Var3.getClass();
                f = -1.0f;
                ImageView imageView = new ImageView(uc6Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                uc6Var3.addView(imageView, euh.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                px3 px3Var = uc6Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) px3Var.getLayoutParams();
                layoutParams.leftMargin = nm.M(24.0f);
                px3Var.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(nm.M(-1.0f));
                imageView.setTranslationX(nm.M(1.0f));
                qc6Var.addView(this.r, euh.o(-1, 48));
                this.r.setVisibility(8);
                fje fjeVar4 = new fje(12, this.resourceProvider, context);
                this.w = fjeVar4;
                if (this.e != null) {
                    fjeVar4.setText(fj6.M0(2131745686, null));
                } else {
                    fjeVar4.setText(nm.d4(fj6.M0(2131745687, null), new pc6(this, (byte) 0)));
                }
                qc6Var.addView(this.w, euh.o(-1, -2));
                rc6 rc6Var2 = new rc6(context, (byte) 1);
                this.O = rc6Var2;
                rc6Var2.addTextChangedListener(new sc6(this, (byte) 1));
                this.O.setCursorVisible(false);
                this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
                this.O.setGravity(16);
                this.O.setHint(fj6.M0(2131748532, null));
                rc6 rc6Var3 = this.O;
                int i3 = yle.s6;
                ane.D(rc6Var3, i3, null);
                this.O.setLines(1);
                this.O.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
                this.O.setSingleLine();
                rc6 rc6Var4 = this.O;
                int i4 = yle.A6;
                ane.X(rc6Var4, i4, null);
                this.O.setTextSize(1, 16.0f);
                qc6Var.addView(this.O, euh.o(-1, 50));
                fje fjeVar5 = new fje(12, this.resourceProvider, context);
                this.P = fjeVar5;
                fjeVar5.setText(fj6.M0(2131748533, null));
                qc6Var.addView(this.P);
                if (z) {
                    nke nkeVar = new nke(context);
                    this.M = nkeVar;
                    ane.h(i2, null, nkeVar);
                    this.M.b(fj6.M0(2131745551, null), false);
                    ane.X(this.M.getTextView(), yle.j7, null);
                    this.M.setOnClickListener(new t35(this, (byte) 24));
                    qc6Var.addView(this.M);
                }
                qa1Var.addView(this.N, euh.c(f, -1));
                FrameLayout frameLayout = new FrameLayout(context);
                this.L = frameLayout;
                ane.h(yle.U6, getResourceProvider(), frameLayout);
                new o46(qa1Var, false, new ao0((byte) 16));
                qa1Var.addView(this.L, euh.e(-1, -2, 80));
                ane.h(i2, null, this.y);
                ane.h(i2, null, this.d);
                ane.h(i2, null, this.x);
                ane.h(i2, null, this.I);
                ane.h(i2, null, this.c);
                ane.h(i2, null, this.J);
                ane.h(i2, null, this.O);
                ane.X(this.J, i4, null);
                ane.D(this.J, i3, null);
                ane.X(this.x, i4, null);
                ane.D(this.x, i3, null);
                this.J.setCursorVisible(false);
                l0(this.e);
                qa1Var.setClipChildren(false);
                this.N.setClipChildren(false);
                qc6Var.setClipChildren(false);
                return qa1Var;
            }
        }
        f = -1.0f;
        rc6 rc6Var22 = new rc6(context, (byte) 1);
        this.O = rc6Var22;
        rc6Var22.addTextChangedListener(new sc6(this, (byte) 1));
        this.O.setCursorVisible(false);
        this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.O.setGravity(16);
        this.O.setHint(fj6.M0(2131748532, null));
        rc6 rc6Var32 = this.O;
        int i32 = yle.s6;
        ane.D(rc6Var32, i32, null);
        this.O.setLines(1);
        this.O.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        this.O.setSingleLine();
        rc6 rc6Var42 = this.O;
        int i42 = yle.A6;
        ane.X(rc6Var42, i42, null);
        this.O.setTextSize(1, 16.0f);
        qc6Var.addView(this.O, euh.o(-1, 50));
        fje fjeVar52 = new fje(12, this.resourceProvider, context);
        this.P = fjeVar52;
        fjeVar52.setText(fj6.M0(2131748533, null));
        qc6Var.addView(this.P);
        if (z) {
        }
        qa1Var.addView(this.N, euh.c(f, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.L = frameLayout2;
        ane.h(yle.U6, getResourceProvider(), frameLayout2);
        new o46(qa1Var, false, new ao0((byte) 16));
        qa1Var.addView(this.L, euh.e(-1, -2, 80));
        ane.h(i2, null, this.y);
        ane.h(i2, null, this.d);
        ane.h(i2, null, this.x);
        ane.h(i2, null, this.I);
        ane.h(i2, null, this.c);
        ane.h(i2, null, this.J);
        ane.h(i2, null, this.O);
        ane.X(this.J, i42, null);
        ane.D(this.J, i32, null);
        ane.X(this.x, i42, null);
        ane.D(this.x, i32, null);
        this.J.setCursorVisible(false);
        l0(this.e);
        qa1Var.setClipChildren(false);
        this.N.setClipChildren(false);
        qc6Var.setClipChildren(false);
        return qa1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final m8a getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void i0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(fj6.s(j, false));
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
            i2 = zt6.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = fj6.M0(2131747738, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = fj6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = fj6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = fj6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = fj6.M0(2131748137, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = fj6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = fj6.D0().B0().format(1000 * j);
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
            i3 = zt6.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = fj6.M0(2131747738, null);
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
                this.c.b(3, null, "1", "10", "100", fj6.M0(2131747738, null));
                return;
            }
            i = zt6.g(iArr[i], i, 1, arrayList);
        }
    }

    public final void l0(o2c o2cVar) {
        this.e = o2cVar;
        if (this.fragmentView == null || o2cVar == null) {
            return;
        }
        int i = o2cVar.expire_date;
        if (i > 0) {
            i0(i);
            this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
        } else {
            this.Z = 0;
        }
        int i2 = o2cVar.usage_limit;
        if (i2 > 0) {
            j0(i2);
            this.J.setText(Integer.toString(o2cVar.usage_limit));
        }
        tc6 tc6Var = this.f;
        if (tc6Var != null) {
            ane.h(yle.X5, null, tc6Var);
            this.f.setChecked(o2cVar.request_needed);
        }
        m0(!o2cVar.request_needed);
        if (!TextUtils.isEmpty(o2cVar.title)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o2cVar.title);
            oz3.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
            this.O.setText(spannableStringBuilder);
        }
        tie tieVar = this.n;
        if (tieVar != null) {
            tieVar.setChecked(o2cVar.subscription_pricing != null);
        }
        if (o2cVar.subscription_pricing != null) {
            tc6 tc6Var2 = this.f;
            if (tc6Var2 != null) {
                tc6Var2.setChecked(false);
                this.f.setCheckBoxIcon(R.drawable.permission_locked);
            }
            fje fjeVar = this.h;
            if (fjeVar != null) {
                fjeVar.setText(fj6.M0(2131754154, null));
            }
        }
        uc6 uc6Var = this.r;
        if (uc6Var != null) {
            uc6Var.setVisibility(o2cVar.subscription_pricing != null ? 0 : 8);
            this.r.setText(Long.toString(o2cVar.subscription_pricing.amount));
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
