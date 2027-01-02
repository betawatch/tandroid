// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xaa extends e implements fq7, ip5, cl6, s84 {
    public ks5 H;
    public qaa I;
    public md0 J;
    public vf0 K;
    public FrameLayout L;
    public FrameLayout M;
    public ImageView N;
    public TextView O;
    public TextView P;
    public TextView Q;
    public boolean R;
    public View S;
    public View T;
    public int U;
    public f8a V;
    public int W;
    public boolean X;
    public ValueAnimator Y;
    public float Z;
    public final wn0 a;
    public float a0;
    public w91 b;
    public float b0;
    public ogf c;
    public float c0;
    public zja d;
    public float d0;
    public zja e;
    public float e0;
    public paa f;
    public final ArrayList f0;
    public int g0;
    public jp5 h;
    public int h0;
    public int i0;
    public boolean j0;
    public AnimatorSet n;
    public vd5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public xaa(Bundle bundle) {
        super(bundle);
        this.a = new wn0(0, this, q33.h, 350L, false);
        this.U = 0;
        this.b0 = -1.0f;
        this.f0 = new ArrayList();
        this.i0 = -1;
        this.j0 = true;
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    @Override // cl6
    public final o25 E() {
        return getBaseSimpleGlass().f();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            g0();
        }
    }

    @Override // ip5
    public final void M(float f) {
        vd5 vd5Var = this.r;
        if (vd5Var == null) {
            return;
        }
        vd5Var.setProgress(f);
    }

    @Override // ip5
    public final void N(qzb qzbVar, qzb qzbVar2, double d, String str, qnc qncVar, qnc qncVar2, boolean z, hbd hbdVar) {
        pm.h3(new ni1((e) this, qzbVar, qzbVar2, hbdVar, qncVar2, qncVar, d, str, (byte) 6));
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
        vd5 vd5Var = this.r;
        if (vd5Var == null) {
            return;
        }
        vd5Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new w91((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.j0 = true;
        this.simpleActionBar.setTitle(md6.M0(2131745018, null));
        byte b = 22;
        this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, b));
        this.simpleActionBar.setBackground(null);
        yja E = this.simpleActionBar.E();
        zja a = E.a(0, R.drawable.outline_header_search);
        a.O();
        a.H0 = new m30(this, b);
        this.d = a;
        a.setSearchFieldHint(md6.M0(2131745365, null));
        zja a2 = E.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(md6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, md6.M0(2131748349, null));
        paa paaVar = new paa(this, this, context);
        this.f = paaVar;
        paaVar.H();
        ogf ogfVar = new ogf(this, new uk8(this, (byte) 23), new oaa(this), new oaa(this));
        this.c = ogfVar;
        ogfVar.setCaptureSectionsDecoratorAllowed(true);
        ogf ogfVar2 = this.c;
        ogfVar2.j3.r = false;
        ogfVar2.z1();
        this.c.setSectionsDrawBackground(true);
        wh0.i(this.c, 0, 0, pm.M(12.0f), this.h0);
        this.c.setClipToPadding(false);
        this.c.l(new d67(this, (byte) 29));
        this.b.addView(this.c, f2i.e(-1, -1, jq7.D1));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, f2i.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, f2i.e(-1, -2, 55));
        jp5 jp5Var = new jp5(0, true, true);
        this.h = jp5Var;
        jp5Var.L = true;
        jp5Var.a = this;
        jp5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        ks5 ks5Var = new ks5((byte) 28, context, this);
        this.H = ks5Var;
        this.x.addView(ks5Var, f2i.d(jq7.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new naa(this, (byte) 5));
        bai.a(this.H);
        this.x.addOnLayoutChangeListener(new fl1(this, (byte) 10));
        this.I = new qaa(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, f2i.e(90, 90, 51));
        w91 w91Var = this.b;
        w91Var.addView(this.I, w91Var.indexOfChild(this.c) + 1, f2i.c(-1.0f, -1));
        this.J = new md0((ave) null);
        vf0 vf0Var = new vf0(context);
        this.K = vf0Var;
        vf0Var.setRoundRadius(pm.M(90.0f));
        this.y.addView(this.K, f2i.c(-1.0f, -1));
        vd5 vd5Var = new vd5(this, context);
        this.r = vd5Var;
        vd5Var.setSize(pm.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, f2i.c(-1.0f, -1));
        v0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = pm.M(32.0f);
        int i = eve.U6;
        ShapeDrawable I = eve.I(M, getThemedColor(i));
        bwe M2 = fwe.M(i);
        ave resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        fwe.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = pm.M(30.0f);
        int i2 = eve.xi;
        ShapeDrawable I2 = eve.I(M3, getThemedColor(i2));
        bwe M4 = fwe.M(i2);
        ave resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        fwe.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(R.drawable.filled_premium_camera);
        this.M.addView(this.N, f2i.e(22, 22, 17));
        this.L.addView(this.M, f2i.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        w91 w91Var2 = this.b;
        w91Var2.addView(this.L, w91Var2.indexOfChild(this.I) + 1, f2i.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(pm.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = qm8.m(this.x, this.O, f2i.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = qm8.m(this.x, this.P, f2i.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        fwe.X(this.Q, eve.v6, getResourceProvider());
        this.Q.setPadding(pm.M(21.0f), pm.M(10.0f), pm.M(21.0f), pm.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = eve.c6;
        fwe.R(textView3, eve.d0(getThemedColor(i3), 2, -1), null, fwe.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new naa(this, (byte) 6));
        this.S = new View(context);
        w0(true, false);
        this.c.j3.O(false);
        u0(getUserConfig().f());
        y0();
        g0();
        this.simpleActionBar.setBackground(null);
        int i4 = this.mSystemInsets.b;
        if (this.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i4;
            ViewGroup.LayoutParams layoutParams = this.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                this.T.setLayoutParams(layoutParams);
            }
        }
        w0(true, false);
        w91 w91Var3 = this.b;
        oaa oaaVar = new oaa(this);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(w91Var3, oaaVar);
        w91 w91Var4 = this.b;
        this.fragmentView = w91Var4;
        return w91Var4;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ogf ogfVar;
        if (i == jq7.E3) {
            u0(getUserConfig().f());
            ogf ogfVar2 = this.c;
            if (ogfVar2 != null) {
                ogfVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            u0(getUserConfig().f());
            return;
        }
        if (i != jq7.i4) {
            if (i != jq7.k4) {
                if ((i == jq7.u1 || i == jq7.W3) && (ogfVar = this.c) != null) {
                    ogfVar.j3.O(true);
                    return;
                }
                return;
            }
        } else if (!this.isPaused) {
            l65.e(this.currentAccount).k(false);
        }
        ogf ogfVar3 = this.c;
        if (ogfVar3 != null) {
            ogfVar3.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // cl6
    public final o25 e() {
        return getBaseSimpleGlass().e();
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    public final void g0() {
        sja sjaVar;
        boolean z;
        if (!this.R || (z = (sjaVar = this.simpleActionBar).Q) == this.j0) {
            return;
        }
        this.j0 = z;
        sjaVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(md6.M0(z ? 2131754874 : 2131746031, null));
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(ArrayList arrayList) {
        byte b;
        int i;
        byte b2 = 0;
        int i2 = 0;
        if (this.d.x()) {
            arrayList.add(zef.F(a.getCurrentActionBarHeight()));
            paa paaVar = this.f;
            ArrayList arrayList2 = paaVar.d;
            ArrayList arrayList3 = paaVar.w;
            if (paaVar.x) {
                ArrayList arrayList4 = paaVar.r;
                int size = arrayList4.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    CharSequence charSequence = (CharSequence) paaVar.n.get(i3);
                    int i6 = gba.b;
                    zef M = zef.M(gba.class);
                    M.m = charSequence;
                    M.H = (zt8) obj;
                    arrayList.add(M);
                    i3 = i5;
                }
                if (paaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(zef.s(md6.M0(2131745005, null)));
                ArrayList arrayList5 = paaVar.s;
                int size2 = arrayList5.size();
                while (i2 < size2) {
                    Object obj2 = arrayList5.get(i2);
                    i2++;
                    int i7 = i3 + 1;
                    CharSequence charSequence2 = (CharSequence) paaVar.n.get(i3);
                    int i8 = gba.b;
                    zef M2 = zef.M(gba.class);
                    M2.m = charSequence2;
                    M2.H = (ed7) obj2;
                    arrayList.add(M2);
                    i3 = i7;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(zef.s(md6.M0(2131744992, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof zt8) {
                        zt8 zt8Var = (zt8) obj3;
                        String str = zt8Var.a;
                        int i10 = gba.b;
                        zef M3 = zef.M(gba.class);
                        M3.m = str;
                        M3.H = zt8Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof ed7) {
                        ed7 ed7Var = (ed7) obj3;
                        String str2 = ed7Var.a;
                        int i11 = gba.b;
                        zef M4 = zef.M(gba.class);
                        M4.m = str2;
                        M4.H = ed7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(zef.s(md6.M0(2131745005, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                ed7 ed7Var2 = (ed7) arrayList2.get(b2);
                String str3 = ed7Var2.a;
                int i12 = gba.b;
                zef M5 = zef.M(gba.class);
                M5.m = str3;
                M5.H = ed7Var2;
                arrayList.add(M5);
                b2++;
            }
            return;
        }
        arrayList.add(zef.n(this.x, jq7.R2));
        this.f0.clear();
        int i13 = 0;
        while (true) {
            b = 4;
            if (i13 >= 4) {
                break;
            }
            if (yhf.h(i13).o() && this.currentAccount != i13) {
                this.f0.add(Integer.valueOf(i13));
            }
            i13++;
        }
        Collections.sort(this.f0, new et9((byte) 8));
        Set set = getMessagesController().A3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(vaa.i(md6.M0(2131749185, null), md6.M0(2131749186, null), null, null, md6.M0(2131749187, null), new naa(this, b2)));
            arrayList.add(zef.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(vaa.i(md6.a0(null, null, 2131752079, dja.l(new StringBuilder("+"), getUserConfig().f().phone, x98.g())), pm.S2(md6.M0(2131752078, null), -1, 0, new maa(this, b3), null), md6.M0(2131752076, null), new naa(this, b3), bta.l2(md6.M0(2131752074, null)), new naa(this, (byte) 2)));
            arrayList.add(zef.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(vaa.i(md6.M0(2131742050, null), md6.M0(2131742049, null), md6.M0(2131742048, null), new naa(this, (byte) 3), md6.M0(2131742047, null), new naa(this, b)));
            arrayList.add(zef.E(null));
        }
        if (this.f0.size() > 0) {
            arrayList.add(zef.v(md6.M0(2131745015, null)));
            for (int i14 = 0; i14 < this.f0.size(); i14++) {
                int intValue = ((Integer) this.f0.get(i14)).intValue();
                int i15 = raa.b;
                zef M6 = zef.M(raa.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(zef.E(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().r4.D0.f) {
            long f = l65.e(this.currentAccount).f();
            int i16 = eve.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = md6.M0(2131742539, null);
            int i17 = wre.d0;
            i = 1790679020;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(yhf.w0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = wre.b(M0);
            }
            arrayList.add(taa.i(25, 0, 0, i16, charSequence3, null, f > 0 ? c.v(f, false) : null));
            arrayList.add(zef.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(taa.i(1, -14899731, -15431455, R.drawable.settings_account, md6.M0(2131745017, null), md6.M0(2131745016, null), null));
        arrayList.add(taa.i(2, -1007845, -1996271, R.drawable.settings_chat, md6.M0(2131745013, null), md6.M0(2131745012, null), null));
        arrayList.add(taa.i(3, -11154873, -14175180, R.drawable.settings_privacy, md6.M0(2131744994, null), md6.M0(2131744993, null), null));
        arrayList.add(taa.i(5, -765355, -2148011, R.drawable.settings_sounds, md6.M0(2131744998, null), md6.M0(2131744997, null), null));
        arrayList.add(taa.i(6, -11565578, -13276952, R.drawable.settings_data, md6.M0(2131745011, null), md6.M0(2131745010, null), null));
        arrayList.add(taa.i(7, -14899731, -15497247, R.drawable.settings_folders, md6.M0(2131745004, null), md6.M0(2131745003, null), null));
        arrayList.add(taa.i(8, -13451058, -14836538, R.drawable.settings_devices, md6.M0(2131745008, null), md6.M0(2131745007, null), null));
        arrayList.add(taa.i(9, -881871, -1940716, R.drawable.settings_power, md6.M0(2131744996, null), md6.M0(2131744995, null), null));
        arrayList.add(taa.i(10, -3903756, -6335009, R.drawable.settings_language, md6.M0(2131745001, null), md6.j0(), null));
        arrayList.add(zef.E(null));
        if (!z && getMessagesController().r4.D0.f) {
            long f2 = l65.e(this.currentAccount).f();
            int i18 = eve.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = md6.M0(2131742539, null);
            int i19 = wre.d0;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(yhf.w0).getCurrentTime() - i <= 2419200) {
                charSequence4 = wre.b(M02);
            }
            arrayList.add(taa.i(25, 0, 0, i18, charSequence4, null, f2 > 0 ? c.v(f2, false) : null));
            arrayList.add(zef.E(null));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(taa.i(11, -4826625, -10388225, R.drawable.settings_premium, md6.M0(2131743582, null), null, null));
        }
        if (getMessagesController().n5()) {
            nva v = nva.v(this.currentAccount, false);
            arrayList.add(taa.i(12, -1071598, -1608430, R.drawable.settings_stars, md6.M0(2131743566, null), null, (!v.e || v.m().amount <= 0) ? "" : oxa.P0(v.m(), 0.85f, ' ')));
        }
        nva v2 = nva.v(this.currentAccount, true);
        ayc m = v2.m();
        if (v2.e && xci.c(m)) {
            arrayList.add(taa.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, md6.M0(2131749174, null), null, oxa.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(taa.i(15, -765355, -2148011, R.drawable.settings_dollar_circle, md6.M0(2131743603, null), null, null));
        }
        if (!getMessagesController().S3()) {
            if (getMessagesController().r4.w.f) {
                arrayList.add(taa.i(29, -14899731, -15431455, R.drawable.settings_business, wre.b(md6.M0(2131742386, null)), null, null));
            }
            arrayList.add(taa.i(16, -816335, -1940716, R.drawable.settings_gift, md6.M0(2131745162, null), null, null));
        }
        if (((zef) b50.g(1, arrayList)).a != 7) {
            arrayList.add(zef.E(null));
        }
        arrayList.add(zef.v(md6.M0(2131745002, null)));
        arrayList.add(taa.i(17, -1007845, -1996271, R.drawable.settings_ask, md6.M0(2131753939, null), null, null));
        arrayList.add(taa.i(18, -14965523, -15431455, R.drawable.settings_faq, md6.M0(2131743593, null), null, null));
        arrayList.add(taa.i(23, -3903756, -6335009, R.drawable.settings_features, md6.M0(2131743590, null), null, null));
        arrayList.add(taa.i(19, -11154873, -14175180, R.drawable.settings_policy, md6.M0(2131746316, null), null, null));
        if (i21.a) {
            arrayList.add(zef.E(null));
            arrayList.add(zef.v(md6.M0(2131745009, null)));
            arrayList.add(taa.i(20, -11154873, -14175180, 0, md6.M0(2131751536, null), null, null));
            arrayList.add(taa.i(21, -11154873, -14175180, 0, md6.M0(2131751537, null), null, null));
            arrayList.add(taa.i(22, -765355, -2148011, 0, md6.M0(2131751573, null), null, null));
        }
        arrayList.add(zef.m(this.Q));
    }

    public final /* synthetic */ void i0() {
        rd7.w1(this.currentAccount).k0(null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.a.f;
    }

    public final /* synthetic */ void j0() {
        w8d b2 = rd7.w1(this.currentAccount).b2(Long.valueOf(yhf.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = yhf.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        jp5 jp5Var = this.h;
        u9d u9dVar = b2.photo;
        jp5Var.n((u9dVar == null || u9dVar.photo_big == null || (u9dVar instanceof w9d)) ? false : true, new maa(this, (byte) 0), new j5((byte) 6), 0);
    }

    public final void k0(bvb bvbVar, TLObject tLObject, String str) {
        this.i0 = -1;
        if (bvbVar == null) {
            w8d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    getMessagesController().n4(b2, false, false);
                }
            } else {
                getUserConfig().v(b2);
            }
            psd psdVar = (psd) tLObject;
            ArrayList<qnc> arrayList = psdVar.photo.sizes;
            qnc y = sc4.y(arrayList, jq7.f2, false, null, false);
            qnc y2 = sc4.y(arrayList, 800, false, null, false);
            hbd z = psdVar.photo.video_sizes.isEmpty() ? null : sc4.z(1000, psdVar.photo.video_sizes);
            v9d v9dVar = new v9d();
            b2.photo = v9dVar;
            v9dVar.photo_id = psdVar.photo.id;
            if (y != null) {
                v9dVar.photo_small = y.location;
            }
            if (y2 != null) {
                v9dVar.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                sc4.I(this.currentAccount);
                File M = sc4.M(y, null, true, true);
                sc4.I(this.currentAccount);
                sc4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String k = dja.k(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                uo5.z().P(k, dja.k(sb2, y.location.local_id, "@90_90"), vo5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                sc4.I(this.currentAccount);
                new File(str).renameTo(sc4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                sc4.I(this.currentAccount);
                File M2 = sc4.M(y2, null, true, true);
                sc4.I(this.currentAccount);
                sc4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().s1(arrayList2, null, false, true);
            x8d c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = psdVar.photo;
                getMessagesStorage().r2(c2, false);
            }
            u0(b2);
        }
        this.s = null;
        this.w = null;
        v0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(rd7.A5));
        getNotificationCenter().k(jq7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void l0(qzb qzbVar, qzb qzbVar2, hbd hbdVar, qnc qncVar, qnc qncVar2, double d, String str) {
        if (qzbVar == null && qzbVar2 == null && hbdVar == null) {
            TLRPC.FileLocation fileLocation = qncVar.location;
            this.s = fileLocation;
            this.w = qncVar2.location;
            this.K.m(vo5.e(fileLocation), "90_90", this.J, null);
            v0(true, false);
        } else {
            if (this.s == null) {
                return;
            }
            if (qncVar != null) {
                this.s = qncVar.location;
            }
            if (qncVar2 != null) {
                this.w = qncVar2.location;
            }
            kle kleVar = new kle();
            if (qzbVar != null) {
                kleVar.file = qzbVar;
            }
            if (qzbVar2 != null) {
                kleVar.video = qzbVar2;
                kleVar.video_start_ts = d;
                kleVar.flags |= 4;
            }
            if (hbdVar != null) {
                kleVar.video_emoji_markup = hbdVar;
            }
            this.i0 = getConnectionsManager().sendRequest(kleVar, new c87(this, str, (byte) 28));
        }
        this.simpleActionBar.E().requestLayout();
    }

    public final void m0(efb efbVar) {
        efbVar.side_menu_disclaimer_needed = false;
        efbVar.inactive = false;
        LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, efbVar, null, true);
        ut6 e0 = ut6.e0(this.currentAccount);
        mfb mfbVar = e0.b;
        if (mfbVar != null) {
            e0.getMessagesStorage().a.b(new o87((Object) e0, (Object) mfbVar, e0.a, e0.e, (byte) 8));
        }
    }

    public final void n0(efb efbVar) {
        xfe xfeVar = new xfe();
        xfeVar.bot = rd7.w1(this.currentAccount).s1(efbVar.bot_id);
        xfeVar.enabled = true;
        xfeVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(xfeVar, new c87(this, efbVar, (byte) 27), 66);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        sja sjaVar = this.simpleActionBar;
        if (!sjaVar.Q) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        sjaVar.y(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        f8a f8aVar = this.V;
        if (f8aVar != null) {
            f8aVar.c();
            this.V = null;
        }
        jq7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        f8a f8aVar2 = new f8a(notificationCenter, this);
        f8aVar2.d(2);
        f8aVar2.d(jq7.E3);
        f8aVar2.d(jq7.i4);
        f8aVar2.d(jq7.k4);
        f8aVar2.d(jq7.u1);
        f8aVar2.d(jq7.W3);
        this.V = f8aVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        this.h0 = this.R ? pm.M(72.0f) : 0;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        f8a f8aVar = this.V;
        if (f8aVar != null) {
            f8aVar.c();
            this.V = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        l65.e(this.currentAccount).k(false);
        jgf jgfVar = this.c.j3;
        if (jgfVar != null) {
            jgfVar.O(false);
        }
    }

    public final void p0(zef zefVar) {
        Object obj = zefVar.H;
        if (obj instanceof ifb) {
            efb efbVar = (efb) obj;
            if (efbVar.inactive || efbVar.side_menu_disclaimer_needed) {
                mlf.f(getParentActivity(), new qe9(this, efbVar, (byte) 9), null);
                return;
            } else {
                LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, efbVar, null, true);
            }
        }
        if (zefVar.J(raa.class)) {
            int i = zefVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
                return;
            }
            return;
        }
        if (zefVar.J(gba.class)) {
            Object obj2 = zefVar.H;
            if (obj2 instanceof zt8) {
                zt8 zt8Var = (zt8) obj2;
                hm5 parentLayout = getParentLayout();
                zt8Var.b.run();
                pm.k3(parentLayout, zt8Var.c);
            } else if (obj2 instanceof ed7) {
                jq7.f(this.currentAccount).k(jq7.e1, this.f.I, ((ed7) obj2).c);
            }
            Object obj3 = zefVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (zefVar.d) {
            case 1:
                s0(new UserInfoActivity());
                break;
            case 2:
                s0(new ThemeActivity(0));
                break;
            case 3:
                s0(new PrivacySettingsActivity());
                break;
            case 5:
                s0(new NotificationsSettingsActivity());
                break;
            case 6:
                s0(new DataSettingsActivity());
                break;
            case 7:
                s0(new FiltersSetupActivity());
                break;
            case 8:
                s0(new SessionsActivity(0));
                break;
            case 9:
                s0(new x96());
                break;
            case 10:
                s0(new LanguageSelectActivity());
                break;
            case 11:
                s0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                s0(new oxa());
                break;
            case 13:
                s0(new epe());
                break;
            case 15:
                s0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                mz4.c1(false, el0.a(yhf.w0).b());
                break;
            case 17:
                showDialog(sk.R(this, this.resourceProvider));
                break;
            case 18:
                i4h.u(getParentActivity(), md6.M0(2131743591, null));
                break;
            case 19:
                i4h.u(getParentActivity(), md6.M0(2131746314, null));
                break;
            case 20:
                ProfileActivity.J3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.J3(getParentActivity(), true);
                break;
            case 22:
                xc4.a();
                break;
            case 23:
                if (!rd7.w1(this.currentAccount).B2()) {
                    i4h.u(getParentActivity(), md6.M0(2131743589, null));
                    break;
                } else {
                    kzg.b(this.currentAccount);
                    break;
                }
            case 25:
                s0(new szf());
                break;
            case 29:
                int i2 = this.currentAccount;
                ArrayList arrayList = zd9.T;
                nva.v(i2, false).U();
                zd9 zd9Var = new zd9(i2, yhf.h(i2).e());
                zd9Var.e = true;
                s0(zd9Var);
                break;
        }
    }

    public final boolean r0(zef zefVar, View view) {
        Object obj = zefVar.H;
        if (obj instanceof ifb) {
            xx0.l(this.currentAccount, ((efb) obj).bot_id, new maa(this, (byte) 2));
            return true;
        }
        if (zefVar.J(gba.class)) {
            Object obj2 = zefVar.H;
            String str = obj2 instanceof zt8 ? ((zt8) obj2).h : obj2 instanceof ed7 ? ((ed7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                uv5 K = uv5.K(this, view);
                K.b(R.drawable.msg_link2, md6.M0(2131751685, null), new iy9((Object) this, (Object) str, (byte) 12), false);
                K.Z(this.c.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void s0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (!pm.S1() || (launchActivity = LaunchActivity.N1) == null || (actionBarLayout = launchActivity.u0) == null) {
            presentFragment(eVar);
            return;
        }
        if (!actionBarLayout.getFragmentStack().isEmpty()) {
            while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
            }
            actionBarLayout.k(false, false);
        }
        em5 em5Var = new em5(eVar);
        em5Var.c = true;
        em5Var.g = true;
        actionBarLayout.R(em5Var);
    }

    public final void t0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.T;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void u0(w8d w8dVar) {
        String str;
        if (this.K == null || this.i0 != -1) {
            return;
        }
        this.J.p(w8dVar);
        this.K.h(w8dVar, this.J);
        this.O.setText(hif.r(w8dVar));
        StringBuilder sb = new StringBuilder();
        if (w8dVar != null) {
            sb.append(x98.g().f("+" + w8dVar.phone));
        }
        String p = hif.p(w8dVar);
        if (p != null) {
            sb.append(" • @");
            sb.append(p);
        }
        this.P.setText(sb);
        TextView textView = this.Q;
        String str2 = null;
        try {
            PackageInfo packageInfo = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0);
            int i = packageInfo.versionCode;
            int i2 = i / 10;
            int i3 = i % 10;
            if (i3 == 1 || i3 == 2) {
                str = "store bundled " + Build.CPU_ABI + " " + Build.CPU_ABI2;
            } else {
                org.telegram.messenger.a.t();
                str = "universal " + Build.CPU_ABI + " " + Build.CPU_ABI2;
            }
            Locale locale = Locale.US;
            str2 = md6.a0(null, null, 2131743561, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            xc4.g(e, true);
        }
        textView.setText(str2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z, boolean z2) {
        if (this.r == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        if (!z2) {
            vd5 vd5Var = this.r;
            if (z) {
                vd5Var.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            } else {
                vd5Var.setAlpha(0.0f);
                this.r.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        vd5 vd5Var2 = this.r;
        if (z) {
            vd5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<vd5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(vd5Var2, (Property<vd5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new ph4(this, z, (byte) 29));
        this.n.start();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0036, code lost:
    
        if ((r0.getY() + r0.getHeight()) >= r4.simpleActionBar.getHeight()) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w0(boolean z, boolean z2) {
        boolean z3;
        ValueAnimator valueAnimator;
        if (!this.d.x()) {
            if (this.c.getChildCount() > 0) {
                View childAt = this.c.getChildAt(0);
                this.c.getClass();
                if (RecyclerView.U(childAt) <= 0) {
                }
            }
            z3 = false;
            if (this.X == z3 || z) {
                this.X = z3;
                valueAnimator = this.Y;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Y = null;
                }
                if (z2) {
                    t0(z3 ? 1.0f : 0.0f);
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.simpleActionBar.getTitlesAlpha(), z3 ? 1.0f : 0.0f);
                this.Y = ofFloat;
                ofFloat.addUpdateListener(new vx9(this, (byte) 8));
                this.Y.setInterpolator(q33.h);
                this.Y.setDuration(420L);
                this.Y.start();
                return;
            }
            return;
        }
        z3 = true;
        if (this.X == z3) {
        }
        this.X = z3;
        valueAnimator = this.Y;
        if (valueAnimator != null) {
        }
        if (z2) {
        }
    }

    @Override // cl6
    public final void x() {
        this.c.E0(0);
    }

    public final void x0() {
        if (this.I == null || this.y == null) {
            return;
        }
        float height = this.H.getHeight() / 2.0f;
        View view = this.H;
        float f = 1.0f;
        while (view != null && view != this.fragmentView && (view.getParent() instanceof View)) {
            height += view.getY();
            f *= view.getAlpha();
            view = (View) view.getParent();
        }
        if (view != this.fragmentView || !this.H.isAttachedToWindow() || this.H.getHeight() == 0) {
            if (this.b0 != 0.0f) {
                this.b0 = 0.0f;
                this.I.setHideProgress(1.0f);
                this.L.setAlpha(0.0f);
                return;
            }
            return;
        }
        float f2 = 0.0f;
        for (View view2 = this.x; view2 != null && view2 != this.c && (view2.getParent() instanceof View); view2 = (View) view2.getParent()) {
            f2 += view2.getY();
        }
        float paddingTop = (height - f2) + this.c.getPaddingTop();
        qaa qaaVar = this.I;
        float f3 = -pm.M(16.0f);
        sp7 sp7Var = qaaVar.n;
        if (sp7Var != null && sp7Var.c) {
            f3 = sp7Var.e.centerY();
        }
        float a = s3i.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
        float max = Math.max(height, f3);
        this.c0 = height;
        this.d0 = paddingTop;
        this.e0 = f3;
        float M = pm.M(90.0f);
        float scaleX = this.H.getScaleX() * (pm.V1(pm.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
        float f4 = (M * scaleX) / 2.0f;
        float width = (this.I.getWidth() / 2.0f) - f4;
        if (max == this.Z && scaleX == this.a0 && a == this.b0 && f == this.I.getAlpha() && width == this.y.getTranslationX()) {
            return;
        }
        this.Z = max;
        this.a0 = scaleX;
        this.b0 = a;
        this.I.setAlpha(f);
        this.y.setScaleX(scaleX);
        this.y.setScaleY(scaleX);
        this.y.setTranslationX(width);
        float f5 = max - f4;
        this.y.setTranslationY(f5);
        this.L.setAlpha(s3i.a(pm.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.L.setScaleX(scaleX);
        this.L.setScaleY(scaleX);
        this.L.setTranslationX((pm.M(60.0f) * scaleX) + width);
        this.L.setTranslationY((pm.M(60.0f) * scaleX) + f5);
        this.I.setHideProgress(1.0f - a);
    }

    public final void y0() {
        this.O.setTextColor(getThemedColor(eve.A6));
        this.P.setTextColor(getThemedColor(eve.s6));
        this.d.W();
        int themedColor = getThemedColor(eve.X5);
        if (this.S.getBackground() == null || themedColor != this.W) {
            this.W = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override // cl6
    public final void J() {
    }

    @Override // ip5
    public final void b0() {
    }

    public xaa() {
        this(null);
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
