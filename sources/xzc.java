// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class xzc extends sec {
    public String E;
    public int F;
    public TextView G;
    public FrameLayout H;
    public TextView I;
    public int K;
    public Runnable L;
    public boolean M;
    public idb N;
    public l7 O;
    public TextView P;
    public ImageView Q;
    public ClipboardManager U;
    public FrameLayout W;
    public ImageView X;
    public ShapeDrawable Y;
    public int Z;
    public o51 a0;
    public int b0;
    public int c0;
    public int d0;
    public TL_wallet.nftItem e;
    public d49 e0;
    public String f;
    public boolean h;
    public lj4 n;
    public boolean r;
    public m0a x;
    public String y;
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final rw2 J = new rw2(this, 6);
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public final d29 V = new d29(this, (byte) 1);

    public static void d0(View view, boolean z, boolean z2) {
        float f;
        float f2;
        view.animate().cancel();
        view.setEnabled(z);
        if (z) {
            f2 = 1.0f;
            f = 1.0f;
        } else {
            f = 0.0f;
            f2 = 0.5f;
        }
        if (z2) {
            view.setVisibility(0);
            view.animate().alpha(f).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(q53.h).withEndAction(new b88((byte) 29, (Object) view, z)).start();
        } else {
            view.setAlpha(f);
            view.setScaleX(f2);
            view.setScaleY(f2);
            view.setVisibility(z ? 0 : 8);
        }
    }

    public static boolean e0(TLRPC.User user) {
        return (user == null || user.bot || user.self || rgc.z(user) || rgc.C(user.id)) ? false : true;
    }

    public static String l0(String str) {
        Uri n1 = dwc.n1(str);
        if ("ton".equalsIgnoreCase(n1.getScheme())) {
            if ("transfer".equalsIgnoreCase(n1.getAuthority()) && n1.getPathSegments().size() == 1) {
                String str2 = n1.getPathSegments().get(0);
                if (WalletEngine2.isValidRecipientAddress(str2)) {
                    return str2;
                }
            }
            return null;
        }
        if (!dwc.x0(n1)) {
            return null;
        }
        String o1 = dwc.o1(n1);
        if (o1 != null) {
            return "@".concat(o1);
        }
        String queryParameter = n1.getQueryParameter("to");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        if (!queryParameter.startsWith("@") && !queryParameter.matches("[a-zA-Z0-9_]{1,32}")) {
            if (WalletEngine2.isValidRecipientAddress(queryParameter)) {
                return queryParameter;
            }
            return null;
        }
        if (queryParameter.startsWith("@")) {
            queryParameter = queryParameter.substring(1);
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return "@".concat(queryParameter);
    }

    @Override // sec
    public final void Z(ArrayList arrayList, qec qecVar) {
        float f;
        ArrayList arrayList2;
        if (this.N != null) {
            arrayList.add(hdc.E(gl.M(4.0f)));
            qecVar.V();
            arrayList.add(hdc.v(ue6.M0(2131742658, null)));
            idb idbVar = this.N;
            hdc hdcVar = new hdc(-1);
            hdcVar.c = idbVar;
            hdcVar.A = 50;
            arrayList.add(hdcVar);
            qecVar.U();
            String trim = this.O.getText().toString().trim();
            String lowerCase = trim.toLowerCase(Locale.ROOT);
            float f2 = 12.0f;
            byte b = 0;
            if (this.y != null) {
                if (this.H == null) {
                    FrameLayout frameLayout = new FrameLayout(getParentActivity());
                    frameLayout.setBackground(etb.f0(getThemedColor(etb.i6), 2, -1));
                    boolean z = ue6.a0;
                    int i = z ? 5 : 3;
                    ImageView imageView = new ImageView(getParentActivity());
                    this.X = imageView;
                    ShapeDrawable K = etb.K(gl.M(46.0f), getThemedColor(etb.Fi));
                    this.Y = K;
                    imageView.setImageDrawable(new co2(K, getParentActivity().getResources().getDrawable(R.drawable.menu_gram_24).mutate()));
                    frameLayout.addView(imageView, vxe.d(46, 46.0f, i | 16, z ? 0.0f : 11.0f, 0.0f, z ? 11.0f : 0.0f, 0.0f));
                    TextView textView = new TextView(getParentActivity());
                    this.G = textView;
                    nf4.v(16.0f, 2131742736, 1, textView, null);
                    cub.X(textView, etb.G6, getResourceProvider());
                    textView.setTypeface(gl.o());
                    textView.setSingleLine();
                    textView.setGravity(i);
                    frameLayout.addView(textView, vxe.d(-1, 24.0f, 48, z ? 16.0f : 72.0f, 8.0f, z ? 72.0f : 16.0f, 0.0f));
                    TextView textView2 = new TextView(getParentActivity());
                    this.I = textView2;
                    textView2.setTextSize(1, 14.0f);
                    cub.X(this.I, etb.y6, getResourceProvider());
                    this.I.setSingleLine();
                    this.I.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    this.I.setGravity(i);
                    frameLayout.addView(this.I, vxe.d(-1, 22.0f, 48, z ? 16.0f : 72.0f, 32.0f, z ? 72.0f : 16.0f, 0.0f));
                    frameLayout.setOnClickListener(new szc(this, b));
                    this.H = frameLayout;
                }
                TextView textView3 = this.G;
                String str = this.E;
                if (str == null) {
                    str = ue6.M0(2131742736, null);
                }
                textView3.setText(str);
                this.I.setText(this.y);
                arrayList.add(hdc.E(gl.M(12.0f)));
                qecVar.V();
                FrameLayout frameLayout2 = this.H;
                hdc hdcVar2 = new hdc(-1);
                hdcVar2.c = frameLayout2;
                hdcVar2.A = 60;
                arrayList.add(hdcVar2);
                qecVar.U();
                return;
            }
            if (TextUtils.isEmpty(lowerCase)) {
                arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = nv6.d0(this.currentAccount).j1;
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    float f3 = f2;
                    TLRPC.User X1 = getMessagesController().X1(Long.valueOf(((TLRPC.TL_topPeer) obj).peer.user_id));
                    if (e0(X1) && hashSet.add(Long.valueOf(X1.id))) {
                        arrayList2.add(X1);
                    }
                    f2 = f3;
                }
                f = f2;
                ArrayList arrayList4 = this.s;
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList4.get(i3);
                    i3++;
                    TLRPC.User user = (TLRPC.User) obj2;
                    if (hashSet.add(Long.valueOf(user.id))) {
                        arrayList2.add(user);
                    }
                }
            } else {
                f = 12.0f;
                arrayList2 = this.w;
            }
            int size3 = arrayList2.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList2.get(i5);
                i5++;
                TLRPC.User user2 = (TLRPC.User) obj3;
                if (i4 == 0) {
                    arrayList.add(hdc.E(gl.M(f)));
                    qecVar.V();
                    if (TextUtils.isEmpty(lowerCase)) {
                        pp1.o(2131746084, null, arrayList);
                    }
                }
                hdc x = hdc.x(user2);
                if (!TextUtils.isEmpty(lowerCase)) {
                    x.m = gl.s0(user2.first_name, user2.last_name, trim);
                    String p = rgc.p(user2);
                    if (!TextUtils.isEmpty(p)) {
                        x.n = gl.s0(m00.i("@", p), null, "@".concat(trim));
                    }
                    x.G = new mq7(user2, x.m, x.n);
                }
                arrayList.add(x);
                i4++;
            }
            if (this.M) {
                if (i4 == 0) {
                    arrayList.add(hdc.E(gl.M(f)));
                    qecVar.V();
                }
                int i6 = this.E != null ? 1 : 3;
                for (int i7 = 0; i7 < i6; i7++) {
                    arrayList.add(hdc.q((-1) - i7, 18));
                }
            }
            if (i4 > 0 || this.M) {
                qecVar.U();
            }
            if (this.M || i4 > 0 || TextUtils.isEmpty(lowerCase)) {
                return;
            }
            arrayList.add(r22.i(ue6.a0(null, null, 2131742643, lowerCase), ue6.M0(2131745516, null)));
        }
    }

    @Override // sec
    public final CharSequence a0() {
        return ue6.M0(this.e == null ? 2131742638 : 2131742539, null);
    }

    @Override // sec
    public final void b0(hdc hdcVar, View view) {
        Object obj = hdcVar.H;
        if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            int i = this.currentAccount;
            vi7.a0(i).a.c(new lm0(i, user.id, (byte) 2));
            gl.u1(this.O);
            m0(null, user);
        }
    }

    @Override // sec
    public final boolean c0(hdc hdcVar, View view) {
        return false;
    }

    @Override // sec, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.fragmentView = super.createView(context);
        this.actionBar.setAdaptiveBackground(this.a);
        this.a.x1();
        this.a.setPadding(0, 0, 0, gl.M(68.0f));
        this.a.setClipToPadding(false);
        va vaVar = this.a;
        vaVar.g3.r = false;
        vaVar.j(new x5b(this, (byte) 13));
        idb idbVar = new idb((byte) 9, context, this);
        this.U = (ClipboardManager) context.getSystemService("clipboard");
        l7 l7Var = new l7(context);
        this.O = l7Var;
        cub.X(l7Var, etb.G6, getResourceProvider());
        l7 l7Var2 = this.O;
        ytb K = cub.K(0.72f, etb.H6);
        cub.n(l7Var2, 1, K.a, -1, 2, K.d, getResourceProvider());
        this.O.setTextSize(1, 16.0f);
        this.O.setHint(ue6.M0(2131742835, null));
        this.O.setSingleLine(true);
        this.O.setBackground(null);
        this.O.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.O.setClipToPadding(true);
        this.O.setCursorWidth(1.5f);
        this.O.setGravity(16);
        this.O.setInputType(524289);
        this.O.setImeOptions(33554437);
        idbVar.addView(this.O, vxe.d(-1, -1.0f, or7.D1, 8.0f, 0.0f, 52.0f, 0.0f));
        TextView textView = new TextView(context);
        this.P = textView;
        textView.setText(ue6.M0(2131742673, null));
        TextView textView2 = this.P;
        int i = etb.n6;
        cub.X(textView2, i, getResourceProvider());
        this.P.setTextSize(1, 14.0f);
        this.P.setTypeface(gl.o());
        this.P.setGravity(17);
        int p1 = etb.p1(0.1f, getThemedColor(i));
        TextView textView3 = this.P;
        int M = gl.M(16.0f);
        int p12 = etb.p1(0.18f, getThemedColor(i));
        cub.R(textView3, etb.i0(M, M, M, M, p1, p12, p12), cub.K(0.1f, i), cub.K(0.18f, i), getResourceProvider());
        this.P.setOnClickListener(new szc(this, (byte) 2));
        g4f.b(this.P, 0.04f, 1.2f);
        idbVar.addView(this.P, vxe.d(58, 32.0f, 21, 0.0f, 0.0f, 62.0f, 0.0f));
        this.O.addTextChangedListener(new uk6(this, (byte) 27));
        ImageView imageView = new ImageView(context);
        this.Q = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        this.Q.setImageResource(R.drawable.scan_qr);
        cub.s(this.Q, i, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        cub.R(this.Q, etb.f0(etb.p1(0.12f, getThemedColor(i)), 1, -1), null, cub.K(0.12f, i), getResourceProvider());
        this.Q.setContentDescription(ue6.M0(2131742645, null));
        this.Q.setOnClickListener(new szc(this, (byte) 3));
        idbVar.addView(this.Q, vxe.d(32, 40.0f, 21, 0.0f, 0.0f, 20.0f, 0.0f));
        k0(false);
        this.N = idbVar;
        m0a m0aVar = new m0a(true);
        this.x = m0aVar;
        m0aVar.a = new ru8(this, (byte) 22);
        getNotificationCenter().b(this.J, or7.S0);
        nv6.d0(this.currentAccount).P0(true);
        this.s.clear();
        int i2 = this.currentAccount;
        vi7.a0(i2).a.c(new zs(i2, 0, (Object) new vzc(this), (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.W = frameLayout;
        frameLayout.setPadding(gl.M(14.0f), gl.M(10.0f), gl.M(14.0f), gl.M(10.0f));
        int themedColor = getThemedColor(etb.a7);
        this.W.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{etb.p1(0.0f, themedColor), themedColor, themedColor}));
        o51 o51Var = new o51(getResourceProvider(), context, true);
        o51Var.setRoundRadius(24);
        this.a0 = o51Var;
        o51Var.setText(ue6.M0(2131742792, null));
        this.a0.setEnabled(false);
        this.a0.setOnClickListener(new szc(this, 1 == true ? 1 : 0));
        o51 o51Var2 = this.a0;
        if (o51Var2 != null) {
            o51Var2.setEnabled(this.y != null);
        }
        this.W.addView(this.a0, vxe.e(-1, 48, or7.D1));
        ((FrameLayout) this.fragmentView).addView(this.W, vxe.e(-1, 68, 87));
        o0();
        this.a.g3.O(false);
        return this.fragmentView;
    }

    public final void f0(String str) {
        String l0 = l0(str);
        if (this.isFinished || this.O == null || l0 == null) {
            return;
        }
        if (l0.startsWith("@")) {
            int i = this.currentAccount;
            fg7.s1(i).a2().a(l0.substring(1), null, new uq0(i, new tzc(this, (byte) 1), (byte) 6));
            return;
        }
        this.O.setText(l0);
        l7 l7Var = this.O;
        l7Var.setSelection(l7Var.length());
        gl.u1(this.O);
        m0(l0, null);
    }

    public final void g0(int i, String str) {
        this.L = null;
        int i2 = this.currentAccount;
        uq0 uq0Var = new uq0(this, i, (byte) 7);
        TL_toncenter.performApiRequest performapirequest = new TL_toncenter.performApiRequest();
        performapirequest.endpoint = "/api/v3/dns/records";
        performapirequest.query = "domain=" + Uri.encode(str) + "&limit=2";
        this.F = ConnectionsManager.getInstance(i2).sendRequestTyped(performapirequest, new hc((byte) 0), new tf2((Object) str, (Object) uq0Var, (byte) 21), fg7.s1(i2).s3, 0);
    }

    public final void h0(c cVar, TLRPC.User user, String str, TL_wallet.walletTransaction wallettransaction, String str2) {
        this.n = null;
        if (this.r) {
            return;
        }
        this.a0.setLoading(false);
        if (wallettransaction == null || !c.b(this.f, cVar.y())) {
            this.h = false;
            p31 b0 = p31.b0(this);
            if (str2 == null) {
                str2 = ue6.M0(2131742810, null);
            }
            b0.f0(str2, false);
            return;
        }
        if (user != null) {
            TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = new TL_wallet.walletTransactionPeerUser();
            wallettransactionpeeruser.user_id = user.id;
            wallettransactionpeeruser.address = str;
            wallettransaction.peer = wallettransactionpeeruser;
        }
        dwc.L0(getParentActivity(), this.currentAccount, wallettransaction, new qw1(this, cVar, user, str, (byte) 2), new h9b(this, (byte) 14), null, null, getResourceProvider());
    }

    public final void i0() {
        if (getParentActivity() == null || this.e0 != null || this.Q == null) {
            return;
        }
        gl.u1(this.O);
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.e0 = d49.k(this, this.Q, new rb((byte) 15), new tzc(this, (byte) 0), new uzc(this, (byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        String r;
        String p;
        ArrayList arrayList = this.w;
        arrayList.clear();
        if (TextUtils.isEmpty(str) || this.y != null || this.E != null) {
            va vaVar = this.a;
            if (vaVar != null) {
                vaVar.g3.O(true);
                return;
            }
            return;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = getMessagesController().K;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
            if (dialog != null && dialog.id > 0) {
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(dialog.id));
                if (e0(X1) && (((r = rgc.r(X1)) != null && r.toLowerCase(Locale.ROOT).contains(lowerCase)) || ((p = rgc.p(X1)) != null && p.toLowerCase(Locale.ROOT).contains(lowerCase)))) {
                    if (hashSet.add(Long.valueOf(X1.id))) {
                        arrayList.add(X1);
                    }
                }
            }
        }
        ArrayList arrayList3 = this.x.e;
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            TLObject tLObject = (TLObject) obj2;
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                if (e0(user) && hashSet.add(Long.valueOf(user.id))) {
                    arrayList.add(user);
                }
            }
        }
        va vaVar2 = this.a;
        if (vaVar2 != null) {
            vaVar2.g3.O(true);
        }
    }

    public final void k0(boolean z) {
        if (this.r || this.O == null || this.Q == null) {
            return;
        }
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            this.T = clipboardManager.hasPrimaryClip();
        } else {
            this.T = false;
        }
        p0(z);
    }

    public final void m0(String str, TLRPC.User user) {
        pzc pzcVar;
        if (this.e == null) {
            if (user != null) {
                pzcVar = new pzc(user);
            } else {
                pzc pzcVar2 = new pzc(str);
                pzcVar2.A0(TextUtils.equals(str, this.y) ? this.E : null);
                pzcVar = pzcVar2;
            }
            presentFragment(pzcVar);
            return;
        }
        if (this.h) {
            return;
        }
        this.h = true;
        this.a0.setLoading(true);
        c D = c.D(this.currentAccount);
        mq7 mq7Var = new mq7(this, D, user, false, (byte) 17);
        if (user != null) {
            D.n0(user, new td7(this, mq7Var, (byte) 20));
        } else {
            mq7Var.a(str);
        }
    }

    public final void n0(TL_wallet.nftItem nftitem) {
        this.e = nftitem;
        this.f = c.D(this.currentAccount).y();
    }

    public final void o0() {
        int max = Math.max(0, this.c0 - this.b0);
        va vaVar = this.a;
        if (vaVar != null) {
            vaVar.setPadding(0, 0, 0, gl.M(68.0f) + this.b0 + max);
            this.a.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.setPadding(gl.M(14.0f), gl.M(10.0f), gl.M(14.0f), gl.M(10.0f) + this.b0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.W.getLayoutParams();
            layoutParams.height = gl.M(68.0f) + this.b0;
            this.W.setLayoutParams(layoutParams);
            if (this.d0 != max) {
                this.W.animate().cancel();
                this.W.animate().translationY(-max).setDuration(320L).setInterpolator(q53.h).start();
                this.d0 = max;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        d49 d49Var = this.e0;
        if (d49Var == null) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        d49Var.e();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.r = true;
        d49 d49Var = this.e0;
        if (d49Var != null) {
            d49Var.g();
            gl.C2(this.e0);
            this.e0 = null;
        }
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        TextView textView = this.P;
        if (textView != null) {
            textView.animate().cancel();
        }
        ImageView imageView = this.Q;
        if (imageView != null) {
            imageView.animate().cancel();
        }
        if (this.F != 0) {
            getConnectionsManager().cancelRequest(this.F, true);
        }
        FrameLayout frameLayout = this.W;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
        }
        getNotificationCenter().n(this.J, or7.S0);
        Runnable runnable = this.L;
        if (runnable != null) {
            gl.r(runnable);
        }
        lj4 lj4Var = this.n;
        if (lj4Var != null) {
            lj4Var.run();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.b0 = i4;
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f8d onInsetsInternal(View view, f8d f8dVar) {
        this.c0 = f8dVar.a.f(8).d;
        return super.onInsetsInternal(view, f8dVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(this.V);
        }
        d49 d49Var = this.e0;
        if (d49Var != null) {
            d49Var.g();
            gl.C2(this.e0);
            this.e0 = null;
        }
        super.onPause();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResultFragment(i, strArr, iArr);
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            i0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = gl.T2(ue6.M0(2131746217, null));
        alertDialog$Builder.j(ue6.M0(2131747014, null), new vzc(this));
        alertDialog$Builder.g(ue6.M0(2131751729, null), null);
        int i2 = etb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, etb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ClipboardManager clipboardManager = this.U;
        if (clipboardManager != null) {
            d29 d29Var = this.V;
            clipboardManager.removePrimaryClipChangedListener(d29Var);
            this.U.addPrimaryClipChangedListener(d29Var);
        }
        k0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        int themedColor;
        super.onThemeColorsChanged();
        try {
            FrameLayout frameLayout = this.W;
            if (frameLayout != null && (frameLayout.getBackground() instanceof GradientDrawable) && (themedColor = getThemedColor(etb.a7)) != this.Z) {
                this.Z = themedColor;
                ((GradientDrawable) this.W.getBackground()).setColors(new int[]{etb.p1(0.0f, themedColor), themedColor, themedColor});
            }
            ShapeDrawable shapeDrawable = this.Y;
            if (shapeDrawable != null) {
                etb.A1(getThemedColor(etb.Fi), shapeDrawable);
                ImageView imageView = this.X;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0(boolean z) {
        if (this.Q != null) {
            boolean z2 = false;
            boolean z3 = this.O.length() == 0;
            if (z3 && this.T) {
                z2 = true;
            }
            if (this.R != z2 || !z) {
                this.R = z2;
                d0(this.P, z2, z);
            }
            if (this.S != z3 || !z) {
                this.S = z3;
                d0(this.Q, z3, z);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.O.getLayoutParams();
            int M = gl.M(this.R ? 128.0f : this.S ? 60.0f : 8.0f);
            if (layoutParams.rightMargin != M) {
                layoutParams.rightMargin = M;
                this.O.setLayoutParams(layoutParams);
            }
        }
    }
}
