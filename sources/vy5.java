// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy5 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (photoViewer.L0() || photoViewer.r) {
            return;
        }
        int i = photoViewer.R4;
        if (i >= 0 && i < photoViewer.j7.size()) {
            Object obj = photoViewer.j7.get(photoViewer.R4);
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                if (!uu6Var.b || uu6Var.d()) {
                    uu6Var.z = Boolean.valueOf(!uu6Var.c());
                    photoViewer.n1.setPhotoState(uu6Var.c());
                    boolean c = uu6Var.c();
                    ym5 ym5Var = photoViewer.o1;
                    if (ym5Var != null) {
                        ym5Var.f(true);
                        photoViewer.o1 = null;
                    }
                    if (photoViewer.I != null) {
                        photoViewer.o1 = new ym5(photoViewer.I, 3);
                        SpannableStringBuilder append = new SpannableStringBuilder("x ").append((CharSequence) ki6.M0(c ? 2131746825 : 2131746824, null));
                        append.setSpan(new so2(c ? R.drawable.menu_quality_hd_filled : R.drawable.menu_quality_sd_filled, 0), 0, 1, 33);
                        photoViewer.o1.v(append);
                        photoViewer.i0.addView(photoViewer.o1, nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                        photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                        photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                        ym5 ym5Var2 = photoViewer.o1;
                        ym5Var2.u0 = new ni(ym5Var2, (byte) 6);
                        ym5Var2.d = 3500L;
                        ym5Var2.y();
                    }
                    fna.d1 = uu6Var.c();
                    a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", fna.d1).apply();
                    return;
                }
            }
        }
        if (photoViewer.n1.getTag() != null) {
            photoViewer.i2(true);
            photoViewer.y1(1);
            return;
        }
        if (photoViewer.u8) {
            nse nseVar = photoViewer.q1;
            if (nseVar == null) {
                jl8 jl8Var = photoViewer.i0;
                nseVar = new nse(activity);
                nseVar.d = new ghb(nseVar, (byte) 26);
                nseVar.setBackgroundDrawable(aje.Z(nm.M(3.0f), -871296751));
                nseVar.setTextColor(-1);
                nseVar.setTextSize(1, 14.0f);
                nseVar.setPadding(nm.M(8.0f), nm.M(7.0f), nm.M(8.0f), nm.M(7.0f));
                nseVar.setGravity(16);
                jl8Var.addView(nseVar, nqh.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                nseVar.setVisibility(8);
                photoViewer.q1 = nseVar;
            }
            nseVar.setText(ki6.M0(2131743032, "VideoQualityIsTooLow"));
            nse nseVar2 = photoViewer.q1;
            x9f x9fVar = photoViewer.n1;
            ghb ghbVar = nseVar2.d;
            if (x9fVar != null) {
                nseVar2.a = x9fVar;
                nseVar2.a();
                nseVar2.c = true;
                nm.r(ghbVar);
                nm.i3(ghbVar, 2000L);
                ViewPropertyAnimator viewPropertyAnimator = nseVar2.b;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener(null);
                    nseVar2.b.cancel();
                    nseVar2.b = null;
                }
                if (nseVar2.getVisibility() != 0) {
                    nseVar2.setAlpha(0.0f);
                    nseVar2.setVisibility(0);
                    ViewPropertyAnimator listener = nseVar2.animate().setDuration(300L).alpha(1.0f).setListener(null);
                    nseVar2.b = listener;
                    listener.start();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v19, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104, types: [int] */
    /* JADX WARN: Type inference failed for: r3v114 */
    /* JADX WARN: Type inference failed for: r3v26, types: [org.telegram.ui.ActionBar.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r4v21, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v72, types: [java.util.ArrayList] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b;
        String a0;
        int i;
        e6d e6dVar;
        int i2;
        int i3;
        Integer num;
        xe8 xe8Var;
        long j;
        byte b2 = 10;
        byte b3 = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                az5 az5Var = (az5) this.b;
                sa9 sa9Var = (sa9) this.c;
                if (!zm3.I4) {
                    zm3.I4 = true;
                    boolean o = aje.I.o();
                    boolean z2 = !o;
                    zie Q0 = !o ? aje.Q0("Night") : aje.Q0("Blue");
                    aje.o = 0;
                    aje.v1();
                    aje.x();
                    pa9 pa9Var = az5Var.w;
                    pa9Var.L(!o ? pa9Var.e[0] - 1 : 0);
                    sa9Var.d();
                    int[] iArr = {(sa9Var.getMeasuredWidth() / 2) + r7, (sa9Var.getMeasuredHeight() / 2) + r7};
                    sa9Var.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    yv7.e().k(yv7.C4, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z2), sa9Var);
                    sa9Var.setContentDescription(ki6.M0(!o ? 2131754746 : 2131754745, null));
                    break;
                }
                break;
            case 1:
                g16 g16Var = (g16) this.b;
                ((fk3) this.c).run();
                if (g16Var.Q) {
                    g16Var.v();
                    break;
                }
                break;
            case 2:
                g16 g16Var2 = (g16) this.b;
                ti6 ti6Var = (ti6) this.c;
                g16Var2.v();
                ti6Var.run();
                break;
            case 3:
                y26 y26Var = (y26) this.b;
                x26 x26Var = (x26) this.c;
                p5c n1 = gj7.w1(y26Var.a).n1(xa7.G1(y26Var.v1));
                if (y26Var.u1 != 2) {
                    y26Var.x1 = n1;
                } else if (y26Var.v1 != y26Var.w1) {
                    x26Var.a(n1, y26Var.r1.size() > 1, false, false);
                }
                y26Var.dismiss();
                break;
            case 4:
                k46 k46Var = (k46) this.b;
                e eVar = (e) this.c;
                k46Var.U.dismiss();
                if (k46Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i6 = k46Var.g0;
                    if (i6 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i6 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    zm3 zm3Var = new zm3(bundle);
                    zm3Var.H2 = new ix3(k46Var, zm3Var, (byte) 13);
                    eVar.presentFragment(zm3Var);
                    break;
                } else {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(TeXSymbolParser.TYPE_ATTR, k46Var.g0);
                    v71 v71Var = new v71(bundle2);
                    v71Var.d = k46Var.j0;
                    v71Var.h0();
                    eVar.presentFragment(v71Var);
                    break;
                }
            case 5:
                hi6[] hi6VarArr = (hi6[]) this.b;
                z56[] z56VarArr = (z56[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                hi6VarArr[0] = ((z56) view).getCurrentLocale();
                int i7 = 0;
                while (i7 < 2) {
                    z56VarArr[i7].a.a(i7 == num2.intValue(), true);
                    i7++;
                }
                break;
            case 6:
                gb6 gb6Var = (gb6) this.b;
                Context context = (Context) this.c;
                e eVar2 = gb6Var.E2;
                int i8 = gb6Var.b2;
                if (i8 != 11 && i8 != 34) {
                    byte b4 = 26;
                    byte b5 = 25;
                    if (i8 != 19 && i8 != 32 && !gb6Var.f1()) {
                        if (i8 != 18 && i8 != 20 && i8 != 24 && i8 != 25 && i8 != 26 && i8 != 29 && i8 != 22 && i8 != 23 && i8 != 21 && i8 != 27 && i8 != 28 && i8 != 30 && i8 != 35) {
                            if (!b6f.h(gb6Var.a).p() && !gj7.w1(gb6Var.a).T3() && !gb6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, gb6.h1(i8)));
                                    gb6Var.dismiss();
                                    break;
                                }
                            } else {
                                gb6Var.dismiss();
                                break;
                            }
                        } else {
                            nm.g(gb6Var.X0());
                            gb6Var.dismiss();
                            break;
                        }
                    } else {
                        ji1 ji1Var = gb6Var.W1;
                        if (ji1Var.b) {
                            if (!b6f.h(gb6Var.a).p() || !mp0.k()) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gb6Var.K0, context);
                                alertDialog$Builder.a.V = ki6.M0(2131746598, null);
                                alertDialog$Builder.a.X = nm.X2(ki6.M0(gb6Var.e1() ? 2131746596 : 2131746597, null));
                                alertDialog$Builder.j(ki6.M0(2131752075, null), new ta6(gb6Var, (byte) 0));
                                alertDialog$Builder.g(ki6.M0(2131752532, null), new ua5(b5));
                                alertDialog$Builder.o();
                                break;
                            } else {
                                xo0.i(gb6Var.U1, gb6Var);
                                break;
                            }
                        } else if (ji1Var.a) {
                            if (ji1Var.c == 0) {
                                if (!ji1Var.e || !mp0.k()) {
                                    gb6Var.V0();
                                    break;
                                } else {
                                    gb6Var.Z1 = true;
                                    gb6Var.r2.h0 = false;
                                    e eVar3 = gb6Var.q1;
                                    ji1 ji1Var2 = gb6Var.W1;
                                    sd9 sd9Var = new sd9(eVar3, ji1Var2.h, ji1Var2.k);
                                    sd9Var.show();
                                    sd9Var.J0 = new n1(gb6Var, b5);
                                    break;
                                }
                            } else {
                                ?? frameLayout = new FrameLayout(gb6Var.getContext());
                                cg0 cg0Var = new cg0(gb6Var.getContext());
                                cg0Var.setRoundRadius(nm.M(30.0f));
                                frameLayout.addView(cg0Var, nqh.c(60.0f, 60));
                                frameLayout.setClipChildren(false);
                                Paint paint = new Paint(1);
                                paint.setColor(aje.v0(null, aje.b5, false));
                                frameLayout.addView(new xa6(gb6Var.getContext(), paint, gb6Var.getContext().getDrawable(R.drawable.filled_limit_boost)), nqh.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                                ImageView imageView = new ImageView(gb6Var.getContext());
                                imageView.setImageResource(R.drawable.msg_arrow_avatar);
                                cke.s(imageView, aje.g6, null, PorterDuff.Mode.SRC_ATOP);
                                frameLayout.addView(imageView, nqh.e(24, 24, 17));
                                cg0 cg0Var2 = new cg0(gb6Var.getContext());
                                cg0Var2.setRoundRadius(nm.M(30.0f));
                                frameLayout.addView(cg0Var2, nqh.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                                ?? frameLayout2 = new FrameLayout(gb6Var.getContext());
                                frameLayout2.addView(frameLayout, nqh.e(-2, 60, 1));
                                frameLayout2.setClipChildren(false);
                                TextView textView = new TextView(context);
                                textView.setLetterSpacing(0.025f);
                                cke.X(textView, aje.d5, null);
                                textView.setTextSize(1, 16.0f);
                                frameLayout2.addView(textView, nqh.t(-1, -2, 0, 24, 80, 24, 0));
                                sd0 sd0Var = new sd0((wie) null);
                                tub O0 = gj7.w1(gb6Var.a).O0(Long.valueOf(-gb6Var.W1.c));
                                sd0Var.o(O0);
                                cg0Var.g(O0, sd0Var);
                                sd0 sd0Var2 = new sd0((wie) null);
                                tub O02 = gj7.w1(gb6Var.a).O0(Long.valueOf(-gb6Var.U1));
                                sd0Var2.o(O02);
                                cg0Var2.g(O02, sd0Var2);
                                ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                                alertDialog$Builder2.n(frameLayout2);
                                g59.q("ReplaceBoostChannelDescription", null, 2131745832, new Object[]{O0.title, O02.title}, textView);
                                alertDialog$Builder2.j(ki6.M0(2131745834, null), new ta6(gb6Var, true ? 1 : 0));
                                alertDialog$Builder2.g(ki6.M0(2131752532, null), new ua5(b4));
                                alertDialog$Builder2.o();
                                break;
                            }
                        } else {
                            int i9 = ji1Var.f;
                            if (i9 != 0) {
                                xo0.g(i9);
                                break;
                            }
                        }
                    }
                }
                break;
            case 7:
                qk.x((Context) this.c, ki6.M0(2131750800, null), ki6.M0(2131745066, null), -1L, new ic6((sc6) this.b, (byte) 0));
                break;
            case 8:
                sc6 sc6Var = (sc6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (sc6Var.e == null) {
                    pc6 pc6Var = sc6Var.f;
                    if (pc6Var.e.h) {
                        int i10 = -sc6Var.Q;
                        sc6Var.Q = i10;
                        nm.F3(i10, pc6Var, null);
                        break;
                    } else {
                        xfe xfeVar = (xfe) view;
                        Switch r3 = xfeVar.e;
                        xfeVar.setChecked(!r3.h);
                        sc6Var.r.setVisibility(r3.h ? 0 : 8);
                        nm.r(runnableArr[0]);
                        boolean z3 = r3.h;
                        pc6 pc6Var2 = sc6Var.f;
                        if (z3) {
                            pc6Var2.setChecked(false);
                            sc6Var.f.setCheckBoxIcon(R.drawable.permission_locked);
                            sc6Var.h.setText(ki6.M0(2131754154, null));
                            lc6 lc6Var = new lc6(sc6Var, true ? 1 : 0);
                            runnableArr[0] = lc6Var;
                            nm.i3(lc6Var, 60L);
                            break;
                        } else {
                            pc6Var2.setCheckBoxIcon(0);
                            sc6Var.h.setText(ki6.M0(2131754155, null));
                            lc6 lc6Var2 = new lc6(sc6Var, b3);
                            runnableArr[0] = lc6Var2;
                            nm.h3(lc6Var2);
                            break;
                        }
                    }
                }
                break;
            case 9:
                qj6 qj6Var = (qj6) this.b;
                qj6Var.J0((lj6) this.c);
                kj6 kj6Var = qj6Var.S0;
                if (kj6Var != null) {
                    kj6Var.dismiss();
                    break;
                }
                break;
            case 10:
                bm6 bm6Var = (bm6) this.b;
                Context context2 = (Context) this.c;
                String string = bm6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    she sheVar = new she();
                    sheVar.a |= 256;
                    sheVar.b = indexOf;
                    int i11 = lastIndexOf + 1;
                    sheVar.c = i11;
                    spannableStringBuilder.setSpan(new the(sheVar, 0), indexOf, i11, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = ki6.M0(2131748367, null);
                SpannableStringBuilder X2 = nm.X2(ki6.M0(2131748371, null));
                int i12 = bm6Var.K;
                int i13 = i12 / 86400;
                int i14 = i12 % 86400;
                int i15 = i14 / 3600;
                int i16 = (i14 % 3600) / 60;
                if (i13 == 0 && i15 == 0) {
                    i16 = Math.max(1, i16);
                }
                if (i13 == 0 || i15 == 0) {
                    b = 0;
                    a0 = (i15 == 0 || i16 == 0) ? i13 != 0 ? ki6.a0(null, null, 2131748373, ki6.G(i13, "Days", new Object[0])) : i15 != 0 ? ki6.a0(null, null, 2131748373, ki6.G(i13, "Hours", new Object[0])) : ki6.a0(null, null, 2131748373, ki6.G(i16, "Minutes", new Object[0])) : ki6.a0(null, null, 2131748374, ki6.G(i15, "Hours", new Object[0]), ki6.G(i16, "Minutes", new Object[0]));
                } else {
                    b = 0;
                    a0 = ki6.a0(null, null, 2131748374, ki6.G(i13, "Days", new Object[0]), ki6.G(i15, "Hours", new Object[0]));
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[b] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = nm.n0(X2, charSequenceArr);
                alertDialog$Builder3.j(ki6.M0(2131748375, null), new vl6(bm6Var, b));
                alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                break;
            case 11:
                jm6 jm6Var = (jm6) this.b;
                Context context3 = (Context) this.c;
                po6 po6Var = jm6Var.H;
                if (po6Var.Z.getTag() == null) {
                    if (jm6Var.n.has_recovery) {
                        po6Var.R1(0, true);
                        hkd hkdVar = new hkd((byte) 17);
                        i = ((e) po6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(hkdVar, new hm6(jm6Var, true ? 1 : 0), 10);
                        break;
                    } else {
                        nm.x1(jm6Var.a);
                        AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                        alertDialog$Builder4.a.V = ki6.M0(2131745632, null);
                        alertDialog$Builder4.a.X = ki6.M0(2131745634, null);
                        alertDialog$Builder4.j(ki6.M0(2131751964, null), null);
                        alertDialog$Builder4.g(ki6.M0(2131745678, null), new vl6(jm6Var, true ? 1 : 0));
                        alertDialog$Builder4.o();
                        break;
                    }
                }
                break;
            case 12:
                un6 un6Var = (un6) this.b;
                Context context4 = (Context) this.c;
                po6 po6Var2 = un6Var.y0;
                if (po6Var2.J == 4) {
                    if (!un6Var.j0) {
                        ysa.n0(po6Var2, new sd(b2), true);
                        break;
                    }
                } else {
                    Bundle bundle3 = un6Var.u0;
                    if (bundle3 != null && (e6dVar = un6Var.v0) != null) {
                        po6Var2.F1(bundle3, e6dVar, true);
                        break;
                    } else if (!un6Var.j0) {
                        sn6 sn6Var = un6Var.w;
                        if ((sn6Var == null || sn6Var.getVisibility() == 8) && !un6Var.o0) {
                            if (un6Var.m0 == 0) {
                                uod uodVar = new uod();
                                uodVar.phone_number = un6Var.d;
                                uodVar.phone_code_hash = un6Var.c;
                                uodVar.mnc = "";
                                try {
                                    String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                    if (!TextUtils.isEmpty(networkOperator)) {
                                        networkOperator.substring(0, 3);
                                        uodVar.mnc = networkOperator.substring(3);
                                    }
                                } catch (Exception e) {
                                    tg4.g(e, true);
                                }
                                un6Var.y0.getConnectionsManager().sendRequest(uodVar, null, 8);
                                AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                                alertDialog$Builder5.a.V = ki6.M0(2131745632, null);
                                alertDialog$Builder5.a.X = nm.X2(ki6.a0(null, null, 2131751368, un6Var.b));
                                alertDialog$Builder5.h(ki6.M0(2131751369, null), new ln6(un6Var, context4, (byte) 0));
                                alertDialog$Builder5.j(ki6.M0(2131751964, null), null);
                                alertDialog$Builder5.g(ki6.M0(2131751371, null), new hn6(un6Var, true ? 1 : 0));
                                alertDialog$Builder5.o();
                                break;
                            } else if (un6Var.y0.Z.getTag() == null) {
                                un6Var.w();
                                break;
                            }
                        }
                    }
                }
                break;
            case 13:
                oo6 oo6Var = (oo6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = oo6Var.U;
                if (toast != null) {
                    toast.cancel();
                    oo6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i17 = oo6Var.S;
                if (i17 <= 0 || currentTimeMillis - oo6Var.T <= 1500) {
                    i2 = 0;
                    i3 = i17;
                } else {
                    i2 = 0;
                    oo6Var.S = 0;
                    i3 = 0;
                }
                int i18 = i3 + 1;
                oo6Var.S = i18;
                oo6Var.T = currentTimeMillis;
                if (i18 >= 5) {
                    oo6Var.S = i2;
                    oo6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(oo6Var.getContext());
                    alertDialog$Builder6.a.V = ki6.M0(2131745042, null);
                    alertDialog$Builder6.e(new String[]{ki6.M0(y21.a ? 2131751562 : 2131751554, null), ki6.M0(2131751536, null)}, new s40(oo6Var, b3));
                    alertDialog$Builder6.o();
                    break;
                } else if (i18 > 1) {
                    Toast makeText = Toast.makeText(context5, ki6.G(5 - i18, "DebugMenuLoginToast", new Object[0]), 0);
                    oo6Var.U = makeText;
                    makeText.show();
                    break;
                }
                break;
            case 14:
                bd7 bd7Var = (bd7) this.b;
                xa7 xa7Var = (xa7) this.c;
                dd7 dd7Var = bd7Var.d;
                if (!dd7Var.l0(xa7Var)) {
                    dd7Var.getOrCreateStoryViewer().J(dd7Var.getParentActivity(), xa7Var.l, leb.a(dd7Var.f));
                    break;
                }
                break;
            case 15:
                st7 st7Var = (st7) this.b;
                Runnable runnable = (Runnable) this.c;
                st7Var.finishPreviewFragment();
                runnable.run();
                break;
            case 16:
                c18 c18Var = (c18) this.b;
                z01 z01Var = (z01) this.c;
                if (!c18Var.f2) {
                    z01Var.run();
                    break;
                }
                break;
            case 17:
                j28 j28Var = (j28) this.b;
                d8f d8fVar = (d8f) this.c;
                v61 v61Var = j28Var.p1;
                if (v61Var.h0 && !v61Var.U) {
                    nm.x1(j28Var.m1);
                    d8fVar.a(Long.valueOf(j28Var.r1));
                    break;
                }
                break;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                passcodeActivity.h.setInputType((atomicBoolean.get() ? yv7.Z1 : 128) | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                cke.s(passcodeActivity.s, atomicBoolean.get() ? aje.f6 : aje.B6, null, PorterDuff.Mode.SRC_ATOP);
                break;
            case 19:
                ((m) this.b).w0(view, (String) this.c);
                break;
            case 20:
                bf8 bf8Var = (bf8) this.b;
                dz0 dz0Var = (dz0) this.c;
                ((hkb) bf8Var.u1).h(new lt8(bf8Var.n0.f, 14, false));
                dz0Var.dismiss();
                break;
            case 21:
                bf8 bf8Var2 = (bf8) this.b;
                bfb bfbVar = (bfb) this.c;
                qkb qkbVar = bf8Var2.n0;
                if (bfbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    long longValue = bfbVar.b.longValue();
                    Long l = bfbVar.b;
                    if (longValue >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (!bfbVar.e || (num = bfbVar.d) == null) {
                        qkbVar.L(new ProfileActivity(bundle4, null));
                        break;
                    } else {
                        bundle4.putInt("message_id", num.intValue());
                        qkbVar.L(new yv1(bundle4));
                        break;
                    }
                } else {
                    n41 Q = new u41(bf8Var2.G0, bf8Var2.f0).Q(R.raw.error, 36, ki6.M0(2131744114, null));
                    Q.a = 3;
                    Q.k(true);
                    break;
                }
                break;
            case 22:
                we8 we8Var = (we8) this.b;
                cgb cgbVar = (cgb) this.c;
                bf8 bf8Var3 = we8Var.x;
                e24 alert = cgbVar.getAlert();
                if (alert != null && (xe8Var = bf8Var3.u1) != null) {
                    ((hkb) xe8Var).h(alert);
                    bf8Var3.X0.a();
                    break;
                }
                break;
            case 23:
                zf8 zf8Var = (zf8) this.b;
                wie wieVar = (wie) this.c;
                ArrayList arrayList = zf8Var.E1;
                ArrayList arrayList2 = zf8Var.F1;
                e eVar4 = zf8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = zf8Var.G1;
                if (zf8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(zf8Var.getContext());
                    alertDialog$Builder7.a.V = ki6.M0(2131754437, null);
                    alertDialog$Builder7.g(ki6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ki6.M0(2131751640, null), ki6.M0(2131754368, null)}, new jl0(zf8Var, b3));
                    alertDialog$Builder7.o();
                    break;
                } else {
                    StringBuilder sb = !tL_userContact_old2.restriction_reason.isEmpty() ? new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text) : new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", hx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                    int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                    if (lastIndexOf2 >= 0) {
                        tL_userContact_old2.phone = null;
                        int size = arrayList2.size() - 1;
                        while (size >= 0) {
                            mm mmVar = (mm) arrayList2.get(size);
                            boolean z4 = mmVar.d;
                            ?? r4 = mmVar.a;
                            if (z4) {
                                if (tL_userContact_old2.phone == null) {
                                    tL_userContact_old2.phone = mmVar.c(z);
                                }
                                for (?? r32 = z; r32 < r4.size(); r32++) {
                                    sb.insert(lastIndexOf2, ((String) r4.get(r32)) + "\n");
                                }
                            }
                            size--;
                            z = false;
                        }
                        j = 0;
                        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                            mm mmVar2 = (mm) arrayList.get(size2);
                            boolean z5 = mmVar2.d;
                            ArrayList arrayList3 = mmVar2.a;
                            if (z5) {
                                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3 += -1) {
                                    sb.insert(lastIndexOf2, ((String) arrayList3.get(size3)) + "\n");
                                }
                            }
                        }
                        tL_userContact_old2.restriction_reason.clear();
                        wlc wlcVar = new wlc();
                        wlcVar.text = sb.toString();
                        wlcVar.reason = "";
                        wlcVar.platform = "";
                        tL_userContact_old2.restriction_reason.add(wlcVar);
                    } else {
                        j = 0;
                    }
                    boolean z6 = eVar4 instanceof yv1;
                    if (z6) {
                        yv1 yv1Var = (yv1) eVar4;
                        if (yv1Var.f8()) {
                            qk.I(zf8Var.getContext(), yv1Var.a(), new uf8(zf8Var), wieVar);
                            break;
                        }
                    }
                    qk.X(zf8Var.a, z6 ? ((yv1) eVar4).a() : j, 1, new gb7(zf8Var, (byte) 15));
                    break;
                }
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                g16 g16Var3 = (g16) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.V4 != null) {
                    g16Var3.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof yv1) {
                        ((yv1) eVar5).ja(photoViewer.V4, false, true);
                    }
                    e21.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, gj7.w1(photoViewer.X).r4.Q2.f, false, false);
                    break;
                }
                break;
            case 25:
                a(view);
                break;
            case 26:
                o82.v0((yv1) this.c, 41026, new gb7((jp8) this.b, (byte) 16), null);
                break;
            case 27:
                ((g16) this.b).N((g16) this.c);
                break;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                AlertDialog$Builder alertDialog$Builder8 = (AlertDialog$Builder) this.c;
                privacySettingsActivity.getClass();
                alertDialog$Builder8.a.M0.run();
                Integer num3 = (Integer) view.getTag();
                int i19 = num3.intValue() == 0 ? 30 : num3.intValue() == 1 ? 90 : num3.intValue() == 2 ? yv7.L2 : num3.intValue() == 3 ? 365 : num3.intValue() == 4 ? 548 : num3.intValue() == 5 ? 730 : 0;
                ze zeVar = new ze(3, null, privacySettingsActivity.getParentActivity());
                zeVar.m0 = false;
                zeVar.show();
                kmd kmdVar = new kmd();
                kpb kpbVar = new kpb();
                kmdVar.ttl = kpbVar;
                kpbVar.days = i19;
                privacySettingsActivity.getConnectionsManager().sendRequest(kmdVar, new zv8(privacySettingsActivity, zeVar, kmdVar, true ? 1 : 0));
                break;
            default:
                lw8 lw8Var = (lw8) this.b;
                pa9 pa9Var2 = (pa9) this.c;
                boolean z7 = lw8Var.w;
                lw8Var.w = !z7;
                if (z7) {
                    pa9Var2.I(69);
                    pa9Var2.L(99);
                } else {
                    pa9Var2.I(36);
                    pa9Var2.L(69);
                }
                pa9Var2.start();
                break;
        }
    }
}
