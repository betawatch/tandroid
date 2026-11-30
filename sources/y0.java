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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements ngc {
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
    @Override // ngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        e2d e2dVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        kp kpVar;
        nv0 nv0Var;
        cv1 cv1Var;
        pr1 pr1Var;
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
                        z0Var.h.k(mp5.b(document), "24_24", mp5.c(zc4.x(document.thumbs, 24, false, null, false), document), "24_24", bw3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                sw swVar = oVar.L;
                zc[] zcVarArr = oVar.U0;
                if ((!oVar.v0[0].b() || oVar.v0[0].c.F != null) && oVar.M != null) {
                    if (num.intValue() == 1) {
                        wt wtVar = oVar.i0;
                        int M = hl.M(56.0f);
                        oVar.K0 = M;
                        wtVar.setHeight(M);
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
                        String r = rv0.r(str4);
                        oVar.Y(new dia(oVar.M, null, r, false, r, false, hl.B(oVar.i0.getBackgroundColor()) < 0.721f ? new j63() : null));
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
                        o.c(str3, oVar.Y, frameLayout, swVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        bg0 bg0Var = new bg0();
                        bg0Var.a = true;
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.showAsSheet(new dm0(swVar != null ? new xs(oVar, b4) : null, new us(oVar, b4)), bg0Var);
                            break;
                        }
                    } else {
                        byte b5 = 3;
                        if (num.intValue() == 8) {
                            bg0 bg0Var2 = new bg0();
                            bg0Var2.a = true;
                            e S2 = LaunchActivity.S();
                            if (S2 != null) {
                                S2.showAsSheet(new ri5(swVar != null ? new xs(oVar, b5) : null, new us(oVar, b5)), bg0Var2);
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
                                        bg0 bg0Var3 = new bg0();
                                        bg0Var3.a = true;
                                        S3.showAsSheet(new x1d(new us(oVar, b5)), bg0Var3);
                                        break;
                                    }
                                } else {
                                    nx0 i6 = tn8.i(oVar.M, false, 1, null);
                                    i6.v0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.M);
                                    linearLayout.setPadding(0, 0, 0, hl.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    oh5 oh5Var = new oh5(oVar.M, (trb) null);
                                    oh5Var.setText(xd6.M0(2131750561, null));
                                    linearLayout.addView(oh5Var, rwe.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new bx(oVar, oVar.M), rwe.t(-1, -2, 51, 3, 0, 3, 0));
                                    oh5 oh5Var2 = new oh5(oVar.M, (trb) null);
                                    oh5Var2.setText(xd6.M0(2131750556, null));
                                    linearLayout.addView(oh5Var2, rwe.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i7 = 0;
                                    while (i7 < b4) {
                                        Activity activity2 = oVar.M;
                                        zc zcVar = new zc((Context) activity2, (byte) (z ? 1 : 0));
                                        byte b7 = b2;
                                        int i8 = xrb.i6;
                                        hf0 f0 = xrb.f0(xrb.w0(null, i8, false), b4, -1);
                                        rsb M2 = vsb.M(i8);
                                        zcVar.setBackground(f0);
                                        vsb.j(zcVar, f0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        zcVar.b = radioButton;
                                        radioButton.setSize(hl.M(20.0f));
                                        vsb.O(radioButton, xrb.D5, xrb.E5, null);
                                        boolean z5 = xd6.a0;
                                        zcVar.addView(radioButton, rwe.d(22, 22.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 22, 13.0f, z5 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        vsb.X(textView, xrb.G6, null);
                                        tn8.w(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((xd6.a0 ? 5 : 3) | 16);
                                        boolean z6 = xd6.a0;
                                        zcVar.addView(textView, rwe.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 17 : 62, 0.0f, z6 ? 62 : 17, 0.0f));
                                        zcVarArr[i7] = zcVar;
                                        if (i7 == 0) {
                                            String M0 = xd6.M0(2131751557, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            zcVar.setContentDescription(M0);
                                            zcVar.invalidate();
                                        } else if (i7 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            zcVar.setContentDescription("Serif");
                                            zcVar.invalidate();
                                        }
                                        ((RadioButton) zcVarArr[i7].b).a(i7 == oVar.a, false);
                                        zcVarArr[i7].setTag(Integer.valueOf(i7));
                                        zcVarArr[i7].setOnClickListener(new vs(oVar, b6));
                                        linearLayout.addView(zcVarArr[i7], rwe.o(-1, 50));
                                        i7++;
                                        b2 = b7;
                                        b4 = 2;
                                    }
                                    i6.O = linearLayout;
                                    oVar.J = i6;
                                    oVar.Y(i6);
                                    break;
                                }
                            } else if (num.intValue() != 5) {
                                if (num.intValue() == 10 && (e2dVar = oVar.v0[0].F) != null && e2dVar.b() != null) {
                                    oVar.e(e2dVar.b(), null, 1);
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
                                    String E = zc4.E(file);
                                    Pattern pattern = kn6.a;
                                    hl.t2(file, null, ("diff".equalsIgnoreCase(E) || "patch".equalsIgnoreCase(E)) ? "text/x-diff" : "text/markdown", oVar.M, null, true);
                                    break;
                                } else if (str != null) {
                                    String K0 = hl.K0(str2, true);
                                    String K02 = hl.K0(str, true);
                                    et etVar = new et(oVar, str, z4 ? 1 : 0);
                                    ft ftVar = new ft(oVar, K02, K0, z3 ? 1 : 0);
                                    if (!oVar.v0[0].e() || !ef7.s1(oVar.Y).T2(K02) || ef7.s1(oVar.Y).R2(true)) {
                                        etVar.run();
                                        break;
                                    } else {
                                        jj.l0(activity, null, str, true, new af2((Object) ftVar, (Object) etVar, (byte) (z2 ? 1 : 0)));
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
                    hl.c(spannableStringBuilder, 1, false, true);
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
                            nv0 webView = mVar2.getWebView();
                            String str8 = sz9.a().b;
                            webView.loadUrl(str8 != null ? str8 + URLEncoder.encode(str7) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str7 = n01.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str7);
                            break;
                        }
                    }
                }
                break;
            case 3:
                hl.d3(new ju6((ph0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 4:
                tq0 tq0Var = (tq0) obj3;
                yt0 yt0Var = (yt0) obj2;
                int[] iArr = (int[]) obj;
                tq0Var.getClass();
                boolean z7 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                tq0Var.d = true;
                tq0Var.e = true;
                tq0Var.j();
                Iterator it = tq0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                yt0Var.a(Boolean.TRUE, Boolean.valueOf(z7));
                break;
            case 5:
                tq0 tq0Var2 = (tq0) obj3;
                er8 er8Var = (er8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z8 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z8 = true;
                    }
                    i3++;
                }
                tq0Var2.d = z8;
                tq0Var2.e = z8;
                tq0Var2.j();
                Iterator it2 = tq0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (er8Var != null) {
                    er8Var.run();
                    break;
                }
                break;
            case 6:
                ((File[]) obj3)[0] = (File) obj;
                ((ds0) obj2).run();
                break;
            case 7:
                ((sw0) obj3).d.E.D((String) obj2, (String) obj, false);
                break;
            case 8:
                zx0 zx0Var = (zx0) obj3;
                yx0 yx0Var = (yx0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof cv1) && (pr1Var = (cv1Var = (cv1) eVar).a0) != null) {
                        pr1Var.U();
                        cv1Var.a0.O0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        xw0 xw0Var = new xw0(eVar.getContext(), eVar.getResourceProvider());
                        xw0Var.m0 = eVar.getParentActivity();
                        if (yx0Var != null && yx0Var.a != null) {
                            xw0Var.G0 = true;
                            boolean z9 = yx0Var.o;
                            xw0Var.X = z9;
                            if (z9) {
                                xw0Var.A(yx0Var.r, false);
                            }
                            if (yx0Var.n) {
                                i = yx0Var.q;
                            } else {
                                int i10 = yx0Var.p;
                                if (i10 < 0) {
                                    i10 = xrb.d6;
                                }
                                i = xrb.v0(i10, xw0Var.G);
                            }
                            xw0Var.y(i, yx0Var.n, false);
                            xw0Var.D(yx0Var.s, false);
                            xw0Var.H0 = yx0Var.j;
                            xw0Var.I0 = yx0Var.k;
                            boolean z10 = yx0Var.u;
                            xw0Var.y0 = z10;
                            pw0 pw0Var = xw0Var.E;
                            pw0Var.setIsBackButtonVisible(z10);
                            xw0Var.x.setAllowSwipes(yx0Var.l);
                            hl.M3(xw0Var.Y.getBackButton(), xw0Var.y0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            yp0 yp0Var = xw0Var.o0;
                            if (yp0Var != null) {
                                boolean z11 = xw0Var.y0;
                                yp0Var.L = z11;
                                yp0Var.M.d(z11);
                                yp0Var.invalidate();
                            }
                            xw0Var.t0 = yx0Var.y;
                            xw0Var.B0 = Boolean.valueOf(yx0Var.B);
                            xw0Var.C0 = yx0Var.C;
                            wr0 wr0Var = yx0Var.K;
                            xw0Var.D0 = wr0Var;
                            if (wr0Var != null) {
                                ur0 ur0Var = wr0Var.r;
                                SensorManager sensorManager = wr0Var.a;
                                if (wr0Var.l) {
                                    wr0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = wr0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(wr0Var.n, sensor, wr0.a(wr0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = wr0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(wr0Var.p, sensor2, wr0.a(wr0Var.e));
                                        }
                                        Sensor sensor3 = wr0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(ur0Var, sensor3, wr0.a(wr0Var.h));
                                        }
                                        Sensor sensor4 = wr0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(ur0Var, sensor4, wr0.a(wr0Var.h));
                                        }
                                        Sensor sensor5 = wr0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(wr0Var.t, sensor5, wr0.a(wr0Var.j));
                                        }
                                        kpVar = yx0Var.w;
                                        if (kpVar != null) {
                                            tw0 tw0Var = xw0Var.n0;
                                            int totalHeight = tw0Var.getTotalHeight();
                                            tw0Var.e = kpVar;
                                            xo0[] xo0VarArr = tw0Var.f;
                                            zo0.b(xo0VarArr[0].l, (yo0) kpVar.c, false);
                                            zo0.b(xo0VarArr[1].l, (yo0) kpVar.d, false);
                                            tw0Var.invalidate();
                                            if (totalHeight != tw0Var.getTotalHeight() && tw0Var.r != null) {
                                                int totalHeight2 = tw0Var.getTotalHeight();
                                                Runnable runnable = tw0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    hl.e3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i11 = kpVar.b;
                                            Paint paint = tw0Var.a;
                                            tw0Var.e.b = i11;
                                            paint.setColor(i11);
                                            tw0Var.d.a(i11, true);
                                        }
                                        xw0Var.C(yx0Var.z, false, yx0Var.A);
                                        u3d u3dVar = yx0Var.a;
                                        xw0Var.I = u3dVar == null ? u3dVar.a : wec.t0;
                                        nv0Var = yx0Var.b;
                                        if (nv0Var == null) {
                                            nv0Var.onResume();
                                            pw0Var.L(xw0Var.I, yx0Var.b, yx0Var.d, yx0Var.f, yx0Var.e);
                                            boolean z12 = yx0Var.t || yx0Var.b.b;
                                            String str9 = yx0Var.x;
                                            pw0Var.e("setState(" + z12 + ", " + str9 + ")");
                                            pw0Var.O = z12;
                                            pw0Var.b = str9;
                                            if (xrb.I.o() != yx0Var.D) {
                                                pw0Var.w();
                                            }
                                        } else {
                                            u3dVar.q = null;
                                            u3dVar.r = 0L;
                                        }
                                        xw0Var.x(eVar, yx0Var.a);
                                        xw0Var.d0 = yx0Var.v;
                                        if (yx0Var.G) {
                                            xw0Var.X0 = true;
                                            xw0Var.j();
                                            cw cwVar = xw0Var.Z0;
                                            String r2 = xw0Var.o() ? xw0Var.x0.e : jfc.r(ef7.s1(xw0Var.I).X1(Long.valueOf(xw0Var.J)));
                                            String str10 = yx0Var.H;
                                            xw0Var.Y0 = str10;
                                            cwVar.a(r2, str10);
                                            cw cwVar2 = xw0Var.Z0;
                                            Paint paint2 = xw0Var.R;
                                            cwVar2.b(hl.B(paint2.getColor()) <= f, false);
                                            xw0Var.Z0.setBackgroundColor(paint2.getColor());
                                            xw0Var.Z0.setVisibility(0);
                                            xw0Var.Z0.setAlpha(1.0f);
                                        }
                                        xw0Var.t(yx0Var.L);
                                        zx0Var.h(zx0Var.x, yx0Var, false);
                                        xw0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            kpVar = yx0Var.w;
                            if (kpVar != null) {
                            }
                            xw0Var.C(yx0Var.z, false, yx0Var.A);
                            u3d u3dVar2 = yx0Var.a;
                            xw0Var.I = u3dVar2 == null ? u3dVar2.a : wec.t0;
                            nv0Var = yx0Var.b;
                            if (nv0Var == null) {
                            }
                            xw0Var.x(eVar, yx0Var.a);
                            xw0Var.d0 = yx0Var.v;
                            if (yx0Var.G) {
                            }
                            xw0Var.t(yx0Var.L);
                            zx0Var.h(zx0Var.x, yx0Var, false);
                            xw0Var.show();
                        }
                    }
                }
                break;
            case 9:
                ey0 ey0Var = (ey0) obj2;
                ((yx0) obj3).m = (Bitmap) obj;
                ey0Var.d().setDrawingFromOverlay(false);
                ey0Var.release();
                break;
            case 10:
                gy0 gy0Var = (gy0) obj2;
                hy0 hy0Var = (hy0) ((dy0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    gy0Var.a(1.0f);
                    if (hy0Var.a.getTabs().isEmpty()) {
                        hy0Var.a(false);
                        break;
                    }
                } else {
                    gy0Var.a(0.0f);
                    break;
                }
                break;
            case 11:
                View view = (View) obj3;
                l41 l41Var = (l41) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                hl.u1(l41Var);
                hl.e3(runnable2, 80L);
                break;
            case 12:
                ic1 ic1Var = (ic1) obj3;
                nc1 nc1Var = (nc1) obj2;
                Boolean bool = (Boolean) obj;
                ic1Var.a.j(bool.booleanValue());
                ic1Var.f(bool.booleanValue() ? nc1Var : null);
                break;
            case 13:
                yg1 yg1Var = (yg1) obj3;
                ngc ngcVar = (ngc) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error.text.startsWith("FLOOD_WAIT");
                String str11 = tL_error.text;
                if (startsWith) {
                    yg1Var.f = Utilities.z(str11).intValue();
                } else if (str11.startsWith("BOOSTS_EMPTY")) {
                    yg1Var.b = true;
                }
                yg1Var.a = false;
                ngcVar.a(yg1Var);
                break;
            case 14:
                yh1 yh1Var = (yh1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                yh1Var.c = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    int i12 = tL_premium_boostsStatus.level;
                    yh1Var.b = i12;
                    if (chat != null) {
                        chat.flags |= 1024;
                        chat.level = i12;
                    }
                }
                yh1Var.d1(true);
                d51 d51Var = yh1Var.Q;
                if (d51Var != null) {
                    d51Var.setLoading(false);
                    break;
                }
                break;
            case 15:
                ph1 ph1Var = (ph1) obj3;
                ve7 ve7Var = (ve7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof oh1) {
                    oh1 oh1Var = (oh1) view2;
                    oh1Var.setBackgroundColor(xrb.v0(xrb.d6, ph1Var.a));
                    ph1Var.b.getClass();
                    int S4 = RecyclerView.S(view2);
                    if (ve7Var != null) {
                        ArrayList arrayList = ve7Var.c;
                        if (S4 >= 0 && S4 < arrayList.size()) {
                            oh1Var.a((ue7) arrayList.get(S4));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 16:
                s66 s66Var = (s66) obj2;
                s66Var.s1((yg1) obj);
                ((kj1) obj3).m0.showDialog(s66Var);
                break;
            case 17:
                cv1 cv1Var2 = (cv1) obj3;
                cv1Var2.getClass();
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = cv1Var2.getMessagesController().j1(cv1Var2.l6);
                tL_messages_sendQuickReplyMessages.shortcut_id = ((o49) obj2).a;
                cv1Var2.getConnectionsManager().sendRequest(tL_messages_sendQuickReplyMessages, null);
                pr1 pr1Var2 = cv1Var2.a0;
                if (pr1Var2 != null) {
                    pr1Var2.setFieldText(null);
                    break;
                }
                break;
            case 18:
                cv1 cv1Var3 = (cv1) obj3;
                cv1Var3.getClass();
                iba b8 = iba.b((String) obj2, cv1Var3.l6, cv1Var3.F5, cv1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                b8.K = cv1Var3.W6();
                b8.Q = ((Long) obj).longValue();
                b8.R = cv1Var3.i7();
                b8.T = cv1Var3.y5;
                cv1Var3.getSendMessagesHelper().q0(b8);
                cv1Var3.a0.setFieldText("");
                cv1Var3.C7(false);
                break;
            case 19:
                cv1 cv1Var4 = (cv1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (cv1Var4.g4 == 1) {
                    jj.J(cv1Var4.getParentActivity(), cv1Var4.l6, new ie((Object) cv1Var4, (Object) botInlineResult, (Object) l, (byte) 12), cv1Var4.Da);
                    break;
                } else {
                    cv1Var4.yb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 20:
                ((cv1) obj3).O9((zf5[]) obj2, (jw5) obj);
                break;
            case 21:
                cv1 cv1Var5 = (cv1) obj3;
                id[] idVarArr = (id[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    idVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                idVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        ls2.u(null, 2131746876, e31.b0(cv1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new xl8(cv1Var5.getParentActivity(), cv1Var5.Da, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 22:
                cv1 cv1Var6 = (cv1) obj3;
                a77 a77Var = (a77) obj2;
                TLRPC.SuggestedPost c = ((k97) obj).c();
                if (a77Var != null && a77Var.k != null) {
                    cv1Var6.getMessagesController().e(a77Var, c);
                    break;
                }
                break;
            case 23:
                ((cv1) obj3).Yb = true;
                ((lj1) obj2).run();
                break;
            case 24:
                o49 o49Var = (o49) obj2;
                String str12 = (String) obj;
                cv1 cv1Var7 = ((qq1) obj3).b;
                if (o49Var != null) {
                    i2 = ((e) cv1Var7).currentAccount;
                    p49.f(i2).k(o49Var.a, str12);
                }
                cv1Var7.f4 = str12;
                cv1Var7.p1.setTitle(str12);
                break;
            case 25:
                a77 a77Var2 = (a77) obj2;
                Long l2 = (Long) obj;
                cv1 cv1Var8 = ((mu1) obj3).a;
                if (cv1Var8.q5()) {
                    iba b9 = iba.b(a77Var2.C0(), cv1Var8.l6, cv1Var8.F5, cv1Var8.m4, null, false, null, null, null, true, 0, 0, null, false);
                    b9.K = cv1Var8.W6();
                    b9.W = l2.longValue();
                    cv1Var8.getSendMessagesHelper().q0(b9);
                    break;
                }
                break;
            case 26:
                fc2 fc2Var = (fc2) obj2;
                cv1 cv1Var9 = ((mu1) obj3).a;
                if (((Boolean) obj).booleanValue()) {
                    while (i3 < cv1Var9.A0.getChildCount()) {
                        View childAt = cv1Var9.A0.getChildAt(i3);
                        if (childAt instanceof fc2) {
                            fc2 fc2Var2 = (fc2) childAt;
                            if (fc2Var2.getMessageObject() != null && fc2Var2.getMessageObject().o4()) {
                                fc2Var2.K3();
                            }
                        }
                        i3++;
                    }
                    break;
                } else {
                    if (fc2Var.getMessageObject() != null) {
                        fc2Var.getMessageObject().t2 = Boolean.FALSE;
                    }
                    fc2Var.K3();
                    break;
                }
                break;
            case 27:
                mu1 mu1Var = (mu1) obj3;
                y0 y0Var = (y0) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                cv1 cv1Var10 = mu1Var.a;
                if (booleanValue) {
                    cv1Var10.getMessagesController().S4(true);
                    e31.b0(cv1Var10).P(R.raw.chats_infotip, hl.E2(hl.O2(xd6.M0(2131745294, null), -1, 2, new vt1(mu1Var, b3), null), true)).k(true);
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    e31.b0(cv1Var10).I(R.raw.error, xd6.M0(2131754296, null), xd6.M0(2131754297, null)).j();
                    break;
                }
            case 28:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((mu1) obj3).a.getMessagesController().t(message.id, -1, ig3.n(message.peer_id), (String) obj, true);
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i13 = ChatActivityEnterView.X7;
                ((ngc) obj2).a((CharSequence) obj);
                wx1 wx1Var = chatActivityEnterView.F0;
                Editable text = wx1Var != null ? wx1Var.getText() : null;
                chatActivityEnterView.P6 = text != null ? text.toString() : null;
                break;
        }
    }
}
