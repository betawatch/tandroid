// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_sendQuickReplyMessages;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        ix1 ix1Var = (ix1) this.c;
        eg2 eg2Var = (eg2) this.b;
        yx1 yx1Var = ix1Var.a;
        if (!((Boolean) obj).booleanValue()) {
            if (eg2Var.getMessageObject() != null) {
                eg2Var.getMessageObject().u2 = Boolean.FALSE;
            }
            eg2Var.a4();
            return;
        }
        for (int i = 0; i < yx1Var.E0.getChildCount(); i++) {
            View childAt = yx1Var.E0.getChildAt(i);
            if (childAt instanceof eg2) {
                eg2 eg2Var2 = (eg2) childAt;
                if (eg2Var2.getMessageObject() != null && eg2Var2.getMessageObject().A4()) {
                    eg2Var2.a4();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0488  */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        qld qldVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        lr lrVar;
        hy0 hy0Var;
        yx1 yx1Var;
        lu1 lu1Var;
        int i2;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 2;
        boolean z = true;
        boolean z2 = true;
        int i3 = 0;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                y0 y0Var = (y0) obj3;
                String str5 = (String) obj2;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null && tL_messages_stickerSet.set != null) {
                    String replace = str5.replace("️", "");
                    int i4 = 0;
                    while (true) {
                        if (i4 < tL_messages_stickerSet.packs.size()) {
                            if (tL_messages_stickerSet.packs.get(i4).documents.isEmpty() || !TextUtils.equals(tL_messages_stickerSet.packs.get(i4).emoticon.replace("️", ""), replace)) {
                                i4++;
                            } else {
                                long longValue = tL_messages_stickerSet.packs.get(i4).documents.get(0).longValue();
                                for (int i5 = 0; i5 < tL_messages_stickerSet.documents.size(); i5++) {
                                    if (tL_messages_stickerSet.documents.get(i5).id == longValue) {
                                        document = tL_messages_stickerSet.documents.get(i5);
                                    }
                                }
                            }
                        }
                    }
                    document = null;
                    if (document != null) {
                        y0Var.h.k(xz5.b(document), "24_24", xz5.c(ok4.y(document.thumbs, 24, false, null, false), document), "24_24", u24.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                nc ncVar = (nc) obj3;
                String str6 = (String) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                zz0 zz0Var = ncVar.c;
                v04 v04Var = ncVar.f2;
                ncVar.k2 = false;
                f81 f81Var = ncVar.i2;
                f81Var.setLoading(false);
                TL_agent.agentProvider agentprovider = ncVar.j2;
                if (agentprovider != null) {
                    f81Var.i(xo6.a0(null, null, 2131754282, agentprovider.title), true, true);
                }
                ncVar.Z0();
                if (tL_error == null) {
                    cn.x1(v04Var.d);
                    ncVar.dismiss();
                    i69 i69Var = ncVar.W1;
                    if (i69Var != null) {
                        i69Var.a(str6);
                        break;
                    }
                } else if ("AGENT_KEY_INVALID".equals(tL_error.text)) {
                    ncVar.Y0(true);
                    cn.E3(-6.0f, v04Var, null);
                    break;
                } else if ("AGENT_PROVIDER_UNAVAILABLE".equals(tL_error.text)) {
                    xyb.v(null, 2131754263, new d61(zz0Var, ncVar.K0), null);
                    break;
                } else {
                    boolean equals = "AGENT_NOT_AVAILABLE".equals(tL_error.text);
                    h8c h8cVar = ncVar.K0;
                    if (equals) {
                        xyb.v(null, 2131754268, new d61(zz0Var, h8cVar), null);
                        break;
                    } else {
                        new d61(zz0Var, h8cVar).g0(tL_error, false);
                        break;
                    }
                }
                break;
            case 2:
                ze zeVar = (ze) obj3;
                Float f2 = (Float) obj;
                if (zeVar.n == ((ValueAnimator[]) obj2)[0]) {
                    xe xeVar = zeVar.k;
                    float floatValue = f2.floatValue();
                    if (xeVar.b != floatValue) {
                        xeVar.b = floatValue;
                        xeVar.invalidate();
                    }
                    ef efVar = zeVar.o;
                    io0 io0Var = efVar.H0;
                    if (io0Var != null) {
                        io0Var.updateColors();
                        efVar.b1.invalidate();
                        break;
                    }
                }
                break;
            case 3:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                sy syVar = oVar.O;
                me[] meVarArr = oVar.X0;
                if ((!oVar.y0[0].b() || oVar.y0[0].c.I != null) && oVar.P != null) {
                    if (num.intValue() == 1) {
                        vv vvVar = oVar.l0;
                        int M = cn.M(56.0f);
                        oVar.N0 = M;
                        vvVar.setHeight(M);
                        oVar.l0.h(true);
                        break;
                    } else if (num.intValue() == 2) {
                        boolean e = oVar.y0[0].e();
                        m[] mVarArr = oVar.y0;
                        if (!e) {
                            TLRPC.WebPage webPage = mVarArr[0].c.I;
                            if (webPage != null) {
                                str4 = webPage.url;
                            }
                        } else if (mVarArr[0].getWebView() != null) {
                            str4 = oVar.y0[0].getWebView().getUrl();
                        }
                        String r = my0.r(str4);
                        oVar.Y(new jxa(oVar.P, null, r, false, r, false, cn.B(oVar.l0.getBackgroundColor()) < 0.721f ? new cb3() : null));
                        break;
                    } else if (num.intValue() == 6) {
                        boolean e2 = oVar.y0[0].e();
                        m[] mVarArr2 = oVar.y0;
                        if (!e2) {
                            m mVar = mVarArr2[0];
                            TLRPC.WebPage webPage2 = mVar.c.I;
                            if (webPage2 != null) {
                                str3 = webPage2.url;
                                frameLayout = mVar;
                            }
                        } else if (mVarArr2[0].getWebView() != null) {
                            str3 = oVar.y0[0].getWebView().getUrl();
                            frameLayout = oVar.y0[0].f;
                        }
                        o.c(str3, oVar.b0, frameLayout, syVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        wi0 wi0Var = new wi0();
                        wi0Var.a = true;
                        e T = LaunchActivity.T();
                        if (T != null) {
                            T.showAsSheet(new dp0(syVar != null ? new zu(oVar, b3) : null, new wu(oVar, b3)), wi0Var);
                            break;
                        }
                    } else {
                        byte b4 = 3;
                        if (num.intValue() == 8) {
                            wi0 wi0Var2 = new wi0();
                            wi0Var2.a = true;
                            e T2 = LaunchActivity.T();
                            if (T2 != null) {
                                T2.showAsSheet(new zs5(syVar != null ? new zu(oVar, b4) : null, new wu(oVar, b4)), wi0Var2);
                                break;
                            }
                        } else if (num.intValue() == 9) {
                            if (oVar.y0[0].getWebView() != null) {
                                oVar.y0[0].getWebView().goForward();
                                break;
                            }
                        } else if (num.intValue() != 3) {
                            byte b5 = 4;
                            if (num.intValue() == 4) {
                                if (oVar.y0[0].e()) {
                                    e T3 = LaunchActivity.T();
                                    if (T3 != null) {
                                        wi0 wi0Var3 = new wi0();
                                        wi0Var3.a = true;
                                        T3.showAsSheet(new jld(new wu(oVar, b4)), wi0Var3);
                                        break;
                                    }
                                } else {
                                    i01 j = j19.j(oVar.P, false, 1, null);
                                    j.w0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.P);
                                    linearLayout.setPadding(0, 0, 0, cn.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    xr5 xr5Var = new xr5(oVar.P, (h8c) null);
                                    xr5Var.setText(xo6.M0(2131750527, null));
                                    linearLayout.addView(xr5Var, mgf.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new bz(oVar, oVar.P), mgf.t(-1, -2, 51, 3, 0, 3, 0));
                                    xr5 xr5Var2 = new xr5(oVar.P, (h8c) null);
                                    xr5Var2.setText(xo6.M0(2131750522, null));
                                    linearLayout.addView(xr5Var2, mgf.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i6 = 0;
                                    while (i6 < b3) {
                                        Activity activity2 = oVar.P;
                                        me meVar = new me((Context) activity2, (byte) (z ? 1 : 0));
                                        int i7 = l8c.c6;
                                        l4a d0 = l8c.d0(l8c.v0(null, i7, false), b3, -1);
                                        j9c M2 = n9c.M(i7);
                                        meVar.setBackground(d0);
                                        n9c.j(meVar, d0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        meVar.b = radioButton;
                                        radioButton.setSize(cn.M(20.0f));
                                        n9c.O(radioButton, l8c.x5, l8c.y5, null);
                                        boolean z3 = xo6.a0;
                                        meVar.addView(radioButton, mgf.d(22, 22.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 22, 13.0f, z3 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        n9c.X(textView, l8c.A6, null);
                                        j19.x(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                                        boolean z4 = xo6.a0;
                                        meVar.addView(textView, mgf.d(-1, -1.0f, (z4 ? 5 : 3) | 48, z4 ? 17 : 62, 0.0f, z4 ? 62 : 17, 0.0f));
                                        meVarArr[i6] = meVar;
                                        if (i6 == 0) {
                                            String M0 = xo6.M0(2131751523, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            meVar.setContentDescription(M0);
                                            meVar.invalidate();
                                        } else if (i6 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            meVar.setContentDescription("Serif");
                                            meVar.invalidate();
                                        }
                                        ((RadioButton) meVarArr[i6].b).a(i6 == oVar.a, false);
                                        meVarArr[i6].setTag(Integer.valueOf(i6));
                                        meVarArr[i6].setOnClickListener(new xu(oVar, b5));
                                        linearLayout.addView(meVarArr[i6], mgf.o(-1, 50));
                                        i6++;
                                        b3 = 2;
                                    }
                                    j.Q = linearLayout;
                                    oVar.M = j;
                                    oVar.Y(j);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (qldVar = oVar.y0[0].I) != null && qldVar.b() != null) {
                                    oVar.e(qldVar.b(), null, 1);
                                    break;
                                }
                            } else if (oVar.y0[0].e() && oVar.y0[0].getWebView() != null) {
                                oVar.y0[0].getWebView().reload();
                                break;
                            }
                        } else {
                            boolean e3 = oVar.y0[0].e();
                            m[] mVarArr3 = oVar.y0;
                            if (!e3) {
                                TLRPC.WebPage webPage3 = mVarArr3[0].c.I;
                                if (webPage3 != null) {
                                    String str7 = webPage3.url;
                                    TL_iv.Page page = webPage3.cached_page;
                                    if (page != null) {
                                        file = page.local;
                                        str = str7;
                                        str2 = null;
                                    } else {
                                        str = str7;
                                        str2 = null;
                                        file = null;
                                    }
                                }
                            } else if (mVarArr3[0].getWebView() != null) {
                                str = oVar.y0[0].getWebView().getUrl();
                                str2 = oVar.y0[0].getWebView().getOpenURL();
                                file = null;
                            }
                            Activity activity3 = oVar.P;
                            if (activity3 != null && !activity3.isFinishing()) {
                                if (file != null) {
                                    String F = ok4.F(file);
                                    Pattern pattern = bz6.a;
                                    cn.w2(file, null, ("diff".equalsIgnoreCase(F) || "patch".equalsIgnoreCase(F)) ? "text/x-diff" : "text/markdown", oVar.P, null, true);
                                    break;
                                } else if (str != null) {
                                    String L0 = cn.L0(str2, true);
                                    String L02 = cn.L0(str, true);
                                    gv gvVar = new gv(oVar, str, z2 ? 1 : 0);
                                    se seVar = new se(oVar, L02, L0, b3);
                                    if (!oVar.y0[0].e() || !pq7.v1(oVar.b0).W2(L02) || pq7.v1(oVar.b0).U2(true)) {
                                        gvVar.run();
                                        break;
                                    } else {
                                        el.l0(activity, null, str, true, new ej2(seVar, gvVar, b4));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 4:
                m mVar2 = (m) obj3;
                Activity activity4 = (Activity) obj2;
                String str8 = (String) obj;
                if (!TextUtils.isEmpty(str8) && mVar2.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str8.trim());
                    cn.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i8 = 0;
                    while (i3 < uRLSpanArr.length) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i3]), length);
                        i8 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i3]), i8);
                        i3++;
                    }
                    Pattern pattern2 = Utilities.a;
                    try {
                        uri = Uri.parse(str8);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if (uri == null || !TextUtils.equals(uri.getScheme(), "javascript")) {
                        if ((uRLSpanArr.length <= 0 || length != 0 || i8 <= 0) && (uri == null || uri.getScheme() == null)) {
                            ib.b(activity4, str8);
                            hy0 webView = mVar2.getWebView();
                            String str9 = hea.a().b;
                            webView.loadUrl(str9 != null ? str9 + URLEncoder.encode(str8) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str8 = m31.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str8);
                            break;
                        }
                    }
                }
                break;
            case 5:
                cn.g3(new o57(obj3, obj, obj2, (byte) 15));
                break;
            case 6:
                st0 st0Var = (st0) obj3;
                uw0 uw0Var = (uw0) obj2;
                int[] iArr = (int[]) obj;
                st0Var.getClass();
                boolean z5 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z5 = true;
                    }
                    i3++;
                }
                st0Var.d = true;
                st0Var.e = true;
                st0Var.j();
                Iterator it = st0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                uw0Var.a(Boolean.TRUE, Boolean.valueOf(z5));
                break;
            case 7:
                st0 st0Var2 = (st0) obj3;
                l49 l49Var = (l49) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z6 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z6 = true;
                    }
                    i3++;
                }
                st0Var2.d = z6;
                st0Var2.e = z6;
                st0Var2.j();
                Iterator it2 = st0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (l49Var != null) {
                    l49Var.run();
                    break;
                }
                break;
            case 8:
                ((File[]) obj3)[0] = (File) obj;
                ((av0) obj2).run();
                break;
            case 9:
                ((nz0) obj3).d.H.D((String) obj2, (String) obj, false);
                break;
            case 10:
                v01 v01Var = (v01) obj3;
                u01 u01Var = (u01) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof yx1) && (lu1Var = (yx1Var = (yx1) eVar).e0) != null) {
                        lu1Var.W();
                        yx1Var.e0.R0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        sz0 sz0Var = new sz0(eVar.getContext(), eVar.getResourceProvider());
                        sz0Var.p0 = eVar.getParentActivity();
                        if (u01Var != null && u01Var.a != null) {
                            sz0Var.J0 = true;
                            boolean z7 = u01Var.o;
                            sz0Var.a0 = z7;
                            if (z7) {
                                sz0Var.A(u01Var.r, false);
                            }
                            if (u01Var.n) {
                                i = u01Var.q;
                            } else {
                                int i9 = u01Var.p;
                                if (i9 < 0) {
                                    i9 = l8c.X5;
                                }
                                i = l8c.u0(i9, sz0Var.J);
                            }
                            sz0Var.y(i, u01Var.n, false);
                            sz0Var.D(u01Var.s, false);
                            sz0Var.K0 = u01Var.j;
                            sz0Var.L0 = u01Var.k;
                            boolean z8 = u01Var.u;
                            sz0Var.B0 = z8;
                            kz0 kz0Var = sz0Var.H;
                            kz0Var.setIsBackButtonVisible(z8);
                            sz0Var.x.setAllowSwipes(u01Var.l);
                            cn.P3(sz0Var.b0.getBackButton(), sz0Var.B0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            xs0 xs0Var = sz0Var.r0;
                            if (xs0Var != null) {
                                boolean z9 = sz0Var.B0;
                                xs0Var.O = z9;
                                xs0Var.P.e(z9);
                                xs0Var.invalidate();
                            }
                            sz0Var.w0 = u01Var.y;
                            sz0Var.E0 = Boolean.valueOf(u01Var.B);
                            sz0Var.F0 = u01Var.C;
                            tu0 tu0Var = u01Var.K;
                            sz0Var.G0 = tu0Var;
                            if (tu0Var != null) {
                                ru0 ru0Var = tu0Var.r;
                                SensorManager sensorManager = tu0Var.a;
                                if (tu0Var.l) {
                                    tu0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = tu0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(tu0Var.n, sensor, tu0.a(tu0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = tu0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(tu0Var.p, sensor2, tu0.a(tu0Var.e));
                                        }
                                        Sensor sensor3 = tu0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(ru0Var, sensor3, tu0.a(tu0Var.h));
                                        }
                                        Sensor sensor4 = tu0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(ru0Var, sensor4, tu0.a(tu0Var.h));
                                        }
                                        Sensor sensor5 = tu0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(tu0Var.t, sensor5, tu0.a(tu0Var.j));
                                        }
                                        lrVar = u01Var.w;
                                        if (lrVar != null) {
                                            oz0 oz0Var = sz0Var.q0;
                                            int totalHeight = oz0Var.getTotalHeight();
                                            oz0Var.e = lrVar;
                                            wr0[] wr0VarArr = oz0Var.f;
                                            yr0.b(wr0VarArr[0].l, (xr0) lrVar.c, false);
                                            yr0.b(wr0VarArr[1].l, (xr0) lrVar.d, false);
                                            oz0Var.invalidate();
                                            if (totalHeight != oz0Var.getTotalHeight() && oz0Var.r != null) {
                                                int totalHeight2 = oz0Var.getTotalHeight();
                                                Runnable runnable = oz0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    cn.h3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i10 = lrVar.b;
                                            Paint paint = oz0Var.a;
                                            oz0Var.e.b = i10;
                                            paint.setColor(i10);
                                            oz0Var.d.a(i10, true);
                                        }
                                        sz0Var.C(u01Var.z, false, u01Var.A);
                                        ind indVar = u01Var.a;
                                        sz0Var.L = indVar == null ? indVar.a : hwc.w0;
                                        hy0Var = u01Var.b;
                                        if (hy0Var == null) {
                                            hy0Var.onResume();
                                            kz0Var.L(sz0Var.L, u01Var.b, u01Var.d, u01Var.f, u01Var.e);
                                            boolean z10 = u01Var.t || u01Var.b.b;
                                            String str10 = u01Var.x;
                                            kz0Var.e("setState(" + z10 + ", " + str10 + ")");
                                            kz0Var.R = z10;
                                            kz0Var.b = str10;
                                            if (l8c.I.o() != u01Var.D) {
                                                kz0Var.w();
                                            }
                                        } else {
                                            indVar.q = null;
                                            indVar.r = 0L;
                                        }
                                        sz0Var.x(eVar, u01Var.a);
                                        sz0Var.g0 = u01Var.v;
                                        if (u01Var.G) {
                                            sz0Var.a1 = true;
                                            sz0Var.j();
                                            cy cyVar = sz0Var.c1;
                                            String r2 = sz0Var.o() ? sz0Var.A0.e : uwc.r(pq7.v1(sz0Var.L).a2(Long.valueOf(sz0Var.M)));
                                            String str11 = u01Var.H;
                                            sz0Var.b1 = str11;
                                            cyVar.a(r2, str11);
                                            cy cyVar2 = sz0Var.c1;
                                            Paint paint2 = sz0Var.U;
                                            cyVar2.b(cn.B(paint2.getColor()) <= f, false);
                                            sz0Var.c1.setBackgroundColor(paint2.getColor());
                                            sz0Var.c1.setVisibility(0);
                                            sz0Var.c1.setAlpha(1.0f);
                                        }
                                        sz0Var.t(u01Var.L);
                                        v01Var.h(v01Var.x, u01Var, false);
                                        sz0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            lrVar = u01Var.w;
                            if (lrVar != null) {
                            }
                            sz0Var.C(u01Var.z, false, u01Var.A);
                            ind indVar2 = u01Var.a;
                            sz0Var.L = indVar2 == null ? indVar2.a : hwc.w0;
                            hy0Var = u01Var.b;
                            if (hy0Var == null) {
                            }
                            sz0Var.x(eVar, u01Var.a);
                            sz0Var.g0 = u01Var.v;
                            if (u01Var.G) {
                            }
                            sz0Var.t(u01Var.L);
                            v01Var.h(v01Var.x, u01Var, false);
                            sz0Var.show();
                        }
                    }
                }
                break;
            case 11:
                a11 a11Var = (a11) obj2;
                ((u01) obj3).m = (Bitmap) obj;
                a11Var.d().setDrawingFromOverlay(false);
                a11Var.release();
                break;
            case 12:
                c11 c11Var = (c11) obj2;
                d11 d11Var = (d11) ((z01) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    c11Var.a(1.0f);
                    if (d11Var.a.getTabs().isEmpty()) {
                        d11Var.a(false);
                        break;
                    }
                } else {
                    c11Var.a(0.0f);
                    break;
                }
                break;
            case 13:
                View view = (View) obj3;
                k71 k71Var = (k71) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                cn.x1(k71Var);
                cn.h3(runnable2, 80L);
                break;
            case 14:
                kf1 kf1Var = (kf1) obj3;
                pf1 pf1Var = (pf1) obj2;
                Boolean bool = (Boolean) obj;
                kf1Var.a.o(bool.booleanValue());
                kf1Var.f(bool.booleanValue() ? pf1Var : null);
                break;
            case 15:
                ak1 ak1Var = (ak1) obj3;
                kyc kycVar = (kyc) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error2.text.startsWith("FLOOD_WAIT");
                String str12 = tL_error2.text;
                if (startsWith) {
                    ak1Var.f = Utilities.z(str12).intValue();
                } else if (str12.startsWith("BOOSTS_EMPTY")) {
                    ak1Var.b = true;
                }
                ak1Var.a = false;
                kycVar.a(ak1Var);
                break;
            case 16:
                al1 al1Var = (al1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                al1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i11 = tL_premium_boostsStatus.level;
                    al1Var.b = i11;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i11;
                    }
                }
                al1Var.m1(true);
                f81 f81Var2 = al1Var.T;
                if (f81Var2 != null) {
                    f81Var2.setLoading(false);
                    break;
                }
                break;
            case 17:
                rk1 rk1Var = (rk1) obj3;
                gq7 gq7Var = (gq7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof qk1) {
                    qk1 qk1Var = (qk1) view2;
                    qk1Var.setBackgroundColor(l8c.u0(l8c.X5, rk1Var.a));
                    rk1Var.b.getClass();
                    int U = RecyclerView.U(view2);
                    if (gq7Var != null) {
                        ArrayList arrayList = gq7Var.c;
                        if (U >= 0 && U < arrayList.size()) {
                            qk1Var.a((fq7) arrayList.get(U));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 18:
                rh6 rh6Var = (rh6) obj2;
                rh6Var.n1((ak1) obj);
                ((pm1) obj3).p0.showDialog(rh6Var);
                break;
            case 19:
                ((yx1) obj3).W9((iq5[]) obj2, (g76) obj);
                break;
            case 20:
                yx1 yx1Var2 = (yx1) obj3;
                yx1Var2.getClass();
                TLMethod_messages_sendQuickReplyMessages tLMethod_messages_sendQuickReplyMessages = new TLMethod_messages_sendQuickReplyMessages();
                tLMethod_messages_sendQuickReplyMessages.peer = yx1Var2.getMessagesController().m1(yx1Var2.p6);
                tLMethod_messages_sendQuickReplyMessages.shortcut_id = ((ui9) obj2).a;
                yx1Var2.getConnectionsManager().sendRequest(tLMethod_messages_sendQuickReplyMessages, null);
                lu1 lu1Var2 = yx1Var2.e0;
                if (lu1Var2 != null) {
                    lu1Var2.setFieldText(null);
                    break;
                }
                break;
            case 21:
                yx1 yx1Var3 = (yx1) obj3;
                yx1Var3.getClass();
                cqa b6 = cqa.b((String) obj2, yx1Var3.p6, yx1Var3.J5, yx1Var3.q4, null, false, null, null, null, true, 0, 0, null, false);
                b6.K = yx1Var3.e7();
                b6.S = ((Long) obj).longValue();
                b6.T = yx1Var3.q7();
                b6.V = yx1Var3.C5;
                yx1Var3.getSendMessagesHelper().q0(b6);
                yx1Var3.e0.setFieldText("");
                yx1Var3.J7(false);
                break;
            case 22:
                yx1 yx1Var4 = (yx1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (yx1Var4.k4 == 1) {
                    el.I(yx1Var4.getParentActivity(), yx1Var4.p6, new eg((Object) yx1Var4, (Object) botInlineResult, (Object) l, (byte) 12), yx1Var4.Ma);
                    break;
                } else {
                    yx1Var4.Gb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 23:
                yx1 yx1Var5 = (yx1) obj3;
                ef[] efVarArr = (ef[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                efVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        ax2.v(null, 2131746718, d61.b0(yx1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new nz8(yx1Var5.getParentActivity(), yx1Var5.Ma, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 24:
                yx1 yx1Var6 = (yx1) obj3;
                fi7 fi7Var = (fi7) obj2;
                TLRPC.SuggestedPost c = ((uk7) obj).c();
                if (fi7Var != null && fi7Var.k != null) {
                    yx1Var6.getMessagesController().e(fi7Var, c);
                    break;
                }
                break;
            case 25:
                ((yx1) obj3).mc = true;
                ((dl1) obj2).run();
                break;
            case 26:
                ui9 ui9Var = (ui9) obj2;
                String str13 = (String) obj;
                yx1 yx1Var7 = ((ot1) obj3).b;
                if (ui9Var != null) {
                    i2 = ((e) yx1Var7).currentAccount;
                    vi9.f(i2).k(ui9Var.a, str13);
                }
                yx1Var7.j4 = str13;
                yx1Var7.t1.setTitle(str13);
                break;
            case 27:
                fi7 fi7Var2 = (fi7) obj2;
                Long l2 = (Long) obj;
                yx1 yx1Var8 = ((ix1) obj3).a;
                if (yx1Var8.x5()) {
                    cqa b7 = cqa.b(fi7Var2.F0(), yx1Var8.p6, yx1Var8.J5, yx1Var8.q4, null, false, null, null, null, true, 0, 0, null, false);
                    b7.K = yx1Var8.e7();
                    b7.Y = l2.longValue();
                    yx1Var8.getSendMessagesHelper().q0(b7);
                    break;
                }
                break;
            case 28:
                b(obj);
                break;
            default:
                ix1 ix1Var = (ix1) obj3;
                x0 x0Var = (x0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                yx1 yx1Var9 = ix1Var.a;
                if (booleanValue) {
                    yx1Var9.getMessagesController().X4(true);
                    d61.b0(yx1Var9).P(R.raw.chats_infotip, cn.H2(cn.R2(xo6.M0(2131745127, null), -1, 2, new qw1(ix1Var, b2), null), true)).k(true);
                    x0Var.a(Boolean.TRUE);
                    break;
                } else {
                    d61.b0(yx1Var9).I(R.raw.error, xo6.M0(2131754296, null), xo6.M0(2131754297, null)).j();
                    break;
                }
        }
    }
}
