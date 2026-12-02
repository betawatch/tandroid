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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wy5(Object obj, Object obj2, byte b) {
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
        int i = num.intValue() == 0 ? 30 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? or7.L2 : num.intValue() == 3 ? 365 : num.intValue() == 4 ? 548 : num.intValue() == 5 ? 730 : 0;
        hd hdVar = new hd(3, null, privacySettingsActivity.getParentActivity());
        hdVar.j0 = false;
        hdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new es8(privacySettingsActivity, hdVar, setaccountttl, b));
    }

    private final void b(View view) {
        ss8 ss8Var = (ss8) this.b;
        t69 t69Var = (t69) this.c;
        boolean z = ss8Var.w;
        ss8Var.w = !z;
        if (z) {
            t69Var.H(69);
            t69Var.K(99);
        } else {
            t69Var.H(36);
            t69Var.K(69);
        }
        t69Var.start();
    }

    private final void c(View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
        RectF rectF = ProfileActivity.Z6;
        h31.e();
        y01.u(profileActivity.getParentActivity(), tL_collectibleInfo.url);
    }

    private final void d(View view) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.c;
        RectF rectF = ProfileActivity.Z6;
        long j = profileActivity.e1;
        long j2 = profileActivity.E1;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = chat.default_banned_rights;
        TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
        te2 te2Var = new te2(j, j2, null, tL_chatBannedRights, channelParticipant != null ? channelParticipant.banned_rights : null, "", 1, true, false, null);
        te2Var.Y0 = new zu8(profileActivity, chat, te2Var);
        profileActivity.presentFragment(te2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [int] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r15v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v25, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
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
        ta8 ta8Var;
        int i5;
        byte b = 14;
        byte b2 = 6;
        byte b3 = 3;
        byte b4 = 2;
        boolean z = false;
        int i6 = 1;
        switch (this.a) {
            case 0:
                dz5 dz5Var = (dz5) this.b;
                bz5 bz5Var = (bz5) this.c;
                TLRPC.InputPeer j1 = fg7.s1(dz5Var.a).j1(z77.B1(dz5Var.s1));
                if (dz5Var.r1 != 2) {
                    dz5Var.u1 = j1;
                } else if (dz5Var.s1 != dz5Var.t1) {
                    bz5Var.a(j1, dz5Var.o1.size() > 1, false, false);
                }
                dz5Var.dismiss();
                break;
            case 1:
                p06 p06Var = (p06) this.b;
                e eVar = (e) this.c;
                p06Var.R.dismiss();
                if (p06Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i7 = p06Var.d0;
                    if (i7 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i7 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    yk3 yk3Var = new yk3(bundle);
                    yk3Var.E2 = new c54(p06Var, yk3Var, (byte) 9);
                    eVar.presentFragment(yk3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, p06Var.d0);
                    p61 p61Var = new p61(bundle2);
                    p61Var.d = p06Var.g0;
                    p61Var.Z();
                    eVar.presentFragment(p61Var);
                    break;
                }
            case 2:
                re6[] re6VarArr = (re6[]) this.b;
                e26[] e26VarArr = (e26[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                re6VarArr[0] = ((e26) view).getCurrentLocale();
                int i8 = 0;
                while (i8 < 2) {
                    e26VarArr[i8].a.a(i8 == num2.intValue(), true);
                    i8++;
                }
                break;
            case 3:
                o76 o76Var = (o76) this.b;
                Context context = (Context) this.c;
                e eVar2 = o76Var.B2;
                int i9 = o76Var.Y1;
                if (i9 != 11 && i9 != 34) {
                    byte b5 = 21;
                    byte b6 = 25;
                    byte b7 = 20;
                    if (i9 != 19 && i9 != 32 && !o76Var.e1()) {
                        if (i9 != 18 && i9 != 20 && i9 != 24 && i9 != 25 && i9 != 26 && i9 != 29 && i9 != 22 && i9 != 23 && i9 != 21 && i9 != 27 && i9 != 28 && i9 != 30 && i9 != 35) {
                            if (!dgc.h(o76Var.a).p() && !fg7.s1(o76Var.a).M3() && !o76Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, o76.g1(i9)));
                                    o76Var.dismiss();
                                    break;
                                }
                            } else {
                                o76Var.dismiss();
                                break;
                            }
                        } else {
                            gl.g(o76Var.W0());
                            o76Var.dismiss();
                            break;
                        }
                    } else {
                        kh1 kh1Var = o76Var.T1;
                        if (kh1Var.b) {
                            if (!dgc.h(o76Var.a).p() || !zn0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o76Var.H0, context);
                                alertDialog$Builder.a.S = ue6.M0(2131746748, null);
                                alertDialog$Builder.a.U = gl.T2(ue6.M0(o76Var.d1() ? 2131746746 : 2131746747, null));
                                alertDialog$Builder.j(ue6.M0(2131752109, null), new z66(o76Var, (byte) 0));
                                alertDialog$Builder.g(ue6.M0(2131752562, null), new a95(b7));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                jn0.i(o76Var.R1, o76Var);
                                break;
                            }
                        } else if (kh1Var.a) {
                            if (kh1Var.c == 0) {
                                if (!kh1Var.e || !zn0.k()) {
                                    o76Var.U0();
                                    break;
                                } else {
                                    o76Var.W1 = true;
                                    o76Var.o2.e0 = false;
                                    e eVar3 = o76Var.n1;
                                    kh1 kh1Var2 = o76Var.T1;
                                    ba9 ba9Var = new ba9(eVar3, kh1Var2.h, kh1Var2.k);
                                    ba9Var.show();
                                    ba9Var.G0 = new o1(o76Var, b6);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(o76Var.getContext());
                                ne0 ne0Var = new ne0(o76Var.getContext());
                                ne0Var.setRoundRadius(gl.M(30.0f));
                                frameLayout.addView(ne0Var, vxe.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(etb.w0(null, etb.h5, false));
                                frameLayout.addView(new d76(o76Var.getContext(), paint, o76Var.getContext().getDrawable(R.drawable.filled_limit_boost)), vxe.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(o76Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                cub.s(imageView, etb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, vxe.e(24, 24, 17));
                                ne0 ne0Var2 = new ne0(o76Var.getContext());
                                ne0Var2.setRoundRadius(gl.M(30.0f));
                                frameLayout.addView(ne0Var2, vxe.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(o76Var.getContext());
                                frameLayout2.addView(frameLayout, vxe.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                cub.X(textView, etb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, vxe.t(-1, -2, 0, 24, 80, 24, 0));
                                bc0 bc0Var = new bc0((atb) null);
                                TLRPC.Chat M0 = fg7.s1(o76Var.a).M0(Long.valueOf(-o76Var.T1.c));
                                bc0Var.p(M0);
                                ne0Var.g(M0, bc0Var);
                                bc0 bc0Var2 = new bc0((atb) null);
                                TLRPC.Chat M02 = fg7.s1(o76Var.a).M0(Long.valueOf(-o76Var.R1));
                                bc0Var2.p(M02);
                                ne0Var2.g(M02, bc0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                nm9.q("ReplaceBoostChannelDescription", null, 2131745984, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(ue6.M0(2131745986, null), new z66(o76Var, (byte) 1));
                                alertDialog$Builder2.g(ue6.M0(2131752562, null), new a95(b5));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i10 = kh1Var.f;
                            if (i10 != 0) {
                                jn0.g(i10);
                                break;
                            }
                        }
                    }
                }
                break;
            case 4:
                ij.x((Context) this.c, ue6.M0(2131750834, null), ue6.M0(2131745225, null), -1L, new o86((y86) this.b, (byte) 0));
                break;
            case 5:
                y86 y86Var = (y86) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (y86Var.e == null) {
                    v86 v86Var = y86Var.f;
                    if (v86Var.e.h) {
                        int i11 = -y86Var.N;
                        y86Var.N = i11;
                        gl.B3(i11, v86Var, null);
                        break;
                    } else {
                        bqb bqbVar = (bqb) view;
                        Switch r3 = bqbVar.e;
                        bqbVar.setChecked(!r3.h);
                        y86Var.r.setVisibility(r3.h ? (byte) 0 : (byte) 8);
                        gl.r(runnableArr[0]);
                        boolean z2 = r3.h;
                        v86 v86Var2 = y86Var.f;
                        if (z2) {
                            v86Var2.setChecked(false);
                            y86Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            y86Var.h.setText(ue6.M0(2131754186, null));
                            r86 r86Var = new r86(y86Var, (byte) 1);
                            runnableArr[0] = r86Var;
                            gl.e3(r86Var, 60L);
                            break;
                        } else {
                            v86Var2.setCheckBoxIcon(0);
                            y86Var.h.setText(ue6.M0(2131754187, null));
                            r86 r86Var2 = new r86(y86Var, b4);
                            runnableArr[0] = r86Var2;
                            gl.d3(r86Var2);
                            break;
                        }
                    }
                }
                break;
            case 6:
                ag6 ag6Var = (ag6) this.b;
                ag6Var.B0((vf6) this.c);
                uf6 uf6Var = ag6Var.P0;
                if (uf6Var != null) {
                    uf6Var.dismiss();
                    break;
                }
                break;
            case 7:
                ki6 ki6Var = (ki6) this.b;
                Context context2 = (Context) this.c;
                String string = ki6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    wrb wrbVar = new wrb();
                    wrbVar.a |= 256;
                    wrbVar.b = indexOf;
                    int i12 = lastIndexOf + 1;
                    wrbVar.c = i12;
                    spannableStringBuilder.setSpan(new xrb(wrbVar, 0), indexOf, i12, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = ue6.M0(2131748471, null);
                SpannableStringBuilder T2 = gl.T2(ue6.M0(2131748475, null));
                int i13 = ki6Var.H;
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
                        a0 = i14 != 0 ? ue6.a0(null, null, 2131748477, ue6.G(i14, "Days", new Object[0])) : i16 != 0 ? ue6.a0(null, null, 2131748477, ue6.G(i14, "Hours", new Object[0])) : ue6.a0(null, null, 2131748477, ue6.G(i17, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        a0 = ue6.a0(null, null, 2131748478, ue6.G(i16, "Hours", new Object[0]), ue6.G(i17, "Minutes", new Object[0]));
                    }
                } else {
                    c = 0;
                    a0 = ue6.a0(null, null, 2131748478, ue6.G(i14, "Days", new Object[0]), ue6.G(i16, "Hours", new Object[0]));
                    c2 = 1;
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = gl.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(ue6.M0(2131748479, null), new t25((Object) ki6Var, (byte) 26));
                alertDialog$Builder3.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                break;
            case 8:
                si6 si6Var = (si6) this.b;
                Context context3 = (Context) this.c;
                xk6 xk6Var = si6Var.E;
                if (xk6Var.W.getTag() == null) {
                    if (si6Var.n.has_recovery) {
                        xk6Var.B1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) xk6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new qi6(si6Var, (byte) 1), 10);
                        break;
                    } else {
                        gl.u1(si6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = ue6.M0(2131745785, null);
                        alertDialog$Builder4.a.U = ue6.M0(2131745787, null);
                        alertDialog$Builder4.j(ue6.M0(2131751998, null), null);
                        alertDialog$Builder4.g(ue6.M0(2131745831, null), new t25((Object) si6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 9:
                ak6 ak6Var = (ak6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = ak6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = ak6Var.s0) != null) {
                    ak6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!ak6Var.g0) {
                    yj6 yj6Var = ak6Var.w;
                    if ((yj6Var == null || yj6Var.getVisibility() == 8) && !ak6Var.l0) {
                        if (ak6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = ak6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = ak6Var.c;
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
                                zd4.g(e, true);
                            }
                            ak6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = ue6.M0(2131745785, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = ak6Var.b;
                            alertDialog$Builder5.a.U = gl.T2(ue6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(ue6.M0(2131751403, null), new c54(ak6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(ue6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(ue6.M0(2131751405, null), new pj6(ak6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            break;
                        } else if (ak6Var.v0.W.getTag() == null) {
                            ak6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 10:
                wk6 wk6Var = (wk6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = wk6Var.R;
                if (toast != null) {
                    toast.cancel();
                    wk6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i18 = wk6Var.P;
                if (i18 <= 0 || currentTimeMillis - wk6Var.Q <= 1500) {
                    i3 = 0;
                    i4 = i18;
                } else {
                    i3 = 0;
                    wk6Var.P = 0;
                    i4 = 0;
                }
                int i19 = i4 + 1;
                wk6Var.P = i19;
                wk6Var.Q = currentTimeMillis;
                if (i19 >= 5) {
                    wk6Var.P = i3;
                    wk6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(wk6Var.getContext());
                    alertDialog$Builder6.a.S = ue6.M0(2131745201, null);
                    alertDialog$Builder6.e(new String[]{ue6.M0(r11.a ? 2131751596 : 2131751588, null), ue6.M0(2131751570, null)}, new b30(wk6Var, b4));
                    alertDialog$Builder6.o();
                    break;
                } else if (i19 > 1) {
                    Toast makeText = Toast.makeText(context5, ue6.G(5 - i19, "DebugMenuLoginToast", new Object[0]), 0);
                    wk6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 11:
                ga7 ga7Var = (ga7) this.b;
                z77 z77Var = (z77) this.c;
                ia7 ia7Var = ga7Var.d;
                if (!ia7Var.d0(z77Var)) {
                    ia7Var.getOrCreateStoryViewer().J(ia7Var.getParentActivity(), z77Var.l, mbb.a(ia7Var.f));
                    break;
                }
                break;
            case 12:
                hq7 hq7Var = (hq7) this.b;
                qp7 qp7Var = (qp7) this.c;
                hq7Var.finishPreviewFragment();
                qp7Var.run();
                break;
            case 13:
                uw7 uw7Var = (uw7) this.b;
                uz0 uz0Var = (uz0) this.c;
                if (!uw7Var.c2) {
                    uz0Var.run();
                    break;
                }
                break;
            case 14:
                xx7 xx7Var = (xx7) this.b;
                vhc vhcVar = (vhc) this.c;
                o51 o51Var = xx7Var.m1;
                if (o51Var.e0 && !o51Var.R) {
                    gl.u1(xx7Var.j1);
                    vhcVar.a(Long.valueOf(xx7Var.o1));
                    break;
                }
                break;
            case 15:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? or7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                cub.s(passcodeActivity.s, atomicBoolean.get() ? etb.l6 : etb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 16:
                ((p) this.b).o0(view, (String) this.c);
                break;
            case 17:
                ya8 ya8Var = (ya8) this.b;
                yx0 yx0Var = (yx0) this.c;
                ((fhb) ya8Var.G1).h(new op8(ya8Var.z0.f, 14, false));
                yx0Var.dismiss();
                break;
            case 18:
                ya8 ya8Var2 = (ya8) this.b;
                dcb dcbVar = (dcb) this.c;
                ohb ohbVar = ya8Var2.z0;
                if (dcbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = dcbVar.b.longValue();
                    Long l = dcbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!dcbVar.e || (num = dcbVar.d) == null) {
                        ohbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        ohbVar.L(new ov1(bundle4));
                        break;
                    }
                } else {
                    h31 Q = new p31(ya8Var2.S0, ya8Var2.r0).Q(R.raw.error, 36, ue6.M0(2131744305, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 19:
                sa8 sa8Var = (sa8) this.b;
                vcb vcbVar = (vcb) this.c;
                ya8 ya8Var3 = sa8Var.x;
                tz3 alert = vcbVar.getAlert();
                if (alert != null && (ta8Var = ya8Var3.G1) != null) {
                    ((fhb) ta8Var).h(alert);
                    ya8Var3.j1.a();
                    break;
                }
                break;
            case 20:
                bc8 bc8Var = (bc8) this.b;
                atb atbVar = (atb) this.c;
                ArrayList arrayList = bc8Var.B1;
                ArrayList arrayList2 = bc8Var.C1;
                e eVar4 = bc8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = bc8Var.D1;
                if (bc8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(bc8Var.getContext());
                    alertDialog$Builder7.a.S = ue6.M0(2131754437, null);
                    alertDialog$Builder7.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ue6.M0(2131751674, null), ue6.M0(2131754368, null)}, new xb8(bc8Var));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", pw2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            fl flVar = (fl) arrayList2.get(size);
                            boolean z3 = flVar.d;
                            int i20 = i6;
                            ?? r15 = flVar.a;
                            if (z3) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = flVar.c(z);
                                }
                                for (?? r12 = z; r12 < r15.size(); r12++) {
                                    sb.insert(lastIndexOf2, ((String) r15.get(r12)) + "\n");
                                }
                            }
                            size--;
                            i6 = i20;
                            z = false;
                        }
                        i5 = i6;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            fl flVar2 = (fl) arrayList.get(size2);
                            boolean z4 = flVar2.d;
                            ArrayList arrayList3 = flVar2.a;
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
                    boolean z5 = eVar4 instanceof ov1;
                    if (z5) {
                        ov1 ov1Var = (ov1) eVar4;
                        if (ov1Var.W7()) {
                            ij.I(bc8Var.getContext(), ov1Var.a(), new rb8(bc8Var), atbVar);
                            break;
                        }
                    }
                    ij.X(bc8Var.a, z5 ? ((ov1) eVar4).a() : 0L, i5, new vl7(bc8Var, b));
                    break;
                }
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                hx5 hx5Var = (hx5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    hx5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof ov1) {
                        ((ov1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    y01.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, fg7.s1(photoViewer.U).l4.J2.f, false, false);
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
                        if (obj instanceof rr6) {
                            rr6 rr6Var = (rr6) obj;
                            if (!rr6Var.b || rr6Var.d()) {
                                rr6Var.z = Boolean.valueOf(!rr6Var.c());
                                photoViewer2.k1.setPhotoState(rr6Var.c());
                                boolean c3 = rr6Var.c();
                                kj5 kj5Var = photoViewer2.l1;
                                if (kj5Var != null) {
                                    kj5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new kj5(photoViewer2.F, 3);
                                    SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) ue6.M0(c3 ? 2131746975 : 2131746974, null));
                                    append.setSpan(new zn2(c3 ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, vxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    kj5 kj5Var2 = photoViewer2.l1;
                                    kj5Var2.r0 = new tg(kj5Var2, b2);
                                    kj5Var2.d = 3500L;
                                    kj5Var2.w();
                                }
                                wja.d1 = rr6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", wja.d1).apply();
                                break;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            r2c r2cVar = photoViewer2.n1;
                            if (r2cVar == null) {
                                nh8 nh8Var = photoViewer2.f0;
                                r2cVar = new r2c(activity);
                                r2cVar.d = new hxb(r2cVar, b3);
                                r2cVar.setBackgroundDrawable(etb.b0(gl.M(3.0f), -871296751));
                                r2cVar.setTextColor(-1);
                                r2cVar.setTextSize(1, 14.0f);
                                r2cVar.setPadding(gl.M(8.0f), gl.M(7.0f), gl.M(8.0f), gl.M(7.0f));
                                r2cVar.setGravity(16);
                                nh8Var.addView(r2cVar, vxe.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                r2cVar.setVisibility(8);
                                photoViewer2.n1 = r2cVar;
                            }
                            r2cVar.setText(ue6.M0(2131743225, "VideoQualityIsTooLow"));
                            r2c r2cVar2 = photoViewer2.n1;
                            pjc pjcVar = photoViewer2.k1;
                            hxb hxbVar = r2cVar2.d;
                            if (pjcVar != null) {
                                r2cVar2.a = pjcVar;
                                r2cVar2.a();
                                r2cVar2.c = true;
                                gl.r(hxbVar);
                                gl.e3(hxbVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = r2cVar2.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    r2cVar2.b.cancel();
                                    r2cVar2.b = null;
                                }
                                if (r2cVar2.getVisibility() != 0) {
                                    r2cVar2.setAlpha(0.0f);
                                    r2cVar2.setVisibility(0);
                                    ViewPropertyAnimator listener = r2cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    r2cVar2.b = listener;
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
                b82.u0((ov1) this.c, 41026, new vl7((nl8) this.b, (byte) 15), null);
                break;
            case 24:
                ((hx5) this.b).N((hx5) this.c);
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
                u19 u19Var = (u19) this.b;
                c54 c54Var = (c54) this.c;
                if (u19Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, u19Var.getValue());
                    ag6 ag6Var2 = (ag6) c54Var.b;
                    TLRPC.User user = (TLRPC.User) c54Var.c;
                    if (ag6Var2.getLocationController().h(ag6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(ag6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = ue6.M0(2131745168, null);
                        alertDialog$Builder8.a.U = ue6.M0(2131745169, null);
                        alertDialog$Builder8.j(ue6.M0(2131745170, null), new af(ag6Var2, user, max, r5));
                        alertDialog$Builder8.g(ue6.M0(2131752562, null), null);
                        ag6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        ag6Var2.O.M = true;
                        ag6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                        ag6Var2.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        ag6Var2.getLocationController().o(max, ag6Var2.m0, true);
                        z = true;
                    }
                    if (z) {
                        u19Var.a();
                        break;
                    }
                }
                break;
        }
    }
}
