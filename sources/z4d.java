// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class z4d extends mjc implements kv7 {
    public dd6 E;
    public LinearLayout F;
    public TextView G;
    public TextView H;
    public TextView I;
    public o61 J;
    public boolean K;
    public String L;
    public boolean M;
    public boolean N;
    public int P;
    public int Q;
    public int R;
    public long S;
    public DecimalFormat U;
    public boolean V;
    public final boolean e;
    public i4d f;
    public EditTextBoldCursor h;
    public jyb n;
    public FrameLayout r;
    public ImageView s;
    public TextView w;
    public TextView x;
    public TextView y;
    public int O = 6;
    public final nd T = new nd(this, 14);

    public z4d(boolean z) {
        this.e = z;
    }

    public static void g0(SpannableStringBuilder spannableStringBuilder, int i, CharSequence charSequence) {
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) String.valueOf(i));
        spannableStringBuilder.setSpan(new ttc(), length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append(' ').append(charSequence);
    }

    public static String i0(long j) {
        BigDecimal scale = BigDecimal.valueOf(j, 9).setScale(2, RoundingMode.DOWN);
        return (scale.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : scale.stripTrailingZeros()).toPlainString();
    }

    public static BigDecimal m0(String str) {
        if (TextUtils.isEmpty(str)) {
            return BigDecimal.ZERO;
        }
        try {
            BigDecimal bigDecimal = new BigDecimal(str.replace(',', '.'));
            return bigDecimal.signum() < 0 ? BigDecimal.ZERO : bigDecimal;
        } catch (NumberFormatException unused) {
            return BigDecimal.ZERO;
        }
    }

    @Override // mjc
    public final CharSequence b0() {
        return fi6.M0(this.e ? 2131742431 : 2131742533, null);
    }

    @Override // mjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.fragmentView = createView;
        final byte b = 1;
        createView.setFocusableInTouchMode(true);
        this.a.setVisibility(8);
        View view = this.fragmentView;
        int i = vxb.X5;
        xyb.h(i, getResourceProvider(), view);
        xyb.h(i, getResourceProvider(), this.actionBar);
        final byte b2 = 0;
        this.actionBar.setCastShadows(false);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        int M = bm.M(22.0f);
        int i2 = vxb.U6;
        ShapeDrawable Y = vxb.Y(M, getThemedColor(i2));
        tyb M2 = xyb.M(i2);
        rxb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(Y);
        xyb.j(frameLayout2, Y, M2, null, resourceProvider);
        frameLayout.addView(this.r, x2f.d(-1, -2.0f, 48, 16.0f, 8.0f, 16.0f, 0.0f));
        ImageView g = c5d.g(context, 40);
        this.s = g;
        this.r.addView(g, x2f.d(40, 40.0f, 19, 12.0f, 10.0f, 0.0f, 10.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        this.r.addView(linearLayout, x2f.d(-1, -2.0f, 19, 64.0f, 10.0f, 48.0f, 10.0f));
        TextView textView = new TextView(context);
        this.w = textView;
        textView.setTextSize(1, 15.0f);
        this.w.setTypeface(bm.o());
        xyb.X(this.w, vxb.A6, getResourceProvider());
        linearLayout.addView(this.w, x2f.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.x = textView2;
        textView2.setTextSize(1, 14.0f);
        TextView textView3 = this.x;
        int i3 = vxb.t6;
        xyb.X(textView3, i3, getResourceProvider());
        linearLayout.addView(this.x, x2f.k(0.0f, 1.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.msg_help);
        xyb.s(imageView, i3, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        int i4 = vxb.c6;
        tv9 c0 = vxb.c0(getThemedColor(i4), 1, -1);
        tyb M3 = xyb.M(i4);
        rxb resourceProvider2 = getResourceProvider();
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, M3, resourceProvider2);
        imageView.setOnClickListener(new yrb(this, context, (byte) 22));
        this.r.addView(imageView, x2f.d(40, 40.0f, 21, 0.0f, 0.0f, 6.0f, 0.0f));
        jyb jybVar = new jyb((byte) 23, context, this);
        this.n = jybVar;
        jybVar.setOrientation(1);
        this.n.setClipChildren(false);
        this.n.setClipToPadding(false);
        frameLayout.addView(this.n, x2f.e(-1, -2, 17));
        i4d i4dVar = new i4d(0, getResourceProvider(), context);
        this.f = i4dVar;
        this.n.addView(i4dVar, x2f.t(-1, 64, 49, 16, 0, 16, 0));
        this.f.d(c.D(this.currentAccount), false);
        EditTextBoldCursor editText = this.f.getEditText();
        this.h = editText;
        editText.setFilters(new InputFilter[]{new gx1(b)});
        this.h.setImeOptions(33554438);
        this.h.setOnEditorActionListener(new vlc(this, (byte) 3));
        this.h.addTextChangedListener(new y4d(this, b2));
        TextView textView4 = new TextView(context);
        this.y = textView4;
        textView4.setTextSize(1, 14.0f);
        this.y.setTypeface(bm.q1("fonts/gram.ttf"));
        this.y.setGravity(17);
        this.y.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        xyb.Y(this.y, xyb.p(i, i3), getResourceProvider());
        this.y.setBackground(vxb.Y(bm.M(14.0f), vxb.p1(0.08f, getThemedColor(i3))));
        this.n.addView(this.y, x2f.t(-2, 28, 49, 0, 8, 0, 0));
        dd6 dd6Var = new dd6(context, getResourceProvider());
        this.E = dd6Var;
        xyb.X(dd6Var, vxb.k7, getResourceProvider());
        dd6 dd6Var2 = this.E;
        int i5 = vxb.xi;
        xyb.G(dd6Var2, i5, getResourceProvider());
        this.E.setTextSize(1, 14.0f);
        this.E.setGravity(17);
        this.E.setTypeface(bm.o());
        this.E.setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
        this.E.setAlpha(0.0f);
        this.n.addView(this.E, x2f.t(-1, -2, 49, 16, 10, 16, 0));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.F = linearLayout2;
        linearLayout2.setOrientation(1);
        this.F.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f));
        this.F.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{vxb.p1(0.0f, getThemedColor(i)), getThemedColor(i), getThemedColor(i)}));
        TextView textView5 = new TextView(context);
        this.G = textView5;
        textView5.setTextSize(1, 15.0f);
        this.G.setGravity(17);
        this.G.setPadding(bm.M(10.0f), bm.M(4.0f), bm.M(10.0f), bm.M(4.0f));
        xyb.X(this.G, i5, getResourceProvider());
        this.G.setText(fi6.M0(this.e ? 2131742440 : 2131742541, null));
        h9f.a(this.G);
        this.G.setOnClickListener(new View.OnClickListener(this) { // from class: w4d
            public final /* synthetic */ z4d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b2;
                z4d z4dVar = this.b;
                switch (b3) {
                    case 0:
                        z4dVar.h0();
                        break;
                    default:
                        z4dVar.o0();
                        break;
                }
            }
        });
        TextView m = zs8.m(this.F, this.G, x2f.t(-2, -2, 1, 0, 0, 0, 4), context);
        this.H = m;
        m.setTextSize(1, 14.0f);
        this.H.setGravity(17);
        xyb.X(this.H, i3, getResourceProvider());
        TextView m2 = zs8.m(this.F, this.H, x2f.k(16.0f, 0.0f, 16.0f, 0.0f, -1, -2), context);
        this.I = m2;
        m2.setTextSize(1, 13.0f);
        this.I.setGravity(17);
        xyb.X(this.I, i3, getResourceProvider());
        this.I.setText(fi6.M0(2131742484, null));
        this.I.setVisibility(8);
        this.F.addView(this.I, x2f.k(16.0f, 4.0f, 16.0f, 0.0f, -1, -2));
        o61 o61Var = new o61(getResourceProvider(), context, true);
        o61Var.setRoundRadius(24);
        this.J = o61Var;
        o61Var.setOnClickListener(new View.OnClickListener(this) { // from class: w4d
            public final /* synthetic */ z4d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b3 = b;
                z4d z4dVar = this.b;
                switch (b3) {
                    case 0:
                        z4dVar.h0();
                        break;
                    default:
                        z4dVar.o0();
                        break;
                }
            }
        });
        this.F.addView(this.J, x2f.t(-1, 48, 87, 0, 14, 0, 0));
        frameLayout.addView(this.F, x2f.e(-1, -2, 87));
        r0();
        return this.fragmentView;
    }

    @Override // mjc
    public final boolean d0(zhc zhcVar, View view) {
        return false;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.e4 || i == ov7.g4) {
            if (!this.K || this.M || this.h == null || l0() <= 0 || TextUtils.equals(this.L, i0(l0()))) {
                r0();
            } else {
                h0();
            }
        }
    }

    public final long f0() {
        EditTextBoldCursor editTextBoldCursor = this.h;
        if (editTextBoldCursor == null) {
            return 0L;
        }
        BigInteger bigInteger = m0(editTextBoldCursor.getText().toString()).movePointRight(9).toBigInteger();
        if (bigInteger.compareTo(BigInteger.valueOf(Long.MAX_VALUE)) > 0) {
            return Long.MAX_VALUE;
        }
        return bigInteger.longValue();
    }

    public final void h0() {
        long l0 = l0();
        if (l0 <= 0) {
            gy0.E.a();
            return;
        }
        String i0 = i0(l0);
        this.L = i0;
        this.f.setAmountText(i0);
        EditTextBoldCursor editTextBoldCursor = this.h;
        editTextBoldCursor.setSelection(editTextBoldCursor.length());
        this.K = true;
        r0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(Context context) {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            bm.w1(this.h);
        }
        c5d.i(context, this.currentAccount, getResourceProvider(), null);
    }

    public final void k0(long j, String str, boolean z) {
        CharSequence V;
        String M0;
        if (c.N(str)) {
            this.M = false;
            r0();
            return;
        }
        if (str == null) {
            if (this.e) {
                V = z ? fi6.M0(2131742429, null) : fi6.V(null, null, 2131742427, c.w(j, false));
            } else {
                if (z) {
                    j = l0();
                }
                V = fi6.V(null, null, 2131742494, c.w(j, false));
            }
            finishFragment();
            m41.Y().Q(R.raw.contact_check, 36, V).j();
            return;
        }
        this.M = false;
        r0();
        switch (str) {
            case "WALLET_STAKING_DEPOSITS_CLOSED":
                M0 = fi6.M0(2131742525, null);
                break;
            case "WALLET_STAKING_BUSY":
                M0 = fi6.M0(2131742484, null);
                break;
            case "WALLET_STAKING_PREPARED_MISMATCH":
                M0 = fi6.M0(2131742522, null);
                break;
            case "WALLET_UNSTAKE_AMOUNT_TOO_SMALL":
                M0 = fi6.M0(2131742428, null);
                break;
            case "WALLET_CREATING":
                M0 = fi6.M0(2131749554, null);
                break;
            case "WALLET_STAKING_BALANCE_LOW":
                M0 = fi6.M0(2131742526, null);
                break;
            case "WALLET_STAKING_POOL_UNREACHABLE":
                M0 = fi6.M0(2131742519, null);
                break;
            case "WALLET_STAKE_AMOUNT_TOO_SMALL":
                M0 = fi6.M0(2131742520, null);
                break;
            case "WALLET_STAKING_TRANSFER_PENDING":
                M0 = fi6.M0(2131742483, null);
                break;
            case "WALLET_STAKING_DISABLED":
                M0 = fi6.M0(2131742524, null);
                break;
            case "WALLET_STAKING_NOTHING":
                M0 = fi6.M0(2131742521, null);
                break;
            case "WALLET_STAKING_POOL_HALTED":
                M0 = fi6.M0(2131742523, null);
                break;
            case "WALLET_UNAVAILABLE":
                M0 = fi6.M0(2131742518, null);
                break;
            default:
                M0 = null;
                break;
        }
        if (M0 != null) {
            m41.b0(this).t(M0, null).j();
        } else {
            m41.b0(this).f0(str, false);
        }
        j95.c(this.currentAccount).g(true);
    }

    public final long l0() {
        int i = this.currentAccount;
        if (!this.e) {
            return Math.max(0L, c.D(i).A() - 1060000000);
        }
        TL_wallet.walletStakingInfo b = j95.c(i).b();
        if (b != null) {
            return b.staked;
        }
        return 0L;
    }

    public final CharSequence n0(long j) {
        TL_wallet.walletStakingInfo b = j95.c(this.currentAccount).b();
        if (b == null) {
            return "";
        }
        j95 c = j95.c(this.currentAccount);
        long j2 = this.S;
        if (c.b == null) {
            return "";
        }
        long j3 = c.c;
        if (j3 <= 0 || j3 < j2) {
            return "";
        }
        c D = c.D(this.currentAccount);
        if (D.I() && !D.J()) {
            return fi6.M0(2131742483, null);
        }
        if (b.halted) {
            return fi6.M0(2131742523, null);
        }
        boolean z = this.e;
        if (z) {
            if (b.staked <= 0) {
                return fi6.M0(2131742521, null);
            }
            if (c.D(this.currentAccount).A() < 1055000000) {
                return s0(fi6.V(null, null, 2131742436, c.w(1050000000L, false)));
            }
        } else if (b.deposits_closed) {
            return fi6.M0(2131742525, null);
        }
        if (j <= 0) {
            return "";
        }
        if (z) {
            if (j < 100000000 && !p0(j)) {
                return fi6.V(null, null, 2131742535, c.w(100000000L, false));
            }
            long j4 = b.staked;
            if (j > j4 && !this.K) {
                return fi6.V(null, null, 2131742532, c.x(c.t(j4, false)));
            }
        } else {
            if (j < 1000000000) {
                return fi6.V(null, null, 2131742535, c.w(1000000000L, false));
            }
            if (!this.K && j > l0()) {
                return j <= c.D(this.currentAccount).A() ? s0(fi6.V(null, null, 2131742534, c.w(((((1060000000 + j) - c.D(this.currentAccount).A()) + 9999999) / 10000000) * 10000000, false))) : s0(fi6.M0(2131742636, null));
            }
        }
        return null;
    }

    public final void o0() {
        if (this.M || this.J == null) {
            return;
        }
        long f0 = f0();
        CharSequence n0 = n0(f0);
        if (n0 == null) {
            if (f0 > 0 && !j95.c(this.currentAccount).f()) {
                final boolean p0 = p0(f0);
                if (this.h != null) {
                    this.fragmentView.requestFocus();
                    bm.w1(this.h);
                }
                this.M = true;
                r0();
                x4d x4dVar = new x4d(this, p0, f0);
                j95 c = j95.c(this.currentAccount);
                if (this.e) {
                    TL_wallet.unstake unstakeVar = new TL_wallet.unstake();
                    unstakeVar.withdraw_all = p0;
                    if (p0) {
                        f0 = 0;
                    }
                    unstakeVar.amount = f0;
                    c.j(unstakeVar, true, new im4((byte) 26), new im4((byte) 27), new im4((byte) 28), x4dVar);
                    return;
                }
                long min = p0 ? 0L : Math.min(f0, l0());
                final TL_wallet.stake stakeVar = new TL_wallet.stake();
                stakeVar.stake_all = p0;
                stakeVar.amount = p0 ? 0L : 1000000000 + min;
                final long A = c.D(c.a).A();
                c.j(stakeVar, true, new h95() { // from class: d95
                    @Override // h95
                    public final String a(TL_wallet.walletStakingPrepared walletstakingprepared) {
                        long j = walletstakingprepared.value;
                        if (!p0) {
                            if (j != stakeVar.amount) {
                                return "WALLET_STAKING_PREPARED_MISMATCH";
                            }
                            return null;
                        }
                        if (j > A || j <= 1000000000) {
                            return "WALLET_STAKING_PREPARED_MISMATCH";
                        }
                        return null;
                    }
                }, new im4((byte) 29), new e95((byte) 0), x4dVar);
                return;
            }
        }
        gy0.E.a();
        View view = TextUtils.isEmpty(n0) ? this.h : this.E;
        int i = -this.O;
        this.O = i;
        bm.D3(i, view, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, ov7.e4);
        getNotificationCenter().a(this, ov7.g4);
        this.S = SystemClock.elapsedRealtime();
        j95.c(this.currentAccount).g(true);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ov7.e4);
        getNotificationCenter().n(this, ov7.g4);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.P = i4;
        if (this.F != null) {
            int max = Math.max(0, this.Q - i4);
            this.F.setPadding(bm.M(16.0f), 0, bm.M(16.0f), bm.M(12.0f) + this.P);
            if (this.R != max) {
                this.F.animate().cancel();
                this.F.animate().translationY(-max).setDuration(320L).setInterpolator(f73.h).start();
                this.R = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final edd onInsetsInternal(View view, edd eddVar) {
        this.Q = eddVar.a.f(8).d;
        return super.onInsetsInternal(view, eddVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        if (this.h != null) {
            this.fragmentView.requestFocus();
            bm.w1(this.h);
        }
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        EditTextBoldCursor editTextBoldCursor;
        super.onTransitionAnimationEnd(z, z2);
        if (!z || z2 || (editTextBoldCursor = this.h) == null) {
            return;
        }
        editTextBoldCursor.requestFocus();
        bm.H3(this.h);
    }

    public final boolean p0(long j) {
        if (this.K) {
            return true;
        }
        if (!this.e) {
            return false;
        }
        long l0 = l0();
        return j >= l0 || l0 - j < 100000000;
    }

    public final void q0(boolean z) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        this.s.setImageResource(z ? R.drawable.msg_recent : R.drawable.filled_gram_earnings);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    public final void r0() {
        long j;
        boolean z;
        boolean z2;
        CharSequence V;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        String str;
        ?? r16;
        if (this.J == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        j95 c = j95.c(this.currentAccount);
        TL_wallet.walletStakingInfo b = j95.c(this.currentAccount).b();
        long f0 = f0();
        String b2 = c5d.b(b != null ? b.apr : 0.0d);
        boolean z3 = this.e;
        if (z3) {
            if (b != null) {
                j4 = b.staked;
                j2 = 0;
                j3 = Math.min(b.available, j4);
            } else {
                j2 = 0;
                j3 = 0;
                j4 = 0;
            }
            if (f0 > j2) {
                j5 = j4;
                j6 = Math.min(f0, j4);
            } else {
                j5 = j4;
                j6 = j5;
            }
            long min = Math.min(j6, j3);
            long j7 = j6 - min;
            int k = c.k();
            if (j7 <= j2) {
                q0(false);
                this.w.setText(fi6.M0(2131742437, null));
                this.x.setText(fi6.M0(2131742438, null));
                j = j2;
                str = null;
                r16 = 0;
            } else {
                j = j2;
                boolean z4 = false;
                if (min <= j2) {
                    q0(true);
                    str = null;
                    this.w.setText(fi6.M0(2131742432, null));
                    this.x.setText(fi6.V(null, null, 2131742433, c.x(c5d.d(j7)), k <= 0 ? fi6.M0(2131742493, null) : fi6.a0(null, null, 2131742515, fi6.c0(Math.max(60, k)))));
                    r16 = z4;
                } else {
                    str = null;
                    q0(true);
                    this.w.setText(fi6.M0(2131742430, null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    g0(spannableStringBuilder, 1, fi6.V(null, null, 2131742434, c.x(c5d.d(min))));
                    spannableStringBuilder.append('\n');
                    g0(spannableStringBuilder, 2, fi6.V(null, null, 2131742435, c.x(c5d.d(j7)), k <= 0 ? fi6.M0(2131742493, null) : fi6.a0(null, null, 2131742515, fi6.c0(Math.max(60, k)))));
                    this.x.setText(spannableStringBuilder);
                    r16 = z4;
                }
            }
            TextView textView = this.H;
            Object[] objArr = new Object[1];
            objArr[r16] = c.x(c5d.d(j5));
            textView.setText(fi6.V(str, str, 2131742532, objArr));
            z = r16;
        } else {
            j = 0;
            q0(false);
            if (f0 <= 0 || b == null) {
                this.w.setText(fi6.a0(null, null, 2131742538, b2));
                this.x.setText(fi6.M0(2131742539, null));
            } else {
                this.w.setText(fi6.V(null, null, 2131742536, c5d.c(c5d.l(b.apr, f0))));
                this.x.setText(fi6.a0(null, null, 2131742537, b2));
            }
            z = false;
            this.H.setText(fi6.V(null, null, 2131742738, c.x(c5d.d(c.D(this.currentAccount).A()))));
        }
        this.y.setText("≈ " + ((Object) D.q(f0, z)));
        CharSequence n0 = n0(f0);
        boolean isEmpty = TextUtils.isEmpty(n0);
        boolean z5 = !isEmpty;
        if (!isEmpty) {
            this.E.setText(n0);
        }
        if (z5 != this.N) {
            this.N = z5;
            this.E.animate().alpha(!isEmpty ? 1.0f : 0.0f).scaleX(!isEmpty ? 1.0f : 0.6f).scaleY(isEmpty ? 0.6f : 1.0f).setDuration(320L).setInterpolator(f73.h).start();
        }
        DecimalFormat decimalFormat = this.U;
        if (decimalFormat == null) {
            decimalFormat = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
            this.U = decimalFormat;
        }
        String format = f0 > j ? decimalFormat.format(BigDecimal.valueOf(f0, 9)) : "";
        int i = z3 ? 2131742439 : 2131742540;
        o61 o61Var = this.J;
        if (TextUtils.isEmpty(format)) {
            V = fi6.M0(z3 ? 2131742431 : 2131742533, null);
            z2 = false;
        } else {
            z2 = false;
            V = fi6.V(null, null, i, c5d.f(format, true));
        }
        o61Var.i(V, true, true);
        boolean f = c.f();
        this.J.setEnabled((n0 != null || f0 <= j || f) ? z2 : true);
        this.J.setLoading(this.M);
        this.G.setEnabled(l0() <= j ? z2 : true);
        this.G.setAlpha(l0() <= j ? 0.5f : 1.0f);
        this.I.setVisibility((!f || this.M || b == null) ? 8 : z2);
    }

    public final SpannableStringBuilder s0(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) fi6.M0(2131742690, null));
        spannableStringBuilder.append((CharSequence) " >");
        ip2 ip2Var = new ip2(R.drawable.settings_arrow, 0);
        float O = bm.O(0.66f);
        ip2Var.r = 0.0f;
        ip2Var.s = O;
        spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new j41(this, (byte) 13), length, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    @Override // mjc
    public final void a0(ArrayList arrayList, kjc kjcVar) {
    }

    @Override // mjc
    public final void c0(zhc zhcVar, View view) {
    }
}
