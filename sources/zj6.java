// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import j$.util.Collection;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxSquare;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zj6 extends xqa implements AdapterView.OnItemSelectedListener, hq7 {
    public final ch2 E;
    public byte F;
    public ry2 G;
    public final ArrayList H;
    public final HashMap I;
    public final HashMap J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public Toast R;
    public String S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final wj6 a;
    public boolean a0;
    public final wj6 b;
    public CancellationTokenSource b0;
    public final TextView c;
    public id c0;
    public final uqb d;
    public id d0;
    public final nx7 e;
    public boolean e0;
    public final nx7 f;
    public boolean f0;
    public ga7 g0;
    public final TextView h;
    public final /* synthetic */ ak6 h0;
    public final v86 n;
    public final View r;
    public final ImageView s;
    public int w;
    public int x;
    public final ch2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj6(ak6 ak6Var, Context context) {
        super(context);
        int i;
        this.h0 = ak6Var;
        final byte b = 0;
        this.F = (byte) 0;
        this.H = new ArrayList();
        this.I = new HashMap();
        this.J = new HashMap();
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = 0;
        this.Q = 0L;
        this.T = -1;
        this.e0 = false;
        this.f0 = false;
        final byte b2 = 1;
        setOrientation(1);
        setGravity(17);
        TextView textView = new TextView(context);
        this.c = textView;
        ls2.s(textView, 1, 18.0f);
        final byte b3 = 2;
        textView.setText(xd6.M0(ak6Var.G == 2 ? 2131752511 : 2131742356, null));
        textView.setGravity(17);
        textView.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(textView, rwe.d(-1, -2.0f, 1, 32.0f, 0.0f, 32.0f, 0.0f));
        byte b4 = 10;
        textView.setOnClickListener(new yx5(this, context, b4));
        v86 v86Var = new v86(context, null);
        this.n = v86Var;
        v86Var.setText(xd6.M0(ak6Var.G == 2 ? 2131752512 : 2131744556, null));
        v86Var.setTextSize(1, 14.0f);
        v86Var.setGravity(17);
        v86Var.setLineSpacing(hl.M(2.0f), 1.0f);
        addView(v86Var, rwe.t(-1, -2, 1, 32, 8, 32, 0));
        uqb uqbVar = new uqb(context);
        this.d = uqbVar;
        uqbVar.setFactory(new bl3(context, b2));
        Animation loadAnimation = AnimationUtils.loadAnimation(context, R.anim.text_in);
        loadAnimation.setInterpolator(rt3.e);
        uqbVar.setInAnimation(loadAnimation);
        ImageView imageView = new ImageView(context);
        this.s = imageView;
        imageView.setImageResource(R.drawable.msg_inputarrow);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.addView(uqbVar, rwe.m(1.0f, 0, -2, 0, 0, 0));
        linearLayout.addView(imageView, rwe.u(24.0f, 24.0f, 0, 0.0f, 0.0f, 14.0f, 0.0f));
        nx7 nx7Var = new nx7(context, null);
        this.e = nx7Var;
        nx7Var.setText(xd6.M0(2131751711, null));
        nx7Var.addView(linearLayout, rwe.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        nx7Var.setForceUseCenter(true);
        nx7Var.setFocusable(true);
        nx7Var.setContentDescription(xd6.M0(2131751711, null));
        nx7Var.setOnFocusChangeListener(new ts0(this, (byte) 13));
        addView(nx7Var, rwe.k(16.0f, 24.0f, 16.0f, 14.0f, -1, 58));
        nx7Var.setOnClickListener(new View.OnClickListener(this) { // from class: rj6
            public final /* synthetic */ zj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e31 e31Var;
                String str;
                int i2;
                int i3;
                byte b5 = b3;
                zj6 zj6Var = this.b;
                switch (b5) {
                    case 0:
                        ak6 ak6Var2 = zj6Var.h0;
                        if (ak6Var2.getParentActivity() != null) {
                            boolean z = !ak6Var2.E;
                            ak6Var2.E = z;
                            ((ch2) view).c(z, true);
                            boolean z2 = ak6Var2.E;
                            i46 i46Var = ak6Var2.a0;
                            if (z2) {
                                e31Var = new e31(i46Var, null);
                                str = "SyncContactsOn";
                                i2 = 2131743935;
                                i3 = R.raw.contacts_sync_on;
                            } else {
                                e31Var = new e31(i46Var, null);
                                str = "SyncContactsOff";
                                i2 = 2131743936;
                                i3 = R.raw.contacts_sync_off;
                            }
                            ls2.u(str, i2, e31Var, i3, 36);
                            break;
                        }
                        break;
                    case 1:
                        ak6 ak6Var3 = zj6Var.h0;
                        if (ak6Var3.getParentActivity() != null) {
                            boolean z3 = !ak6Var3.F;
                            ak6Var3.F = z3;
                            ((ch2) view).c(z3, true);
                            if (ak6Var3.getConnectionsManager().isTestBackend() != ak6Var3.F) {
                                ak6Var3.getConnectionsManager().switchBackend(false);
                            }
                            zj6Var.r();
                            break;
                        }
                        break;
                    default:
                        vy2 vy2Var = new vy2(zj6Var.H, true);
                        vy2Var.r = new uj6(zj6Var);
                        zj6Var.h0.presentFragment(vy2Var);
                        break;
                }
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        nx7 nx7Var2 = new nx7(context, null);
        this.f = nx7Var2;
        nx7Var2.addView(linearLayout2, rwe.d(-1, -2.0f, 16, 16.0f, 8.0f, 16.0f, 8.0f));
        nx7Var2.setText(xd6.M0(2131747009, null));
        addView(nx7Var2, rwe.k(16.0f, 8.0f, 16.0f, 8.0f, -1, 58));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setText("+");
        textView2.setTextSize(1, 16.0f);
        textView2.setFocusable(false);
        linearLayout2.addView(textView2, rwe.o(-2, -2));
        wj6 wj6Var = new wj6(this, context, b);
        this.a = wj6Var;
        wj6Var.setInputType(3);
        wj6Var.setCursorSize(hl.M(20.0f));
        wj6Var.setCursorWidth(1.5f);
        wj6Var.setPadding(hl.M(10.0f), 0, 0, 0);
        wj6Var.setTextSize(1, 16.0f);
        wj6Var.setMaxLines(1);
        wj6Var.setGravity(19);
        wj6Var.setImeOptions(268435461);
        wj6Var.setBackground(null);
        wj6Var.setShowSoftInputOnFocus(hl.B1());
        wj6Var.setContentDescription(xd6.M0(2131748486, null));
        linearLayout2.addView(wj6Var, rwe.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        wj6Var.addTextChangedListener(new xj6(this, b));
        wj6Var.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: qj6
            public final /* synthetic */ zj6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b2;
                zj6 zj6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        oj6 oj6Var = zj6Var.h0.c0;
                        if (oj6Var != null) {
                            oj6Var.h.callOnClick();
                        } else {
                            zj6Var.h(null);
                        }
                        return true;
                    default:
                        wj6 wj6Var2 = zj6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        wj6Var2.requestFocus();
                        wj6Var2.setSelection(wj6Var2.length());
                        return true;
                }
            }
        });
        View view = new View(context);
        this.r = view;
        LinearLayout.LayoutParams k = rwe.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, hl.M(0.5f));
        linearLayout2.addView(view, k);
        wj6 wj6Var2 = new wj6(this, context, b2);
        this.b = wj6Var2;
        wj6Var2.setInputType(3);
        wj6Var2.setPadding(0, 0, 0, 0);
        wj6Var2.setCursorSize(hl.M(20.0f));
        wj6Var2.setCursorWidth(1.5f);
        wj6Var2.setTextSize(1, 16.0f);
        wj6Var2.setMaxLines(1);
        wj6Var2.setGravity(19);
        wj6Var2.setImeOptions(268435461);
        wj6Var2.setBackground(null);
        wj6Var2.setShowSoftInputOnFocus(hl.B1());
        wj6Var2.setContentDescription(xd6.M0(2131747009, null));
        linearLayout2.addView(wj6Var2, rwe.c(36.0f, -1));
        wj6Var2.addTextChangedListener(new jk2(this, b2));
        wj6Var2.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: qj6
            public final /* synthetic */ zj6 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                byte b5 = b;
                zj6 zj6Var = this.b;
                switch (b5) {
                    case 0:
                        if (i2 != 5) {
                            return false;
                        }
                        oj6 oj6Var = zj6Var.h0.c0;
                        if (oj6Var != null) {
                            oj6Var.h.callOnClick();
                        } else {
                            zj6Var.h(null);
                        }
                        return true;
                    default:
                        wj6 wj6Var22 = zj6Var.b;
                        if (i2 != 5) {
                            return false;
                        }
                        wj6Var22.requestFocus();
                        wj6Var22.setSelection(wj6Var22.length());
                        return true;
                }
            }
        });
        if (ak6Var.y && ak6Var.G == 0) {
            ch2 ch2Var = new ch2(context, 2);
            this.y = ch2Var;
            ch2Var.e(xd6.M0(2131743943, "SyncContacts"), "", ak6Var.E, false, false);
            addView(ch2Var, rwe.t(-2, -1, 51, 16, 0, 16 + ((xd6.a0 && hl.N1()) ? 56 : 0), 0));
            ch2Var.setOnClickListener(new View.OnClickListener(this) { // from class: rj6
                public final /* synthetic */ zj6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    e31 e31Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b;
                    zj6 zj6Var = this.b;
                    switch (b5) {
                        case 0:
                            ak6 ak6Var2 = zj6Var.h0;
                            if (ak6Var2.getParentActivity() != null) {
                                boolean z = !ak6Var2.E;
                                ak6Var2.E = z;
                                ((ch2) view2).c(z, true);
                                boolean z2 = ak6Var2.E;
                                i46 i46Var = ak6Var2.a0;
                                if (z2) {
                                    e31Var = new e31(i46Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743935;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    e31Var = new e31(i46Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743936;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                ls2.u(str, i2, e31Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            ak6 ak6Var3 = zj6Var.h0;
                            if (ak6Var3.getParentActivity() != null) {
                                boolean z3 = !ak6Var3.F;
                                ak6Var3.F = z3;
                                ((ch2) view2).c(z3, true);
                                if (ak6Var3.getConnectionsManager().isTestBackend() != ak6Var3.F) {
                                    ak6Var3.getConnectionsManager().switchBackend(false);
                                }
                                zj6Var.r();
                                break;
                            }
                            break;
                        default:
                            vy2 vy2Var = new vy2(zj6Var.H, true);
                            vy2Var.r = new uj6(zj6Var);
                            zj6Var.h0.presentFragment(vy2Var);
                            break;
                    }
                }
            });
            i = 48;
        } else {
            i = 72;
        }
        boolean z = g11.a;
        if (ak6Var.G == 0) {
            ch2 ch2Var2 = new ch2(context, 2);
            this.E = ch2Var2;
            String M0 = xd6.M0(2131751563, null);
            boolean isTestBackend = ak6Var.getConnectionsManager().isTestBackend();
            ak6Var.F = isTestBackend;
            ch2Var2.e(M0, "", isTestBackend, false, false);
            addView(ch2Var2, rwe.t(-2, -1, 51, 16, 0, 16 + ((xd6.a0 && hl.N1()) ? 56 : 0), 0));
            i -= 24;
            ch2Var2.setOnClickListener(new View.OnClickListener(this) { // from class: rj6
                public final /* synthetic */ zj6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    e31 e31Var;
                    String str;
                    int i2;
                    int i3;
                    byte b5 = b2;
                    zj6 zj6Var = this.b;
                    switch (b5) {
                        case 0:
                            ak6 ak6Var2 = zj6Var.h0;
                            if (ak6Var2.getParentActivity() != null) {
                                boolean z2 = !ak6Var2.E;
                                ak6Var2.E = z2;
                                ((ch2) view2).c(z2, true);
                                boolean z22 = ak6Var2.E;
                                i46 i46Var = ak6Var2.a0;
                                if (z22) {
                                    e31Var = new e31(i46Var, null);
                                    str = "SyncContactsOn";
                                    i2 = 2131743935;
                                    i3 = R.raw.contacts_sync_on;
                                } else {
                                    e31Var = new e31(i46Var, null);
                                    str = "SyncContactsOff";
                                    i2 = 2131743936;
                                    i3 = R.raw.contacts_sync_off;
                                }
                                ls2.u(str, i2, e31Var, i3, 36);
                                break;
                            }
                            break;
                        case 1:
                            ak6 ak6Var3 = zj6Var.h0;
                            if (ak6Var3.getParentActivity() != null) {
                                boolean z3 = !ak6Var3.F;
                                ak6Var3.F = z3;
                                ((ch2) view2).c(z3, true);
                                if (ak6Var3.getConnectionsManager().isTestBackend() != ak6Var3.F) {
                                    ak6Var3.getConnectionsManager().switchBackend(false);
                                }
                                zj6Var.r();
                                break;
                            }
                            break;
                        default:
                            vy2 vy2Var = new vy2(zj6Var.H, true);
                            vy2Var.r = new uj6(zj6Var);
                            zj6Var.h0.presentFragment(vy2Var);
                            break;
                    }
                }
            });
        }
        if (i > 0 && !hl.N1()) {
            View space = new Space(context);
            space.setMinimumHeight(hl.M(i));
            addView(space, rwe.o(-2, -2));
        }
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                ry2 ry2Var = new ry2();
                ry2Var.a = split[2];
                String str = split[0];
                ry2Var.c = str;
                ry2Var.d = split[1];
                if (!TextUtils.equals(str, "FT")) {
                    String i0 = xd6.i0(2131750473, ry2Var.d);
                    if (!TextUtils.isEmpty(i0) && !TextUtils.equals(ry2Var.d, i0)) {
                        ry2Var.b = ry2Var.a;
                        ry2Var.a = i0;
                    }
                }
                this.H.add(0, ry2Var);
                List list = (List) this.I.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.I;
                    String str2 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str2, arrayList);
                    list = arrayList;
                }
                list.add(ry2Var);
                if (split.length > 3) {
                    this.J.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ed4.g(e, true);
        }
        Collections.sort(this.H, Comparator$-CC.comparing(new xz(b4)));
        try {
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
        ConnectionsManager.getInstance(ak6Var.getAccountInstance().a).sendRequest(new TLRPC.TL_help_getNearestDc(), new yw3(this, hashMap, (byte) 22), 10);
        if (this.a.length() == 0) {
            setCountryButtonText(null);
            this.b.setHintText((String) null);
            this.F = (byte) 1;
        }
        if (this.a.length() != 0) {
            this.b.requestFocus();
            wj6 wj6Var3 = this.b;
            wj6Var3.setSelection(wj6Var3.length());
        } else {
            this.a.requestFocus();
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCountryButtonText(CharSequence charSequence) {
        Animation loadAnimation = AnimationUtils.loadAnimation(a.b, (this.d.getCurrentView().getText() == null || charSequence != null) ? R.anim.text_out : R.anim.text_out_down);
        loadAnimation.setInterpolator(rt3.e);
        this.d.setOutAnimation(loadAnimation);
        CharSequence text = this.d.getCurrentView().getText();
        this.d.a(charSequence, ((TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(text)) || Objects.equals(text, charSequence)) ? false : true, false);
        nx7 nx7Var = this.e;
        float f = charSequence != null ? 1.0f : 0.0f;
        nx7Var.b(f, f, true);
    }

    @Override // xqa
    public final boolean a() {
        return true;
    }

    @Override // xqa
    public final void d() {
        this.N = false;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4;
        if (i == lq7.l4) {
            this.d.getCurrentView().invalidate();
            return;
        }
        int i5 = lq7.I2;
        if (i == i5) {
            ak6 ak6Var = this.h0;
            i3 = ((e) ak6Var).currentAccount;
            if (i2 == i3 && this.W) {
                this.W = false;
                i4 = ((e) ak6Var).currentAccount;
                lq7.f(i4).n(this, i5);
                if (o()) {
                    s();
                }
            }
        }
    }

    @Override // xqa
    public final void e() {
        int i;
        ga7 ga7Var = this.g0;
        if (ga7Var != null) {
            ga7Var.run();
            this.g0 = null;
        }
        this.a0 = true;
        if (this.W) {
            this.W = false;
            i = ((e) this.h0).currentAccount;
            lq7.f(i).n(this, lq7.I2);
        }
        CancellationTokenSource cancellationTokenSource = this.b0;
        if (cancellationTokenSource != null) {
            cancellationTokenSource.cancel();
            this.b0 = null;
        }
        id idVar = this.c0;
        if (idVar != null) {
            idVar.dismiss();
            this.c0 = null;
        }
        id idVar2 = this.d0;
        if (idVar2 != null) {
            idVar2.dismiss();
            this.d0 = null;
        }
    }

    @Override // xqa
    public String getHeaderName() {
        return xd6.M0(2131742346, "YourPhone");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xqa
    public final void h(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        TLRPC.TL_auth_sendCode tL_auth_sendCode;
        int i2;
        if (this.h0.getParentActivity() == null || this.N || this.h0.r0) {
            return;
        }
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z6 = g11.a;
        ed4.b("sim status = " + telephonyManager.getSimState());
        byte b = 0;
        if (this.a.length() == 0 || this.b.length() == 0) {
            ak6.D1(this.f, false);
            return;
        }
        String str2 = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        byte b2 = 1;
        if (!this.O) {
            Point point = hl.q;
            if (point.x > point.y && !this.h0.r1() && this.h0.T.Q() > hl.M(20.0f)) {
                ak6 ak6Var = this.h0;
                ak6Var.U = new pj6(this, b2);
                hl.u1(ak6Var.fragmentView);
                return;
            }
            ak6 ak6Var2 = this.h0;
            Context context = this.h0.fragmentView.getContext();
            ak6 ak6Var3 = this.h0;
            ak6Var2.c0 = new oj6(context, (ViewGroup) ak6Var3.fragmentView, ak6Var3.O, str2, new zh4((Object) this, (byte) 12));
            oj6 oj6Var = this.h0.c0;
            oj6Var.getClass();
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(250L);
            duration.addListener(new nj6(oj6Var, b));
            duration.addUpdateListener(new kj6(oj6Var, (byte) 1));
            duration.setInterpolator(v43.f);
            duration.start();
            return;
        }
        this.O = false;
        oj6 oj6Var2 = this.h0.c0;
        if (oj6Var2 != null) {
            int i3 = oj6.G;
            oj6Var2.a();
        }
        boolean M1 = hl.M1();
        if (M1) {
            z3 = this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            z4 = this.h0.getParentActivity().checkSelfPermission("android.permission.CALL_PHONE") == 0;
            int i4 = Build.VERSION.SDK_INT;
            z5 = i4 < 28 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_CALL_LOG") == 0;
            boolean z7 = i4 < 26 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
            ak6 ak6Var4 = this.h0;
            z = M1;
            if (ak6Var4.w) {
                ak6Var4.r.clear();
                if (!z3) {
                    this.h0.r.add("android.permission.READ_PHONE_STATE");
                }
                if (!z4) {
                    this.h0.r.add("android.permission.CALL_PHONE");
                }
                if (!z5) {
                    this.h0.r.add("android.permission.READ_CALL_LOG");
                }
                if (!z7 && i4 >= 26) {
                    this.h0.r.add("android.permission.READ_PHONE_NUMBERS");
                }
                if (!this.h0.r.isEmpty()) {
                    SharedPreferences e1 = ef7.e1();
                    if (!e1.getBoolean("firstlogin", true) && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE") && !this.h0.getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_CALL_LOG")) {
                        try {
                            this.h0.getParentActivity().requestPermissions((String[]) this.h0.r.toArray(new String[0]), 6);
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    }
                    e1.edit().putBoolean("firstlogin", false).commit();
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.h0.getParentActivity());
                    alertDialog$Builder.j(xd6.M0(2131751728, "Continue"), null);
                    int i5 = R.raw.calls_log;
                    if (!z3 && (!z4 || !z5)) {
                        alertDialog$Builder.a.U = xd6.M0(2131754259, "AllowReadCallAndLog");
                    } else if (z4 && z5) {
                        alertDialog$Builder.a.U = xd6.M0(2131754260, "AllowReadCall");
                        i5 = R.raw.incoming_calls;
                    } else {
                        alertDialog$Builder.a.U = xd6.M0(2131754258, "AllowReadCallLog");
                    }
                    int i6 = xrb.L5;
                    alertDialog$Builder.l(i5, 46, xrb.w0(null, i6, false), null);
                    alertDialog$Builder.m(i6, null);
                    ak6 ak6Var5 = this.h0;
                    ak6Var5.h = ak6Var5.showDialog(alertDialog$Builder.a);
                    this.O = true;
                    return;
                }
            }
            z2 = true;
        } else {
            z = M1;
            z2 = true;
            z3 = true;
            z4 = true;
            z5 = true;
        }
        if (this.F == z2) {
            this.h0.y1(xd6.M0(2131745790, null), xd6.M0(2131752091, "ChooseCountry"));
            this.h0.x1(false, z2);
            return;
        }
        String str3 = "";
        String h = ka8.h("" + ((Object) this.a.getText()) + ((Object) this.b.getText()), false);
        ak6 ak6Var6 = this.h0;
        if (ak6Var6.G == 0 && (ak6Var6.getParentActivity() instanceof LaunchActivity)) {
            for (int i7 = 0; i7 < 4; i7++) {
                wec h2 = wec.h(i7);
                if (h2.o() && PhoneNumberUtils.compare(h, h2.f().phone)) {
                    boolean isTestBackend = ConnectionsManager.getInstance(i7).isTestBackend();
                    ak6 ak6Var7 = this.h0;
                    if (isTestBackend == ak6Var7.F) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ak6Var7.getParentActivity());
                        alertDialog$Builder2.a.S = xd6.M0(R.string.AppName, null);
                        alertDialog$Builder2.a.U = xd6.M0(2131754704, "AccountAlreadyLoggedIn");
                        alertDialog$Builder2.j(xd6.M0(2131754689, "AccountSwitch"), new wg((Object) this, i7, (byte) 13));
                        alertDialog$Builder2.g(xd6.M0(2131747550, "OK"), null);
                        this.h0.showDialog(alertDialog$Builder2.a);
                        this.h0.x1(false, true);
                        return;
                    }
                }
            }
        }
        ArrayList arrayList = null;
        TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
        tL_codeSettings.allow_flashcall = z && z3 && z4 && z5;
        tL_codeSettings.allow_missed_call = z && z3;
        boolean hasServices = b.b.hasServices();
        tL_codeSettings.allow_firebase = hasServices;
        tL_codeSettings.allow_app_hash = hasServices;
        if (this.h0.m0 || TextUtils.isEmpty(g11.f)) {
            tL_codeSettings.allow_firebase = false;
        }
        ArrayList b3 = q40.b();
        if (b3 != null) {
            for (int i8 = 0; i8 < b3.size(); i8++) {
                if (((TLRPC.TL_auth_authorization) b3.get(i8)).future_auth_token != null) {
                    if (tL_codeSettings.logout_tokens == null) {
                        tL_codeSettings.logout_tokens = new ArrayList<>();
                    }
                    boolean z8 = g11.a;
                    ed4.b("login token to check ".concat(new String(((TLRPC.TL_auth_authorization) b3.get(i8)).future_auth_token, StandardCharsets.UTF_8)));
                    tL_codeSettings.logout_tokens.add(((TLRPC.TL_auth_authorization) b3.get(i8)).future_auth_token);
                    if (tL_codeSettings.logout_tokens.size() >= 20) {
                        break;
                    }
                }
            }
        }
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens", 0);
        int i9 = sharedPreferences.getInt("count", 0);
        if (i9 != 0) {
            arrayList = new ArrayList();
            int i10 = 0;
            while (i10 < i9) {
                SharedPreferences sharedPreferences2 = sharedPreferences;
                SerializedData serializedData = new SerializedData(Utilities.v(sharedPreferences.getString("log_out_token_" + i10, str3)));
                String str4 = str3;
                TLRPC.TL_auth_loggedOut TLdeserialize = TLRPC.TL_auth_loggedOut.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (TLdeserialize != null) {
                    arrayList.add(TLdeserialize);
                }
                i10++;
                sharedPreferences = sharedPreferences2;
                str3 = str4;
            }
        }
        if (arrayList != null) {
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ArrayList<byte[]> arrayList2 = tL_codeSettings.logout_tokens;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    tL_codeSettings.logout_tokens = arrayList2;
                }
                arrayList2.add(((TLRPC.TL_auth_loggedOut) arrayList.get(i11)).future_auth_token);
                if (tL_codeSettings.logout_tokens.size() >= 20) {
                    break;
                }
            }
            SharedPreferences sharedPreferences3 = a.b.getSharedPreferences("saved_tokens", 0);
            ArrayList arrayList3 = new ArrayList();
            sharedPreferences3.edit().clear().apply();
            System.currentTimeMillis();
            for (int i12 = 0; i12 < Math.min(20, arrayList.size()); i12++) {
                arrayList3.add((TLRPC.TL_auth_loggedOut) arrayList.get(i12));
            }
            if (arrayList3.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences3.edit();
                edit.putInt("count", arrayList3.size());
                for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                    SerializedData serializedData2 = new SerializedData(((TLRPC.TL_auth_loggedOut) arrayList3.get(i13)).getObjectSize());
                    ((TLRPC.TL_auth_loggedOut) arrayList3.get(i13)).serializeToStream(serializedData2);
                    edit.putString("log_out_token_" + i13, Utilities.f(serializedData2.toByteArray()));
                }
                edit.apply();
            }
        }
        if (tL_codeSettings.logout_tokens != null) {
            tL_codeSettings.flags |= 64;
        }
        SharedPreferences sharedPreferences4 = a.b.getSharedPreferences("mainconfig", 0);
        sharedPreferences4.edit().remove("sms_hash_code").apply();
        if (tL_codeSettings.allow_app_hash) {
            SharedPreferences.Editor edit2 = sharedPreferences4.edit();
            a.t();
            edit2.putString("sms_hash", "O2P2z+/jBpJ").apply();
        } else {
            sharedPreferences4.edit().remove("sms_hash").apply();
        }
        if (tL_codeSettings.allow_flashcall) {
            try {
                HashSet q1 = this.h0.q1();
                if (q1.isEmpty()) {
                    tL_codeSettings.unknown_number = true;
                    if (wec.c() > 0) {
                        tL_codeSettings.allow_flashcall = false;
                    } else {
                        tL_codeSettings.current_number = false;
                    }
                } else {
                    tL_codeSettings.unknown_number = false;
                    tL_codeSettings.current_number = Collection.-EL.stream(q1).anyMatch(new q16(h, (byte) 1));
                }
            } catch (Exception e2) {
                tL_codeSettings.unknown_number = true;
                ed4.g(e2, true);
            }
        }
        ak6 ak6Var8 = this.h0;
        if (ak6Var8.G == 2) {
            TL_account.sendChangePhoneCode sendchangephonecode = new TL_account.sendChangePhoneCode();
            sendchangephonecode.phone_number = h;
            sendchangephonecode.settings = tL_codeSettings;
            tL_auth_sendCode = sendchangephonecode;
        } else {
            i = ((e) ak6Var8).currentAccount;
            ConnectionsManager.getInstance(i).cleanup(false);
            TLRPC.TL_auth_sendCode tL_auth_sendCode2 = new TLRPC.TL_auth_sendCode();
            tL_auth_sendCode2.api_hash = g11.e;
            tL_auth_sendCode2.api_id = g11.d;
            tL_auth_sendCode2.phone_number = h;
            tL_auth_sendCode2.settings = tL_codeSettings;
            tL_auth_sendCode = tL_auth_sendCode2;
        }
        TLRPC.TL_auth_sendCode tL_auth_sendCode3 = tL_auth_sendCode;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText()));
        try {
            bundle.putString("ephone", "+" + ka8.h(this.a.getText().toString(), false) + " " + ka8.h(this.b.getText().toString(), false));
        } catch (Exception e3) {
            ed4.g(e3, true);
            bundle.putString("ephone", "+" + h);
        }
        bundle.putString("phoneFormated", h);
        ry2 ry2Var = this.G;
        if (ry2Var != null) {
            bundle.putString("country", ry2Var.c);
        }
        this.N = true;
        cn3 cn3Var = new cn3((byte) 15, false);
        cn3Var.c = "+" + ((Object) this.a.getText()) + " " + ((Object) this.b.getText());
        cn3Var.b = this.G;
        cn3Var.d = (List) this.J.get(this.a.getText().toString());
        i2 = ((e) this.h0).currentAccount;
        this.h0.A1(ConnectionsManager.getInstance(i2).sendRequest(tL_auth_sendCode3, new in0((Object) this, (Object) bundle, (Object) h, (Object) cn3Var, (Object) tL_auth_sendCode3, (byte) 8), 27), true);
    }

    @Override // xqa
    public final void j() {
        p();
        byte b = 0;
        ch2 ch2Var = this.y;
        if (ch2Var != null) {
            ch2Var.c(this.h0.E, false);
        }
        hl.e3(new pj6(this, b), ak6.A0);
    }

    @Override // xqa
    public final void k(Bundle bundle) {
        String string = bundle.getString("phoneview_code");
        if (string != null) {
            this.a.setText(string);
        }
        String string2 = bundle.getString("phoneview_phone");
        if (string2 != null) {
            this.b.setText(string2);
        }
    }

    @Override // xqa
    public final void l(Bundle bundle) {
        String obj = this.a.getText().toString();
        if (obj.length() != 0) {
            bundle.putString("phoneview_code", obj);
        }
        String obj2 = this.b.getText().toString();
        if (obj2.length() != 0) {
            bundle.putString("phoneview_phone", obj2);
        }
    }

    public final boolean o() {
        ak6 ak6Var = this.h0;
        Activity parentActivity = ak6Var.getParentActivity();
        return (this.a0 || this.N || ak6Var.a != 0 || parentActivity == null || parentActivity.isFinishing()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.K) {
            this.K = false;
            return;
        }
        this.L = true;
        this.a.setText(((ry2) this.H.get(i)).c);
        this.L = false;
    }

    public final void p() {
        boolean z;
        ry2 ry2Var;
        if (this.U || this.h0.G != 0) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            if (hl.M1()) {
                boolean z2 = this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                int i = Build.VERSION.SDK_INT;
                boolean z3 = i < 26 || this.h0.getParentActivity().checkSelfPermission("android.permission.READ_PHONE_NUMBERS") == 0;
                ak6 ak6Var = this.h0;
                if (ak6Var.x && (!z2 || !z3)) {
                    ak6Var.s.clear();
                    if (!z2) {
                        this.h0.s.add("android.permission.READ_PHONE_STATE");
                    }
                    if (!z3 && i >= 26) {
                        this.h0.s.add("android.permission.READ_PHONE_NUMBERS");
                    }
                    if (this.h0.s.isEmpty()) {
                        return;
                    }
                    new f66(this, new ArrayList(this.h0.s), (byte) 24).run();
                    return;
                }
                this.U = true;
                if (!ak6Var.y && z2 && z3) {
                    this.a.setAlpha(0.0f);
                    this.b.setAlpha(0.0f);
                    String h = ka8.h(telephonyManager.getLine1Number(), false);
                    if (!TextUtils.isEmpty(h)) {
                        int i2 = 4;
                        String str = null;
                        if (h.length() > 4) {
                            while (true) {
                                if (i2 < 1) {
                                    z = false;
                                    break;
                                }
                                String substring = h.substring(0, i2);
                                List list = (List) this.I.get(substring);
                                if (list == null) {
                                    ry2Var = null;
                                } else if (list.size() > 1) {
                                    String string = ef7.e1().getString("phone_code_last_matched_" + substring, null);
                                    ry2Var = (ry2) list.get(list.size() - 1);
                                    if (string != null) {
                                        ArrayList arrayList = this.H;
                                        int size = arrayList.size();
                                        int i3 = 0;
                                        while (true) {
                                            if (i3 >= size) {
                                                break;
                                            }
                                            Object obj = arrayList.get(i3);
                                            i3++;
                                            ry2 ry2Var2 = (ry2) obj;
                                            if (Objects.equals(ry2Var2.d, string)) {
                                                ry2Var = ry2Var2;
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    ry2Var = (ry2) list.get(0);
                                }
                                if (ry2Var != null) {
                                    str = h.substring(i2);
                                    this.a.setText(substring);
                                    z = true;
                                    break;
                                }
                                i2--;
                            }
                            if (!z) {
                                str = h.substring(1);
                                this.a.setText(h.substring(0, 1));
                            }
                        }
                        if (str != null) {
                            this.b.requestFocus();
                            this.b.setText(str);
                            wj6 wj6Var = this.b;
                            wj6Var.setSelection(wj6Var.length());
                        }
                    }
                    if (this.b.length() <= 0) {
                        this.a.setAlpha(1.0f);
                        this.b.setAlpha(1.0f);
                        return;
                    }
                    AnimatorSet duration = new AnimatorSet().setDuration(300L);
                    wj6 wj6Var2 = this.a;
                    Property property = View.ALPHA;
                    duration.playTogether(ObjectAnimator.ofFloat(wj6Var2, (Property<wj6, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.b, (Property<wj6, Float>) property, 1.0f));
                    duration.start();
                    this.O = true;
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void q() {
        int i;
        String str = this.S;
        wj6 wj6Var = this.b;
        String replace = wj6Var.getText() != null ? wj6Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.J;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.T != -1) {
                int selectionStart = wj6Var.getSelectionStart();
                int selectionEnd = wj6Var.getSelectionEnd();
                wj6Var.setHintText((String) null);
                wj6Var.setSelection(selectionStart, selectionEnd);
                this.T = -1;
                return;
            }
            return;
        }
        List list = (List) hashMap.get(str);
        if (!replace.isEmpty()) {
            i = 0;
            while (i < list.size()) {
                if (replace.startsWith(((String) list.get(i)).replace(" ", "").replace("X", "").replace("0", ""))) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = -1;
        if (i == -1) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                String str2 = (String) list.get(i2);
                if (str2.startsWith("X") || str2.startsWith("0")) {
                    i = i2;
                    break;
                }
            }
            if (i == -1) {
                i = 0;
            }
        }
        if (this.T != i) {
            String str3 = (String) ((List) hashMap.get(str)).get(i);
            int selectionStart2 = wj6Var.getSelectionStart();
            int selectionEnd2 = wj6Var.getSelectionEnd();
            wj6Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            wj6Var.setSelection(Math.max(0, Math.min(wj6Var.length(), selectionStart2)), Math.max(0, Math.min(wj6Var.length(), selectionEnd2)));
            this.T = i;
        }
    }

    public final void r() {
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        tL_help_getCountriesList.lang_code = xd6.D0().B != null ? xd6.D0().B.c() : Locale.getDefault().getCountry();
        this.h0.getConnectionsManager().sendRequest(tL_help_getCountriesList, new tj6(this, (byte) 0), 10);
    }

    public final void s() {
        int i;
        int i2;
        int i3;
        ak6 ak6Var = this.h0;
        if (ak6Var.G != 0 || this.V || this.a0) {
            return;
        }
        i = ((e) ak6Var).currentAccount;
        ef7 s1 = ef7.s1(i);
        if (!s1.D3) {
            if (this.W) {
                return;
            }
            this.W = true;
            i2 = ((e) ak6Var).currentAccount;
            lq7.f(i2).a(this, lq7.I2);
            i3 = ((e) ak6Var).currentAccount;
            ConnectionsManager.getInstance(i3).updateDcSettings();
            return;
        }
        this.V = true;
        boolean z = g11.j;
        byte b = 0;
        if (!z || !s1.E3) {
            t(false);
            return;
        }
        lk3 lk3Var = new lk3(this, (byte) 25);
        if (!z) {
            lk3Var.a(Collections.EMPTY_LIST);
            return;
        }
        ck4 ck4Var = gk4.a;
        if (ck4Var == null) {
            Object b2 = mj4.c().b(ck4.class);
            b2.getClass();
            ck4Var = (ck4) b2;
            gk4.a = ck4Var;
        }
        n9d.b.a("Getting Verification Support Info for all SIM slots", new Object[0]);
        u9d u9dVar = new u9d(dm2.b(0, 1));
        i8d i8dVar = ((n9d) ck4Var).a;
        mh0 mh0Var = i8d.l;
        Log.i(mh0Var.b, mh0Var.b("Requesting verification support info.", new Object[0]));
        tnb b3 = unb.b();
        b3.c = new l94[]{cnd.a};
        b3.a = new dxb(u9dVar, (byte) 28);
        b3.d = (char) 37303;
        Task e = i8dVar.e(0, b3.a());
        e.getClass();
        Task continueWithTask = e.continueWithTask(new p4d());
        continueWithTask.getClass();
        continueWithTask.addOnSuccessListener(new ic(b), new dk4(lk3Var)).addOnFailureListener(new ic(b), new dk4(lk3Var));
    }

    public final void t(final boolean z) {
        boolean z2;
        final int i;
        ga7 ga7Var;
        ak6 ak6Var = this.h0;
        if (ak6Var.G != 0 || Build.VERSION.SDK_INT < 28 || !(z2 = g11.i) || this.f0) {
            return;
        }
        if (z || !this.e0) {
            this.f0 = true;
            this.e0 = true;
            final Context context = getContext();
            i = ((e) ak6Var).currentAccount;
            byte b = 0;
            final sj6 sj6Var = new sj6(this, b);
            if (z2) {
                context.getClass();
                final vj0 vj0Var = new vj0(context, (byte) 1);
                final boolean[] zArr = new boolean[1];
                final Runnable[] runnableArr = new Runnable[1];
                TL_account.initPasskeyLogin initpasskeylogin = new TL_account.initPasskeyLogin();
                initpasskeylogin.api_id = g11.d;
                initpasskeylogin.api_hash = g11.e;
                runnableArr[0] = new jt2(i, ConnectionsManager.getInstance(i).sendRequestTyped(initpasskeylogin, new ic(b), new ggc() { // from class: r28
                    @Override // ggc
                    public final void a(Object obj, Object obj2) {
                        v28.b(zArr, sj6Var, z, vj0Var, context, i, runnableArr, (TL_account.passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
                    }
                }, 8), (byte) 6);
                ga7Var = new ga7(zArr, runnableArr, (byte) 2);
            } else {
                ga7Var = null;
            }
            this.g0 = ga7Var;
        }
    }

    public final void u(String str, ry2 ry2Var) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = xd6.E0(ry2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0).append((CharSequence) " ");
            spannableStringBuilder.setSpan(new qy2((byte) 4), E0.length(), E0.length() + 1, 0);
        }
        spannableStringBuilder.append((CharSequence) ry2Var.a);
        setCountryButtonText(bw3.m(spannableStringBuilder, this.d.getCurrentView().getPaint().getFontMetricsInt(), false, null, 0));
        this.S = str;
        this.T = -1;
        q();
    }

    @Override // xqa, qrb
    public final void updateColors() {
        this.c.setTextColor(xrb.w0(null, xrb.G6, false));
        int w0 = xrb.w0(null, xrb.D6, false);
        v86 v86Var = this.n;
        v86Var.setTextColor(w0);
        v86Var.setLinkTextColor(xrb.w0(null, xrb.Xc, false));
        int i = 0;
        while (true) {
            uqb uqbVar = this.d;
            if (i >= uqbVar.getChildCount()) {
                break;
            }
            TextView textView = (TextView) uqbVar.getChildAt(i);
            textView.setTextColor(xrb.w0(null, xrb.G6, false));
            textView.setHintTextColor(xrb.w0(null, xrb.H6, false));
            i++;
        }
        int i2 = xrb.H6;
        int w02 = xrb.w0(null, i2, false);
        int i3 = this.w;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        ImageView imageView = this.s;
        ak6.l1(imageView, w02, i3, mode);
        this.w = w02;
        int themedColor = this.h0.getThemedColor(xrb.i6);
        ak6.m1(imageView, themedColor, this.x);
        this.x = themedColor;
        int i4 = xrb.G6;
        this.h.setTextColor(xrb.w0(null, i4, false));
        int w03 = xrb.w0(null, i4, false);
        wj6 wj6Var = this.a;
        wj6Var.setTextColor(w03);
        int i5 = xrb.l6;
        wj6Var.setCursorColor(xrb.w0(null, i5, false));
        this.r.setBackgroundColor(xrb.w0(null, xrb.k6, false));
        int w04 = xrb.w0(null, i4, false);
        wj6 wj6Var2 = this.b;
        wj6Var2.setTextColor(w04);
        wj6Var2.setHintTextColor(xrb.w0(null, i2, false));
        wj6Var2.setCursorColor(xrb.w0(null, i5, false));
        ch2 ch2Var = this.y;
        if (ch2Var != null) {
            int i6 = xrb.Y6;
            int i7 = xrb.W6;
            int i8 = xrb.X6;
            CheckBoxSquare checkBoxSquare = ch2Var.n;
            if (checkBoxSquare != null) {
                checkBoxSquare.s = i6;
                checkBoxSquare.w = i7;
                checkBoxSquare.x = i8;
                checkBoxSquare.invalidate();
            }
            ch2Var.g();
        }
        ch2 ch2Var2 = this.E;
        if (ch2Var2 != null) {
            int i9 = xrb.Y6;
            int i10 = xrb.W6;
            int i11 = xrb.X6;
            CheckBoxSquare checkBoxSquare2 = ch2Var2.n;
            if (checkBoxSquare2 != null) {
                checkBoxSquare2.s = i9;
                checkBoxSquare2.w = i10;
                checkBoxSquare2.x = i11;
                checkBoxSquare2.invalidate();
            }
            ch2Var2.g();
        }
        this.f.f();
        this.e.f();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
