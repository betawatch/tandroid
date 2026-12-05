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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y0 implements fkc {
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
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        TLRPC.Document document;
        w5d w5dVar;
        String str;
        String str2;
        File file;
        String str3;
        FrameLayout frameLayout;
        String str4;
        Uri uri;
        int i;
        float f;
        xp xpVar;
        lw0 lw0Var;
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
                        z0Var.h.k(lr5.b(document), "24_24", lr5.c(ze4.x(document.thumbs, 24, false, null, false), document), "24_24", ux3.g(str5), null);
                        break;
                    }
                }
                break;
            case 1:
                o oVar = (o) obj3;
                Activity activity = (Activity) obj2;
                Integer num = (Integer) obj;
                fx fxVar = oVar.L;
                hd[] hdVarArr = oVar.U0;
                if ((!oVar.v0[0].b() || oVar.v0[0].c.F != null) && oVar.M != null) {
                    if (num.intValue() == 1) {
                        ju juVar = oVar.i0;
                        int M = pl.M(56.0f);
                        oVar.K0 = M;
                        juVar.setHeight(M);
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
                        String r = pw0.r(str4);
                        oVar.Y(new fla(oVar.M, null, r, false, r, false, pl.B(oVar.i0.getBackgroundColor()) < 0.721f ? new w73() : null));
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
                        o.c(str3, oVar.Y, frameLayout, fxVar, null);
                        break;
                    } else if (num.intValue() == 7) {
                        zg0 zg0Var = new zg0();
                        zg0Var.a = true;
                        e S = LaunchActivity.S();
                        if (S != null) {
                            S.showAsSheet(new bn0(fxVar != null ? new lt(oVar, b4) : null, new ht(oVar, b4)), zg0Var);
                            break;
                        }
                    } else {
                        byte b5 = 3;
                        if (num.intValue() == 8) {
                            zg0 zg0Var2 = new zg0();
                            zg0Var2.a = true;
                            e S2 = LaunchActivity.S();
                            if (S2 != null) {
                                S2.showAsSheet(new rk5(fxVar != null ? new lt(oVar, b5) : null, new ht(oVar, b5)), zg0Var2);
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
                                        zg0 zg0Var3 = new zg0();
                                        zg0Var3.a = true;
                                        S3.showAsSheet(new p5d(new ht(oVar, b5)), zg0Var3);
                                        break;
                                    }
                                } else {
                                    ly0 i6 = xq8.i(oVar.M, false, 1, null);
                                    i6.t0 = false;
                                    LinearLayout linearLayout = new LinearLayout(oVar.M);
                                    linearLayout.setPadding(0, 0, 0, pl.M(4.0f));
                                    linearLayout.setOrientation(1);
                                    pj5 pj5Var = new pj5(oVar.M, (hvb) null);
                                    pj5Var.setText(ag6.M0(2131750561, null));
                                    linearLayout.addView(pj5Var, j0f.t(-2, -2, 51, 3, 1, 3, 0));
                                    linearLayout.addView(new ox(oVar, oVar.M), j0f.t(-1, -2, 51, 3, 0, 3, 0));
                                    pj5 pj5Var2 = new pj5(oVar.M, (hvb) null);
                                    pj5Var2.setText(ag6.M0(2131750556, null));
                                    linearLayout.addView(pj5Var2, j0f.t(-2, -2, 51, 3, 4, 3, 2));
                                    int i7 = 0;
                                    while (i7 < b4) {
                                        Activity activity2 = oVar.M;
                                        hd hdVar = new hd((Context) activity2, (byte) (z ? 1 : 0));
                                        byte b7 = b2;
                                        int i8 = lvb.i6;
                                        fg0 f0 = lvb.f0(lvb.w0(null, i8, false), b4, -1);
                                        fwb M2 = jwb.M(i8);
                                        hdVar.setBackground(f0);
                                        jwb.j(hdVar, f0, null, M2, null);
                                        RadioButton radioButton = new RadioButton(activity2);
                                        hdVar.b = radioButton;
                                        radioButton.setSize(pl.M(20.0f));
                                        jwb.O(radioButton, lvb.D5, lvb.E5, null);
                                        boolean z5 = ag6.a0;
                                        hdVar.addView(radioButton, j0f.d(22, 22.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 22, 13.0f, z5 ? 22 : 0, 0.0f));
                                        TextView textView = new TextView(activity2);
                                        jwb.X(textView, lvb.G6, null);
                                        xq8.w(textView, 1, 16.0f, 1, 1);
                                        textView.setSingleLine(true);
                                        textView.setGravity((ag6.a0 ? 5 : 3) | 16);
                                        boolean z6 = ag6.a0;
                                        hdVar.addView(textView, j0f.d(-1, -1.0f, (z6 ? 5 : 3) | 48, z6 ? 17 : 62, 0.0f, z6 ? 62 : 17, 0.0f));
                                        hdVarArr[i7] = hdVar;
                                        if (i7 == 0) {
                                            String M0 = ag6.M0(2131751557, null);
                                            Typeface typeface = Typeface.DEFAULT;
                                            textView.setText(M0);
                                            textView.setTypeface(typeface);
                                            hdVar.setContentDescription(M0);
                                            hdVar.invalidate();
                                        } else if (i7 == 1) {
                                            Typeface typeface2 = Typeface.SERIF;
                                            textView.setText("Serif");
                                            textView.setTypeface(typeface2);
                                            hdVar.setContentDescription("Serif");
                                            hdVar.invalidate();
                                        }
                                        ((RadioButton) hdVarArr[i7].b).a(i7 == oVar.a, false);
                                        hdVarArr[i7].setTag(Integer.valueOf(i7));
                                        hdVarArr[i7].setOnClickListener(new jt(oVar, b6));
                                        linearLayout.addView(hdVarArr[i7], j0f.o(-1, 50));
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
                                if (num.intValue() == 10 && (w5dVar = oVar.v0[0].F) != null && w5dVar.b() != null) {
                                    oVar.e(w5dVar.b(), null, 1);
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
                                    String E = ze4.E(file);
                                    Pattern pattern = mp6.a;
                                    pl.u2(file, null, ("diff".equalsIgnoreCase(E) || "patch".equalsIgnoreCase(E)) ? "text/x-diff" : "text/markdown", oVar.M, null, true);
                                    break;
                                } else if (str != null) {
                                    String K0 = pl.K0(str2, true);
                                    String K02 = pl.K0(str, true);
                                    st stVar = new st(oVar, str, z4 ? 1 : 0);
                                    tt ttVar = new tt(oVar, K02, K0, z3 ? 1 : 0);
                                    if (!oVar.v0[0].e() || !kh7.s1(oVar.Y).T2(K02) || kh7.s1(oVar.Y).R2(true)) {
                                        stVar.run();
                                        break;
                                    } else {
                                        rj.l0(activity, null, str, true, new gg2((Object) ttVar, (Object) stVar, (byte) (z2 ? 1 : 0)));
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
                    pl.c(spannableStringBuilder, 1, false, true);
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
                            lw0 webView = mVar2.getWebView();
                            String str8 = s2a.a().b;
                            webView.loadUrl(str8 != null ? str8 + URLEncoder.encode(str7) : null);
                            break;
                        } else {
                            if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                                str7 = l11.x(uri, "https", null, uri.getEncodedPath(), "/");
                            }
                            mVar2.getWebView().loadUrl(str7);
                            break;
                        }
                    }
                }
                break;
            case 3:
                pl.e3(new lw6((ni0) obj3, (String) obj, (Runnable) obj2, b2));
                break;
            case 4:
                rr0 rr0Var = (rr0) obj3;
                xu0 xu0Var = (xu0) obj2;
                int[] iArr = (int[]) obj;
                rr0Var.getClass();
                boolean z7 = false;
                while (i3 < iArr.length) {
                    if (iArr[i3] == 0) {
                        z7 = true;
                    }
                    i3++;
                }
                rr0Var.d = true;
                rr0Var.e = true;
                rr0Var.j();
                Iterator it = rr0Var.f.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                xu0Var.a(Boolean.TRUE, Boolean.valueOf(z7));
                break;
            case 5:
                rr0 rr0Var2 = (rr0) obj3;
                ro8 ro8Var = (ro8) obj2;
                int[] iArr2 = (int[]) obj;
                boolean z8 = false;
                while (i3 < iArr2.length) {
                    if (iArr2[i3] == 0) {
                        z8 = true;
                    }
                    i3++;
                }
                rr0Var2.d = z8;
                rr0Var2.e = z8;
                rr0Var2.j();
                Iterator it2 = rr0Var2.f.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
                if (ro8Var != null) {
                    ro8Var.run();
                    break;
                }
                break;
            case 6:
                ((File[]) obj3)[0] = (File) obj;
                ((ct0) obj2).run();
                break;
            case 7:
                ((qx0) obj3).d.E.D((String) obj2, (String) obj, false);
                break;
            case 8:
                xy0 xy0Var = (xy0) obj3;
                wy0 wy0Var = (wy0) obj2;
                e eVar = (e) obj;
                if (eVar != null) {
                    if ((eVar instanceof bw1) && (ns1Var = (bw1Var = (bw1) eVar).a0) != null) {
                        ns1Var.V();
                        bw1Var.a0.N0(true, false, true);
                    }
                    if (eVar.getContext() != null && eVar.getParentActivity() != null) {
                        vx0 vx0Var = new vx0(eVar.getContext(), eVar.getResourceProvider());
                        vx0Var.m0 = eVar.getParentActivity();
                        if (wy0Var != null && wy0Var.a != null) {
                            vx0Var.G0 = true;
                            boolean z9 = wy0Var.o;
                            vx0Var.X = z9;
                            if (z9) {
                                vx0Var.A(wy0Var.r, false);
                            }
                            if (wy0Var.n) {
                                i = wy0Var.q;
                            } else {
                                int i10 = wy0Var.p;
                                if (i10 < 0) {
                                    i10 = lvb.d6;
                                }
                                i = lvb.v0(i10, vx0Var.G);
                            }
                            vx0Var.y(i, wy0Var.n, false);
                            vx0Var.D(wy0Var.s, false);
                            vx0Var.H0 = wy0Var.j;
                            vx0Var.I0 = wy0Var.k;
                            boolean z10 = wy0Var.u;
                            vx0Var.y0 = z10;
                            nx0 nx0Var = vx0Var.E;
                            nx0Var.setIsBackButtonVisible(z10);
                            vx0Var.x.setAllowSwipes(wy0Var.l);
                            pl.N3(vx0Var.Y.getBackButton(), vx0Var.y0 ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
                            wq0 wq0Var = vx0Var.o0;
                            if (wq0Var != null) {
                                boolean z11 = vx0Var.y0;
                                wq0Var.L = z11;
                                wq0Var.M.d(z11);
                                wq0Var.invalidate();
                            }
                            vx0Var.t0 = wy0Var.y;
                            vx0Var.B0 = Boolean.valueOf(wy0Var.B);
                            vx0Var.C0 = wy0Var.C;
                            vs0 vs0Var = wy0Var.K;
                            vx0Var.D0 = vs0Var;
                            if (vs0Var != null) {
                                ss0 ss0Var = vs0Var.r;
                                SensorManager sensorManager = vs0Var.a;
                                if (vs0Var.l) {
                                    vs0Var.l = false;
                                    if (sensorManager != null) {
                                        Sensor sensor = vs0Var.b;
                                        if (sensor != null) {
                                            f = 0.721f;
                                            sensorManager.registerListener(vs0Var.n, sensor, vs0.a(vs0Var.c));
                                        } else {
                                            f = 0.721f;
                                        }
                                        Sensor sensor2 = vs0Var.d;
                                        if (sensor2 != null) {
                                            sensorManager.registerListener(vs0Var.p, sensor2, vs0.a(vs0Var.e));
                                        }
                                        Sensor sensor3 = vs0Var.g;
                                        if (sensor3 != null) {
                                            sensorManager.registerListener(ss0Var, sensor3, vs0.a(vs0Var.h));
                                        }
                                        Sensor sensor4 = vs0Var.f;
                                        if (sensor4 != null) {
                                            sensorManager.registerListener(ss0Var, sensor4, vs0.a(vs0Var.h));
                                        }
                                        Sensor sensor5 = vs0Var.i;
                                        if (sensor5 != null) {
                                            sensorManager.registerListener(vs0Var.t, sensor5, vs0.a(vs0Var.j));
                                        }
                                        xpVar = wy0Var.w;
                                        if (xpVar != null) {
                                            rx0 rx0Var = vx0Var.n0;
                                            int totalHeight = rx0Var.getTotalHeight();
                                            rx0Var.e = xpVar;
                                            vp0[] vp0VarArr = rx0Var.f;
                                            xp0.b(vp0VarArr[0].l, (wp0) xpVar.c, false);
                                            xp0.b(vp0VarArr[1].l, (wp0) xpVar.d, false);
                                            rx0Var.invalidate();
                                            if (totalHeight != rx0Var.getTotalHeight() && rx0Var.r != null) {
                                                int totalHeight2 = rx0Var.getTotalHeight();
                                                Runnable runnable = rx0Var.r;
                                                if (totalHeight < totalHeight2) {
                                                    pl.f3(runnable, 200L);
                                                } else {
                                                    runnable.run();
                                                }
                                            }
                                            int i11 = xpVar.b;
                                            Paint paint = rx0Var.a;
                                            rx0Var.e.b = i11;
                                            paint.setColor(i11);
                                            rx0Var.d.a(i11, true);
                                        }
                                        vx0Var.C(wy0Var.z, false, wy0Var.A);
                                        m7d m7dVar = wy0Var.a;
                                        vx0Var.I = m7dVar == null ? m7dVar.a : nic.t0;
                                        lw0Var = wy0Var.b;
                                        if (lw0Var == null) {
                                            lw0Var.onResume();
                                            nx0Var.L(vx0Var.I, wy0Var.b, wy0Var.d, wy0Var.f, wy0Var.e);
                                            boolean z12 = wy0Var.t || wy0Var.b.b;
                                            String str9 = wy0Var.x;
                                            nx0Var.e("setState(" + z12 + ", " + str9 + ")");
                                            nx0Var.O = z12;
                                            nx0Var.b = str9;
                                            if (lvb.I.o() != wy0Var.D) {
                                                nx0Var.w();
                                            }
                                        } else {
                                            m7dVar.q = null;
                                            m7dVar.r = 0L;
                                        }
                                        vx0Var.x(eVar, wy0Var.a);
                                        vx0Var.d0 = wy0Var.v;
                                        if (wy0Var.G) {
                                            vx0Var.X0 = true;
                                            vx0Var.j();
                                            pw pwVar = vx0Var.Z0;
                                            String r2 = vx0Var.o() ? vx0Var.x0.e : bjc.r(kh7.s1(vx0Var.I).X1(Long.valueOf(vx0Var.J)));
                                            String str10 = wy0Var.H;
                                            vx0Var.Y0 = str10;
                                            pwVar.a(r2, str10);
                                            pw pwVar2 = vx0Var.Z0;
                                            Paint paint2 = vx0Var.R;
                                            pwVar2.b(pl.B(paint2.getColor()) <= f, false);
                                            vx0Var.Z0.setBackgroundColor(paint2.getColor());
                                            vx0Var.Z0.setVisibility(0);
                                            vx0Var.Z0.setAlpha(1.0f);
                                        }
                                        vx0Var.t(wy0Var.L);
                                        xy0Var.h(xy0Var.x, wy0Var, false);
                                        vx0Var.show();
                                        break;
                                    }
                                }
                            }
                            f = 0.721f;
                            xpVar = wy0Var.w;
                            if (xpVar != null) {
                            }
                            vx0Var.C(wy0Var.z, false, wy0Var.A);
                            m7d m7dVar2 = wy0Var.a;
                            vx0Var.I = m7dVar2 == null ? m7dVar2.a : nic.t0;
                            lw0Var = wy0Var.b;
                            if (lw0Var == null) {
                            }
                            vx0Var.x(eVar, wy0Var.a);
                            vx0Var.d0 = wy0Var.v;
                            if (wy0Var.G) {
                            }
                            vx0Var.t(wy0Var.L);
                            xy0Var.h(xy0Var.x, wy0Var, false);
                            vx0Var.show();
                        }
                    }
                }
                break;
            case 9:
                cz0 cz0Var = (cz0) obj2;
                ((wy0) obj3).m = (Bitmap) obj;
                cz0Var.d().setDrawingFromOverlay(false);
                cz0Var.release();
                break;
            case 10:
                ez0 ez0Var = (ez0) obj2;
                fz0 fz0Var = (fz0) ((bz0) obj3).q;
                if (((Boolean) obj).booleanValue()) {
                    ez0Var.a(1.0f);
                    if (fz0Var.a.getTabs().isEmpty()) {
                        fz0Var.a(false);
                        break;
                    }
                } else {
                    ez0Var.a(0.0f);
                    break;
                }
                break;
            case 11:
                View view = (View) obj3;
                j51 j51Var = (j51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (view != null) {
                    view.requestFocus();
                }
                pl.v1(j51Var);
                pl.f3(runnable2, 80L);
                break;
            case 12:
                gd1 gd1Var = (gd1) obj3;
                ld1 ld1Var = (ld1) obj2;
                Boolean bool = (Boolean) obj;
                gd1Var.a.n(bool.booleanValue());
                gd1Var.f(bool.booleanValue() ? ld1Var : null);
                break;
            case 13:
                xh1 xh1Var = (xh1) obj3;
                fkc fkcVar = (fkc) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                boolean startsWith = tL_error.text.startsWith("FLOOD_WAIT");
                String str11 = tL_error.text;
                if (startsWith) {
                    xh1Var.f = Utilities.z(str11).intValue();
                } else if (str11.startsWith("BOOSTS_EMPTY")) {
                    xh1Var.b = true;
                }
                xh1Var.a = false;
                fkcVar.a(xh1Var);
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
                b61 b61Var = xi1Var.Q;
                if (b61Var != null) {
                    b61Var.setLoading(false);
                    break;
                }
                break;
            case 15:
                oi1 oi1Var = (oi1) obj3;
                bh7 bh7Var = (bh7) obj2;
                View view2 = (View) obj;
                if (view2 instanceof ni1) {
                    ni1 ni1Var = (ni1) view2;
                    ni1Var.setBackgroundColor(lvb.v0(lvb.d6, oi1Var.a));
                    oi1Var.b.getClass();
                    int S4 = RecyclerView.S(view2);
                    if (bh7Var != null) {
                        ArrayList arrayList = bh7Var.c;
                        if (S4 >= 0 && S4 < arrayList.size()) {
                            ni1Var.a((ah7) arrayList.get(S4));
                        }
                    }
                    view2.invalidate();
                    break;
                }
                break;
            case 16:
                u86 u86Var = (u86) obj2;
                u86Var.m1((xh1) obj);
                ((jk1) obj3).m0.showDialog(u86Var);
                break;
            case 17:
                ((bw1) obj3).P9((ai5[]) obj2, (ny5) obj);
                break;
            case 18:
                bw1 bw1Var2 = (bw1) obj3;
                bw1Var2.getClass();
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = new TLRPC.TL_messages_sendQuickReplyMessages();
                tL_messages_sendQuickReplyMessages.peer = bw1Var2.getMessagesController().j1(bw1Var2.l6);
                tL_messages_sendQuickReplyMessages.shortcut_id = ((t79) obj2).a;
                bw1Var2.getConnectionsManager().sendRequest(tL_messages_sendQuickReplyMessages, null);
                ns1 ns1Var2 = bw1Var2.a0;
                if (ns1Var2 != null) {
                    ns1Var2.setFieldText(null);
                    break;
                }
                break;
            case 19:
                bw1 bw1Var3 = (bw1) obj3;
                bw1Var3.getClass();
                iea b8 = iea.b((String) obj2, bw1Var3.l6, bw1Var3.F5, bw1Var3.m4, null, false, null, null, null, true, 0, 0, null, false);
                b8.K = bw1Var3.X6();
                b8.Q = ((Long) obj).longValue();
                b8.R = bw1Var3.j7();
                b8.T = bw1Var3.y5;
                bw1Var3.getSendMessagesHelper().q0(b8);
                bw1Var3.a0.setFieldText("");
                bw1Var3.D7(false);
                break;
            case 20:
                bw1 bw1Var4 = (bw1) obj3;
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) obj2;
                Long l = (Long) obj;
                if (bw1Var4.g4 == 1) {
                    rj.I(bw1Var4.getParentActivity(), bw1Var4.l6, new qe((Object) bw1Var4, (Object) botInlineResult, (Object) l, (byte) 12), bw1Var4.Da);
                    break;
                } else {
                    bw1Var4.zb(botInlineResult, true, 0, l.longValue());
                    break;
                }
            case 21:
                bw1 bw1Var5 = (bw1) obj3;
                qd[] qdVarArr = (qd[]) obj2;
                TL_stats.TL_statsPollStats tL_statsPollStats = (TL_stats.TL_statsPollStats) obj;
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                qdVarArr[0] = null;
                if (tL_statsPollStats != null) {
                    if (tL_statsPollStats.votes_graph instanceof TL_stats.TL_statsGraphError) {
                        zt2.u(null, 2131746831, c41.b0(bw1Var5), R.raw.timer_toast, 24);
                        break;
                    } else {
                        new ap8(bw1Var5.getParentActivity(), bw1Var5.Da, tL_statsPollStats).show();
                        break;
                    }
                }
                break;
            case 22:
                bw1 bw1Var6 = (bw1) obj3;
                e97 e97Var = (e97) obj2;
                TLRPC.SuggestedPost c = ((qb7) obj).c();
                if (e97Var != null && e97Var.k != null) {
                    bw1Var6.getMessagesController().e(e97Var, c);
                    break;
                }
                break;
            case 23:
                ((bw1) obj3).dc = true;
                ((kk1) obj2).run();
                break;
            case 24:
                t79 t79Var = (t79) obj2;
                String str12 = (String) obj;
                bw1 bw1Var7 = ((pr1) obj3).b;
                if (t79Var != null) {
                    i2 = ((e) bw1Var7).currentAccount;
                    u79.f(i2).k(t79Var.a, str12);
                }
                bw1Var7.f4 = str12;
                bw1Var7.p1.setTitle(str12);
                break;
            case 25:
                e97 e97Var2 = (e97) obj2;
                Long l2 = (Long) obj;
                bw1 bw1Var8 = ((lv1) obj3).a;
                if (bw1Var8.r5()) {
                    iea b9 = iea.b(e97Var2.C0(), bw1Var8.l6, bw1Var8.F5, bw1Var8.m4, null, false, null, null, null, true, 0, 0, null, false);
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
                            if (ld2Var2.getMessageObject() != null && ld2Var2.getMessageObject().p4()) {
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
                    bw1Var10.getMessagesController().T4(true);
                    c41.b0(bw1Var10).P(R.raw.chats_infotip, pl.F2(pl.P2(ag6.M0(2131745246, null), -1, 2, new uu1(lv1Var, b3), null), true)).k(true);
                    y0Var.a(Boolean.TRUE);
                    break;
                } else {
                    c41.b0(bw1Var10).I(R.raw.error, ag6.M0(2131754296, null), ag6.M0(2131754297, null)).j();
                    break;
                }
            case 28:
                TLRPC.Message message = (TLRPC.Message) obj2;
                ((lv1) obj3).a.getMessagesController().t(message.id, -1, uh3.n(message.peer_id), (String) obj, true);
                break;
            default:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj3;
                int i13 = ChatActivityEnterView.Y7;
                ((fkc) obj2).a((CharSequence) obj);
                vy1 vy1Var = chatActivityEnterView.F0;
                Editable text = vy1Var != null ? vy1Var.getText() : null;
                chatActivityEnterView.Q6 = text != null ? text.toString() : null;
                break;
        }
    }
}
