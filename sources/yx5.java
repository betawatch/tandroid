// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yx5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yx5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.c;
        privacySettingsActivity.getClass();
        alertDialog$Builder.a.M0.run();
        Integer num = (Integer) view.getTag();
        byte b = 1;
        int i = num.intValue() == 0 ? 30 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? lq7.L2 : num.intValue() == 3 ? 365 : num.intValue() == 4 ? 548 : num.intValue() == 5 ? 730 : 0;
        id idVar = new id(3, null, privacySettingsActivity.getParentActivity());
        idVar.j0 = false;
        idVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new yq8(privacySettingsActivity, idVar, setaccountttl, b));
    }

    private final void b(View view) {
        nr8 nr8Var = (nr8) this.b;
        p59 p59Var = (p59) this.c;
        boolean z = nr8Var.w;
        nr8Var.w = !z;
        if (z) {
            p59Var.H(69);
            p59Var.K(99);
        } else {
            p59Var.H(36);
            p59Var.K(69);
        }
        p59Var.start();
    }

    private final void c(View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
        RectF rectF = ProfileActivity.Z6;
        w21.e();
        n01.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
    }

    private final void d(View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.c;
        RectF rectF = ProfileActivity.Z6;
        long j = profileActivity.e1;
        long j2 = profileActivity.E1;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
        TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
        zd2 zd2Var = new zd2(j, j2, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
        zd2Var.Y0 = new ut8(profileActivity, chat, zd2Var);
        profileActivity.presentFragment(zd2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10, types: [int] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v17, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r7v14, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r7v63, types: [java.util.ArrayList] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        char c;
        char c2;
        String a0;
        int i;
        int i2;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i3;
        int i4;
        Integer num;
        p98 p98Var;
        int i5;
        byte b = 14;
        byte b2 = 29;
        byte b3 = 6;
        byte b4 = 2;
        boolean z = false;
        int i6 = 1;
        switch (this.a) {
            case 0:
                fy5 fy5Var = (fy5) this.b;
                dy5 dy5Var = (dy5) this.c;
                TLRPC.InputPeer j1 = ef7.s1(fy5Var.a).j1(a77.B1(fy5Var.w1));
                if (fy5Var.v1 != 2) {
                    fy5Var.y1 = j1;
                } else if (fy5Var.w1 != fy5Var.x1) {
                    dy5Var.a(j1, fy5Var.s1.size() > 1, false, false);
                }
                fy5Var.dismiss();
                break;
            case 1:
                sz5 sz5Var = (sz5) this.b;
                e eVar = (e) this.c;
                sz5Var.R.dismiss();
                if (sz5Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i7 = sz5Var.d0;
                    if (i7 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i7 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    gk3 gk3Var = new gk3(bundle);
                    gk3Var.E2 = new g44(sz5Var, gk3Var, (byte) 9);
                    eVar.presentFragment(gk3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, sz5Var.d0);
                    e61 e61Var = new e61(bundle2);
                    e61Var.d = sz5Var.g0;
                    e61Var.Y();
                    eVar.presentFragment(e61Var);
                    break;
                }
            case 2:
                ud6[] ud6VarArr = (ud6[]) this.b;
                h16[] h16VarArr = (h16[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ud6VarArr[0] = ((h16) view).getCurrentLocale();
                int i8 = 0;
                while (i8 < 2) {
                    h16VarArr[i8].a.a(i8 == num2.intValue(), true);
                    i8++;
                }
                break;
            case 3:
                s66 s66Var = (s66) this.b;
                Context context = (Context) this.c;
                e eVar2 = s66Var.F2;
                int i9 = s66Var.c2;
                if (i9 != 11 && i9 != 34) {
                    byte b5 = 20;
                    byte b6 = 24;
                    if (i9 != 19 && i9 != 32 && !s66Var.k1()) {
                        if (i9 != 18 && i9 != 20 && i9 != 24 && i9 != 25 && i9 != 26 && i9 != 29 && i9 != 22 && i9 != 23 && i9 != 21 && i9 != 27 && i9 != 28 && i9 != 30 && i9 != 35) {
                            if (!wec.h(s66Var.a).p() && !ef7.s1(s66Var.a).M3() && !s66Var.I2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, s66.m1(i9)));
                                    s66Var.dismiss();
                                    break;
                                }
                            } else {
                                s66Var.dismiss();
                                break;
                            }
                        } else {
                            hl.g(s66Var.c1());
                            s66Var.dismiss();
                            break;
                        }
                    } else {
                        yg1 yg1Var = s66Var.X1;
                        if (yg1Var.b) {
                            if (!wec.h(s66Var.a).p() || !on0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, s66Var.J0, context);
                                alertDialog$Builder.a.S = xd6.M0(2131746753, null);
                                alertDialog$Builder.a.U = hl.T2(xd6.M0(s66Var.j1() ? 2131746751 : 2131746752, null));
                                alertDialog$Builder.j(xd6.M0(2131752109, null), new c66(s66Var, (byte) 0));
                                alertDialog$Builder.g(xd6.M0(2131752562, null), new d85(b5));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                ym0.i(s66Var.V1, s66Var);
                                break;
                            }
                        } else if (yg1Var.a) {
                            if (yg1Var.c == 0) {
                                if (!yg1Var.e || !on0.k()) {
                                    s66Var.a1();
                                    break;
                                } else {
                                    s66Var.a2 = true;
                                    s66Var.s2.e0 = false;
                                    e eVar3 = s66Var.r1;
                                    yg1 yg1Var2 = s66Var.X1;
                                    x89 x89Var = new x89(eVar3, yg1Var2.h, yg1Var2.k);
                                    x89Var.show();
                                    x89Var.I0 = new o1(s66Var, b6);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(s66Var.getContext());
                                de0 de0Var = new de0(s66Var.getContext());
                                de0Var.setRoundRadius(hl.M(30.0f));
                                frameLayout.addView(de0Var, rwe.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(xrb.w0(null, xrb.h5, false));
                                frameLayout.addView(new h66(s66Var.getContext(), paint, s66Var.getContext().getDrawable(R.drawable.filled_limit_boost)), rwe.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(s66Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                vsb.s(imageView, xrb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, rwe.e(24, 24, 17));
                                de0 de0Var2 = new de0(s66Var.getContext());
                                de0Var2.setRoundRadius(hl.M(30.0f));
                                frameLayout.addView(de0Var2, rwe.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(s66Var.getContext());
                                frameLayout2.addView(frameLayout, rwe.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                vsb.X(textView, xrb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, rwe.t(-1, -2, 0, 24, 80, 24, 0));
                                rb0 rb0Var = new rb0((trb) null);
                                TLRPC.Chat M0 = ef7.s1(s66Var.a).M0(Long.valueOf(-s66Var.X1.c));
                                rb0Var.p(M0);
                                de0Var.g(M0, rb0Var);
                                rb0 rb0Var2 = new rb0((trb) null);
                                TLRPC.Chat M02 = ef7.s1(s66Var.a).M0(Long.valueOf(-s66Var.V1));
                                rb0Var2.p(M02);
                                de0Var2.g(M02, rb0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                jl9.q("ReplaceBoostChannelDescription", null, 2131745989, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(xd6.M0(2131745991, null), new c66(s66Var, (byte) 1));
                                alertDialog$Builder2.g(xd6.M0(2131752562, null), new d85((byte) 21));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i10 = yg1Var.f;
                            if (i10 != 0) {
                                ym0.g(i10);
                                break;
                            }
                        }
                    }
                }
                break;
            case 4:
                jj.x((Context) this.c, xd6.M0(2131750834, null), xd6.M0(2131745230, null), -1L, new s76((c86) this.b, (byte) 0));
                break;
            case 5:
                c86 c86Var = (c86) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (c86Var.e == null) {
                    z76 z76Var = c86Var.f;
                    if (z76Var.e.h) {
                        int i11 = -c86Var.N;
                        c86Var.N = i11;
                        hl.B3(i11, z76Var, null);
                        break;
                    } else {
                        tob tobVar = (tob) view;
                        Switch r4 = tobVar.e;
                        tobVar.setChecked(!r4.h);
                        c86Var.r.setVisibility(r4.h ? (byte) 0 : (byte) 8);
                        hl.r(runnableArr[0]);
                        boolean z2 = r4.h;
                        z76 z76Var2 = c86Var.f;
                        if (z2) {
                            z76Var2.setChecked(false);
                            c86Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            c86Var.h.setText(xd6.M0(2131754186, null));
                            v76 v76Var = new v76(c86Var, (byte) 1);
                            runnableArr[0] = v76Var;
                            hl.e3(v76Var, 60L);
                            break;
                        } else {
                            z76Var2.setCheckBoxIcon(0);
                            c86Var.h.setText(xd6.M0(2131754187, null));
                            v76 v76Var2 = new v76(c86Var, b4);
                            runnableArr[0] = v76Var2;
                            hl.d3(v76Var2);
                            break;
                        }
                    }
                }
                break;
            case 6:
                df6 df6Var = (df6) this.b;
                df6Var.A0((ye6) this.c);
                xe6 xe6Var = df6Var.P0;
                if (xe6Var != null) {
                    xe6Var.dismiss();
                    break;
                }
                break;
            case 7:
                nh6 nh6Var = (nh6) this.b;
                Context context2 = (Context) this.c;
                String string = nh6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    pqb pqbVar = new pqb();
                    pqbVar.a |= 256;
                    pqbVar.b = indexOf;
                    int i12 = lastIndexOf + 1;
                    pqbVar.c = i12;
                    spannableStringBuilder.setSpan(new qqb(pqbVar, 0), indexOf, i12, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = xd6.M0(2131748474, null);
                SpannableStringBuilder T2 = hl.T2(xd6.M0(2131748478, null));
                int i13 = nh6Var.H;
                int i14 = i13 / 86400;
                int i15 = i13 % 86400;
                int i16 = i15 / 3600;
                int i17 = (i15 % 3600) / 60;
                if (i14 == 0 && i16 == 0) {
                    i17 = Math.max(1, i17);
                }
                if (i14 == 0 || i16 == 0) {
                    c = 0;
                    if (i16 == 0 || i17 == 0) {
                        c2 = 1;
                        a0 = i14 != 0 ? xd6.a0(null, null, 2131748480, xd6.G(i14, "Days", new Object[0])) : i16 != 0 ? xd6.a0(null, null, 2131748480, xd6.G(i14, "Hours", new Object[0])) : xd6.a0(null, null, 2131748480, xd6.G(i17, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        a0 = xd6.a0(null, null, 2131748481, xd6.G(i16, "Hours", new Object[0]), xd6.G(i17, "Minutes", new Object[0]));
                    }
                } else {
                    c = 0;
                    a0 = xd6.a0(null, null, 2131748481, xd6.G(i14, "Days", new Object[0]), xd6.G(i16, "Hours", new Object[0]));
                    c2 = 1;
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = hl.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(xd6.M0(2131748482, null), new n25((Object) nh6Var, (byte) 25));
                alertDialog$Builder3.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                break;
            case 8:
                vh6 vh6Var = (vh6) this.b;
                Context context3 = (Context) this.c;
                ak6 ak6Var = vh6Var.E;
                if (ak6Var.W.getTag() == null) {
                    if (vh6Var.n.has_recovery) {
                        ak6Var.A1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) ak6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new th6(vh6Var, (byte) 1), 10);
                        break;
                    } else {
                        hl.u1(vh6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = xd6.M0(2131745790, null);
                        alertDialog$Builder4.a.U = xd6.M0(2131745792, null);
                        alertDialog$Builder4.j(xd6.M0(2131751998, null), null);
                        alertDialog$Builder4.g(xd6.M0(2131745836, null), new n25((Object) vh6Var, (byte) 26));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 9:
                dj6 dj6Var = (dj6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = dj6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = dj6Var.s0) != null) {
                    dj6Var.v0.p1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!dj6Var.g0) {
                    bj6 bj6Var = dj6Var.w;
                    if ((bj6Var == null || bj6Var.getVisibility() == 8) && !dj6Var.l0) {
                        if (dj6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = dj6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = dj6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                                i2 = 1;
                            } catch (Exception e) {
                                i2 = 1;
                                ed4.g(e, true);
                            }
                            dj6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = xd6.M0(2131745790, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = dj6Var.b;
                            alertDialog$Builder5.a.U = hl.T2(xd6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(xd6.M0(2131751403, null), new g44(dj6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(xd6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(xd6.M0(2131751405, null), new si6(dj6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            break;
                        } else if (dj6Var.v0.W.getTag() == null) {
                            dj6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 10:
                zj6 zj6Var = (zj6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = zj6Var.R;
                if (toast != null) {
                    toast.cancel();
                    zj6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i18 = zj6Var.P;
                if (i18 <= 0 || currentTimeMillis - zj6Var.Q <= 1500) {
                    i3 = 0;
                    i4 = i18;
                } else {
                    i3 = 0;
                    zj6Var.P = 0;
                    i4 = 0;
                }
                int i19 = i4 + 1;
                zj6Var.P = i19;
                zj6Var.Q = currentTimeMillis;
                if (i19 >= 5) {
                    zj6Var.P = i3;
                    zj6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(zj6Var.getContext());
                    alertDialog$Builder6.a.S = xd6.M0(2131745206, null);
                    alertDialog$Builder6.e(new String[]{xd6.M0(g11.a ? 2131751596 : 2131751588, null), xd6.M0(2131751570, null)}, new r20(zj6Var, b4));
                    alertDialog$Builder6.o();
                    break;
                } else if (i19 > 1) {
                    Toast makeText = Toast.makeText(context5, xd6.G(5 - i19, "DebugMenuLoginToast", new Object[0]), 0);
                    zj6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 11:
                g97 g97Var = (g97) this.b;
                a77 a77Var = (a77) this.c;
                i97 i97Var = g97Var.d;
                if (!i97Var.c0(a77Var)) {
                    i97Var.getOrCreateStoryViewer().J(i97Var.getParentActivity(), a77Var.l, hab.a(i97Var.f));
                    break;
                }
                break;
            case 12:
                ep7 ep7Var = (ep7) this.b;
                oo7 oo7Var = (oo7) this.c;
                ep7Var.finishPreviewFragment();
                oo7Var.run();
                break;
            case 13:
                pv7 pv7Var = (pv7) this.b;
                jz0 jz0Var = (jz0) this.c;
                if (!pv7Var.g2) {
                    jz0Var.run();
                    break;
                }
                break;
            case 14:
                sw7 sw7Var = (sw7) this.b;
                ngc ngcVar = (ngc) this.c;
                d51 d51Var = sw7Var.q1;
                if (d51Var.e0 && !d51Var.R) {
                    hl.u1(sw7Var.n1);
                    ngcVar.a(Long.valueOf(sw7Var.s1));
                    break;
                }
                break;
            case 15:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? lq7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                vsb.s(passcodeActivity.s, atomicBoolean.get() ? xrb.l6 : xrb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 16:
                ((p) this.b).n0(view, (String) this.c);
                break;
            case 17:
                t98 t98Var = (t98) this.b;
                nx0 nx0Var = (nx0) this.c;
                ((agb) t98Var.G1).h(new io8(t98Var.z0.f, 14, false));
                nx0Var.dismiss();
                break;
            case 18:
                t98 t98Var2 = (t98) this.b;
                xab xabVar = (xab) this.c;
                jgb jgbVar = t98Var2.z0;
                if (xabVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = xabVar.b.longValue();
                    Long l = xabVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!xabVar.e || (num = xabVar.d) == null) {
                        jgbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        jgbVar.L(new cv1(bundle4));
                        break;
                    }
                } else {
                    w21 Q = new e31(t98Var2.S0, t98Var2.r0).Q(R.raw.error, 36, xd6.M0(2131744310, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 19:
                o98 o98Var = (o98) this.b;
                rbb rbbVar = (rbb) this.c;
                t98 t98Var3 = o98Var.x;
                xy3 alert = rbbVar.getAlert();
                if (alert != null && (p98Var = t98Var3.G1) != null) {
                    ((agb) p98Var).h(alert);
                    t98Var3.j1.a();
                    break;
                }
                break;
            case 20:
                wa8 wa8Var = (wa8) this.b;
                trb trbVar = (trb) this.c;
                ArrayList arrayList = wa8Var.F1;
                ArrayList arrayList2 = wa8Var.G1;
                e eVar4 = wa8Var.s1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = wa8Var.H1;
                if (wa8Var.D1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(wa8Var.getContext());
                    alertDialog$Builder7.a.S = xd6.M0(2131754437, null);
                    alertDialog$Builder7.g(xd6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{xd6.M0(2131751674, null), xd6.M0(2131754368, null)}, new sa8(wa8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", wv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            gl glVar = (gl) arrayList2.get(size);
                            boolean z3 = glVar.d;
                            int i20 = i6;
                            ?? r7 = glVar.a;
                            if (z3) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = glVar.c(z);
                                }
                                for (?? r14 = z; r14 < r7.size(); r14++) {
                                    sb.insert(lastIndexOf2, ((String) r7.get(r14)) + "\n");
                                }
                            }
                            size--;
                            i6 = i20;
                            z = false;
                        }
                        i5 = i6;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            gl glVar2 = (gl) arrayList.get(size2);
                            boolean z4 = glVar2.d;
                            ArrayList arrayList3 = glVar2.a;
                            if (z4) {
                                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3 += -1) {
                                    sb.insert(lastIndexOf2, ((String) arrayList3.get(size3)) + "\n");
                                }
                            }
                        }
                        tL_userContact_old2.restriction_reason.clear();
                        TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                        restrictionReason.text = sb.toString();
                        restrictionReason.reason = "";
                        restrictionReason.platform = "";
                        tL_userContact_old2.restriction_reason.add(restrictionReason);
                    } else {
                        i5 = 1;
                    }
                    boolean z5 = eVar4 instanceof cv1;
                    if (z5) {
                        cv1 cv1Var = (cv1) eVar4;
                        if (cv1Var.V7()) {
                            jj.J(wa8Var.getContext(), cv1Var.a(), new ma8(wa8Var), trbVar);
                            break;
                        }
                    }
                    jj.X(wa8Var.a, z5 ? ((cv1) eVar4).a() : 0L, i5, new uk7(wa8Var, b));
                    break;
                }
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                jw5 jw5Var = (jw5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    jw5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof cv1) {
                        ((cv1) eVar5).X9(photoViewer.S4, false, true);
                    }
                    n01.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, ef7.s1(photoViewer.U).l4.J2.f, false, false);
                    break;
                }
                break;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i21 = photoViewer2.O4;
                    if (i21 >= 0 && i21 < photoViewer2.g7.size()) {
                        Object obj = photoViewer2.g7.get(photoViewer2.O4);
                        if (obj instanceof uq6) {
                            uq6 uq6Var = (uq6) obj;
                            if (!uq6Var.b || uq6Var.d()) {
                                uq6Var.z = Boolean.valueOf(!uq6Var.c());
                                photoViewer2.k1.setPhotoState(uq6Var.c());
                                boolean c3 = uq6Var.c();
                                ni5 ni5Var = photoViewer2.l1;
                                if (ni5Var != null) {
                                    ni5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new ni5(photoViewer2.F, 3);
                                    SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) xd6.M0(c3 ? 2131746980 : 2131746979, null));
                                    append.setSpan(new gn2(c3 ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    ni5 ni5Var2 = photoViewer2.l1;
                                    ni5Var2.r0 = new ug(ni5Var2, b3);
                                    ni5Var2.d = 3500L;
                                    ni5Var2.w();
                                }
                                qia.d1 = uq6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", qia.d1).apply();
                                break;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            i1c i1cVar = photoViewer2.n1;
                            if (i1cVar == null) {
                                ig8 ig8Var = photoViewer2.f0;
                                i1cVar = new i1c(activity);
                                i1cVar.d = new qbb(i1cVar, b2);
                                i1cVar.setBackgroundDrawable(xrb.b0(hl.M(3.0f), -871296751));
                                i1cVar.setTextColor(-1);
                                i1cVar.setTextSize(1, 14.0f);
                                i1cVar.setPadding(hl.M(8.0f), hl.M(7.0f), hl.M(8.0f), hl.M(7.0f));
                                i1cVar.setGravity(16);
                                ig8Var.addView(i1cVar, rwe.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                i1cVar.setVisibility(8);
                                photoViewer2.n1 = i1cVar;
                            }
                            i1cVar.setText(xd6.M0(2131743230, "VideoQualityIsTooLow"));
                            i1c i1cVar2 = photoViewer2.n1;
                            hic hicVar = photoViewer2.k1;
                            qbb qbbVar = i1cVar2.d;
                            if (hicVar != null) {
                                i1cVar2.a = hicVar;
                                i1cVar2.a();
                                i1cVar2.c = true;
                                hl.r(qbbVar);
                                hl.e3(qbbVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = i1cVar2.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    i1cVar2.b.cancel();
                                    i1cVar2.b = null;
                                }
                                if (i1cVar2.getVisibility() != 0) {
                                    i1cVar2.setAlpha(0.0f);
                                    i1cVar2.setVisibility(0);
                                    ViewPropertyAnimator listener = i1cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    i1cVar2.b = listener;
                                    listener.start();
                                    break;
                                }
                            }
                        }
                    } else {
                        photoViewer2.h2(true);
                        photoViewer2.x1(1);
                        break;
                    }
                }
                break;
            case 23:
                h72.g0((cv1) this.c, 41026, new uk7((ik8) this.b, (byte) 15), null);
                break;
            case 24:
                ((jw5) this.b).N((jw5) this.c);
                break;
            case 25:
                a(view);
                break;
            case 26:
                b(view);
                break;
            case 27:
                c(view);
                break;
            case 28:
                d(view);
                break;
            default:
                q09 q09Var = (q09) this.b;
                g44 g44Var = (g44) this.c;
                if (q09Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, q09Var.getValue());
                    df6 df6Var2 = (df6) g44Var.b;
                    TLRPC.User user = (TLRPC.User) g44Var.c;
                    if (df6Var2.getLocationController().h(df6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(df6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = xd6.M0(2131745173, null);
                        alertDialog$Builder8.a.U = xd6.M0(2131745174, null);
                        alertDialog$Builder8.j(xd6.M0(2131745175, null), new bf(df6Var2, user, max, r13));
                        alertDialog$Builder8.g(xd6.M0(2131752562, null), null);
                        df6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        df6Var2.O.M = true;
                        df6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                        df6Var2.q0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        df6Var2.getLocationController().o(max, df6Var2.m0, true);
                        z = true;
                    }
                    if (z) {
                        q09Var.a();
                        break;
                    }
                }
                break;
        }
    }
}
