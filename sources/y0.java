// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.Uri;
import android.text.Editable;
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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x050f  */
    @Override // qic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        h4d h4dVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        wp wpVar;
        kw0 kw0Var;
        bw1 bw1Var;
        ns1 ns1Var;
        int i2;
        byte b = this.a;
        byte b2 = 16;
        byte b3 = 8;
        byte b4 = 2;
        int i3 = 0;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        boolean z4 = true;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                z0 z0Var = (z0) obj3;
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
                        z0Var.h.k(dr5.b(document), "24_24", dr5.c(qe4.x(document.thumbs, 24, false, null, false), document), "24_24", sx3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                ex exVar = oVar.L;
                gd[] gdVarArr = oVar.U0;
                if ((!oVar.v0[0].b() || oVar.v0[0].c.F != null) && oVar.M != null) {
                    if (num.intValue() == 1) {
                        iu iuVar = oVar.i0;
                        int M = ol.M(56.0f);
                        oVar.K0 = M;
                        iuVar.setHeight(M);
                        oVar.i0.h(true);
                        break;
                    } else if (num.intValue() == 2) {
                        boolean e = oVar.v0[0].e();
                        m[] mVarArr = oVar.v0;
                        if (!e) {
                            TLRPC.WebPage webPage = mVarArr[0].c.F;
                            if (webPage != null) {
                                str4 = webPage.url;
                            }
                        } else if (mVarArr[0].getWebView() != null) {
                            str4 = oVar.v0[0].getWebView().getUrl();
                        }
                        String r = ow0.r(str4);
                        oVar.Y(new zja(oVar.M, null, r, false, r, false, ol.B(oVar.i0.getBackgroundColor()) < 0.721f ? new w73() : null));
                        break;
                    } else if (num.intValue() == 6) {
                        boolean e2 = oVar.v0[0].e();
                        m[] mVarArr2 = oVar.v0;
                        if (!e2) {
                            m mVar = mVarArr2[0];
                            TLRPC.WebPage webPage2 = mVar.c.F;
                            if (webPage2 != null) {
                                str3 = webPage2.url;
                                frameLayout = mVar;
                            }
                        } else if (mVarArr2[0].getWebView() != null) {
                            str3 = oVar.v0[0].getWebView().getUrl();
                            frameLayout = oVar.v0[0].f;
                        }
                        o.c(str3, oVar.Y, frameLayout, exVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        yg0 yg0Var = new yg0();
                        yg0Var.a = true;
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.showAsSheet(new an0(exVar != null ? new kt(oVar, b4) : null, new gt(oVar, b4)), yg0Var);
                            break;
                        }
                    } else {
                        byte b5 = 3;
                        if (num.intValue() == 8) {
                            yg0 yg0Var2 = new yg0();
                            yg0Var2.a = true;
                            e S2 = LaunchActivity.S();
                            if (S2 != null) {
                                S2.showAsSheet(new ik5(exVar != null ? new kt(oVar, b5) : null, new gt(oVar, b5)), yg0Var2);
                                break;
                            }
                        } else if (num.intValue() == 9) {
                            if (oVar.v0[0].getWebView() != null) {
                                oVar.v0[0].getWebView().goForward();
                                break;
                            }
                        } else if (num.intValue() != 3) {
                            byte b6 = 4;
                            if (num.intValue() == 4) {
                                if (oVar.v0[0].e()) {
                                    e S3 = LaunchActivity.S();
                                    if (S3 != null) {
                                        yg0 yg0Var3 = new yg0();
                                        yg0Var3.a = true;
                                        S3.showAsSheet(new a4d(new gt(oVar, b5)), yg0Var3);
                                        break;
                                    }
                                } else {
                                    ky0 i6 = op8.i(oVar.M, false, 1, null);
                                    i6.t0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.M);
                                    linearLayout.setPadding(0, 0, 0, ol.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    gj5 gj5Var = new gj5(oVar.M, (stb) null);
                                    gj5Var.setText(pf6.M0(2131750561, null));
                                    linearLayout.addView(gj5Var, tye.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new nx(oVar, oVar.M), tye.t(-1, -2, 51, 3, 0, 3, 0));
                                    gj5 gj5Var2 = new gj5(oVar.M, (stb) null);
                                    gj5Var2.setText(pf6.M0(2131750556, null));
                                    linearLayout.addView(gj5Var2, tye.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i7 = 0;
                                    while (i7 < b4) {
                                        Activity activity2 = oVar.M;
                                        gd gdVar = new gd((Context) activity2, (byte) (z ? 1 : 0));
                                        byte b7 = b2;
                                        int i8 = xtb.i6;
                                        eg0 f0 = xtb.f0(xtb.w0(null, i8, false), b4, -1);
                                        rub M2 = vub.M(i8);
                                        gdVar.setBackground(f0);
                                        vub.j(gdVar, f0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        gdVar.b = radioButton;
                                        radioButton.setSize(ol.M(20.0f));
                                        vub.O(radioButton, xtb.D5, xtb.E5, null);
                                        boolean z5 = pf6.a0;
                                        gdVar.addView(radioButton, tye.d(22, 22.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 22, 13.0f, z5 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        vub.X(textView, xtb.G6, null);
                                        op8.w(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((pf6.a0 ? 5 : 3) | 16);
                                        boolean z6 = pf6.a0;
                                        gdVar.addView(textView, tye.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 17 : 62, 0.0f, z6 ? 62 : 17, 0.0f));
                                        gdVarArr[i7] = gdVar;
                                        if (i7 == 0) {
                                            String M0 = pf6.M0(2131751557, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            gdVar.setContentDescription(M0);
                                            gdVar.invalidate();
                                        } else if (i7 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            gdVar.setContentDescription("Serif");
                                            gdVar.invalidate();
                                        }
                                        ((RadioButton) gdVarArr[i7].b).a(i7 == oVar.a, false);
                                        gdVarArr[i7].setTag(Integer.valueOf(i7));
                                        gdVarArr[i7].setOnClickListener(new ht(oVar, b6));
                                        linearLayout.addView(gdVarArr[i7], tye.o(-1, 50));
                                        i7++;
                                        b2 = b7;
                                        b4 = 2;
                                    }
                                    i6.N = linearLayout;
                                    oVar.J = i6;
                                    oVar.Y(i6);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (h4dVar = oVar.v0[0].F) != null && h4dVar.b() != null) {
                                    oVar.e(h4dVar.b(), null, 1);
                                    break;
                                }
                            } else if (oVar.v0[0].e() && oVar.v0[0].getWebView() != null) {
                                oVar.v0[0].getWebView().reload();
                                break;
                            }
                        } else {
                            boolean e3 = oVar.v0[0].e();
                            m[] mVarArr3 = oVar.v0;
                            if (!e3) {
                                TLRPC.WebPage webPage3 = mVarArr3[0].c.F;
                                if (webPage3 != null) {
                                    String str6 = webPage3.url;
                                    TL_iv.Page page = webPage3.cached_page;
                                    if (page != null) {
                                        file = page.local;
                                        str = str6;
                                        str2 = null;
                                    } else {
                                        str = str6;
                                        str2 = null;
                                        file = null;
                                    }
                                }
                            } else if (mVarArr3[0].getWebView() != null) {
                                str = oVar.v0[0].getWebView().getUrl();
                                str2 = oVar.v0[0].getWebView().getOpenURL();
                                file = null;
                            }
                            Activity activity3 = oVar.M;
                            if (activity3 != null && !activity3.isFinishing()) {
                                if (file != null) {
                                    String E = qe4.E(file);
                                    Pattern pattern = bp6.a;
                                    ol.t2(file, null, ("diff".equalsIgnoreCase(E) || "patch".equalsIgnoreCase(E)) ? "text/x-diff" : "text/markdown", oVar.M, null, true);
                                    break;
                                } else if (str != null) {
                                    String K0 = ol.K0(str2, true);
                                    String K02 = ol.K0(str, true);
                                    rt rtVar = new rt(oVar, str, z4 ? 1 : 0);
                                    st stVar = new st(oVar, K02, K0, z3 ? 1 : 0);
                                    if (!oVar.v0[0].e() || !zg7.s1(oVar.Y).S2(K02) || zg7.s1(oVar.Y).Q2(true)) {
                                        rtVar.run();
                                        break;
                                    } else {
                                        qj.l0(activity, null, str, true, new gg2((Object) stVar, (Object) rtVar, (byte) (z2 ? 1 : 0)));
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                m mVar2 = (m) obj3;
                Activity activity4 = (Activity) obj2;
                String str7 = (String) obj;
                if (!TextUtils.isEmpty(str7) && mVar2.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str7.trim());
                    ol.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i9 = 0;
                    while (i3 < uRLSpanArr.length) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i3]), length);
                        i9 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i3]), i9);
                        i3++;
                    }
                    Pattern pattern2 = Utilities.a;
                    try {
                        uri = Uri.parse(str7);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if (uri == null || !TextUtils.equals(uri.getScheme(), "javascript")) {
                        if ((uRLSpanArr.length <= 0 || length != 0 || i9 <= 0) && (uri == null || uri.getScheme() == null)) {
                            fb.b(activity4, str7);
                            kw0 webView = mVar2.getWebView();
                            String str8 = m1a.a().b;
                            webView.loadUrl(str8 != null ? str8 + URLEncoder.encode(str7) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str7 = k11.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str7);
                            break;
                        }
                    }
                }
                break;
            case 3:
                ol.d3(new aw6((mi0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 4:
                qr0 qr0Var = (qr0) obj3;
                wu0 wu0Var = (wu0) obj2;
                int[] iArr = (int[]) obj;
                qr0Var.getClass();
                boolean z7 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                qr0Var.d = true;
                qr0Var.e = true;
                qr0Var.j();
                Iterator it = qr0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                wu0Var.a(Boolean.TRUE, Boolean.valueOf(z7));
                break;
            case 5:
                qr0 qr0Var2 = (qr0) obj3;
                ns8 ns8Var = (ns8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z8 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z8 = true;
                    }
                    i3++;
                }
                qr0Var2.d = z8;
                qr0Var2.e = z8;
                qr0Var2.j();
                Iterator it2 = qr0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (ns8Var != null) {
                    ns8Var.run();
                    break;
                }
                break;
            case 6:
                ((File[]) obj3)[0] = (File) obj;
                ((bt0) obj2).run();
                break;
            case 7:
                ((px0) obj3).d.E.D((String) obj2, (String) obj, false);
                break;
            case 8:
                wy0 wy0Var = (wy0) obj3;
                vy0 vy0Var = (vy0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof bw1) && (ns1Var = (bw1Var = (bw1) eVar).a0) != null) {
                        ns1Var.V();
                        bw1Var.a0.O0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        ux0 ux0Var = new ux0(eVar.getContext(), eVar.getResourceProvider());
                        ux0Var.m0 = eVar.getParentActivity();
                        if (vy0Var != null && vy0Var.a != null) {
                            ux0Var.G0 = true;
                            boolean z9 = vy0Var.o;
                            ux0Var.X = z9;
                            if (z9) {
                                ux0Var.A(vy0Var.r, false);
                            }
                            if (vy0Var.n) {
                                i = vy0Var.q;
                            } else {
                                int i10 = vy0Var.p;
                                if (i10 < 0) {
                                    i10 = xtb.d6;
                                }
                                i = xtb.v0(i10, ux0Var.G);
                            }
                            ux0Var.y(i, vy0Var.n, false);
                            ux0Var.D(vy0Var.s, false);
                            ux0Var.H0 = vy0Var.j;
                            ux0Var.I0 = vy0Var.k;
                            boolean z10 = vy0Var.u;
                            ux0Var.y0 = z10;
                            mx0 mx0Var = ux0Var.E;
                            mx0Var.setIsBackButtonVisible(z10);
                            ux0Var.x.setAllowSwipes(vy0Var.l);
                            ol.M3(ux0Var.Y.getBackButton(), ux0Var.y0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            vq0 vq0Var = ux0Var.o0;
                            if (vq0Var != null) {
                                boolean z11 = ux0Var.y0;
                                vq0Var.L = z11;
                                vq0Var.M.d(z11);
                                vq0Var.invalidate();
                            }
                            ux0Var.t0 = vy0Var.y;
                            ux0Var.B0 = Boolean.valueOf(vy0Var.B);
                            ux0Var.C0 = vy0Var.C;
                            us0 us0Var = vy0Var.K;
                            ux0Var.D0 = us0Var;
                            if (us0Var != null) {
                                rs0 rs0Var = us0Var.r;
                                SensorManager sensorManager = us0Var.a;
                                if (us0Var.l) {
                                    us0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = us0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(us0Var.n, sensor, us0.a(us0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = us0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(us0Var.p, sensor2, us0.a(us0Var.e));
                                        }
                                        Sensor sensor3 = us0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(rs0Var, sensor3, us0.a(us0Var.h));
                                        }
                                        Sensor sensor4 = us0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(rs0Var, sensor4, us0.a(us0Var.h));
                                        }
                                        Sensor sensor5 = us0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(us0Var.t, sensor5, us0.a(us0Var.j));
                                        }
                                        wpVar = vy0Var.w;
                                        if (wpVar != null) {
                                            qx0 qx0Var = ux0Var.n0;
                                            int totalHeight = qx0Var.getTotalHeight();
                                            qx0Var.e = wpVar;
                                            up0[] up0VarArr = qx0Var.f;
                                            wp0.b(up0VarArr[0].l, (vp0) wpVar.c, false);
                                            wp0.b(up0VarArr[1].l, (vp0) wpVar.d, false);
                                            qx0Var.invalidate();
                                            if (totalHeight != qx0Var.getTotalHeight() && qx0Var.r != null) {
                                                int totalHeight2 = qx0Var.getTotalHeight();
                                                Runnable runnable = qx0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    ol.e3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i11 = wpVar.b;
                                            Paint paint = qx0Var.a;
                                            qx0Var.e.b = i11;
                                            paint.setColor(i11);
                                            qx0Var.d.a(i11, true);
                                        }
                                        ux0Var.C(vy0Var.z, false, vy0Var.A);
                                        x5d x5dVar = vy0Var.a;
                                        ux0Var.I = x5dVar == null ? x5dVar.a : ygc.t0;
                                        kw0Var = vy0Var.b;
                                        if (kw0Var == null) {
                                            kw0Var.onResume();
                                            mx0Var.L(ux0Var.I, vy0Var.b, vy0Var.d, vy0Var.f, vy0Var.e);
                                            boolean z12 = vy0Var.t || vy0Var.b.b;
                                            String str9 = vy0Var.x;
                                            mx0Var.e("setState(" + z12 + ", " + str9 + ")");
                                            mx0Var.O = z12;
                                            mx0Var.b = str9;
                                            if (xtb.I.o() != vy0Var.D) {
                                                mx0Var.w();
                                            }
                                        } else {
                                            x5dVar.q = null;
                                            x5dVar.r = 0L;
                                        }
                                        ux0Var.x(eVar, vy0Var.a);
                                        ux0Var.d0 = vy0Var.v;
                                        if (vy0Var.G) {
                                            ux0Var.X0 = true;
                                            ux0Var.j();
                                            ow owVar = ux0Var.Z0;
                                            String r2 = ux0Var.o() ? ux0Var.x0.e : mhc.r(zg7.s1(ux0Var.I).X1(Long.valueOf(ux0Var.J)));
                                            String str10 = vy0Var.H;
                                            ux0Var.Y0 = str10;
                                            owVar.a(r2, str10);
                                            ow owVar2 = ux0Var.Z0;
                                            Paint paint2 = ux0Var.R;
                                            owVar2.b(ol.B(paint2.getColor()) <= f, false);
                                            ux0Var.Z0.setBackgroundColor(paint2.getColor());
                                            ux0Var.Z0.setVisibility(0);
                                            ux0Var.Z0.setAlpha(1.0f);
                                        }
                                        ux0Var.t(vy0Var.L);
                                        wy0Var.h(wy0Var.x, vy0Var, false);
                                        ux0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            wpVar = vy0Var.w;
                            if (wpVar != null) {
                            }
                            ux0Var.C(vy0Var.z, false, vy0Var.A);
                            x5d x5dVar2 = vy0Var.a;
                            ux0Var.I = x5dVar2 == null ? x5dVar2.a : ygc.t0;
                            kw0Var = vy0Var.b;
                            if (kw0Var == null) {
                            }
                            ux0Var.x(eVar, vy0Var.a);
                            ux0Var.d0 = vy0Var.v;
                            if (vy0Var.G) {
                            }
                            ux0Var.t(vy0Var.L);
                            wy0Var.h(wy0Var.x, vy0Var, false);
                            ux0Var.show();
                        }
                    }
                }
                break;
            case 9:
                bz0 bz0Var = (bz0) obj2;
                ((vy0) obj3).m = (Bitmap) obj;
                bz0Var.d().setDrawingFromOverlay(false);
                bz0Var.release();
                break;
            case 10:
                dz0 dz0Var = (dz0) obj2;
                ez0 ez0Var = (ez0) ((az0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    dz0Var.a(1.0f);
                    if (ez0Var.a.getTabs().isEmpty()) {
                        ez0Var.a(false);
                        break;
                    }
                } else {
                    dz0Var.a(0.0f);
                    break;
                }
                break;
            case 11:
                View view = (View) obj3;
                i51 i51Var = (i51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                ol.u1(i51Var);
                ol.e3(runnable2, 80L);
                break;
            case 12:
                fd1 fd1Var = (fd1) obj3;
                kd1 kd1Var = (kd1) obj2;
                Boolean bool = (Boolean) obj;
                fd1Var.a.f(bool.booleanValue());
                fd1Var.f(bool.booleanValue() ? kd1Var : null);
                break;
            case 13:
                xh1 xh1Var = (xh1) obj3;
                qic qicVar = (qic) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error.text.startsWith("FLOOD_WAIT");
                String str11 = tL_error.text;
                if (startsWith) {
                    xh1Var.f = Utilities.z(str11).intValue();
                } else if (str11.startsWith("BOOSTS_EMPTY")) {
                    xh1Var.b = true;
                }
                xh1Var.a = false;
                qicVar.a(xh1Var);
                break;
            case 14:
                xi1 xi1Var = (xi1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                xi1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i12 = tL_premium_boostsStatus.level;
                    xi1Var.b = i12;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i12;
                    }
                }
                xi1Var.e1(true);
                a61 a61Var = xi1Var.Q;
                if (a61Var != null) {
                    a61Var.setLoading(false);
                    break;
                }
                break;
            case 15:
                oi1 oi1Var = (oi1) obj3;
                qg7 qg7Var = (qg7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof ni1) {
                    ni1 ni1Var = (ni1) view2;
                    ni1Var.setBackgroundColor(xtb.v0(xtb.d6, oi1Var.a));
                    oi1Var.b.getClass();
                    int S4 = RecyclerView.S(view2);
                    if (qg7Var != null) {
                        ArrayList arrayList = qg7Var.c;
                        if (S4 >= 0 && S4 < arrayList.size()) {
                            ni1Var.a((pg7) arrayList.get(S4));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 16:
                j86 j86Var = (j86) obj2;
                j86Var.m1((xh1) obj);
                ((jk1) obj3).m0.showDialog(j86Var);
                break;
            case 17:
                bw1 bw1Var2 = (bw1) obj3;
                bw1Var2.getClass();
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = bw1Var2.getMessagesController().j1(bw1Var2.l6);
                tL_messages_sendQuickReplyMessages.shortcut_id = ((k69) obj2).a;
                bw1Var2.getConnectionsManager().sendRequest(tL_messages_sendQuickReplyMessages, null);
                ns1 ns1Var2 = bw1Var2.a0;
                if (ns1Var2 != null) {
                    ns1Var2.setFieldText(null);
                    break;
                }
                break;
            case 18:
                bw1 bw1Var3 = (bw1) obj3;
                bw1Var3.getClass();
                bda b8 = bda.b((String) obj2, bw1Var3.l6, bw1Var3.F5, bw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                b8.K = bw1Var3.X6();
                b8.Q = ((Long) obj).longValue();
                b8.R = bw1Var3.j7();
                b8.T = bw1Var3.y5;
                bw1Var3.getSendMessagesHelper().q0(b8);
                bw1Var3.a0.setFieldText("");
                bw1Var3.D7(false);
                break;
            case 19:
                bw1 bw1Var4 = (bw1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (bw1Var4.g4 == 1) {
                    qj.I(bw1Var4.getParentActivity(), bw1Var4.l6, new pe((Object) bw1Var4, (Object) botInlineResult, (Object) l, (byte) 12), bw1Var4.Da);
                    break;
                } else {
                    bw1Var4.zb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 20:
                ((bw1) obj3).P9((rh5[]) obj2, (cy5) obj);
                break;
            case 21:
                bw1 bw1Var5 = (bw1) obj3;
                pd[] pdVarArr = (pd[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                pdVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        wt2.v(null, 2131746871, b41.b0(bw1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new sn8(bw1Var5.getParentActivity(), bw1Var5.Da, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 22:
                bw1 bw1Var6 = (bw1) obj3;
                t87 t87Var = (t87) obj2;
                TLRPC.SuggestedPost c = ((eb7) obj).c();
                if (t87Var != null && t87Var.k != null) {
                    bw1Var6.getMessagesController().e(t87Var, c);
                    break;
                }
                break;
            case 23:
                ((bw1) obj3).Yb = true;
                ((kk1) obj2).run();
                break;
            case 24:
                k69 k69Var = (k69) obj2;
                String str12 = (String) obj;
                bw1 bw1Var7 = ((pr1) obj3).b;
                if (k69Var != null) {
                    i2 = ((e) bw1Var7).currentAccount;
                    l69.f(i2).k(k69Var.a, str12);
                }
                bw1Var7.f4 = str12;
                bw1Var7.p1.setTitle(str12);
                break;
            case 25:
                t87 t87Var2 = (t87) obj2;
                Long l2 = (Long) obj;
                bw1 bw1Var8 = ((lv1) obj3).a;
                if (bw1Var8.r5()) {
                    bda b9 = bda.b(t87Var2.C0(), bw1Var8.l6, bw1Var8.F5, bw1Var8.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b9.K = bw1Var8.X6();
                    b9.W = l2.longValue();
                    bw1Var8.getSendMessagesHelper().q0(b9);
                    break;
                }
                break;
            case 26:
                ld2 ld2Var = (ld2) obj2;
                bw1 bw1Var9 = ((lv1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < bw1Var9.A0.getChildCount()) {
                        View childAt = bw1Var9.A0.getChildAt(i3);
                        if (childAt instanceof ld2) {
                            ld2 ld2Var2 = (ld2) childAt;
                            if (ld2Var2.getMessageObject() != null && ld2Var2.getMessageObject().o4()) {
                                ld2Var2.L3();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (ld2Var.getMessageObject() != null) {
                        ld2Var.getMessageObject().t2 = Boolean.FALSE;
                    }
                    ld2Var.L3();
                    break;
                }
                break;
            case 27:
                lv1 lv1Var = (lv1) obj3;
                y0 y0Var = (y0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                bw1 bw1Var10 = lv1Var.a;
                if (booleanValue) {
                    bw1Var10.getMessagesController().R4(true);
                    b41.b0(bw1Var10).P(R.raw.chats_infotip, ol.E2(ol.O2(pf6.M0(2131745289, null), -1, 2, new uu1(lv1Var, b3), null), true)).k(true);
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    b41.b0(bw1Var10).I(R.raw.error, pf6.M0(2131754296, null), pf6.M0(2131754297, null)).j();
                    break;
                }
            case 28:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((lv1) obj3).a.getMessagesController().t(message.id, -1, uh3.n(message.peer_id), (String) obj, true);
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i13 = ChatActivityEnterView.Y7;
                ((qic) obj2).a((CharSequence) obj);
                vy1 vy1Var = chatActivityEnterView.F0;
                Editable text = vy1Var != null ? vy1Var.getText() : null;
                chatActivityEnterView.Q6 = text != null ? text.toString() : null;
                break;
        }
    }
}
