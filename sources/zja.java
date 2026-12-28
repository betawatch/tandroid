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
import org.telegram.tgnet.tl.TL_stars;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zja extends e implements uv7, nu5, cq6, kc4 {
    public sx5 H;
    public sja I;
    public sd0 J;
    public cg0 K;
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
    public fha V;
    public int W;
    public boolean X;
    public ValueAnimator Y;
    public float Z;
    public final fo0 a;
    public float a0;
    public pa1 b;
    public float b0;
    public t4f c;
    public float c0;
    public tta d;
    public float d0;
    public tta e;
    public float e0;
    public rja f;
    public final ArrayList f0;
    public int g0;
    public ou5 h;
    public int h0;
    public int i0;
    public boolean j0;
    public AnimatorSet n;
    public oi5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public zja(Bundle bundle) {
        super(bundle);
        this.a = new fo0(0, this, h63.h, 350L, false);
        this.U = 0;
        this.b0 = -1.0f;
        this.f0 = new ArrayList();
        this.i0 = -1;
        this.j0 = true;
    }

    @Override // nu5
    public final boolean B() {
        return false;
    }

    @Override // cq6
    public final d75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            i0();
        }
    }

    @Override // nu5
    public final void N(float f) {
        oi5 oi5Var = this.r;
        if (oi5Var == null) {
            return;
        }
        oi5Var.setProgress(f);
    }

    @Override // nu5
    public final void V(boolean z, boolean z2) {
        oi5 oi5Var = this.r;
        if (oi5Var == null) {
            return;
        }
        oi5Var.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new pa1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.j0 = true;
        this.simpleActionBar.setTitle(ki6.M0(2131745051, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 17));
        this.simpleActionBar.setBackground(null);
        sta E = this.simpleActionBar.E();
        tta a = E.a(0, R.drawable.outline_header_search);
        a.N();
        a.H0 = new s30(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        tta a2 = E.a(1, R.drawable.ic_ab_other);
        this.e = a2;
        a2.setContentDescription(ki6.M0(2131754834, null));
        this.e.e(2, R.drawable.msg_leave, ki6.M0(2131748382, null));
        rja rjaVar = new rja(this, this, context);
        this.f = rjaVar;
        rjaVar.H();
        t4f t4fVar = new t4f(this, new xq8(this, (byte) 23), new qja(this), new qja(this));
        this.c = t4fVar;
        t4fVar.setCaptureSectionsDecoratorAllowed(true);
        t4f t4fVar2 = this.c;
        t4fVar2.j3.r = false;
        t4fVar2.z1();
        this.c.setSectionsDrawBackground(true);
        di0.i(this.c, 0, 0, nm.M(12.0f), this.h0);
        this.c.setClipToPadding(false);
        this.c.l(new rc7(this, (byte) 28));
        this.b.addView(this.c, nqh.e(-1, -1, yv7.D1));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, nqh.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, nqh.e(-1, -2, 55));
        ou5 ou5Var = new ou5(0, true, true);
        this.h = ou5Var;
        ou5Var.L = true;
        ou5Var.a = this;
        ou5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        sx5 sx5Var = new sx5((byte) 27, context, this);
        this.H = sx5Var;
        this.x.addView(sx5Var, nqh.d(yv7.E1, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new pja(this, (byte) 5));
        cxh.a(this.H);
        this.x.addOnLayoutChangeListener(new em1(this, (byte) 10));
        this.I = new sja(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, nqh.e(90, 90, 51));
        pa1 pa1Var = this.b;
        pa1Var.addView(this.I, pa1Var.indexOfChild(this.c) + 1, nqh.c(-1.0f, -1));
        this.J = new sd0((wie) null);
        cg0 cg0Var = new cg0(context);
        this.K = cg0Var;
        cg0Var.setRoundRadius(nm.M(90.0f));
        this.y.addView(this.K, nqh.c(-1.0f, -1));
        oi5 oi5Var = new oi5(this, context);
        this.r = oi5Var;
        oi5Var.setSize(nm.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, nqh.c(-1.0f, -1));
        v0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = nm.M(32.0f);
        int i = aje.U6;
        ShapeDrawable I = aje.I(M, getThemedColor(i));
        yje M2 = cke.M(i);
        wie resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        cke.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = nm.M(30.0f);
        int i2 = aje.xi;
        ShapeDrawable I2 = aje.I(M3, getThemedColor(i2));
        yje M4 = cke.M(i2);
        wie resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        cke.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(R.drawable.filled_premium_camera);
        this.M.addView(this.N, nqh.e(22, 22, 17));
        this.L.addView(this.M, nqh.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        pa1 pa1Var2 = this.b;
        pa1Var2.addView(this.L, pa1Var2.indexOfChild(this.I) + 1, nqh.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(nm.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = vs8.m(this.x, this.O, nqh.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = vs8.m(this.x, this.P, nqh.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        cke.X(this.Q, aje.v6, getResourceProvider());
        this.Q.setPadding(nm.M(21.0f), nm.M(10.0f), nm.M(21.0f), nm.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = aje.c6;
        cke.R(textView3, aje.d0(getThemedColor(i3), 2, -1), null, cke.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new pja(this, (byte) 6));
        this.S = new View(context);
        w0(true, false);
        this.c.j3.O(false);
        u0(getUserConfig().f());
        y0();
        i0();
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
        pa1 pa1Var3 = this.b;
        qja qjaVar = new qja(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(pa1Var3, qjaVar);
        pa1 pa1Var4 = this.b;
        this.fragmentView = pa1Var4;
        return pa1Var4;
    }

    @Override // nu5
    public final boolean d() {
        return true;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t4f t4fVar;
        if (i == yv7.E3) {
            u0(getUserConfig().f());
            t4f t4fVar2 = this.c;
            if (t4fVar2 != null) {
                t4fVar2.j3.O(true);
                return;
            }
            return;
        }
        if (i == 2) {
            u0(getUserConfig().f());
            return;
        }
        if (i != yv7.i4) {
            if (i != yv7.k4) {
                if ((i == yv7.u1 || i == yv7.W3) && (t4fVar = this.c) != null) {
                    t4fVar.j3.O(true);
                    return;
                }
                return;
            }
        } else if (!this.isPaused) {
            za5.e(this.currentAccount).k(false);
        }
        t4f t4fVar3 = this.c;
        if (t4fVar3 != null) {
            t4fVar3.j3.O(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // nu5
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override // nu5
    public final String getInitialSearchString() {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kf9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void i0() {
        mta mtaVar;
        boolean z;
        if (!this.R || (z = (mtaVar = this.simpleActionBar).Q) == this.j0) {
            return;
        }
        this.j0 = z;
        mtaVar.setBackButtonImageAnimated(z ? R.drawable.ic_ab_back : R.drawable.outline_header_qr_24);
        this.simpleActionBar.setBackButtonContentDescription(ki6.M0(z ? 2131754874 : 2131746064, null));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.a.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(ArrayList arrayList) {
        byte b;
        int i;
        byte b2 = 0;
        int i2 = 0;
        if (this.d.x()) {
            arrayList.add(d3f.F(a.getCurrentActionBarHeight()));
            rja rjaVar = this.f;
            ArrayList arrayList2 = rjaVar.d;
            ArrayList arrayList3 = rjaVar.w;
            if (rjaVar.x) {
                ArrayList arrayList4 = rjaVar.r;
                int size = arrayList4.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList4.get(i4);
                    i4++;
                    int i5 = i3 + 1;
                    CharSequence charSequence = (CharSequence) rjaVar.n.get(i3);
                    int i6 = ika.b;
                    d3f M = d3f.M(ika.class);
                    M.m = charSequence;
                    M.H = (r09) obj;
                    arrayList.add(M);
                    i3 = i5;
                }
                if (rjaVar.s.isEmpty()) {
                    return;
                }
                arrayList.add(d3f.s(ki6.M0(2131745038, null)));
                ArrayList arrayList5 = rjaVar.s;
                int size2 = arrayList5.size();
                while (i2 < size2) {
                    Object obj2 = arrayList5.get(i2);
                    i2++;
                    int i7 = i3 + 1;
                    CharSequence charSequence2 = (CharSequence) rjaVar.n.get(i3);
                    int i8 = ika.b;
                    d3f M2 = d3f.M(ika.class);
                    M2.m = charSequence2;
                    M2.H = (ui7) obj2;
                    arrayList.add(M2);
                    i3 = i7;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(d3f.s(ki6.M0(2131745025, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof r09) {
                        r09 r09Var = (r09) obj3;
                        String str = r09Var.a;
                        int i10 = ika.b;
                        d3f M3 = d3f.M(ika.class);
                        M3.m = str;
                        M3.H = r09Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof ui7) {
                        ui7 ui7Var = (ui7) obj3;
                        String str2 = ui7Var.a;
                        int i11 = ika.b;
                        d3f M4 = d3f.M(ika.class);
                        M4.m = str2;
                        M4.H = ui7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(d3f.s(ki6.M0(2131745038, null)));
            int size4 = arrayList2.size();
            while (b2 < size4) {
                ui7 ui7Var2 = (ui7) arrayList2.get(b2);
                String str3 = ui7Var2.a;
                int i12 = ika.b;
                d3f M5 = d3f.M(ika.class);
                M5.m = str3;
                M5.H = ui7Var2;
                arrayList.add(M5);
                b2++;
            }
            return;
        }
        arrayList.add(d3f.n(this.x, yv7.R2));
        this.f0.clear();
        int i13 = 0;
        while (true) {
            b = 4;
            if (i13 >= 4) {
                break;
            }
            if (b6f.h(i13).o() && this.currentAccount != i13) {
                this.f0.add(Integer.valueOf(i13));
            }
            i13++;
        }
        Collections.sort(this.f0, new v5a((byte) 5));
        Set set = getMessagesController().A3;
        byte b3 = 1;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(xja.i(ki6.M0(2131749185, null), ki6.M0(2131749186, null), null, null, ki6.M0(2131749187, null), new pja(this, b2)));
            arrayList.add(d3f.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(xja.i(ki6.a0(null, null, 2131752079, emb.l(new StringBuilder("+"), getUserConfig().f().phone, sf8.g())), nm.S2(ki6.M0(2131752078, null), -1, 0, new oja(this, b3), null), ki6.M0(2131752076, null), new pja(this, b3), c3b.k2(ki6.M0(2131752074, null)), new pja(this, (byte) 2)));
            arrayList.add(d3f.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(xja.i(ki6.M0(2131742149, null), ki6.M0(2131742148, null), ki6.M0(2131742147, null), new pja(this, (byte) 3), ki6.M0(2131742146, null), new pja(this, b)));
            arrayList.add(d3f.E(null));
        }
        if (this.f0.size() > 0) {
            arrayList.add(d3f.v(ki6.M0(2131745048, null)));
            for (int i14 = 0; i14 < this.f0.size(); i14++) {
                int intValue = ((Integer) this.f0.get(i14)).intValue();
                int i15 = tja.b;
                d3f M6 = d3f.M(tja.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(d3f.E(null));
        }
        boolean z = getConnectionsManager().getCurrentTime() - 1791538462 < 2419200;
        if (z && getMessagesController().r4.C0.f) {
            long f = za5.e(this.currentAccount).f();
            int i16 = aje.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M0 = ki6.M0(2131742638, null);
            int i17 = tfe.d0;
            i = 1790679020;
            CharSequence charSequence3 = M0;
            if (ConnectionsManager.getInstance(b6f.w0).getCurrentTime() - 1790679020 <= 2419200) {
                charSequence3 = tfe.b(M0);
            }
            arrayList.add(vja.i(25, 0, 0, i16, charSequence3, null, f > 0 ? c.v(f, false) : null));
            arrayList.add(d3f.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(vja.i(1, -14899731, -15431455, R.drawable.settings_account, ki6.M0(2131745050, null), ki6.M0(2131745049, null), null));
        arrayList.add(vja.i(2, -1007845, -1996271, R.drawable.settings_chat, ki6.M0(2131745046, null), ki6.M0(2131745045, null), null));
        arrayList.add(vja.i(3, -11154873, -14175180, R.drawable.settings_privacy, ki6.M0(2131745027, null), ki6.M0(2131745026, null), null));
        arrayList.add(vja.i(5, -765355, -2148011, R.drawable.settings_sounds, ki6.M0(2131745031, null), ki6.M0(2131745030, null), null));
        arrayList.add(vja.i(6, -11565578, -13276952, R.drawable.settings_data, ki6.M0(2131745044, null), ki6.M0(2131745043, null), null));
        arrayList.add(vja.i(7, -14899731, -15497247, R.drawable.settings_folders, ki6.M0(2131745037, null), ki6.M0(2131745036, null), null));
        arrayList.add(vja.i(8, -13451058, -14836538, R.drawable.settings_devices, ki6.M0(2131745041, null), ki6.M0(2131745040, null), null));
        arrayList.add(vja.i(9, -881871, -1940716, R.drawable.settings_power, ki6.M0(2131745029, null), ki6.M0(2131745028, null), null));
        arrayList.add(vja.i(10, -3903756, -6335009, R.drawable.settings_language, ki6.M0(2131745034, null), ki6.j0(), null));
        arrayList.add(d3f.E(null));
        if (!z && getMessagesController().r4.C0.f) {
            long f2 = za5.e(this.currentAccount).f();
            int i18 = aje.I.o() ? R.drawable.settings_wallet_dark : R.drawable.settings_wallet;
            String M02 = ki6.M0(2131742638, null);
            int i19 = tfe.d0;
            CharSequence charSequence4 = M02;
            if (ConnectionsManager.getInstance(b6f.w0).getCurrentTime() - i <= 2419200) {
                charSequence4 = tfe.b(M02);
            }
            arrayList.add(vja.i(25, 0, 0, i18, charSequence4, null, f2 > 0 ? c.v(f2, false) : null));
            arrayList.add(d3f.E(null));
        }
        if (!getMessagesController().T3()) {
            arrayList.add(vja.i(11, -4826625, -10388225, R.drawable.settings_premium, ki6.M0(2131743680, null), null, null));
        }
        if (getMessagesController().p5()) {
            o5b v = o5b.v(this.currentAccount, false);
            arrayList.add(vja.i(12, -1071598, -1608430, R.drawable.settings_stars, ki6.M0(2131743664, null), null, (!v.e || v.m().amount <= 0) ? "" : s7b.P0(v.m(), 0.85f, ' ')));
        }
        o5b v2 = o5b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(vja.i(13, -14965523, -15431455, R.drawable.filled_gram_earnings, ki6.M0(2131749174, null), null, s7b.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().T3()) {
            arrayList.add(vja.i(15, -765355, -2148011, R.drawable.settings_dollar_circle, ki6.M0(2131743701, null), null, null));
        }
        if (!getMessagesController().U3()) {
            if (getMessagesController().r4.w.f) {
                arrayList.add(vja.i(29, -14899731, -15431455, R.drawable.settings_business, tfe.b(ki6.M0(2131742485, null)), null, null));
            }
            arrayList.add(vja.i(16, -816335, -1940716, R.drawable.settings_gift, ki6.M0(2131745195, null), null, null));
        }
        if (((d3f) h50.g(1, arrayList)).a != 7) {
            arrayList.add(d3f.E(null));
        }
        arrayList.add(d3f.v(ki6.M0(2131745035, null)));
        arrayList.add(vja.i(17, -1007845, -1996271, R.drawable.settings_ask, ki6.M0(2131753939, null), null, null));
        arrayList.add(vja.i(18, -14965523, -15431455, R.drawable.settings_faq, ki6.M0(2131743691, null), null, null));
        arrayList.add(vja.i(23, -3903756, -6335009, R.drawable.settings_features, ki6.M0(2131743688, null), null, null));
        arrayList.add(vja.i(19, -11154873, -14175180, R.drawable.settings_policy, ki6.M0(2131746349, null), null, null));
        if (y21.a) {
            arrayList.add(d3f.E(null));
            arrayList.add(d3f.v(ki6.M0(2131745042, null)));
            arrayList.add(vja.i(20, -11154873, -14175180, 0, ki6.M0(2131751536, null), null, null));
            arrayList.add(vja.i(21, -11154873, -14175180, 0, ki6.M0(2131751537, null), null, null));
            arrayList.add(vja.i(22, -765355, -2148011, 0, ki6.M0(2131751573, null), null, null));
        }
        arrayList.add(d3f.m(this.Q));
    }

    @Override // cq6
    public final d75 k() {
        return getBaseSimpleGlass().e();
    }

    public final /* synthetic */ void k0() {
        gj7.w1(this.currentAccount).k0(null);
    }

    public final /* synthetic */ void l0() {
        qzc b2 = gj7.w1(this.currentAccount).b2(Long.valueOf(b6f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = b6f.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        ou5 ou5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        ou5Var.n((userProfilePhoto == null || userProfilePhoto.photo_big == null || (userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) ? false : true, new oja(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void m0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.i0 = -1;
        if (tL_error == null) {
            qzc b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                } else {
                    getMessagesController().p4(b2, false, false);
                }
            } else {
                getUserConfig().v(b2);
            }
            vgd vgdVar = (vgd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = vgdVar.photo.sizes;
            TLRPC.PhotoSize y = og4.y(arrayList, yv7.f2, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(arrayList, 800, false, null, false);
            TLRPC.VideoSize z = vgdVar.photo.video_sizes.isEmpty() ? null : og4.z(1000, vgdVar.photo.video_sizes);
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = vgdVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                og4.I(this.currentAccount);
                File M = og4.M(y, null, true, true);
                og4.I(this.currentAccount);
                og4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String k = emb.k(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                xt5.z().P(k, emb.k(sb2, y.location.local_id, "@90_90"), yt5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                og4.I(this.currentAccount);
                new File(str).renameTo(og4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                og4.I(this.currentAccount);
                File M2 = og4.M(y2, null, true, true);
                og4.I(this.currentAccount);
                og4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().r1(arrayList2, null, false, true);
            rzc c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = vgdVar.photo;
                getMessagesStorage().q2(c2, false);
            }
            u0(b2);
        }
        this.s = null;
        this.w = null;
        v0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(gj7.A5));
        getNotificationCenter().k(yv7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void n0(p3c p3cVar, p3c p3cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (p3cVar == null && p3cVar2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.m(yt5.e(fileLocation), "90_90", this.J, null);
            v0(true, false);
        } else {
            if (this.s == null) {
                return;
            }
            if (photoSize != null) {
                this.s = photoSize.location;
            }
            if (photoSize2 != null) {
                this.w = photoSize2.location;
            }
            e9e e9eVar = new e9e();
            if (p3cVar != null) {
                e9eVar.file = p3cVar;
                e9eVar.flags |= 1;
            }
            if (p3cVar2 != null) {
                e9eVar.video = p3cVar2;
                int i = e9eVar.flags;
                e9eVar.video_start_ts = d;
                e9eVar.flags = i | 6;
            }
            if (videoSize != null) {
                e9eVar.video_emoji_markup = videoSize;
                e9eVar.flags |= 16;
            }
            this.i0 = getConnectionsManager().sendRequest(e9eVar, new eh7(this, str, (byte) 26));
        }
        this.simpleActionBar.E().requestLayout();
    }

    public final void o0(ppb ppbVar) {
        ppbVar.side_menu_disclaimer_needed = false;
        ppbVar.inactive = false;
        LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, ppbVar, null, true);
        sy6 e0 = sy6.e0(this.currentAccount);
        wpb wpbVar = e0.b;
        if (wpbVar != null) {
            e0.getMessagesStorage().a.b(new xd7((Object) e0, (Object) wpbVar, e0.a, e0.e, (byte) 8));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        mta mtaVar = this.simpleActionBar;
        if (!mtaVar.Q) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        mtaVar.y(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        fha fhaVar = this.V;
        if (fhaVar != null) {
            fhaVar.a();
            this.V = null;
        }
        yv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        fha fhaVar2 = new fha(notificationCenter, this);
        fhaVar2.b(2);
        fhaVar2.b(yv7.E3);
        fhaVar2.b(yv7.i4);
        fhaVar2.b(yv7.k4);
        fhaVar2.b(yv7.u1);
        fhaVar2.b(yv7.W3);
        this.V = fhaVar2;
        Bundle bundle = this.arguments;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        this.h0 = this.R ? nm.M(72.0f) : 0;
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        fha fhaVar = this.V;
        if (fhaVar != null) {
            fhaVar.a();
            this.V = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        za5.e(this.currentAccount).k(false);
        o4f o4fVar = this.c.j3;
        if (o4fVar != null) {
            o4fVar.O(false);
        }
    }

    @Override // nu5
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1((e) this, p3cVar, p3cVar2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    public final void p0(ppb ppbVar) {
        r3e r3eVar = new r3e();
        r3eVar.bot = gj7.w1(this.currentAccount).s1(ppbVar.bot_id);
        r3eVar.enabled = true;
        r3eVar.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(r3eVar, new eh7(this, ppbVar, (byte) 27), 66);
    }

    public final void q0(d3f d3fVar) {
        Object obj = d3fVar.H;
        if (obj instanceof spb) {
            ppb ppbVar = (ppb) obj;
            if (ppbVar.inactive || ppbVar.side_menu_disclaimer_needed) {
                wa7.U(getParentActivity(), new jl9(this, ppbVar, (byte) 10), null);
                return;
            } else {
                LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, ppbVar, null, true);
            }
        }
        if (d3fVar.J(tja.class)) {
            int i = d3fVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
                return;
            }
            return;
        }
        if (d3fVar.J(ika.class)) {
            Object obj2 = d3fVar.H;
            if (obj2 instanceof r09) {
                r09 r09Var = (r09) obj2;
                jr5 parentLayout = getParentLayout();
                r09Var.b.run();
                nm.k3(parentLayout, r09Var.c);
            } else if (obj2 instanceof ui7) {
                yv7.f(this.currentAccount).k(yv7.e1, this.f.I, ((ui7) obj2).c);
            }
            Object obj3 = d3fVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
                return;
            }
            return;
        }
        switch (d3fVar.d) {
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
                s0(new kf6());
                break;
            case 10:
                s0(new LanguageSelectActivity());
                break;
            case 11:
                s0(new PremiumPreviewFragment(0, "settings"));
                break;
            case 12:
                s0(new s7b());
                break;
            case 13:
                s0(new ade());
                break;
            case 15:
                s0(new PremiumPreviewFragment(1, "settings"));
                break;
            case 16:
                z35.c1(false, ml0.a(b6f.w0).b());
                break;
            case 17:
                showDialog(qk.R(this, this.resourceProvider));
                break;
            case 18:
                e21.u(getParentActivity(), ki6.M0(2131743689, null));
                break;
            case 19:
                e21.u(getParentActivity(), ki6.M0(2131746347, null));
                break;
            case 20:
                ProfileActivity.J3(getParentActivity(), false);
                break;
            case 21:
                ProfileActivity.J3(getParentActivity(), true);
                break;
            case 22:
                tg4.a();
                break;
            case 23:
                if (!gj7.w1(this.currentAccount).B2()) {
                    e21.u(getParentActivity(), ki6.M0(2131743687, null));
                    break;
                } else {
                    jog.b(this.currentAccount);
                    break;
                }
            case 25:
                s0(new cof());
                break;
            case 29:
                int i2 = this.currentAccount;
                ArrayList arrayList = ol9.V;
                o5b.v(i2, false).U();
                ol9 ol9Var = new ol9(i2, b6f.h(i2).e());
                ol9Var.e = true;
                s0(ol9Var);
                break;
        }
    }

    public final boolean r0(d3f d3fVar, View view) {
        Object obj = d3fVar.H;
        if (obj instanceof spb) {
            ny0.l(this.currentAccount, ((ppb) obj).bot_id, new oja(this, (byte) 2));
            return true;
        }
        if (d3fVar.J(ika.class)) {
            Object obj2 = d3fVar.H;
            String str = obj2 instanceof r09 ? ((r09) obj2).h : obj2 instanceof ui7 ? ((ui7) obj2).c : null;
            if (!TextUtils.isEmpty(str)) {
                g16 K = g16.K(this, view);
                K.b(R.drawable.msg_link2, ki6.M0(2131751685, null), new mda((Object) this, (Object) str, (byte) 7), false);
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
        if (!nm.S1() || (launchActivity = LaunchActivity.N1) == null || (actionBarLayout = launchActivity.u0) == null) {
            presentFragment(eVar);
            return;
        }
        if (!actionBarLayout.getFragmentStack().isEmpty()) {
            while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
            }
            actionBarLayout.k(false, false);
        }
        gr5 gr5Var = new gr5(eVar);
        gr5Var.c = true;
        gr5Var.g = true;
        actionBarLayout.R(gr5Var);
    }

    public final void t0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.T;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void u0(qzc qzcVar) {
        String str;
        if (this.K == null || this.i0 != -1) {
            return;
        }
        this.J.p(qzcVar);
        this.K.g(qzcVar, this.J);
        this.O.setText(n6f.r(qzcVar));
        StringBuilder sb = new StringBuilder();
        if (qzcVar != null) {
            sb.append(sf8.g().f("+" + qzcVar.phone));
        }
        String p = n6f.p(qzcVar);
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
            str2 = ki6.a0(null, null, 2131743659, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            tg4.g(e, true);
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
            oi5 oi5Var = this.r;
            if (z) {
                oi5Var.setAlpha(1.0f);
                this.r.setVisibility(0);
                return;
            } else {
                oi5Var.setAlpha(0.0f);
                this.r.setVisibility(4);
                return;
            }
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        oi5 oi5Var2 = this.r;
        if (z) {
            oi5Var2.setVisibility(0);
            this.n.playTogether(ObjectAnimator.ofFloat(this.r, (Property<oi5, Float>) View.ALPHA, 1.0f));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(oi5Var2, (Property<oi5, Float>) View.ALPHA, 0.0f));
        }
        this.n.setDuration(180L);
        this.n.addListener(new vl4(this, z, (byte) 29));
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
                ofFloat.addUpdateListener(new k6a(this, (byte) 8));
                this.Y.setInterpolator(h63.h);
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
        sja sjaVar = this.I;
        float f3 = -nm.M(16.0f);
        iv7 iv7Var = sjaVar.n;
        if (iv7Var != null && iv7Var.c) {
            f3 = iv7Var.e.centerY();
        }
        float a = trh.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
        float max = Math.max(height, f3);
        this.c0 = height;
        this.d0 = paddingTop;
        this.e0 = f3;
        float M = nm.M(90.0f);
        float scaleX = this.H.getScaleX() * (nm.V1(nm.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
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
        this.L.setAlpha(trh.a(nm.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
        this.L.setScaleX(scaleX);
        this.L.setScaleY(scaleX);
        this.L.setTranslationX((nm.M(60.0f) * scaleX) + width);
        this.L.setTranslationY((nm.M(60.0f) * scaleX) + f5);
        this.I.setHideProgress(1.0f - a);
    }

    @Override // cq6
    public final void y() {
        this.c.E0(0);
    }

    public final void y0() {
        this.O.setTextColor(getThemedColor(aje.A6));
        this.P.setTextColor(getThemedColor(aje.s6));
        this.d.V();
        int themedColor = getThemedColor(aje.X5);
        if (this.S.getBackground() == null || themedColor != this.W) {
            this.W = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override // cq6
    public final void L() {
    }

    @Override // nu5
    public final void c0() {
    }

    public zja() {
        this(null);
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
