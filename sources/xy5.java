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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xy5(Object obj, Object obj2, byte b) {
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
        int i = num.intValue() == 0 ? 30 : num.intValue() == 1 ? 90 : num.intValue() == 2 ? nr7.L2 : num.intValue() == 3 ? 365 : num.intValue() == 4 ? 548 : num.intValue() == 5 ? 730 : 0;
        hd hdVar = new hd(3, null, privacySettingsActivity.getParentActivity());
        hdVar.j0 = false;
        hdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new cs8(privacySettingsActivity, hdVar, setaccountttl, b));
    }

    private final void b(View view) {
        rs8 rs8Var = (rs8) this.b;
        r69 r69Var = (r69) this.c;
        boolean z = rs8Var.w;
        rs8Var.w = !z;
        if (z) {
            r69Var.H(69);
            r69Var.K(99);
        } else {
            r69Var.H(36);
            r69Var.K(69);
        }
        r69Var.start();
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
        te2Var.Y0 = new yu8(profileActivity, chat, te2Var);
        profileActivity.presentFragment(te2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20, types: [int] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v26, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v21, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v88, types: [java.util.ArrayList] */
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
        sa8 sa8Var;
        byte b;
        byte b2 = 14;
        byte b3 = 6;
        byte b4 = 2;
        boolean z = false;
        byte b5 = 1;
        switch (this.a) {
            case 0:
                ez5 ez5Var = (ez5) this.b;
                cz5 cz5Var = (cz5) this.c;
                TLRPC.InputPeer j1 = fg7.s1(ez5Var.a).j1(a87.B1(ez5Var.s1));
                if (ez5Var.r1 != 2) {
                    ez5Var.u1 = j1;
                } else if (ez5Var.s1 != ez5Var.t1) {
                    cz5Var.a(j1, ez5Var.o1.size() > 1, false, false);
                }
                ez5Var.dismiss();
                break;
            case 1:
                q06 q06Var = (q06) this.b;
                e eVar = (e) this.c;
                q06Var.R.dismiss();
                if (q06Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i5 = q06Var.d0;
                    if (i5 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i5 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    yk3 yk3Var = new yk3(bundle);
                    yk3Var.E2 = new d54(q06Var, yk3Var, (byte) 9);
                    eVar.presentFragment(yk3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, q06Var.d0);
                    p61 p61Var = new p61(bundle2);
                    p61Var.d = q06Var.g0;
                    p61Var.Y();
                    eVar.presentFragment(p61Var);
                    break;
                }
            case 2:
                se6[] se6VarArr = (se6[]) this.b;
                f26[] f26VarArr = (f26[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                se6VarArr[0] = ((f26) view).getCurrentLocale();
                int i6 = 0;
                while (i6 < 2) {
                    f26VarArr[i6].a.a(i6 == num2.intValue(), true);
                    i6++;
                }
                break;
            case 3:
                p76 p76Var = (p76) this.b;
                Context context = (Context) this.c;
                e eVar2 = p76Var.B2;
                int i7 = p76Var.Y1;
                if (i7 != 11 && i7 != 34) {
                    byte b6 = 21;
                    byte b7 = 25;
                    byte b8 = 20;
                    if (i7 != 19 && i7 != 32 && !p76Var.e1()) {
                        if (i7 != 18 && i7 != 20 && i7 != 24 && i7 != 25 && i7 != 26 && i7 != 29 && i7 != 22 && i7 != 23 && i7 != 21 && i7 != 27 && i7 != 28 && i7 != 30 && i7 != 35) {
                            if (!bgc.h(p76Var.a).p() && !fg7.s1(p76Var.a).M3() && !p76Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, p76.g1(i7)));
                                    p76Var.dismiss();
                                    break;
                                }
                            } else {
                                p76Var.dismiss();
                                break;
                            }
                        } else {
                            gl.g(p76Var.W0());
                            p76Var.dismiss();
                            break;
                        }
                    } else {
                        kh1 kh1Var = p76Var.T1;
                        if (kh1Var.b) {
                            if (!bgc.h(p76Var.a).p() || !zn0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p76Var.H0, context);
                                alertDialog$Builder.a.S = ve6.M0(2131746753, null);
                                alertDialog$Builder.a.U = gl.T2(ve6.M0(p76Var.d1() ? 2131746751 : 2131746752, null));
                                alertDialog$Builder.j(ve6.M0(2131752109, null), new a76(p76Var, (byte) 0));
                                alertDialog$Builder.g(ve6.M0(2131752562, null), new b95(b8));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                jn0.i(p76Var.R1, p76Var);
                                break;
                            }
                        } else if (kh1Var.a) {
                            if (kh1Var.c == 0) {
                                if (!kh1Var.e || !zn0.k()) {
                                    p76Var.U0();
                                    break;
                                } else {
                                    p76Var.W1 = true;
                                    p76Var.o2.e0 = false;
                                    e eVar3 = p76Var.n1;
                                    kh1 kh1Var2 = p76Var.T1;
                                    z99 z99Var = new z99(eVar3, kh1Var2.h, kh1Var2.k);
                                    z99Var.show();
                                    z99Var.G0 = new o1(p76Var, b7);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(p76Var.getContext());
                                ne0 ne0Var = new ne0(p76Var.getContext());
                                ne0Var.setRoundRadius(gl.M(30.0f));
                                frameLayout.addView(ne0Var, uxe.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(ctb.w0(null, ctb.h5, false));
                                frameLayout.addView(new e76(p76Var.getContext(), paint, p76Var.getContext().getDrawable(R.drawable.filled_limit_boost)), uxe.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(p76Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                aub.s(imageView, ctb.m6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, uxe.e(24, 24, 17));
                                ne0 ne0Var2 = new ne0(p76Var.getContext());
                                ne0Var2.setRoundRadius(gl.M(30.0f));
                                frameLayout.addView(ne0Var2, uxe.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(p76Var.getContext());
                                frameLayout2.addView(frameLayout, uxe.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                aub.X(textView, ctb.j5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, uxe.t(-1, -2, 0, 24, 80, 24, 0));
                                bc0 bc0Var = new bc0((ysb) null);
                                TLRPC.Chat M0 = fg7.s1(p76Var.a).M0(Long.valueOf(-p76Var.T1.c));
                                bc0Var.p(M0);
                                ne0Var.g(M0, bc0Var);
                                bc0 bc0Var2 = new bc0((ysb) null);
                                TLRPC.Chat M02 = fg7.s1(p76Var.a).M0(Long.valueOf(-p76Var.R1));
                                bc0Var2.p(M02);
                                ne0Var2.g(M02, bc0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                mm9.q("ReplaceBoostChannelDescription", null, 2131745989, new Object[]{M0.title, M02.title}, textView);
                                alertDialog$Builder2.j(ve6.M0(2131745991, null), new a76(p76Var, (byte) 1));
                                alertDialog$Builder2.g(ve6.M0(2131752562, null), new b95(b6));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i8 = kh1Var.f;
                            if (i8 != 0) {
                                jn0.g(i8);
                                break;
                            }
                        }
                    }
                }
                break;
            case 4:
                ij.x((Context) this.c, ve6.M0(2131750834, null), ve6.M0(2131745230, null), -1L, new p86((z86) this.b, (byte) 0));
                break;
            case 5:
                z86 z86Var = (z86) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (z86Var.e == null) {
                    w86 w86Var = z86Var.f;
                    if (w86Var.e.h) {
                        int i9 = -z86Var.N;
                        z86Var.N = i9;
                        gl.B3(i9, w86Var, null);
                        break;
                    } else {
                        zpb zpbVar = (zpb) view;
                        Switch r3 = zpbVar.e;
                        zpbVar.setChecked(!r3.h);
                        z86Var.r.setVisibility(r3.h ? (byte) 0 : (byte) 8);
                        gl.r(runnableArr[0]);
                        boolean z2 = r3.h;
                        w86 w86Var2 = z86Var.f;
                        if (z2) {
                            w86Var2.setChecked(false);
                            z86Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            z86Var.h.setText(ve6.M0(2131754186, null));
                            s86 s86Var = new s86(z86Var, (byte) 1);
                            runnableArr[0] = s86Var;
                            gl.e3(s86Var, 60L);
                            break;
                        } else {
                            w86Var2.setCheckBoxIcon(0);
                            z86Var.h.setText(ve6.M0(2131754187, null));
                            s86 s86Var2 = new s86(z86Var, b4);
                            runnableArr[0] = s86Var2;
                            gl.d3(s86Var2);
                            break;
                        }
                    }
                }
                break;
            case 6:
                bg6 bg6Var = (bg6) this.b;
                bg6Var.A0((wf6) this.c);
                vf6 vf6Var = bg6Var.P0;
                if (vf6Var != null) {
                    vf6Var.dismiss();
                    break;
                }
                break;
            case 7:
                li6 li6Var = (li6) this.b;
                Context context2 = (Context) this.c;
                String string = li6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    urb urbVar = new urb();
                    urbVar.a |= 256;
                    urbVar.b = indexOf;
                    int i10 = lastIndexOf + 1;
                    urbVar.c = i10;
                    spannableStringBuilder.setSpan(new vrb(urbVar, 0), indexOf, i10, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = ve6.M0(2131748474, null);
                SpannableStringBuilder T2 = gl.T2(ve6.M0(2131748478, null));
                int i11 = li6Var.H;
                int i12 = i11 / 86400;
                int i13 = i11 % 86400;
                int i14 = i13 / 3600;
                int i15 = (i13 % 3600) / 60;
                if (i12 == 0 && i14 == 0) {
                    i15 = Math.max(1, i15);
                }
                if (i12 == 0 || i14 == 0) {
                    c = 0;
                    if (i14 == 0 || i15 == 0) {
                        c2 = 1;
                        a0 = i12 != 0 ? ve6.a0(null, null, 2131748480, ve6.G(i12, "Days", new Object[0])) : i14 != 0 ? ve6.a0(null, null, 2131748480, ve6.G(i12, "Hours", new Object[0])) : ve6.a0(null, null, 2131748480, ve6.G(i15, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        a0 = ve6.a0(null, null, 2131748481, ve6.G(i14, "Hours", new Object[0]), ve6.G(i15, "Minutes", new Object[0]));
                    }
                } else {
                    c = 0;
                    a0 = ve6.a0(null, null, 2131748481, ve6.G(i12, "Days", new Object[0]), ve6.G(i14, "Hours", new Object[0]));
                    c2 = 1;
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = gl.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(ve6.M0(2131748482, null), new u25((Object) li6Var, (byte) 26));
                alertDialog$Builder3.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                break;
            case 8:
                ti6 ti6Var = (ti6) this.b;
                Context context3 = (Context) this.c;
                yk6 yk6Var = ti6Var.E;
                if (yk6Var.W.getTag() == null) {
                    if (ti6Var.n.has_recovery) {
                        yk6Var.A1(0, true);
                        TLRPC.TL_auth_requestPasswordRecovery tL_auth_requestPasswordRecovery = new TLRPC.TL_auth_requestPasswordRecovery();
                        i = ((e) yk6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tL_auth_requestPasswordRecovery, new ri6(ti6Var, (byte) 1), 10);
                        break;
                    } else {
                        gl.u1(ti6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.S = ve6.M0(2131745790, null);
                        alertDialog$Builder4.a.U = ve6.M0(2131745792, null);
                        alertDialog$Builder4.j(ve6.M0(2131751998, null), null);
                        alertDialog$Builder4.g(ve6.M0(2131745836, null), new u25((Object) ti6Var, (byte) 27));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 9:
                bk6 bk6Var = (bk6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = bk6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = bk6Var.s0) != null) {
                    bk6Var.v0.p1(bundle3, tL_auth_sentCode, true);
                    break;
                } else if (!bk6Var.g0) {
                    zj6 zj6Var = bk6Var.w;
                    if ((zj6Var == null || zj6Var.getVisibility() == 8) && !bk6Var.l0) {
                        if (bk6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = bk6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = bk6Var.c;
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
                                ae4.g(e, true);
                            }
                            bk6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = ve6.M0(2131745790, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = bk6Var.b;
                            alertDialog$Builder5.a.U = gl.T2(ve6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(ve6.M0(2131751403, null), new d54(bk6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(ve6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(ve6.M0(2131751405, null), new qj6(bk6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            break;
                        } else if (bk6Var.v0.W.getTag() == null) {
                            bk6Var.v();
                            break;
                        }
                    }
                }
                break;
            case 10:
                xk6 xk6Var = (xk6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = xk6Var.R;
                if (toast != null) {
                    toast.cancel();
                    xk6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i16 = xk6Var.P;
                if (i16 <= 0 || currentTimeMillis - xk6Var.Q <= 1500) {
                    i3 = 0;
                    i4 = i16;
                } else {
                    i3 = 0;
                    xk6Var.P = 0;
                    i4 = 0;
                }
                int i17 = i4 + 1;
                xk6Var.P = i17;
                xk6Var.Q = currentTimeMillis;
                if (i17 >= 5) {
                    xk6Var.P = i3;
                    xk6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(xk6Var.getContext());
                    alertDialog$Builder6.a.S = ve6.M0(2131745206, null);
                    alertDialog$Builder6.e(new String[]{ve6.M0(r11.a ? 2131751596 : 2131751588, null), ve6.M0(2131751570, null)}, new b30(xk6Var, b4));
                    alertDialog$Builder6.o();
                    break;
                } else if (i17 > 1) {
                    Toast makeText = Toast.makeText(context5, ve6.G(5 - i17, "DebugMenuLoginToast", new Object[0]), 0);
                    xk6Var.R = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 11:
                ha7 ha7Var = (ha7) this.b;
                a87 a87Var = (a87) this.c;
                ja7 ja7Var = ha7Var.d;
                if (!ja7Var.c0(a87Var)) {
                    ja7Var.getOrCreateStoryViewer().J(ja7Var.getParentActivity(), a87Var.l, lbb.a(ja7Var.f));
                    break;
                }
                break;
            case 12:
                gq7 gq7Var = (gq7) this.b;
                op7 op7Var = (op7) this.c;
                gq7Var.finishPreviewFragment();
                op7Var.run();
                break;
            case 13:
                tw7 tw7Var = (tw7) this.b;
                uz0 uz0Var = (uz0) this.c;
                if (!tw7Var.c2) {
                    uz0Var.run();
                    break;
                }
                break;
            case 14:
                wx7 wx7Var = (wx7) this.b;
                shc shcVar = (shc) this.c;
                o51 o51Var = wx7Var.m1;
                if (o51Var.e0 && !o51Var.R) {
                    gl.u1(wx7Var.j1);
                    shcVar.a(Long.valueOf(wx7Var.o1));
                    break;
                }
                break;
            case 15:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? nr7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                aub.s(passcodeActivity.s, atomicBoolean.get() ? ctb.l6 : ctb.H6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 16:
                ((p) this.b).n0(view, (String) this.c);
                break;
            case 17:
                xa8 xa8Var = (xa8) this.b;
                yx0 yx0Var = (yx0) this.c;
                ((ehb) xa8Var.G1).h(new np8(xa8Var.z0.f, 14, false));
                yx0Var.dismiss();
                break;
            case 18:
                xa8 xa8Var2 = (xa8) this.b;
                ccb ccbVar = (ccb) this.c;
                nhb nhbVar = xa8Var2.z0;
                if (ccbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = ccbVar.b.longValue();
                    Long l = ccbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!ccbVar.e || (num = ccbVar.d) == null) {
                        nhbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        nhbVar.L(new ov1(bundle4));
                        break;
                    }
                } else {
                    h31 Q = new p31(xa8Var2.S0, xa8Var2.r0).Q(R.raw.error, 36, ve6.M0(2131744310, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 19:
                ra8 ra8Var = (ra8) this.b;
                ucb ucbVar = (ucb) this.c;
                xa8 xa8Var3 = ra8Var.x;
                uz3 alert = ucbVar.getAlert();
                if (alert != null && (sa8Var = xa8Var3.G1) != null) {
                    ((ehb) sa8Var).h(alert);
                    xa8Var3.j1.a();
                    break;
                }
                break;
            case 20:
                ac8 ac8Var = (ac8) this.b;
                ysb ysbVar = (ysb) this.c;
                ArrayList arrayList = ac8Var.B1;
                ArrayList arrayList2 = ac8Var.C1;
                e eVar4 = ac8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = ac8Var.D1;
                if (ac8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(ac8Var.getContext());
                    alertDialog$Builder7.a.S = ve6.M0(2131754437, null);
                    alertDialog$Builder7.g(ve6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ve6.M0(2131751674, null), ve6.M0(2131754368, null)}, new wb8(ac8Var));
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
                            byte b9 = b5;
                            ?? r4 = flVar.a;
                            if (z3) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = flVar.c(z);
                                }
                                for (?? r14 = z; r14 < r4.size(); r14++) {
                                    sb.insert(lastIndexOf2, ((String) r4.get(r14)) + "\n");
                                }
                            }
                            size--;
                            b5 = b9;
                            z = false;
                        }
                        b = b5;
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
                        b = 1;
                    }
                    boolean z5 = eVar4 instanceof ov1;
                    if (z5) {
                        ov1 ov1Var = (ov1) eVar4;
                        if (ov1Var.V7()) {
                            ij.I(ac8Var.getContext(), ov1Var.a(), new qb8(ac8Var), ysbVar);
                            break;
                        }
                    }
                    ij.X(ac8Var.a, z5 ? ((ov1) eVar4).a() : 0L, b, new vl7(ac8Var, b2));
                    break;
                }
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                ix5 ix5Var = (ix5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    ix5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof ov1) {
                        ((ov1) eVar5).X9(photoViewer.S4, false, true);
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
                    int i18 = photoViewer2.O4;
                    if (i18 >= 0 && i18 < photoViewer2.g7.size()) {
                        Object obj = photoViewer2.g7.get(photoViewer2.O4);
                        if (obj instanceof sr6) {
                            sr6 sr6Var = (sr6) obj;
                            if (!sr6Var.b || sr6Var.d()) {
                                sr6Var.z = Boolean.valueOf(!sr6Var.c());
                                photoViewer2.k1.setPhotoState(sr6Var.c());
                                boolean c3 = sr6Var.c();
                                lj5 lj5Var = photoViewer2.l1;
                                if (lj5Var != null) {
                                    lj5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new lj5(photoViewer2.F, 3);
                                    SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) ve6.M0(c3 ? 2131746980 : 2131746979, null));
                                    append.setSpan(new zn2(c3 ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    lj5 lj5Var2 = photoViewer2.l1;
                                    lj5Var2.r0 = new tg(lj5Var2, b3);
                                    lj5Var2.d = 3500L;
                                    lj5Var2.w();
                                }
                                vja.d1 = sr6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", vja.d1).apply();
                                break;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            p2c p2cVar = photoViewer2.n1;
                            if (p2cVar == null) {
                                mh8 mh8Var = photoViewer2.f0;
                                p2cVar = new p2c(activity);
                                p2cVar.d = new ixb(p2cVar, b5);
                                p2cVar.setBackgroundDrawable(ctb.b0(gl.M(3.0f), -871296751));
                                p2cVar.setTextColor(-1);
                                p2cVar.setTextSize(1, 14.0f);
                                p2cVar.setPadding(gl.M(8.0f), gl.M(7.0f), gl.M(8.0f), gl.M(7.0f));
                                p2cVar.setGravity(16);
                                mh8Var.addView(p2cVar, uxe.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                p2cVar.setVisibility(8);
                                photoViewer2.n1 = p2cVar;
                            }
                            p2cVar.setText(ve6.M0(2131743230, "VideoQualityIsTooLow"));
                            p2c p2cVar2 = photoViewer2.n1;
                            mjc mjcVar = photoViewer2.k1;
                            ixb ixbVar = p2cVar2.d;
                            if (mjcVar != null) {
                                p2cVar2.a = mjcVar;
                                p2cVar2.a();
                                p2cVar2.c = true;
                                gl.r(ixbVar);
                                gl.e3(ixbVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = p2cVar2.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    p2cVar2.b.cancel();
                                    p2cVar2.b = null;
                                }
                                if (p2cVar2.getVisibility() != 0) {
                                    p2cVar2.setAlpha(0.0f);
                                    p2cVar2.setVisibility(0);
                                    ViewPropertyAnimator listener = p2cVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    p2cVar2.b = listener;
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
                b82.u0((ov1) this.c, 41026, new vl7((ml8) this.b, (byte) 15), null);
                break;
            case 24:
                ((ix5) this.b).N((ix5) this.c);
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
                t19 t19Var = (t19) this.b;
                d54 d54Var = (d54) this.c;
                if (t19Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, t19Var.getValue());
                    bg6 bg6Var2 = (bg6) d54Var.b;
                    TLRPC.User user = (TLRPC.User) d54Var.c;
                    if (bg6Var2.getLocationController().h(bg6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(bg6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = ve6.M0(2131745173, null);
                        alertDialog$Builder8.a.U = ve6.M0(2131745174, null);
                        alertDialog$Builder8.j(ve6.M0(2131745175, null), new af(bg6Var2, user, max, r5));
                        alertDialog$Builder8.g(ve6.M0(2131752562, null), null);
                        bg6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        bg6Var2.O.M = true;
                        bg6Var2.c.setImageResource(R.drawable.msg_location_alert2);
                        bg6Var2.q0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        bg6Var2.getLocationController().o(max, bg6Var2.m0, true);
                        z = true;
                    }
                    if (z) {
                        t19Var.a();
                        break;
                    }
                }
                break;
        }
    }
}
